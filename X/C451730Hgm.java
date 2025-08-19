package X;

import android.app.Application;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.model.Result;
import com.bytedance.common.push.interfaze.ApiResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Hgm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451730Hgm implements InterfaceC450520Hep {
    public int LIZ = -1;
    public final Map<Integer, InterfaceC451840Hgx> LIZIZ;

    public C451730Hgm() {
        HashMap map = new HashMap();
        this.LIZIZ = map;
        map.put(1, new InterfaceC451840Hgx() { // from class: X.0Hgo
            @Override // X.InterfaceC451840Hgx
            public final int LIZ() {
                return 1;
            }

            @Override // X.InterfaceC451840Hgx
            public final Result LIZIZ(int i, int i2, boolean z, boolean z2, String str, String str2, long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[executePullStrategy]scene:");
                sb.append(str);
                sb.append(" branchScene:");
                sb.append(str2);
                C450470Hek.LIZIZ("PullStrategyV1", StringBuilderCache.release(sb));
                Result result = new Result();
                C451730Hgm c451730Hgm = (C451730Hgm) ((C450450Hei) C450450Hei.LIZ()).LJFF();
                c451730Hgm.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[getHostBadgeNumber]badgeNumber:");
                sb2.append(c451730Hgm.LIZ);
                C450470Hek.LIZIZ("PullStrategyRequestServiceImpl", StringBuilderCache.release(sb2));
                int i3 = c451730Hgm.LIZ;
                if (i3 == -1) {
                    result.withCode(0);
                    result.withDetailCode(102);
                    result.withMessage("badgeNumber is unknown");
                    return result;
                }
                if (i3 < 0) {
                    result.withCode(0);
                    result.withDetailCode(103);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("badgeNumber from badgeNumberProvider is invalid:");
                    sb3.append(i3);
                    result.withMessage(StringBuilderCache.release(sb3));
                    return result;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[executePullStrategy]applyCount:");
                sb4.append(i3);
                C450470Hek.LIZIZ("PullStrategyV1", StringBuilderCache.release(sb4));
                PushServiceManager.get().getIRedBadgeExternalService().applyCount(C0HAY.LIZ, i3);
                C451850Hgy.LIZ(this, i3, j, z, z2, i, i2, str, str2);
                result.withCode(1);
                result.withDetailCode(0);
                result.withMessage("success");
                return result;
            }
        });
        map.put(4, new InterfaceC451840Hgx() { // from class: X.0Hgp
            @Override // X.InterfaceC451840Hgx
            public final int LIZ() {
                return 4;
            }

            @Override // X.InterfaceC451840Hgx
            public final Result LIZIZ(int i, int i2, boolean z, boolean z2, String str, String str2, long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[executePullStrategy]scene:");
                sb.append(str);
                sb.append(" branchScene:");
                sb.append(str2);
                C450470Hek.LIZIZ("PullStrategyV4", StringBuilderCache.release(sb));
                Result result = new Result();
                Application application = C0HAY.LIZ;
                int notificationNum = PushServiceManager.get().getIPushNotificationService().getNotificationNum(application);
                if (notificationNum < 0) {
                    result.withCode(0);
                    result.withDetailCode(103);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("notificationNum is invalid:");
                    sb2.append(notificationNum);
                    result.withMessage(StringBuilderCache.release(sb2));
                    return result;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[executePullStrategy]applyCount with notificationNum:");
                sb3.append(notificationNum);
                C450470Hek.LIZIZ("PullStrategyV4", StringBuilderCache.release(sb3));
                PushServiceManager.get().getIRedBadgeExternalService().applyCount(application, notificationNum);
                C451850Hgy.LIZ(this, notificationNum, j, z, z2, i, i2, str, str2);
                result.withCode(1);
                result.withDetailCode(0);
                result.withMessage("success");
                return result;
            }
        });
        map.put(10, new InterfaceC451840Hgx() { // from class: X.0Hgr
            @Override // X.InterfaceC451840Hgx
            public final int LIZ() {
                return 10;
            }

            @Override // X.InterfaceC451840Hgx
            public final Result LIZIZ(int i, int i2, boolean z, boolean z2, String str, String str2, long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[executePullStrategy]scene:");
                sb.append(str);
                sb.append(" branchScene:");
                sb.append(str2);
                C450470Hek.LIZIZ("PullStrategyV10", StringBuilderCache.release(sb));
                Result result = new Result();
                PushServiceManager.get().getIRedBadgeExternalService().applyCount(C0HAY.LIZ, 0);
                C451850Hgy.LIZ(this, 0, j, z, z2, i, i2, str, str2);
                result.withCode(1);
                result.withDetailCode(0);
                result.withMessage("success");
                return result;
            }
        });
        map.put(11, new InterfaceC451840Hgx() { // from class: X.0Hgk
            @Override // X.InterfaceC451840Hgx
            public final int LIZ() {
                return 11;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC451840Hgx
            public final Result LIZIZ(int i, int i2, boolean z, boolean z2, String str, String str2, long j) {
                boolean z3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[executePullStrategy]scene:");
                sb.append(str);
                sb.append(" branchScene:");
                sb.append(str2);
                C450470Hek.LIZIZ("PullStrategyV11", StringBuilderCache.release(sb));
                Result result = new Result();
                Result resultLJJIIJZLJL = ((C450450Hei) C450450Hei.LIZ()).LJ().LJJIIJZLJL(i, str, str2);
                if (resultLJJIIJZLJL.allowRequestPull()) {
                    InterfaceC450510Heo interfaceC450510HeoLIZJ = ((C450450Hei) C450450Hei.LIZ()).LIZJ();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (!z) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ApiResponse apiResponseLIZ = ((C450410Hee) interfaceC450510HeoLIZJ).LIZ(((C450450Hei) C450450Hei.LIZ()).LJ().LJJIFFI(), str, str2, jCurrentTimeMillis, z3);
                    C451630Hgc c451630Hgc = (C451630Hgc) apiResponseLIZ.response;
                    if (apiResponseLIZ.result.getCode() == 1 && c451630Hgc != null) {
                        ((C450450Hei) C450450Hei.LIZ()).LJ().LJFF(c451630Hgc, true, false, i, str, str2);
                        C451740Hgn c451740Hgn = c451630Hgc.LIZLLL;
                        if (c451740Hgn != null) {
                            int i3 = c451740Hgn.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[executePullStrategy]responseBadgeNumber:");
                            sb2.append(i3);
                            C450470Hek.LIZIZ("PullStrategyV11", StringBuilderCache.release(sb2));
                            if (i3 < 0) {
                                if (i3 != -1) {
                                    result.withCode(0);
                                    result.withDetailCode(103);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("badgeNumber from server is invalid:");
                                    sb3.append(i3);
                                    result.withMessage(StringBuilderCache.release(sb3));
                                    return result;
                                }
                                i3 = 0;
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[executePullStrategy]applyCount:");
                            sb4.append(i3);
                            C450470Hek.LIZIZ("PullStrategyV11", StringBuilderCache.release(sb4));
                            PushServiceManager.get().getIRedBadgeExternalService().applyCount(C0HAY.LIZ, i3);
                            C451850Hgy.LIZ(this, i3, j, z, z2, i, i2, str, str2);
                            result.withCode(1);
                            result.withDetailCode(0);
                            result.withMessage("success");
                            return result;
                        }
                        result.withCode(0);
                        result.withDetailCode(104);
                        result.withMessage("redBadgeBody is null");
                        return result;
                    }
                    result.withCode(0);
                    result.withDetailCode(104);
                    result.withMessage("request response error");
                    return result;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[requestPullInternal]not requestPullInternal because ");
                sb5.append(resultLJJIIJZLJL.getMessage());
                C450470Hek.LIZIZ("PullStrategyV11", StringBuilderCache.release(sb5));
                return resultLJJIIJZLJL;
            }
        });
    }

    public final Result LIZ(long j, String str, String str2, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        ((C450450Hei) C450450Hei.LIZ()).LJFF();
        ((C450450Hei) C450450Hei.LIZ()).LIZIZ().onPullRequestEvent(j, System.currentTimeMillis(), z ? 1 : 0, z2 ? 1 : 0, i2, i3, i4, str, str2);
        InterfaceC451840Hgx interfaceC451840Hgx = (InterfaceC451840Hgx) ((HashMap) this.LIZIZ).get(Integer.valueOf(i));
        Result result = new Result();
        if (interfaceC451840Hgx == null) {
            result.withCode(0);
            result.withDetailCode(101);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid strategyVersion:");
            sb.append(i);
            result.withMessage(StringBuilderCache.release(sb));
        } else {
            result = interfaceC451840Hgx.LIZIZ(i2, i3, z, z2, str, str2, j);
        }
        InterfaceC451830Hgw interfaceC451830HgwLIZIZ = ((C450450Hei) C450450Hei.LIZ()).LIZIZ();
        int code = result.getCode();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("errorCode:");
        sb2.append(result.getDetailCode());
        sb2.append(" errorMessage:");
        sb2.append(result.getMessage());
        interfaceC451830HgwLIZIZ.onPullRequestResultEvent(j, z ? 1 : 0, z2 ? 1 : 0, code, StringBuilderCache.release(sb2), i2, i3, i4, str, str2);
        return result;
    }
}
