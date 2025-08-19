package X;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import java.util.Map;

/* renamed from: X.0W3E, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W3E extends C2244551CmQ<C0G80<UserResponse>, C0W3G> {
    public final int a = -1;
    public final int b = -1;

    public C0W3E() {
        bindModel(new C0G80<UserResponse>() { // from class: X.0W3F
            @Override // X.C0G80
            public final boolean checkParams(Object... objArr) {
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
            @Override // X.C0G80
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean sendRequest(java.lang.Object... r20) {
                /*
                    r19 = this;
                    r16 = 0
                    r2 = 1
                    r15 = 0
                    r3 = r20
                    if (r3 == 0) goto L7f
                    int r0 = r3.length
                    if (r0 != r2) goto L7f
                    r1 = r3[r16]
                    boolean r0 = r1 instanceof X.C819530Vye
                    if (r0 == 0) goto L7f
                    X.0Vye r1 = (X.C819530Vye) r1
                    java.lang.String r0 = r1.LIZ
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto L7f
                    r0 = r3[r16]
                    X.0Vye r0 = (X.C819530Vye) r0
                    java.lang.String r11 = r0.LIZ
                L21:
                    java.lang.String r1 = "Net_Diag"
                    java.lang.String r0 = "from presenter profile_my_request."
                    com.ss.android.agilelogger.ALog.d(r1, r0)
                    r3 = r19
                    X.0W3E r4 = r3.a
                    int r0 = r4.a
                    r1 = -1
                    if (r0 == r1) goto L8b
                    int r0 = r4.b
                    if (r0 == r1) goto L8b
                    com.bytedance.common.utility.collection.WeakHandler r5 = r3.mHandler
                    com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                    java.lang.String r6 = r0.getCurUserId()
                    com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                    java.lang.String r7 = r0.getCurSecUserId()
                    r8 = 0
                    X.0W3E r4 = r3.a
                    r4.getClass()
                    java.lang.String r0 = "music_detail"
                    boolean r0 = android.text.TextUtils.equals(r15, r0)
                    if (r0 == 0) goto L5e
                    r9 = 1
                L56:
                    X.0W3E r0 = r3.a
                    int r10 = r0.b
                    X.C19385110ly.LIZ(r5, r6, r7, r8, r9, r10, r11)
                    return r2
                L5e:
                    java.lang.String r0 = "prop_page"
                    boolean r0 = android.text.TextUtils.equals(r15, r0)
                    r1 = 3
                    if (r0 == 0) goto L69
                    r9 = 3
                    goto L56
                L69:
                    int r0 = r4.a
                    r9 = 2
                    if (r0 == r9) goto L56
                    if (r0 != r1) goto L75
                    r16 = 4
                L72:
                    r9 = r16
                    goto L56
                L75:
                    if (r0 != r2) goto L7a
                    r16 = 6
                    goto L72
                L7a:
                    r9 = 8
                    if (r0 != r9) goto L72
                    goto L56
                L7f:
                    java.lang.RuntimeException r1 = new java.lang.RuntimeException
                    java.lang.String r0 = "请按要求调用 MyProfilePresenter的sendRequest"
                    r1.<init>(r0)
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r1)
                    r11 = r15
                    goto L21
                L8b:
                    com.bytedance.common.utility.collection.WeakHandler r12 = r3.mHandler
                    com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                    java.lang.String r13 = r0.getCurUserId()
                    com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                    java.lang.String r14 = r0.getCurSecUserId()
                    r17 = -1
                    r18 = r11
                    X.C19385110ly.LIZ(r12, r13, r14, r15, r16, r17, r18)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0W3F.sendRequest(java.lang.Object[]):boolean");
            }
        });
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        User user;
        boolean z;
        LogPbBean logPb;
        ALog.d("Net_Diag", "from presenter profile_my_request success.");
        T t2 = this.mModel;
        if (t2 != 0 && t2.getData() != null) {
            user = ((UserResponse) this.mModel.getData()).getUser();
        } else {
            user = null;
        }
        if (user != null && user.getUid() != null && user.getAvatarLarger() != null && user.getAvatarMedium() != null && user.getAvatarThumb() != null && user.getShortId() != null) {
            z = false;
        } else {
            z = true;
        }
        String imprId = "";
        if (z) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            if (user != null) {
                imprId = user.getUid();
            }
            eventMapBuilder.appendParam("to_user_id", imprId);
            eventMapBuilder.appendParam("enter_from", "personal_homepage");
            eventMapBuilder.appendParam("is_success", 0);
            eventMapBuilder.appendParam("fail_info", "user_is_empty");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_request_response", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.presenter.MyProfilePresenter", "com.ss.android.ugc.aweme.profile.presenter.MyProfilePresenter", "onSuccess", "()V", "0");
            return;
        }
        T t3 = this.mModel;
        if (t3 != 0) {
            UserResponse userResponse = (UserResponse) t3.getData();
            if (userResponse != null && (logPb = userResponse.getLogPb()) != null) {
                imprId = logPb.getImprId();
            }
            user.setReqLogId(imprId);
        }
        AccountProxyService.userService().updateCurUser(user, "MyProfilePresenter_onSuccess");
        K k = this.mView;
        if (k != 0) {
            ((C0W3G) k).tm(user);
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        ALog.d("Net_Diag", "from presenter profile_my_request failed.");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("to_user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilder.appendParam("is_success", 0);
        eventMapBuilder.appendParam("fail_info", exc.getMessage());
        if (exc instanceof ApiServerException) {
            eventMapBuilder.appendParam("response", ((ApiServerException) exc).getResponse());
        }
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_request_response", mapBuilder, "com.ss.android.ugc.aweme.profile.presenter.MyProfilePresenter", "com.ss.android.ugc.aweme.profile.presenter.MyProfilePresenter", "onFailed", "(Ljava/lang/Exception;)V", "0");
        CrashlyticsWrapper.log(4, "aweme/v1/user", mapBuilder.toString());
        K k = this.mView;
        if (k != 0) {
            ((C0W3G) k).WO0(exc);
        }
    }
}
