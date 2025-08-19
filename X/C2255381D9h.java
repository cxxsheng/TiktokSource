package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1D9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2255381D9h extends AbstractC820980W2j {
    public Aweme a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final Context g;
    public boolean h;
    public int i;

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8 A[PHI: r8
      0x00c8: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v14 java.lang.String) binds: [B:80:0x01b0, B:38:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b8  */
    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSuccess() {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2255381D9h.onSuccess():void");
    }

    public C2255381D9h(Context context) {
        this.g = context;
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        this.i = ((Integer) objArr[1]).intValue();
        return super.sendRequest(objArr);
    }

    public final void LJJJJLI(Aweme aweme) {
        Aweme aweme2;
        if (aweme != null && (aweme2 = this.a) != null && aweme != aweme2) {
            AwemeStatus status = aweme.getStatus();
            AwemeStatus status2 = this.a.getStatus();
            if (status2 != null && status != null) {
                LJJJJLL(status, status2.getPrivateStatus());
                status.setPrivateStatus(status2.getPrivateStatus());
            }
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onFailed(Exception exc) {
        XiGuaBaseInfo xiGuaBaseInfo;
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        final int iLJJIIZI = privacyPermissionService.LJJIIZI(exc);
        final String strLJJIJ = privacyPermissionService.LJJIJ(exc);
        final HashMap map = new HashMap();
        map.put("log_id", privacyPermissionService.LJJI(exc));
        privacyPermissionService.LJJIFFI(C821330W3s.LIZ(0, "awe_privacy_published_permission_change_result", "privacy_type", new Function1() { // from class: X.1D9i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i;
                C2255381D9h c2255381D9h = this.a;
                int i2 = iLJJIIZI;
                String str = strLJJIJ;
                Map<String, String> map2 = map;
                C821320W3r c821320W3r = (C821320W3r) obj;
                if (c2255381D9h.b != 3) {
                    i = c2255381D9h.i;
                } else {
                    i = 5;
                }
                c821320W3r.LIZLLL = i;
                c821320W3r.LJ = i2;
                c821320W3r.LJFF = str;
                c821320W3r.LJI = map2;
                return null;
            }
        }));
        Aweme aweme = this.a;
        if (aweme != null && aweme.getStatus() != null) {
            this.a.getStatus().setPrivateStatus(this.c);
            this.a.getStatus().setAllowRecommend(this.d);
            this.a.getStatus().setExcludeStatus(this.e);
            LJJJJLL(this.a.getStatus(), this.c);
            if (AccountProxyService.userService().getCurUser().canChangedXGPermission() && (xiGuaBaseInfo = this.a.xiguaBaseInfo) != null) {
                xiGuaBaseInfo.status = this.f;
            }
        }
        Throwable thLIZIZ = C819590Vyk.LIZIZ(exc);
        if ((thLIZIZ instanceof ApiServerException) && !TextUtils.isEmpty(((ApiServerException) thLIZIZ).getErrorMsg())) {
            EnsureManager.ensureNotReachHere(thLIZIZ);
            return;
        }
        super.onFailed(exc);
        K k = this.mView;
        if (k instanceof InterfaceC2255401D9j) {
            ((InterfaceC2255401D9j) k).onFailed(exc);
        }
    }

    public static void LJJJJLL(AwemeStatus awemeStatus, int i) {
        if (awemeStatus == null) {
            return;
        }
        if (i == 163) {
            awemeStatus.setMateSee();
            return;
        }
        if (i == 164) {
            awemeStatus.setMateExclude();
            return;
        }
        if (i == 146) {
            awemeStatus.setFriendAndDontShare(true);
            awemeStatus.setPartSee(false);
            return;
        }
        if (PrivacyPermissionService.LIZIZ.LJJLIIIJJI(Integer.valueOf(i))) {
            awemeStatus.setFriendAndCloseFriends(i);
            awemeStatus.setPartSee(false);
        } else if (i == 4) {
            awemeStatus.setPartSee(true);
            awemeStatus.resetUserStatus();
        } else if (i == 5) {
            awemeStatus.setCloseFriends(true);
            awemeStatus.resetUserStatus();
        } else {
            awemeStatus.setPartSee(false);
            awemeStatus.resetUserStatus();
        }
    }

    public final void LJJJJL(int i, Aweme aweme) {
        XiGuaBaseInfo xiGuaBaseInfo;
        this.a = aweme;
        if (aweme != null && aweme.getStatus() != null) {
            this.c = this.a.getStatus().getPrivateStatus();
            this.d = this.a.getStatus().getAllowRecommend();
            this.e = this.a.getStatus().getExcludeStatus();
            if (AccountProxyService.userService().getCurUser().canChangedXGPermission() && (xiGuaBaseInfo = this.a.xiguaBaseInfo) != null) {
                this.f = xiGuaBaseInfo.status;
            }
        }
        this.b = i;
    }
}
