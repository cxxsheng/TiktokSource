package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.user.trusted.TrustUserResponseModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798510VDy implements C0VEH {
    public static final C798510VDy LIZ = new C798510VDy();

    public final Keva LIZLLL() {
        Keva repo = Keva.getRepo("aweme_trusted_users_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public final List<TrustUserResponseModel> LIZJ() {
        boolean z;
        String string = LIZLLL().getString("users_list_json", "");
        Intrinsics.checkNotNull(string);
        if (string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new ArrayList();
        }
        try {
            List<TrustUserResponseModel> list = GsonUtil.toList(string, TrustUserResponseModel[].class);
            Intrinsics.checkNotNull(list);
            return list;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.us.tru1.tru3", "grad", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            return new ArrayList();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI() {
        /*
            r10 = this;
            com.bytedance.keva.Keva r1 = r10.LIZLLL()
            java.lang.String r0 = "last_success_fetch"
            r3 = 0
            long r8 = r1.getLong(r0, r3)
            long r6 = java.lang.System.currentTimeMillis()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.account.business.experiment.AccountIntegratedLoginOpt.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5 = 0
            if (r0 == 0) goto L67
            com.bytedance.keva.Keva r2 = r10.LIZLLL()
            java.lang.String r1 = "users_list_json"
            java.lang.String r0 = ""
            java.lang.String r2 = r2.getString(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fetch cached trust data, data is "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "IntegratedFetchTask"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r0 = r2.length()
            if (r0 == 0) goto L51
            java.lang.String r0 = "[]"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L67
        L51:
            boolean r0 = com.ss.android.ugc.aweme.account.business.trusted.experiments.TrustedEnvStrategyExperiment.LIZJ(r8)
            if (r0 != 0) goto L67
            r2 = 0
        L58:
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 == 0) goto L66
            long r0 = X.C0VEI.LIZIZ
            long r8 = r8 + r0
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 >= 0) goto L66
            if (r2 == 0) goto L66
            r5 = 1
        L66:
            return r5
        L67:
            r2 = 1
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C798510VDy.LJI():boolean");
    }

    @Override // X.C0VEH
    public final void LIZIZ(long j) {
        LIZLLL().storeLong("last_success_fetch", j);
    }

    @Override // X.C0VEH
    public final void LIZ(List<TrustUserResponseModel> list) {
        if (list == null) {
            return;
        }
        LIZLLL().storeString("users_list_json", GsonUtil.toJson(list));
    }

    public final void LJII(String str) {
        List<TrustUserResponseModel> listLIZJ = LIZJ();
        for (Object obj : listLIZJ) {
            if (Intrinsics.areEqual(((TrustUserResponseModel) obj).LIZLLL(), str)) {
                if (obj != null) {
                    listLIZJ.remove(obj);
                    LIZ(listLIZJ);
                    return;
                }
                return;
            }
        }
    }

    public final TrustUserResponseModel LJ(String str) {
        Object next;
        long jLongValue;
        long jLongValue2;
        if (str == null) {
            str = "";
        }
        Iterator<T> it = LJFF(CollectionsKt__CollectionsJVMKt.listOf(str)).iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                Long lLIZJ = ((TrustUserResponseModel) next).LIZJ();
                if (lLIZJ != null) {
                    jLongValue = lLIZJ.longValue();
                } else {
                    jLongValue = 0;
                }
                do {
                    Object next2 = it.next();
                    Long lLIZJ2 = ((TrustUserResponseModel) next2).LIZJ();
                    if (lLIZJ2 != null) {
                        jLongValue2 = lLIZJ2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    if (jLongValue < jLongValue2) {
                        next = next2;
                        jLongValue = jLongValue2;
                    }
                } while (it.hasNext());
            }
        }
        return (TrustUserResponseModel) next;
    }

    public final List<TrustUserResponseModel> LJFF(List<String> prioritySecUids) {
        Intrinsics.checkNotNullParameter(prioritySecUids, "prioritySecUids");
        List<TrustUserResponseModel> listLIZJ = LIZJ();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRawData is ");
        sb.append(listLIZJ);
        AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("prioritySecUids is ");
        sb2.append(prioritySecUids);
        AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb2));
        for (TrustUserResponseModel trustUserResponseModel : listLIZJ) {
            if (!trustUserResponseModel.LIZ() && trustUserResponseModel.LJII()) {
                if ((!prioritySecUids.isEmpty()) && CollectionsKt___CollectionsKt.contains(prioritySecUids, trustUserResponseModel.LIZLLL())) {
                    arrayList.add(trustUserResponseModel);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("targets.add(it),it is ");
                    sb3.append(trustUserResponseModel);
                    AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb3));
                }
            } else {
                arrayList2.add(trustUserResponseModel);
            }
        }
        if (!arrayList2.isEmpty()) {
            listLIZJ.removeAll(arrayList2);
            LIZ(listLIZJ);
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        return listLIZJ;
    }
}
