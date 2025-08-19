package com.alibaba.gaiax.template;

import X.C2283341EIv;
import android.content.res.AssetManager;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.template.GXColor;
import com.alibaba.gaiax.template.GXSize;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXStyleConvert {
    public static final Companion Companion = new Companion();
    public static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(4));
    public AssetManager assets;

    /* loaded from: classes44.dex */
    public static final class Companion {
        public final GXStyleConvert getInstance() {
            return (GXStyleConvert) GXStyleConvert.instance$delegate.getValue();
        }
    }

    /* loaded from: classes19.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GradientDrawable.Orientation.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[GradientDrawable.Orientation.TOP_BOTTOM.ordinal()] = 1;
            iArr[GradientDrawable.Orientation.BOTTOM_TOP.ordinal()] = 2;
            iArr[GradientDrawable.Orientation.LEFT_RIGHT.ordinal()] = 3;
            iArr[GradientDrawable.Orientation.RIGHT_LEFT.ordinal()] = 4;
            iArr[GradientDrawable.Orientation.TL_BR.ordinal()] = 5;
            iArr[GradientDrawable.Orientation.TR_BL.ordinal()] = 6;
            iArr[GradientDrawable.Orientation.BR_TL.ordinal()] = 7;
            iArr[GradientDrawable.Orientation.BL_TR.ordinal()] = 8;
        }
    }

    public final AssetManager getAssets() {
        AssetManager assetManager = this.assets;
        if (assetManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assets");
        }
        return assetManager;
    }

    public final void init(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        this.assets = assetManager;
    }

    public final void setAssets(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "<set-?>");
        this.assets = assetManager;
    }

    public final GXBackdropFilter backdropFilter(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("backdrop-filter", null);
        if (strOptString == null) {
            return null;
        }
        return GXBackdropFilter.Companion.create(strOptString);
    }

    public final GXColor backgroundColor(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("background-color", null);
        if (strOptString == null) {
            return null;
        }
        return GXColor.Companion.create(strOptString);
    }

    public final GXColor borderColor(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("border-color", null);
        if (strOptString == null) {
            return null;
        }
        return GXColor.Companion.create(strOptString);
    }

    public final GXSize borderWidth(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("border-width", null);
        if (strOptString == null) {
            return null;
        }
        return GXSize.Companion.create(strOptString);
    }

    public final Boolean fitContent(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        if (css.has("fit-content")) {
            return Boolean.valueOf(css.optBoolean("fit-content"));
        }
        return null;
    }

    public final GXSize font(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("font-size", null);
        if (strOptString == null) {
            return null;
        }
        return GXSize.Companion.create(strOptString);
    }

    public final GXColor fontColor(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("color", null);
        if (strOptString == null) {
            return null;
        }
        return GXColor.Companion.create(strOptString);
    }

    public final Typeface fontFamily(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("font-family", null);
        if (strOptString == null) {
            return null;
        }
        return fontFamily(strOptString);
    }

    public final GXSize fontLineHeight(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("line-height", null);
        if (strOptString == null) {
            return null;
        }
        return GXSize.Companion.create(strOptString);
    }

    public final Integer fontLines(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("lines", null);
        if (strOptString == null) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(strOptString));
    }

    public final Typeface fontWeight(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("font-weight", null);
        if (strOptString == null) {
            return null;
        }
        return fontWeight(strOptString);
    }

    public final Float opacity(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("opacity", null);
        if (strOptString == null) {
            return null;
        }
        return Float.valueOf(Float.parseFloat(strOptString));
    }

    public final Integer display(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("display");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != 3145721) {
                if (iHashCode == 3387192 && strOptString.equals("none")) {
                    return 8;
                }
                return null;
            }
            if (strOptString.equals("flex")) {
                return 0;
            }
            return null;
        }
        return null;
    }

    public final Typeface fontFamily(String fontFamily) {
        Object objConvert;
        Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
        GXRegisterCenterApi.GXIExtensionStaticProperty extensionStaticProperty$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionStaticProperty$GaiaX();
        if (extensionStaticProperty$GaiaX != null && (objConvert = extensionStaticProperty$GaiaX.convert(new GXRegisterCenterApi.GXIExtensionStaticProperty.GXParams("font-family", fontFamily))) != null) {
            if (!(objConvert instanceof Typeface)) {
                objConvert = null;
            }
            Typeface typeface = (Typeface) objConvert;
            if (typeface != null) {
                return typeface;
            }
        }
        return null;
    }

    public final Integer hidden(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("hidden");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != 3569038) {
                if (iHashCode == 97196323 && strOptString.equals("false")) {
                    return 0;
                }
                return null;
            }
            if (strOptString.equals("true")) {
                return 4;
            }
            return null;
        }
        return null;
    }

    public final GXMode mode(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        if (css.has("mode")) {
            String mode = css.optString("mode", "scaleToFill");
            String modeType = css.optString("mode-type", "scale");
            Intrinsics.checkNotNullExpressionValue(modeType, "modeType");
            Intrinsics.checkNotNullExpressionValue(mode, "mode");
            return new GXMode(modeType, mode);
        }
        return null;
    }

    public final Boolean overflow(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("overflow");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1217487446) {
                if (iHashCode == 466743410 && strOptString.equals("visible")) {
                    return Boolean.FALSE;
                }
                return null;
            }
            if (strOptString.equals("hidden")) {
                return Boolean.TRUE;
            }
            return null;
        }
        return null;
    }

    public final Integer textDecoration(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("text-decoration");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1171789332) {
                if (iHashCode == -1026963764 && strOptString.equals("underline")) {
                    return 8;
                }
                return null;
            }
            if (strOptString.equals("line-through")) {
                return 16;
            }
            return null;
        }
        return null;
    }

    public final GXLinearColor backgroundImage(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("background-image", null);
        if (strOptString != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(strOptString, "linear-gradient", false, 2, null)) {
                List<String> linearGradient = getLinearGradient(strOptString);
                return new GXLinearColor(getDirection(linearGradient), getLinearGradientColors(linearGradient));
            }
            GXColor gXColorCreate = GXColor.Companion.create(strOptString);
            if (gXColorCreate != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(gXColorCreate);
                return new GXLinearColor(GradientDrawable.Orientation.LEFT_RIGHT, arrayList);
            }
        }
        return null;
    }

    public final GXRoundedCorner borderRadius(JSONObject css) {
        GXRoundedCorner gXRoundedCorner;
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("border-radius", null);
        if (strOptString != null) {
            GXSize gXSizeCreate = GXSize.Companion.create(strOptString);
            gXRoundedCorner = new GXRoundedCorner(gXSizeCreate, gXSizeCreate, gXSizeCreate, gXSizeCreate);
        } else {
            gXRoundedCorner = null;
        }
        String strOptString2 = css.optString("border-top-left-radius", null);
        if (strOptString2 != null) {
            if (gXRoundedCorner == null) {
                gXRoundedCorner = new GXRoundedCorner(null, null, null, null);
            }
            gXRoundedCorner.setTopLeft(GXSize.Companion.create(strOptString2));
        }
        String strOptString3 = css.optString("border-top-right-radius", null);
        if (strOptString3 != null) {
            if (gXRoundedCorner == null) {
                gXRoundedCorner = new GXRoundedCorner(null, null, null, null);
            }
            gXRoundedCorner.setTopRight(GXSize.Companion.create(strOptString3));
        }
        String strOptString4 = css.optString("border-bottom-left-radius", null);
        if (strOptString4 != null) {
            if (gXRoundedCorner == null) {
                gXRoundedCorner = new GXRoundedCorner(null, null, null, null);
            }
            gXRoundedCorner.setBottomLeft(GXSize.Companion.create(strOptString4));
        }
        String strOptString5 = css.optString("border-bottom-right-radius", null);
        if (strOptString5 != null) {
            if (gXRoundedCorner == null) {
                gXRoundedCorner = new GXRoundedCorner(null, null, null, null);
            }
            gXRoundedCorner.setBottomRight(GXSize.Companion.create(strOptString5));
        }
        return gXRoundedCorner;
    }

    public final GXBoxShadow boxShadow(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("box-shadow", null);
        if (strOptString != null) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{" "}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 5) {
                String str = (String) listSplit$default.get(0);
                String str2 = (String) listSplit$default.get(1);
                String str3 = (String) listSplit$default.get(2);
                String str4 = (String) listSplit$default.get(3);
                String str5 = (String) listSplit$default.get(4);
                GXSize.Companion companion = GXSize.Companion;
                GXSize gXSizeCreate = companion.create(str);
                GXSize gXSizeCreate2 = companion.create(str2);
                GXSize gXSizeCreate3 = companion.create(str3);
                GXSize gXSizeCreate4 = companion.create(str4);
                GXColor.Companion companion2 = GXColor.Companion;
                GXColor gXColorCreate = companion2.create(str5);
                if (gXColorCreate == null) {
                    gXColorCreate = companion2.createUndefine();
                }
                return new GXBoxShadow(gXSizeCreate, gXSizeCreate2, gXSizeCreate3, gXSizeCreate4, gXColorCreate);
            }
        }
        return null;
    }

    public final Integer fontTextAlign(JSONObject css) {
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("text-align");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 3317767) {
                    if (iHashCode == 108511772 && strOptString.equals("right")) {
                        return 5;
                    }
                    return null;
                }
                if (strOptString.equals("left")) {
                    return 3;
                }
                return null;
            }
            if (strOptString.equals("center")) {
                return 17;
            }
            return null;
        }
        return null;
    }

    public final TextUtils.TruncateAt fontTextOverflow(JSONObject css) {
        Object objConvert;
        Intrinsics.checkNotNullParameter(css, "css");
        String strOptString = css.optString("text-overflow");
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -1074341483) {
                if (iHashCode != 3056464) {
                    if (iHashCode == 188702929 && strOptString.equals("ellipsis")) {
                        return TextUtils.TruncateAt.END;
                    }
                } else if (strOptString.equals("clip")) {
                    GXRegisterCenterApi.GXIExtensionStaticProperty extensionStaticProperty$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionStaticProperty$GaiaX();
                    if (extensionStaticProperty$GaiaX != null && (objConvert = extensionStaticProperty$GaiaX.convert(new GXRegisterCenterApi.GXIExtensionStaticProperty.GXParams("text-overflow", "clip"))) != null) {
                        return (TextUtils.TruncateAt) objConvert;
                    }
                    return null;
                }
            } else if (strOptString.equals("middle")) {
                return TextUtils.TruncateAt.MIDDLE;
            }
        }
        return TextUtils.TruncateAt.END;
    }

    public final List<GXColor> getLinearGradientColors(List<String> linear) {
        Intrinsics.checkNotNullParameter(linear, "linear");
        ArrayList arrayList = new ArrayList();
        for (String str : linear) {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "to", false, 2, null)) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            GXColor gXColorCreate = GXColor.Companion.create((String) it.next());
            if (gXColorCreate != null) {
                arrayList2.add(gXColorCreate);
            } else {
                throw new IllegalArgumentException("linearColor create color error");
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.alibaba.gaiax.template.GXSize] */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, com.alibaba.gaiax.template.GXSize] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, com.alibaba.gaiax.template.GXSize] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, com.alibaba.gaiax.template.GXSize] */
    public final C2283341EIv<GXSize> padding(JSONObject cssJson) {
        C2283341EIv<GXSize> c2283341EIv;
        Intrinsics.checkNotNullParameter(cssJson, "cssJson");
        String strOptString = cssJson.optString("padding", null);
        if (strOptString != null) {
            GXSize gXSizeCreate = GXSize.Companion.create(strOptString);
            c2283341EIv = new C2283341EIv<>(gXSizeCreate, gXSizeCreate, gXSizeCreate, gXSizeCreate);
        } else {
            c2283341EIv = null;
        }
        String strOptString2 = cssJson.optString("padding-left", null);
        if (strOptString2 != null) {
            if (c2283341EIv == null) {
                GXSize.Undefined undefined = GXSize.Undefined.INSTANCE;
                c2283341EIv = new C2283341EIv<>(undefined, undefined, undefined, undefined);
            }
            c2283341EIv.LIZ = GXSize.Companion.create(strOptString2);
        }
        String strOptString3 = cssJson.optString("padding-right", null);
        if (strOptString3 != null) {
            if (c2283341EIv == null) {
                GXSize.Undefined undefined2 = GXSize.Undefined.INSTANCE;
                c2283341EIv = new C2283341EIv<>(undefined2, undefined2, undefined2, undefined2);
            }
            c2283341EIv.LIZIZ = GXSize.Companion.create(strOptString3);
        }
        String strOptString4 = cssJson.optString("padding-top", null);
        if (strOptString4 != null) {
            if (c2283341EIv == null) {
                GXSize.Undefined undefined3 = GXSize.Undefined.INSTANCE;
                c2283341EIv = new C2283341EIv<>(undefined3, undefined3, undefined3, undefined3);
            }
            c2283341EIv.LIZJ = GXSize.Companion.create(strOptString4);
        }
        String strOptString5 = cssJson.optString("padding-bottom", null);
        if (strOptString5 != null) {
            if (c2283341EIv == null) {
                GXSize.Undefined undefined4 = GXSize.Undefined.INSTANCE;
                c2283341EIv = new C2283341EIv<>(undefined4, undefined4, undefined4, undefined4);
            }
            c2283341EIv.LIZLLL = GXSize.Companion.create(strOptString5);
        }
        return c2283341EIv;
    }

    public final Typeface fontWeight(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1078030475:
                if (!str.equals("medium")) {
                    return null;
                }
                return Typeface.DEFAULT_BOLD;
            case -1039745817:
                if (!str.equals(LiveAudienceAvatarConfig.DEFAULT)) {
                    return null;
                }
                return Typeface.DEFAULT;
            case 48625:
                if (!str.equals("100")) {
                    return null;
                }
                return Typeface.DEFAULT;
            case 49586:
                if (!str.equals("200")) {
                    return null;
                }
                return Typeface.DEFAULT;
            case 50547:
                if (!str.equals("300")) {
                    return null;
                }
                return Typeface.DEFAULT;
            case 51508:
                if (!str.equals("400")) {
                    return null;
                }
                return Typeface.DEFAULT;
            case 52469:
                if (!str.equals("500")) {
                    return null;
                }
                return Typeface.DEFAULT_BOLD;
            case 53430:
                if (!str.equals("600")) {
                    return null;
                }
                return Typeface.DEFAULT_BOLD;
            case 54391:
                if (!str.equals("700")) {
                    return null;
                }
                return Typeface.DEFAULT_BOLD;
            case 3029637:
                if (!str.equals("bold")) {
                    return null;
                }
                return Typeface.DEFAULT_BOLD;
            default:
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final GradientDrawable.Orientation getDirection(List<String> linear) {
        Intrinsics.checkNotNullParameter(linear, "linear");
        if (!linear.isEmpty()) {
            String str = linear.get(0);
            switch (str.hashCode()) {
                case -2080783504:
                    if (str.equals("to bottom")) {
                        return GradientDrawable.Orientation.TOP_BOTTOM;
                    }
                    break;
                case -1849920841:
                    if (str.equals("to bottom left")) {
                        return GradientDrawable.Orientation.TR_BL;
                    }
                    break;
                case -1507310228:
                    if (str.equals("to bottom right")) {
                        return GradientDrawable.Orientation.TL_BR;
                    }
                    break;
                case -1486250643:
                    if (str.equals("tobottomleft")) {
                        return GradientDrawable.Orientation.TR_BL;
                    }
                    break;
                case -1359525897:
                    if (str.equals("to top left")) {
                        return GradientDrawable.Orientation.BR_TL;
                    }
                    break;
                case -1352032154:
                    if (str.equals("tobottom")) {
                        return GradientDrawable.Orientation.TOP_BOTTOM;
                    }
                    break;
                case -1213049204:
                    if (str.equals("to left")) {
                        return GradientDrawable.Orientation.RIGHT_LEFT;
                    }
                    break;
                case -1137407871:
                    if (str.equals("toright")) {
                        return GradientDrawable.Orientation.LEFT_RIGHT;
                    }
                    break;
                case -1033506462:
                    if (str.equals("totopright")) {
                        return GradientDrawable.Orientation.BL_TR;
                    }
                    break;
                case -870406608:
                    if (str.equals("to top")) {
                        return GradientDrawable.Orientation.BOTTOM_TOP;
                    }
                    break;
                case -868157182:
                    if (str.equals("toleft")) {
                        return GradientDrawable.Orientation.RIGHT_LEFT;
                    }
                    break;
                case -172068863:
                    if (str.equals("totopleft")) {
                        return GradientDrawable.Orientation.BR_TL;
                    }
                    break;
                case 110550266:
                    if (str.equals("totop")) {
                        return GradientDrawable.Orientation.BOTTOM_TOP;
                    }
                    break;
                case 810031148:
                    if (str.equals("to top right")) {
                        return GradientDrawable.Orientation.BL_TR;
                    }
                    break;
                case 1055841335:
                    if (str.equals("to right")) {
                        return GradientDrawable.Orientation.LEFT_RIGHT;
                    }
                    break;
                case 1176531318:
                    if (str.equals("tobottomright")) {
                        return GradientDrawable.Orientation.TL_BR;
                    }
                    break;
            }
            return GradientDrawable.Orientation.TOP_BOTTOM;
        }
        return GradientDrawable.Orientation.TOP_BOTTOM;
    }

    public final List<String> getLinearGradient(String linear) {
        Intrinsics.checkNotNullParameter(linear, "linear");
        ArrayList arrayList = new ArrayList();
        try {
            int i = 0;
            String strSubstring = linear.substring(StringsKt__StringsKt.indexOf$default((CharSequence) linear, "(", 0, false, 6, (Object) null) + 1, StringsKt__StringsKt.lastIndexOf$default((CharSequence) linear, ")", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            if (StringsKt__StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "rgba", false, 2, (Object) null)) {
                int i2 = 0;
                for (Object obj : StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{"rgba"}, false, 0, 6, (Object) null)) {
                    i++;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) obj;
                    if (str != null) {
                        String string = StringsKt__StringsKt.trim((CharSequence) str).toString();
                        if (StringsKt__StringsJVMKt.endsWith$default(string, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
                            string = string.substring(0, string.length() - 1);
                            Intrinsics.checkNotNullExpressionValue(string, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        }
                        if (i2 > 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("rgba");
                            sb.append(string);
                            arrayList.add(StringBuilderCache.release(sb));
                        } else {
                            arrayList.add(string);
                        }
                        i2 = i;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                }
            } else if (StringsKt__StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "rgb", false, 2, (Object) null)) {
                int i3 = 0;
                for (Object obj2 : StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{"rgb"}, false, 0, 6, (Object) null)) {
                    i++;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str2 = (String) obj2;
                    if (str2 != null) {
                        String string2 = StringsKt__StringsKt.trim((CharSequence) str2).toString();
                        if (StringsKt__StringsJVMKt.endsWith$default(string2, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
                            string2 = string2.substring(0, string2.length() - 1);
                            Intrinsics.checkNotNullExpressionValue(string2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        }
                        if (i3 > 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("rgb");
                            sb2.append(string2);
                            arrayList.add(StringBuilderCache.release(sb2));
                        } else {
                            arrayList.add(string2);
                        }
                        i3 = i;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                }
            } else {
                for (String str3 : StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) {
                    if (str3 != null) {
                        arrayList.add(StringsKt__StringsKt.trim((CharSequence) str3).toString());
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                }
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return arrayList;
    }

    public final Shader createLinearGradient(float f, float f2, GradientDrawable.Orientation direction, int[] colors) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(colors, "colors");
        switch (WhenMappings.$EnumSwitchMapping$0[direction.ordinal()]) {
            case 1:
                return new GXLinearColorGradient(0.0f, 0.0f, 0.0f, f2, colors, null, Shader.TileMode.CLAMP);
            case 2:
                return new GXLinearColorGradient(0.0f, f2, 0.0f, 0.0f, colors, null, Shader.TileMode.CLAMP);
            case 3:
                return new GXLinearColorGradient(0.0f, 0.0f, f, 0.0f, colors, null, Shader.TileMode.CLAMP);
            case 4:
                return new GXLinearColorGradient(f, 0.0f, 0.0f, 0.0f, colors, null, Shader.TileMode.CLAMP);
            case 5:
                return new GXLinearColorGradient(0.0f, 0.0f, f, f2, colors, null, Shader.TileMode.CLAMP);
            case 6:
                return new GXLinearColorGradient(f, 0.0f, 0.0f, f2, colors, null, Shader.TileMode.CLAMP);
            case 7:
                return new GXLinearColorGradient(f, f2, 0.0f, 0.0f, colors, null, Shader.TileMode.CLAMP);
            case 8:
                return new GXLinearColorGradient(0.0f, f2, f, 0.0f, colors, null, Shader.TileMode.CLAMP);
            default:
                return null;
        }
    }
}
