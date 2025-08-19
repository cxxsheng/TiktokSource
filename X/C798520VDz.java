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
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798520VDz implements C0VEH {
    public static final C798520VDz LIZ = new C798520VDz();

    public final Keva LIZJ() {
        Keva repo = Keva.getRepo("group_trusted_users_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public final List<TrustUserResponseModel> LIZLLL() {
        boolean z;
        List<TrustUserResponseModel> arrayList;
        String string = LIZJ().getString("users_list_json", "");
        Intrinsics.checkNotNull(string);
        if (string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            arrayList = new ArrayList<>();
        } else {
            try {
                arrayList = GsonUtil.toList(string, TrustUserResponseModel[].class);
                Intrinsics.checkNotNull(arrayList);
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.us.tru1.GroupTrustedUserRepo", "grad", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                arrayList = new ArrayList<>();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRawData is ");
        sb.append(arrayList);
        AccountLog.LIZJ("GroupTrustedUserRepo", StringBuilderCache.release(sb));
        for (TrustUserResponseModel trustUserResponseModel : arrayList) {
            if (trustUserResponseModel.LIZ() || !trustUserResponseModel.LJII()) {
                arrayList2.add(trustUserResponseModel);
            }
        }
        if (true ^ arrayList2.isEmpty()) {
            arrayList.removeAll(arrayList2);
            LIZ(arrayList);
        }
        return arrayList;
    }

    @Override // X.C0VEH
    public final void LIZIZ(long j) {
        LIZJ().storeLong("last_success_fetch", j);
    }

    @Override // X.C0VEH
    public final void LIZ(List<TrustUserResponseModel> list) {
        if (list == null) {
            return;
        }
        LIZJ().storeString("users_list_json", GsonUtil.toJson(list));
    }
}
