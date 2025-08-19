package com.bytedance.android.ecom.arch.slice.render.widget.css;

import X.C0DZ4;
import X.C0DZ5;
import X.C1759000vlX;
import android.graphics.Color;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.css.gradient.BgGradientInputInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class SlcCssParser {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new SlcCssParser();
    }

    public static float LIZLLL(List list) {
        Object orNull;
        if (list != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            orNull = null;
        }
        return LIZ(C0DZ4.LIZJ(1.0f, orNull), 1.0f);
    }

    @JvmStatic
    public static final Integer LJI(String str) throws NumberFormatException {
        boolean z;
        int iIndexOf;
        int iLastIndexOf;
        int i;
        int iLJII;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.length() > 0 && strTrim.charAt(0) == '#') {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (strTrim.length() >= 7) {
                    return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strTrim));
                }
                if (strTrim.length() != 4) {
                    return null;
                }
                StringBuilder sb = new StringBuilder("#");
                int length = strTrim.length();
                for (int i2 = 1; i2 < length; i2++) {
                    char cCharAt = strTrim.charAt(i2);
                    sb.append(cCharAt);
                    sb.append(cCharAt);
                }
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(sb.toString()));
            }
            if (!strTrim.startsWith("rgb") || (iIndexOf = strTrim.indexOf(40, 3)) == -1 || (iLastIndexOf = strTrim.lastIndexOf(41)) == -1 || (i = iIndexOf + 1) >= iLastIndexOf) {
                return null;
            }
            String strSubstring = strTrim.substring(i, iLastIndexOf);
            if (strSubstring != null) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring.trim(), new char[]{','}, false, 0, 6, (Object) null);
                if (listSplit$default.size() < 3 || listSplit$default.size() > 4) {
                    return null;
                }
                int iLJII2 = LJII((String) listSplit$default.get(0), false);
                int iLJII3 = LJII((String) listSplit$default.get(1), false);
                int iLJII4 = LJII((String) listSplit$default.get(2), false);
                if (listSplit$default.size() > 3) {
                    iLJII = LJII((String) listSplit$default.get(3), true);
                } else {
                    iLJII = 255;
                }
                return Integer.valueOf(Color.argb(iLJII, iLJII2, iLJII3, iLJII4));
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        return null;
    }

    @JvmStatic
    public static final BgGradientInputInfo convertGradientData(Map<String, ? extends Object> map) {
        Float fLJ;
        if (map != null && (fLJ = C0DZ4.LJ(map.get("degree"))) != null) {
            float fFloatValue = fLJ.floatValue();
            Object obj = map.get("colors");
            if (!(obj instanceof List)) {
                obj = null;
            }
            List<Map> list = (List) obj;
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (Map map2 : list) {
                    Integer numLJI = C0DZ4.LJI(C0DZ4.LJIILL(map2.get("color")));
                    if (numLJI != null) {
                        int iIntValue = numLJI.intValue();
                        Float fLJ2 = C0DZ4.LJ(map2.get("location"));
                        if (fLJ2 != null) {
                            arrayList.add(new C1759000vlX(iIntValue, Math.round(fLJ2.floatValue() * 100)));
                        }
                    }
                    return null;
                }
                if (arrayList.size() > 1) {
                    return new BgGradientInputInfo(fFloatValue, arrayList);
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final float LIZ(float f, float f2) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        if (f > (-floatCompanionObject.getMAX_VALUE()) && f != floatCompanionObject.getNEGATIVE_INFINITY() && f < floatCompanionObject.getMAX_VALUE() && f != floatCompanionObject.getPOSITIVE_INFINITY() && !Float.isNaN(f)) {
            return f;
        }
        return f2;
    }

    @JvmStatic
    public static final C0DZ5 LIZJ(SlcTemplateContext slcTemplateContext, Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return new C0DZ5(SlcDimensExtensionsKt.slcDpFloat((Number) obj, slcTemplateContext.getTemplateDisplayMetrics()), 1);
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return LIZIZ(slcTemplateContext.getTemplateDisplayMetrics(), (String) obj);
    }

    @JvmStatic
    public static final float LJ(float f, List list) {
        float fLIZJ;
        if (list != null && !list.isEmpty()) {
            if (list.size() == 1) {
                fLIZJ = C0DZ4.LIZJ(f, list.get(0));
            } else {
                fLIZJ = C0DZ4.LIZJ(f, list.get(1));
            }
            return LIZ(fLIZJ, f);
        }
        return f;
    }

    @JvmStatic
    public static final C0DZ5 LIZIZ(SlcDisplayMetrics slcDisplayMetrics, String str) {
        try {
            if ("auto".equals(str)) {
                return new C0DZ5(0.0f, 0);
            }
            int length = str.length();
            if (length > 0 && str.charAt(length - 1) == '%') {
                return new C0DZ5(Float.parseFloat(str.substring(0, str.length() - 1)), 2);
            }
            return new C0DZ5(SlcDimensExtensionsKt.slcDpFloat(Float.valueOf(Float.parseFloat(str)), slcDisplayMetrics), 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.w.css.SlcCssParser", "genCssValueNullable$slice_render_release", "java/lang/Throwable", ProfileManager.VERSION);
            return new C0DZ5(0.0f, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LJII(java.lang.String r5, boolean r6) throws java.lang.NumberFormatException {
        /*
            if (r5 == 0) goto L51
            java.lang.String r5 = r5.trim()
            int r0 = r5.length()
            r4 = 1
            r3 = 0
            if (r0 != 0) goto Lf
            return r3
        Lf:
            int r0 = r5.length()
            if (r0 <= 0) goto L4f
            int r0 = r0 - r4
            char r1 = r5.charAt(r0)
            r0 = 37
            if (r1 != r0) goto L4f
            r0 = 1
        L1f:
            r2 = 255(0xff, float:3.57E-43)
            if (r0 == 0) goto L47
            int r0 = r5.length()
            int r0 = r0 - r4
            java.lang.String r0 = r5.substring(r3, r0)
            float r1 = java.lang.Float.parseFloat(r0)
            r0 = 1076048691(0x40233333, float:2.55)
        L33:
            float r1 = r1 * r0
        L34:
            float r0 = (float) r3
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L3f
            r1 = 0
        L3a:
            int r0 = java.lang.Math.round(r1)
            return r0
        L3f:
            float r0 = (float) r2
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L3a
            r1 = 1132396544(0x437f0000, float:255.0)
            goto L3a
        L47:
            float r1 = java.lang.Float.parseFloat(r5)
            if (r6 == 0) goto L34
            float r0 = (float) r2
            goto L33
        L4f:
            r0 = 0
            goto L1f
        L51:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.String"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.widget.css.SlcCssParser.LJII(java.lang.String, boolean):int");
    }
}
