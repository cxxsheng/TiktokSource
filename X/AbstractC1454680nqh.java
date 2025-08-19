package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1454680nqh<T> {
    public abstract String LIZLLL();

    public abstract boolean LJ(T t2);

    /* JADX WARN: Multi-variable type inference failed */
    public Map<String, String> LIZIZ(T t2) {
        String str;
        String tag;
        String strName;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (C1454590nqY.LJ()) {
            str = "true";
        } else {
            str = "false";
        }
        linkedHashMap.put("isAnchor", str);
        LiveMode liveModeLIZIZ = C1454590nqY.LIZIZ();
        if (liveModeLIZIZ != null && (strName = liveModeLIZIZ.name()) != null) {
            linkedHashMap.put("category", strName);
        }
        int iLIZJ = C1454590nqY.LIZJ(LIZLLL());
        if (iLIZJ > 0) {
            linkedHashMap.put("sceneCode", String.valueOf(iLIZJ));
        }
        String strLIZLLL = C1454590nqY.LIZLLL(LIZLLL());
        if (strLIZLLL != null) {
            linkedHashMap.put(Scene.SCENE_SERVICE, strLIZLLL);
        }
        if (t2 != 0) {
            String name = t2.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            linkedHashMap.put("page", name);
            if ((t2 instanceof Fragment) && (tag = ((Fragment) t2).getTag()) != null) {
                linkedHashMap.put("privacy_fragment_tag", tag);
            }
        }
        return linkedHashMap;
    }

    public final void LIZJ(T t2) {
        String strLIZLLL;
        Integer num;
        try {
            if (LJ(t2)) {
                Boolean value = new SSettingKey<Boolean>() { // from class: X.0Op7
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue();
                if (C1454590nqY.LJ() || (((strLIZLLL = C1454590nqY.LIZLLL(LIZLLL())) != null && (!StringsKt__StringsKt.isBlank(strLIZLLL)) && (num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num.intValue() == 2) || value.booleanValue())) {
                    C1454630nqc c1454630nqcLIZ = LIZ(t2, LIZLLL());
                    if (c1454630nqcLIZ.LIZ) {
                        C1487450ohY c1487450ohY = C1487450ohY.LIZ;
                        InterfaceC1487540ohh interfaceC1487540ohh = C1487450ohY.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(LIZLLL());
                        sb.append(" start check camera");
                        interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
                        String strLIZLLL2 = LIZLLL();
                        Map<String, String> mapLIZIZ = LIZIZ(t2);
                        InterfaceC1448940nhR.LIZ.getClass();
                        c1487450ohY.LIZLLL("common", strLIZLLL2, mapLIZIZ, C1448920nhP.LIZIZ, C1451820nm5.LIZLLL);
                    }
                    if (c1454630nqcLIZ.LIZIZ) {
                        C1487450ohY c1487450ohY2 = C1487450ohY.LIZ;
                        InterfaceC1487540ohh interfaceC1487540ohh2 = C1487450ohY.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(LIZLLL());
                        sb2.append(" start check mic");
                        interfaceC1487540ohh2.LIZ(StringBuilderCache.release(sb2));
                        String strLIZLLL3 = LIZLLL();
                        Map<String, String> mapLIZIZ2 = LIZIZ(t2);
                        InterfaceC1448940nhR.LIZ.getClass();
                        c1487450ohY2.LJFF("common", strLIZLLL3, mapLIZIZ2, C1448920nhP.LIZIZ, C1451820nm5.LIZLLL);
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pri.av.uni1.rul2.bas176", "det1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (r7.equals("rule_tag_new_activity_appear") != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C1454630nqc LIZ(final java.lang.Object r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "ruleTag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0nqi r4 = new X.0nqi
            r4.<init>(r7)
            X.0nqn r0 = r4.LIZ     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto Lb7
            java.lang.Boolean r1 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Lbd
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Lbd
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto Lb7
            int r0 = r7.hashCode()     // Catch: java.lang.Throwable -> Lbd
            switch(r0) {
                case -1621407045: goto L77;
                case -1434403906: goto L2f;
                case -844766084: goto L65;
                case 1450922333: goto L26;
                default: goto L21;
            }     // Catch: java.lang.Throwable -> Lbd
        L21:
            X.0nqc r0 = X.C1454590nqY.LIZ()     // Catch: java.lang.Throwable -> Lbd
            return r0
        L26:
            java.lang.String r0 = "rule_tag_new_fragment_appear"
            boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> Lbd
            if (r0 != 0) goto L37
            goto L21
        L2f:
            java.lang.String r0 = "rule_tag_new_activity_appear"
            boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L21
        L37:
            X.0nqo r3 = new X.0nqo     // Catch: java.lang.Throwable -> Lbd
            r3.<init>()     // Catch: java.lang.Throwable -> Lbd
            java.util.List<java.lang.String> r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> Lbd
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> Lbd
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> Lbd
        L44:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto Lad
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = "coverByPage"
            X.0nql r0 = r4.LIZ(r0, r1)     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L44
            X.0nqk r1 = new X.0nqk     // Catch: java.lang.Throwable -> Lbd
            r1.<init>(r6, r0)     // Catch: java.lang.Throwable -> Lbd
            java.util.List<X.0nqt> r0 = r3.LIZ     // Catch: java.lang.Throwable -> Lbd
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> Lbd
            r0.add(r1)     // Catch: java.lang.Throwable -> Lbd
            goto L44
        L65:
            java.lang.String r0 = "rule_tag_app_enter_front"
            boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L21
            X.0nqq r0 = new X.0nqq     // Catch: java.lang.Throwable -> Lbd
            r0.<init>()     // Catch: java.lang.Throwable -> Lbd
            X.0nqc r0 = r0.execute()     // Catch: java.lang.Throwable -> Lbd
            return r0
        L77:
            java.lang.String r0 = "rule_tag_app_enter_background"
            boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L21
            X.0nqo r3 = new X.0nqo     // Catch: java.lang.Throwable -> Lbd
            r3.<init>()     // Catch: java.lang.Throwable -> Lbd
            java.util.List<java.lang.String> r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> Lbd
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> Lbd
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> Lbd
        L8c:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto Lb2
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = "enterBackground"
            X.0nql r0 = r4.LIZ(r0, r1)     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L8c
            X.0nqj r1 = new X.0nqj     // Catch: java.lang.Throwable -> Lbd
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lbd
            java.util.List<X.0nqt> r0 = r3.LIZ     // Catch: java.lang.Throwable -> Lbd
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> Lbd
            r0.add(r1)     // Catch: java.lang.Throwable -> Lbd
            goto L8c
        Lad:
            X.0nqc r0 = r3.LIZ()     // Catch: java.lang.Throwable -> Lbd
            return r0
        Lb2:
            X.0nqc r0 = r3.LIZ()     // Catch: java.lang.Throwable -> Lbd
            return r0
        Lb7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lbd
            goto Ld0
        Lbd:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.pri.av.uni1.exe2.exe6"
            java.lang.String r0 = "canexe3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Ld0:
            X.0nqc r0 = X.C1454590nqY.LIZ()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1454680nqh.LIZ(java.lang.Object, java.lang.String):X.0nqc");
    }
}
