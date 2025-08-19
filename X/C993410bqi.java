package X;

import android.content.Context;
import android.graphics.Rect;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.exception.DslTemplateException;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.parser.DslParser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0bqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993410bqi {
    public static final Integer LIZJ(AbsElement<?> absElement) {
        int iIntValue;
        int i;
        Intrinsics.checkNotNullParameter(absElement, "<this>");
        AbsElement<?> absElement2 = absElement.LIZJ;
        Integer numValueOf = null;
        if (absElement2 == null || !Intrinsics.areEqual(absElement2.LJII(), "grid")) {
            return null;
        }
        if (!(absElement2 instanceof AbstractC993540bqv)) {
            absElement2 = null;
        }
        AbstractC993540bqv abstractC993540bqv = (AbstractC993540bqv) absElement2;
        if (abstractC993540bqv == null) {
            return null;
        }
        int iIndexOf = ((ArrayList) abstractC993540bqv.LJIIZILJ).indexOf(absElement);
        List list = (List) abstractC993540bqv.LJ("grid-template-columns");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        if (numValueOf == null) {
            numValueOf = 1;
        }
        int iIntValue2 = numValueOf.intValue();
        List list2 = (List) abstractC993540bqv.LJ("grid-template-rows");
        if (list2 != null && list2.size() > (i = iIndexOf / iIntValue2)) {
            iIntValue = ((Number) list2.get(i)).intValue();
        } else {
            iIntValue = 0;
        }
        return Integer.valueOf(iIntValue);
    }

    public static final Integer LIZLLL(AbsElement<?> absElement) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(absElement, "<this>");
        AbsElement<?> absElement2 = absElement.LIZJ;
        Integer num = null;
        if (absElement2 == null || !Intrinsics.areEqual(absElement2.LJII(), "grid")) {
            return null;
        }
        if (!(absElement2 instanceof AbstractC993540bqv)) {
            absElement2 = null;
        }
        AbstractC993540bqv abstractC993540bqv = (AbstractC993540bqv) absElement2;
        if (abstractC993540bqv == null) {
            return null;
        }
        int iIndexOf = ((ArrayList) abstractC993540bqv.LJIIZILJ).indexOf(absElement);
        List list = (List) abstractC993540bqv.LJ("grid-template-columns");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            numValueOf = 1;
        }
        int iIntValue = numValueOf.intValue();
        List list2 = (List) abstractC993540bqv.LJ("grid-template-columns");
        if (list2 != null) {
            num = (Integer) list2.get(iIndexOf % iIntValue);
        }
        if (num == null) {
            num = 0;
        }
        return Integer.valueOf(num.intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject LJI(java.lang.String r7) {
        /*
            java.lang.String r0 = "dslString"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "perf_parse_dsl"
            r6 = 0
            X.C993420bqj.LIZIZ(r6, r0)
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L16
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L16
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L19
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L19
            goto L2c
        L16:
            r4 = move-exception
            r5 = r6
            goto L1a
        L19:
            r4 = move-exception
        L1a:
            java.lang.String r3 = "c.s.a.u.aw.bas2.sha1.im.dsl.par.par12"
            java.lang.String r2 = "patj"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L2c:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L4e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "dsl: {"
            r1.append(r0)
            r1.append(r5)
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "parse_failed"
            java.lang.String r0 = "parse_dsl_json_failed"
            com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper.LIZJ(r1, r0, r2, r6)
        L4e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C993410bqi.LJI(java.lang.String):org.json.JSONObject");
    }

    public static final int LIZIZ(AbsElement<?> absElement, double d) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(absElement, "<this>");
        AbsElement<?> absElement2 = absElement.LIZJ;
        if (absElement2 == null) {
            if (absElement.LJIILJJIL() < 0) {
                int i = ApplicationHolder.getResources().getDisplayMetrics().widthPixels;
                AbstractC992620bpR abstractC992620bpR = absElement.LJIIIZ;
                if (abstractC992620bpR != null) {
                    numValueOf = Integer.valueOf(abstractC992620bpR.LJ);
                } else {
                    numValueOf = null;
                }
                Integer numValueOf2 = Integer.valueOf(i);
                if (numValueOf == null) {
                    numValueOf = numValueOf2;
                }
                return (((int) (numValueOf.intValue() * d)) - C983060ba1.LIZIZ(Integer.valueOf(absElement.LJIIJJI().left))) - C983060ba1.LIZIZ(Integer.valueOf(absElement.LJIIJJI().right));
            }
            return absElement.LJIILJJIL();
        }
        if (absElement2.LJIILJJIL() > 0) {
            if (!Intrinsics.areEqual(absElement2.LJII(), "grid")) {
                return (int) (absElement2.LJIILJJIL() * d);
            }
            throw new DslTemplateException("reach unexpected code");
        }
        return LIZIZ(absElement2, d);
    }

    public static final int LIZ(AbsElement<?> absElement, double d) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(absElement, "<this>");
        AbsElement<?> absElement2 = absElement.LIZJ;
        if (absElement2 == null) {
            if (absElement.LJIIJ() < 0) {
                AbstractC992620bpR abstractC992620bpR = absElement.LJIIIZ;
                if (abstractC992620bpR != null) {
                    numValueOf = Integer.valueOf(abstractC992620bpR.LIZIZ);
                } else {
                    numValueOf = null;
                }
                Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                }
                Integer numValueOf2 = Integer.valueOf(ScreenUtils.getScreenHeight(currentActivity));
                if (numValueOf == null) {
                    numValueOf = numValueOf2;
                }
                return (((int) (numValueOf.intValue() * d)) - C983060ba1.LIZIZ(Integer.valueOf(absElement.LJIIJJI().top))) - C983060ba1.LIZIZ(Integer.valueOf(absElement.LJIIJJI().bottom));
            }
            return absElement.LJIIJ();
        }
        if (absElement2.LJIIJ() > 0) {
            if (!Intrinsics.areEqual(absElement2.LJII(), "grid")) {
                return (int) (absElement2.LJIIJ() * d);
            }
            throw new DslTemplateException("reach unexpected code");
        }
        return LIZ(absElement2, d);
    }

    public static final int LJII(AbsElement<?> element, String width) {
        String strLJII;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(width, "width");
        try {
            AbsElement<?> absElement = element.LIZJ;
            if (absElement != null) {
                strLJII = absElement.LJII();
            } else {
                strLJII = null;
            }
            if (Intrinsics.areEqual(strLJII, "grid")) {
                Integer numLIZLLL = LIZLLL(element);
                if (numLIZLLL == null) {
                    numLIZLLL = 0;
                }
                return numLIZLLL.intValue();
            }
            if (!StringsKt__StringsJVMKt.endsWith$default(width, "dp", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(width, "sp", false, 2, null)) {
                if (StringsKt__StringsJVMKt.endsWith$default(width, "px", false, 2, null)) {
                    String strSubstring = width.substring(0, width.length() - 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return Integer.parseInt(strSubstring);
                }
                if (StringsKt__StringsJVMKt.endsWith$default(width, "%", false, 2, null)) {
                    Intrinsics.checkNotNullExpressionValue(width.substring(0, width.length() - 1), "substring(...)");
                    return LIZIZ(element, Integer.parseInt(r0) / 100.0d);
                }
                if (width.length() == 0) {
                    if (Intrinsics.areEqual(element.LJII(), "grid")) {
                        return LIZIZ(element, 1.0d);
                    }
                    return -2;
                }
                return C983060ba1.LIZIZ(Integer.valueOf((int) Float.parseFloat(width)));
            }
            String strSubstring2 = width.substring(0, width.length() - 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return C983060ba1.LIZIZ(Integer.valueOf(Integer.parseInt(strSubstring2)));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.par.par12", "pawid1tpx$pxwid1", "java/lang/NumberFormatException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse width error: ");
            sb.append(width);
            SharkMobHelper.LIZJ("parse_failed", "", StringBuilderCache.release(sb), null);
            return -2;
        }
    }

    public static final int LJ(AbsElement<?> element, String height) {
        String strLJII;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(height, "height");
        try {
            AbsElement<?> absElement = element.LIZJ;
            if (absElement != null) {
                strLJII = absElement.LJII();
            } else {
                strLJII = null;
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.par.par12", "pahetpx$pxhe", "java/lang/NumberFormatException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse height error: ");
            sb.append(height);
            SharkMobHelper.LIZJ("parse_failed", "", StringBuilderCache.release(sb), null);
        }
        if (Intrinsics.areEqual(strLJII, "grid")) {
            Integer numLIZJ = LIZJ(element);
            if (numLIZJ == null) {
                numLIZJ = 0;
            }
            return numLIZJ.intValue();
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(height, "dp", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(height, "sp", false, 2, null)) {
            if (StringsKt__StringsJVMKt.endsWith$default(height, "px", false, 2, null)) {
                String strSubstring = height.substring(0, height.length() - 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return Integer.parseInt(strSubstring);
            }
            if (StringsKt__StringsJVMKt.endsWith$default(height, "%", false, 2, null)) {
                Intrinsics.checkNotNullExpressionValue(height.substring(0, height.length() - 1), "substring(...)");
                return LIZ(element, Integer.parseInt(r0) / 100.0d);
            }
            if (height.length() == 0) {
                if (Intrinsics.areEqual(element.LJII(), "grid")) {
                    return LIZ(element, 1.0d);
                }
                return -2;
            }
            int iLIZIZ = C983060ba1.LIZIZ(Integer.valueOf((int) Float.parseFloat(height)));
            AbstractC992620bpR abstractC992620bpR = element.LJIIIZ;
            if (abstractC992620bpR != null && abstractC992620bpR.LIZJ && (element instanceof C993090bqC)) {
                DslParser dslParser = DslParser.LIZ;
                float f = Float.parseFloat(height);
                dslParser.getClass();
                return C983060ba1.LIZIZ(Integer.valueOf((int) DslParser.LIZJ(f)));
            }
            return iLIZIZ;
        }
        String strSubstring2 = height.substring(0, height.length() - 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return C983060ba1.LIZIZ(Integer.valueOf(Integer.parseInt(strSubstring2)));
    }

    public static final void LJFF(Map<String, Object> map, JSONObject jSONObject, String str, List<String> list) {
        if (jSONObject.has(str)) {
            int iOptInt = jSONObject.optInt(str);
            map.put(str, new Rect(iOptInt, iOptInt, iOptInt, iOptInt));
        } else {
            if ((list instanceof Collection) && list.isEmpty()) {
                return;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (jSONObject.has((String) it.next())) {
                    map.put(str, new Rect(jSONObject.optInt(list.get(0)), jSONObject.optInt(list.get(1)), jSONObject.optInt(list.get(2)), jSONObject.optInt(list.get(3))));
                    return;
                }
            }
        }
    }
}
