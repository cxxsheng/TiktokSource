package com.alibaba.gaiax.data.assets;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.Objects;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class GXBinParser {
    public static final GXBinParser INSTANCE = new GXBinParser();

    public static final class GXBinaryData {
        public String css;
        public String databinding;
        public String js;
        public String layer;

        private Object[] getObjects() {
            return new Object[]{this.layer, this.databinding, this.css, this.js};
        }

        public final GXBinaryData copy(String layer, String databinding, String css, String js) {
            Intrinsics.checkNotNullParameter(layer, "layer");
            Intrinsics.checkNotNullParameter(databinding, "databinding");
            Intrinsics.checkNotNullParameter(css, "css");
            Intrinsics.checkNotNullParameter(js, "js");
            return new GXBinaryData(layer, databinding, css, js);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GXBinaryData) {
                return CheckNpe.checkEqual(((GXBinaryData) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GXBinParser$GXBinaryData:%s,%s,%s,%s", getObjects());
        }

        public final String getCss() {
            return this.css;
        }

        public final String getDatabinding() {
            return this.databinding;
        }

        public final String getJs() {
            return this.js;
        }

        public final String getLayer() {
            return this.layer;
        }

        public GXBinaryData() {
            this("", "", "", "");
        }

        public final void setCss(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.css = str;
        }

        public final void setDatabinding(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.databinding = str;
        }

        public final void setJs(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.js = str;
        }

        public final void setLayer(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.layer = str;
        }

        public GXBinaryData(String layer, String databinding, String css, String js) {
            Intrinsics.checkNotNullParameter(layer, "layer");
            Intrinsics.checkNotNullParameter(databinding, "databinding");
            Intrinsics.checkNotNullParameter(css, "css");
            Intrinsics.checkNotNullParameter(js, "js");
            this.layer = layer;
            this.databinding = databinding;
            this.css = css;
            this.js = js;
        }
    }

    private final int convertFourUnSignInt(byte[] bArr) {
        return (bArr[0] & 255) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8);
    }

    public final JSONObject parser(byte[] bytes) throws JSONException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        JSONObject jSONObject = new JSONObject();
        GXBinaryData gXBinaryData = parserToBinaryData(bytes);
        if (gXBinaryData != null) {
            jSONObject.put("layer", gXBinaryData.getLayer());
            jSONObject.put("databinding", gXBinaryData.getDatabinding());
            jSONObject.put("css", gXBinaryData.getCss());
            jSONObject.put("js", gXBinaryData.getJs());
        }
        return jSONObject;
    }

    public final JSONObject parser(File binFile) throws JSONException {
        Intrinsics.checkNotNullParameter(binFile, "binFile");
        JSONObject jSONObject = new JSONObject();
        GXBinaryData gXBinaryData = parserToBin(binFile);
        if (gXBinaryData != null) {
            jSONObject.put("layer", gXBinaryData.getLayer());
            jSONObject.put("databinding", gXBinaryData.getDatabinding());
            jSONObject.put("css", gXBinaryData.getCss());
            jSONObject.put("js", gXBinaryData.getJs());
        }
        return jSONObject;
    }

    private final GXBinaryData parserToBin(File file) {
        int length;
        GXBinaryData gXBinaryData = new GXBinaryData("", "", "", "");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            length = (int) file.length();
        } finally {
        }
        if (fileInputStream.read(new byte[100], 0, 100) <= 0) {
            CloseableKt.closeFinally(fileInputStream, null);
            return null;
        }
        int i = length - 100;
        while (i > 0) {
            byte[] bArr = new byte[4];
            int i2 = fileInputStream.read(bArr, 0, 4);
            GXBinParser gXBinParser = INSTANCE;
            int iConvertFourUnSignInt = gXBinParser.convertFourUnSignInt(bArr);
            int i3 = i - i2;
            byte[] bArr2 = new byte[iConvertFourUnSignInt];
            int i4 = fileInputStream.read(bArr2, 0, iConvertFourUnSignInt);
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "Charset.forName(\"UTF-8\")");
            String str = new String(bArr2, charsetForName);
            int i5 = i3 - i4;
            byte[] bArr3 = new byte[4];
            int i6 = fileInputStream.read(bArr3, 0, 4);
            int iConvertFourUnSignInt2 = gXBinParser.convertFourUnSignInt(bArr3);
            int i7 = i5 - i6;
            byte[] bArr4 = new byte[iConvertFourUnSignInt2];
            int i8 = fileInputStream.read(bArr4, 0, iConvertFourUnSignInt2);
            Charset charsetForName2 = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName2, "Charset.forName(\"UTF-8\")");
            String str2 = new String(bArr4, charsetForName2);
            i = i7 - i8;
            switch (str.hashCode()) {
                case -1510940545:
                    if (str.equals("index.databinding")) {
                        gXBinaryData.setDatabinding(str2);
                    } else {
                        continue;
                    }
                case -808658201:
                    if (str.equals("index.css")) {
                        gXBinaryData.setCss(str2);
                    } else {
                        continue;
                    }
                case 112461797:
                    if (str.equals("index.js")) {
                        gXBinaryData.setJs(str2);
                    } else {
                        continue;
                    }
                case 701608068:
                    if (str.equals("index.json")) {
                        gXBinaryData.setLayer(str2);
                    } else {
                        continue;
                    }
                default:
                    continue;
            }
        }
        CloseableKt.closeFinally(fileInputStream, null);
        return gXBinaryData;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    private final GXBinaryData parserToBinaryData(byte[] bArr) {
        GXBinaryData gXBinaryData = new GXBinaryData("", "", "", "");
        int length = bArr.length;
        int i = 100;
        if (ArraysKt___ArraysJvmKt.copyOfRange(bArr, 0, 100).length <= 0) {
            return null;
        }
        int i2 = length - 100;
        while (i2 > 0) {
            byte[] bArrCopyOfRange = ArraysKt___ArraysJvmKt.copyOfRange(bArr, i, i + 4);
            int length2 = bArrCopyOfRange.length;
            int i3 = i + length2;
            int i4 = i2 - length2;
            byte[] bArrCopyOfRange2 = ArraysKt___ArraysJvmKt.copyOfRange(bArr, i3, convertFourUnSignInt(bArrCopyOfRange) + i3);
            int length3 = bArrCopyOfRange2.length;
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "Charset.forName(\"UTF-8\")");
            String str = new String(bArrCopyOfRange2, charsetForName);
            int i5 = i3 + length3;
            int i6 = i4 - length3;
            byte[] bArrCopyOfRange3 = ArraysKt___ArraysJvmKt.copyOfRange(bArr, i5, i5 + 4);
            int length4 = bArrCopyOfRange3.length;
            int i7 = i5 + length4;
            int i8 = i6 - length4;
            byte[] bArrCopyOfRange4 = ArraysKt___ArraysJvmKt.copyOfRange(bArr, i7, convertFourUnSignInt(bArrCopyOfRange3) + i7);
            int length5 = bArrCopyOfRange4.length;
            Charset charsetForName2 = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName2, "Charset.forName(\"UTF-8\")");
            String str2 = new String(bArrCopyOfRange4, charsetForName2);
            i = i7 + length5;
            i2 = i8 - length5;
            switch (str.hashCode()) {
                case -1510940545:
                    if (!str.equals("index.databinding")) {
                        break;
                    } else {
                        gXBinaryData.setDatabinding(str2);
                        break;
                    }
                case -808658201:
                    if (!str.equals("index.css")) {
                        break;
                    } else {
                        gXBinaryData.setCss(str2);
                        break;
                    }
                case 112461797:
                    if (!str.equals("index.js")) {
                        break;
                    } else {
                        gXBinaryData.setJs(str2);
                        break;
                    }
                case 701608068:
                    if (!str.equals("index.json")) {
                        break;
                    } else {
                        gXBinaryData.setLayer(str2);
                        break;
                    }
            }
        }
        return gXBinaryData;
    }
}
