package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.profit.lottery.ParticipateStatus;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17Rn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21072417Rn {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.String> LIZIZ(X.C21072517Ro r5, X.InterfaceC1642330sjM r6) {
        /*
            java.lang.String r0 = "roomDataService"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r2 = 1
            r4 = 0
            if (r5 == 0) goto L73
            java.util.List<java.lang.Integer> r1 = r5.LJI
            if (r1 == 0) goto L61
            r0 = 50
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto L61
            java.lang.String r1 = "install"
        L1b:
            r0 = 2
            kotlin.Pair[] r3 = new kotlin.Pair[r0]
            java.lang.String r0 = "participate_way"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r3[r4] = r0
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = r6.k6()
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.Class<com.bytedance.android.live.revenue.model.extension.IMainRoom> r0 = com.bytedance.android.live.revenue.model.extension.IMainRoom.class
            X.17yn r0 = r1.castToOrNull(r0)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L5e
            com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo r0 = r0.getSceneTypeInfo()
            if (r0 == 0) goto L5e
            boolean r0 = r0.isLife()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L5e
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5e
            java.lang.String r1 = "1"
        L51:
            java.lang.String r0 = "is_life"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r3[r2] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r3)
            return r0
        L5e:
            java.lang.String r1 = "0"
            goto L51
        L61:
            java.util.List<java.lang.Integer> r1 = r5.LJI
            if (r1 == 0) goto L73
            r0 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto L73
            java.lang.String r1 = "comment"
            goto L1b
        L73:
            java.lang.String r1 = ""
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21072417Rn.LIZIZ(X.17Ro, X.0sjM):java.util.Map");
    }

    public static final void LJ(C1148680ft9 c1148680ft9, String str) {
        Object objCreateFailure;
        if (str != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("tracker_params");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object objOpt = jSONObjectOptJSONObject.opt(next);
                        if (objOpt != null) {
                            Intrinsics.checkNotNull(next);
                            c1148680ft9.LIZ(next, objOpt.toString());
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.lot1.lot6", "pulot1ser1bizi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public static final long LIZJ(long j, long j2, long j3, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前时间： ");
            sb.append(System.currentTimeMillis());
            sb.append("     serverDrawTime = ");
            sb.append(j2);
            sb.append("    serverCurrentTime = ");
            sb.append(j);
            sb.append("  差值:  ");
            long j4 = j2 - j;
            sb.append(j4);
            sb.append("  maxRandomDelayDurationByMs = ");
            sb.append(j3);
            ALogger.i("HOT_LOTTERY", StringBuilderCache.release(sb));
            return (System.currentTimeMillis() + j4) - j3;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("当前时间： ");
        sb2.append(System.currentTimeMillis());
        sb2.append("     serverDrawTime = ");
        sb2.append(j2);
        sb2.append("    serverCurrentTime = ");
        sb2.append(j);
        sb2.append("  差值:  ");
        long j5 = j2 - j;
        sb2.append(j5);
        sb2.append("  enable = false");
        ALogger.i("HOT_LOTTERY", StringBuilderCache.release(sb2));
        return System.currentTimeMillis() + j5;
    }

    public static final void LIZLLL(boolean z, C21072517Ro curStateInfo, ParticipateStatus participateStatus, LotteryState lotteryState, InterfaceC1642330sjM roomDataService, int i) {
        Intrinsics.checkNotNullParameter(curStateInfo, "curStateInfo");
        Intrinsics.checkNotNullParameter(participateStatus, "participateStatus");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(LIZ(z, curStateInfo, participateStatus, lotteryState, roomDataService, i));
        LJ(new C1148680ft9(c1148580fsz.LIZ), curStateInfo.LJIIIIZZ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("click_lottery", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.String> LIZ(boolean r20, X.C21072517Ro r21, com.bytedance.android.live.profit.lottery.ParticipateStatus r22, com.bytedance.android.live.profit.lottery.LotteryState r23, X.InterfaceC1642330sjM r24, int r25) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21072417Rn.LIZ(boolean, X.17Ro, com.bytedance.android.live.profit.lottery.ParticipateStatus, com.bytedance.android.live.profit.lottery.LotteryState, X.0sjM, int):java.util.Map");
    }
}
