package com.alibaba.gaiax.template;

import android.content.Context;
import android.graphics.Color;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class GXColor {
    public static final Companion Companion = new Companion();
    public static final GXColor UNDEFINE = new GXColor(0, 0);
    public final int type;
    public final Object value;

    /* loaded from: classes41.dex */
    public static final class Companion {
        public final GXColor createUndefine() {
            return GXColor.UNDEFINE;
        }

        private final String parseExtendColor(String str) {
            if (!StringsKt__StringsKt.isBlank(str)) {
                return str;
            }
            return null;
        }

        private final Integer parseHexPositionColor(String str) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "%", false, 2, (Object) null)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2) {
                    String str2 = (String) listSplit$default.get(0);
                    listSplit$default.get(1);
                    return parseHexColor(str2);
                }
            }
            return null;
        }

        public final GXColor createHex(String color) {
            Intrinsics.checkNotNullParameter(color, "color");
            Integer hexColor = parseHexColor(color);
            if (hexColor != null) {
                return new GXColor(0, Integer.valueOf(hexColor.intValue()));
            }
            throw new IllegalArgumentException("Create hex color error");
        }

        private final Integer parseHexColor(String str) {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                return null;
            }
            if (str.length() == 9) {
                String strSubstring = str.substring(7, str.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(1, str.length() - 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(strSubstring);
                sb.append(strSubstring2);
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb)));
            }
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }

        public final String hexColorARGBToRGBA(String argb) {
            Intrinsics.checkNotNullParameter(argb, "argb");
            if (!StringsKt__StringsJVMKt.startsWith$default(argb, "#", false, 2, null)) {
                return null;
            }
            if (argb.length() == 9) {
                String strSubstring = argb.substring(1, 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = argb.substring(3, argb.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(strSubstring2);
                sb.append(strSubstring);
                return StringBuilderCache.release(sb);
            }
            return argb;
        }

        public final String hexColorRGBAToARGB(String rgba) {
            Intrinsics.checkNotNullParameter(rgba, "rgba");
            if (!StringsKt__StringsJVMKt.startsWith$default(rgba, "#", false, 2, null)) {
                return null;
            }
            if (rgba.length() == 9) {
                String strSubstring = rgba.substring(7, rgba.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = rgba.substring(1, rgba.length() - 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(strSubstring);
                sb.append(strSubstring2);
                return StringBuilderCache.release(sb);
            }
            return rgba;
        }

        private final Integer parseRGBAColor(String str) throws NumberFormatException {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "rgba(", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str, ")", false, 2, null)) {
                return null;
            }
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ")", 0, false, 6, (Object) null);
            if (str != null) {
                String strSubstring = str.substring(5, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                String str2 = (String) listSplit$default.get(3);
                if (str2 != null) {
                    int i = (int) (Float.parseFloat(StringsKt__StringsKt.trim((CharSequence) str2).toString()) * 255);
                    String str3 = (String) listSplit$default.get(0);
                    if (str3 != null) {
                        int i2 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) str3).toString());
                        String str4 = (String) listSplit$default.get(1);
                        if (str4 != null) {
                            int i3 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) str4).toString());
                            String str5 = (String) listSplit$default.get(2);
                            if (str5 != null) {
                                return Integer.valueOf(Color.argb(i, i2, i3, Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) str5).toString())));
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }

        private final Integer parseRGBColor(String str) throws NumberFormatException {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "rgb(", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str, ")", false, 2, null)) {
                return null;
            }
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ")", 0, false, 6, (Object) null);
            if (str != null) {
                String strSubstring = str.substring(4, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                String str2 = (String) listSplit$default.get(0);
                if (str2 != null) {
                    int i = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) str2).toString());
                    String str3 = (String) listSplit$default.get(1);
                    if (str3 != null) {
                        int i2 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) str3).toString());
                        String str4 = (String) listSplit$default.get(2);
                        if (str4 != null) {
                            return Integer.valueOf(Color.rgb(i, i2, Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) str4).toString())));
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }

        private final Integer parseSimpleColor(String str) {
            if (StringsKt__StringsJVMKt.equals(str, "BLACK", true)) {
                return Integer.valueOf(ViewCompat.MEASURED_STATE_MASK);
            }
            if (StringsKt__StringsJVMKt.equals(str, "DKGRAY", true)) {
                return -12303292;
            }
            if (StringsKt__StringsJVMKt.equals(str, "GRAY", true)) {
                return -7829368;
            }
            if (StringsKt__StringsJVMKt.equals(str, "LTGRAY", true)) {
                return -3355444;
            }
            if (StringsKt__StringsJVMKt.equals(str, "WHITE", true)) {
                return -1;
            }
            if (StringsKt__StringsJVMKt.equals(str, "RED", true)) {
                return -65536;
            }
            if (StringsKt__StringsJVMKt.equals(str, "GREEN", true)) {
                return -16711936;
            }
            if (StringsKt__StringsJVMKt.equals(str, "BLUE", true)) {
                return -16776961;
            }
            if (StringsKt__StringsJVMKt.equals(str, "YELLOW", true)) {
                return -256;
            }
            if (StringsKt__StringsJVMKt.equals(str, "CYAN", true)) {
                return -16711681;
            }
            if (StringsKt__StringsJVMKt.equals(str, "MAGENTA", true)) {
                return -65281;
            }
            if (StringsKt__StringsJVMKt.equals(str, "TRANSPARENT", true)) {
                return 0;
            }
            return null;
        }

        public final GXColor create(String targetColor) {
            Intrinsics.checkNotNullParameter(targetColor, "targetColor");
            String string = StringsKt__StringsKt.trim((CharSequence) targetColor).toString();
            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "%", false, 2, (Object) null)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{" "}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2) {
                    string = (String) listSplit$default.get(0);
                }
            }
            Integer hexColor = parseHexColor(string);
            if (hexColor != null) {
                return new GXColor(0, Integer.valueOf(hexColor.intValue()));
            }
            Integer rGBAColor = parseRGBAColor(string);
            if (rGBAColor != null) {
                return new GXColor(0, Integer.valueOf(rGBAColor.intValue()));
            }
            Integer rGBColor = parseRGBColor(string);
            if (rGBColor != null) {
                return new GXColor(0, Integer.valueOf(rGBColor.intValue()));
            }
            Integer simpleColor = parseSimpleColor(string);
            if (simpleColor != null) {
                return new GXColor(0, Integer.valueOf(simpleColor.intValue()));
            }
            String extendColor = parseExtendColor(string);
            if (extendColor == null) {
                return null;
            }
            return new GXColor(1, extendColor);
        }
    }

    public final int getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXColor(type=");
        sb.append(this.type);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int value(Context context) {
        Integer numValueCanNull = valueCanNull(context);
        if (numValueCanNull != null) {
            return numValueCanNull.intValue();
        }
        return 0;
    }

    public final Integer valueCanNull(Context context) {
        GXRegisterCenterApi.GXIExtensionColor extensionColor$GaiaX;
        int i = this.type;
        if (i == 0) {
            Object obj = this.value;
            if (obj != null) {
                return (Integer) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        if (i == 1 && (extensionColor$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionColor$GaiaX()) != null) {
            Object obj2 = this.value;
            if (obj2 != null) {
                Integer numConvert = extensionColor$GaiaX.convert(context, (String) obj2);
                if (numConvert != null) {
                    return Integer.valueOf(numConvert.intValue());
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        }
        return null;
    }

    public GXColor(int i, Object obj) {
        this.type = i;
        this.value = obj;
    }
}
