package androidx.core.content.res;

import X.C2176881A1j;
import X.C2176891A1k;
import X.C2176921A1n;
import X.C2177031A1y;
import X.InterfaceC2176901A1l;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import androidx.core.provider.FontRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes41.dex */
public final class FontResourcesParserCompat {
    public static void LIZJ(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next != 2) {
                if (next == 3) {
                    i--;
                } else {
                    continue;
                }
            } else {
                i++;
            }
            if (i <= 0) {
                return;
            }
        }
    }

    public static List LIZIZ(int i, Resources resources) throws Resources.NotFoundException {
        if (i == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (C2177031A1y.LIZ(typedArrayObtainTypedArray, 0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static InterfaceC2176901A1l LIZ(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        int i;
        boolean z;
        int i2;
        int i3;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                xmlPullParser.require(2, null, "font-family");
                if (xmlPullParser.getName().equals("font-family")) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), new int[]{R.attr.__res_0x7f0405e8, R.attr.__res_0x7f0405e9, R.attr.__res_0x7f0405ea, R.attr.__res_0x7f0405eb, R.attr.__res_0x7f0405ec, R.attr.__res_0x7f0405ed, R.attr.__res_0x7f0405ee});
                    String string = typedArrayObtainAttributes.getString(0);
                    String string2 = typedArrayObtainAttributes.getString(4);
                    String string3 = typedArrayObtainAttributes.getString(5);
                    int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
                    int integer = typedArrayObtainAttributes.getInteger(2, 1);
                    int integer2 = typedArrayObtainAttributes.getInteger(3, LivePhotoEditExperiments.DEFAULT);
                    String string4 = typedArrayObtainAttributes.getString(6);
                    typedArrayObtainAttributes.recycle();
                    if (string != null && string2 != null && string3 != null) {
                        while (xmlPullParser.next() != 3) {
                            LIZJ(xmlPullParser);
                        }
                        return new C2176921A1n(new FontRequest(string, string2, string3, (List<List<byte[]>>) LIZIZ(resourceId, resources)), integer, integer2, string4);
                    }
                    ArrayList arrayList = new ArrayList();
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            if (xmlPullParser.getName().equals("font")) {
                                TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), new int[]{android.R.attr.font, android.R.attr.fontWeight, android.R.attr.fontStyle, android.R.attr.ttcIndex, android.R.attr.fontVariationSettings, R.attr.__res_0x7f0404ad, R.attr.__res_0x7f0404ec, R.attr.__res_0x7f0405e7, R.attr.__res_0x7f0405ef, R.attr.__res_0x7f040e46});
                                if (typedArrayObtainAttributes2.hasValue(6)) {
                                    i = 6;
                                } else {
                                    i = 1;
                                }
                                int i4 = typedArrayObtainAttributes2.getInt(i, 400);
                                int i5 = 8;
                                if (!typedArrayObtainAttributes2.hasValue(8)) {
                                    i5 = 2;
                                }
                                if (1 == typedArrayObtainAttributes2.getInt(i5, 0)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int i6 = 9;
                                if (!typedArrayObtainAttributes2.hasValue(9)) {
                                    i6 = 3;
                                }
                                if (typedArrayObtainAttributes2.hasValue(5)) {
                                    i2 = 5;
                                } else {
                                    i2 = 4;
                                }
                                String string5 = typedArrayObtainAttributes2.getString(i2);
                                int i7 = typedArrayObtainAttributes2.getInt(i6, 0);
                                if (typedArrayObtainAttributes2.hasValue(7)) {
                                    i3 = 7;
                                } else {
                                    i3 = 0;
                                }
                                int resourceId2 = typedArrayObtainAttributes2.getResourceId(i3, 0);
                                String string6 = typedArrayObtainAttributes2.getString(i3);
                                typedArrayObtainAttributes2.recycle();
                                while (xmlPullParser.next() != 3) {
                                    LIZJ(xmlPullParser);
                                }
                                arrayList.add(new C2176881A1j(i4, string6, i7, resourceId2, z, string5));
                            } else {
                                LIZJ(xmlPullParser);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        return new C2176891A1k((C2176881A1j[]) arrayList.toArray(new C2176881A1j[0]));
                    }
                    return null;
                }
                LIZJ(xmlPullParser);
                return null;
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }
}
