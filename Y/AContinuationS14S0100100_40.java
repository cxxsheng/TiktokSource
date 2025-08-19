package Y;

import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0;

/* loaded from: classes36.dex */
public class AContinuationS14S0100100_40 implements Continuation {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006d A[PHI: r8
      0x006d: PHI (r8v1 java.lang.Integer) = (r8v0 java.lang.Integer), (r8v4 java.lang.Integer) binds: [B:29:0x006a, B:14:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$0(Y.AContinuationS14S0100100_40 r12, bolts.Task r13) {
        /*
            java.lang.Object r0 = r12.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r0 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity) r0
            boolean r0 = r0.isViewValid()
            r3 = 0
            if (r0 == 0) goto L20
            java.lang.Object r1 = r12.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r1 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity) r1
            boolean r0 = r1.w
            if (r0 == 0) goto L21
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.String r0 = "initCollectedData, item is dragging,give up refresh data"
            r2[r1] = r0
            java.lang.String r0 = "MiniApp_ProfileBaseActivity"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
        L20:
            return r3
        L21:
            long r4 = r12.j1
            int r6 = r1.F
            java.lang.String r7 = "https://aweme.snssdk.com/aweme/v2/microapp/record/list/"
            if (r13 == 0) goto L69
            java.lang.Object r0 = r13.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L69
            int r0 = r0.status_code
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        L37:
            java.lang.Object r0 = r13.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L6d
            java.lang.String r9 = r0.status_msg
        L41:
            java.lang.Exception r10 = r13.getError()
        L45:
            r11 = 1
            X.C20231413zB.LJJII(r4, r6, r7, r8, r9, r10, r11)
            if (r13 == 0) goto L20
            java.lang.Object r0 = r13.getResult()
            com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse r0 = (com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse) r0
            if (r0 == 0) goto L20
            java.lang.Object r2 = r12.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r2 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity) r2
            java.util.List r1 = r0.getLandingPageMiniAppListData()
            int r0 = r0.status_code
            if (r0 != 0) goto L20
            if (r1 == 0) goto L20
            X.12qc r0 = r2.s
            if (r0 == 0) goto L20
            r0.LJ(r1)
            return r3
        L69:
            r8 = r3
            if (r13 == 0) goto L6d
            goto L37
        L6d:
            r9 = r3
            if (r13 != 0) goto L41
            r10 = r3
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS14S0100100_40.then$0(Y.AContinuationS14S0100100_40, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006d A[PHI: r8
      0x006d: PHI (r8v1 java.lang.Integer) = (r8v0 java.lang.Integer), (r8v4 java.lang.Integer) binds: [B:29:0x006a, B:14:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$1(Y.AContinuationS14S0100100_40 r12, bolts.Task r13) {
        /*
            java.lang.Object r0 = r12.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r0 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity) r0
            boolean r0 = r0.isViewValid()
            r3 = 0
            if (r0 == 0) goto L20
            java.lang.Object r1 = r12.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r1 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity) r1
            boolean r0 = r1.w
            if (r0 == 0) goto L21
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.String r0 = "initRecentUsedData, item is dragging,give up refresh data"
            r2[r1] = r0
            java.lang.String r0 = "MiniApp_ProfileBaseActivity"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
        L20:
            return r3
        L21:
            long r4 = r12.j1
            int r6 = r1.F
            java.lang.String r7 = "https://aweme.snssdk.com/aweme/v2/microapp/record/list/"
            if (r13 == 0) goto L69
            java.lang.Object r0 = r13.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L69
            int r0 = r0.status_code
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        L37:
            java.lang.Object r0 = r13.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L6d
            java.lang.String r9 = r0.status_msg
        L41:
            java.lang.Exception r10 = r13.getError()
        L45:
            r11 = 1
            X.C20231413zB.LJJII(r4, r6, r7, r8, r9, r10, r11)
            if (r13 == 0) goto L20
            java.lang.Object r0 = r13.getResult()
            com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse r0 = (com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse) r0
            if (r0 == 0) goto L20
            java.lang.Object r2 = r12.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r2 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity) r2
            java.util.List r1 = r0.getLandingPageMiniAppListData()
            int r0 = r0.status_code
            if (r0 != 0) goto L20
            if (r1 == 0) goto L20
            X.12qc r0 = r2.s
            if (r0 == 0) goto L20
            r0.LJI(r1)
            return r3
        L69:
            r8 = r3
            if (r13 == 0) goto L6d
            goto L37
        L6d:
            r9 = r3
            if (r13 != 0) goto L41
            r10 = r3
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS14S0100100_40.then$1(Y.AContinuationS14S0100100_40, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0067 A[PHI: r5
      0x0067: PHI (r5v1 java.lang.Integer) = (r5v0 java.lang.Integer), (r5v4 java.lang.Integer) binds: [B:29:0x0064, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$10(Y.AContinuationS14S0100100_40 r9, bolts.Task r10) {
        /*
            long r1 = r9.j1
            java.lang.Object r0 = r9.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r0 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r0
            int r3 = r0.i
            java.lang.String r4 = "https://aweme.snssdk.com/aweme/v2/microapp/homepage_sidebar_guidance/info/"
            r7 = 0
            if (r10 == 0) goto L63
            java.lang.Object r0 = r10.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L63
            int r0 = r0.status_code
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L1b:
            java.lang.Object r0 = r10.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L67
            java.lang.String r6 = r0.status_msg
        L25:
            java.lang.Exception r7 = r10.getError()
        L29:
            r8 = 2
            X.C20231413zB.LJJII(r1, r3, r4, r5, r6, r7, r8)
            if (r10 == 0) goto L60
            java.lang.Object r2 = r10.getResult()
            com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupResponse r2 = (com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupResponse) r2
            if (r2 == 0) goto L60
            java.lang.Object r1 = r9.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r1 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r1
            int r0 = r2.status_code
            if (r0 != 0) goto L60
            com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupInfo r0 = r2.getGuidancePopupInfo()
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupInfo r0 = r2.getGuidancePopupInfo()
            if (r0 == 0) goto L60
            java.lang.String r0 = r0.getTitle()
            if (r0 == 0) goto L60
            int r0 = r0.length()
            if (r0 <= 0) goto L60
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupInfo> r1 = r1.f
            com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupInfo r0 = r2.getGuidancePopupInfo()
            r1.setValue(r0)
        L60:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L63:
            r5 = r7
            if (r10 == 0) goto L67
            goto L1b
        L67:
            r6 = r7
            if (r10 == 0) goto L29
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS14S0100100_40.then$10(Y.AContinuationS14S0100100_40, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[PHI: r9
      0x005a: PHI (r9v1 java.lang.Integer) = (r9v0 java.lang.Integer), (r9v4 java.lang.Integer) binds: [B:21:0x0057, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$5(Y.AContinuationS14S0100100_40 r13, bolts.Task r14) {
        /*
            long r5 = r13.j1
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r0 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r0
            int r7 = r0.i
            java.lang.String r8 = "https://aweme.snssdk.com/aweme/v2/microapp/record/list/"
            r4 = 0
            if (r14 == 0) goto L56
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L56
            int r0 = r0.status_code
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
        L1b:
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L5a
            java.lang.String r10 = r0.status_msg
        L25:
            java.lang.Exception r11 = r14.getError()
        L29:
            r12 = 2
            X.C20231413zB.LJJII(r5, r7, r8, r9, r10, r11, r12)
            if (r14 == 0) goto L55
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse r0 = (com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse) r0
            if (r0 == 0) goto L55
            java.lang.Object r3 = r13.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r3 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r3
            java.util.List r2 = r0.getLandingPageMiniAppListData()
            int r0 = r0.status_code
            if (r0 != 0) goto L55
            if (r2 == 0) goto L55
            r3.getClass()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.addAll(r2)
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo>> r0 = r3.a
            r0.setValue(r1)
        L55:
            return r4
        L56:
            r9 = r4
            if (r14 == 0) goto L5a
            goto L1b
        L5a:
            r10 = r4
            if (r14 != 0) goto L25
            r11 = r4
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS14S0100100_40.then$5(Y.AContinuationS14S0100100_40, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c A[PHI: r9
      0x005c: PHI (r9v1 java.lang.Integer) = (r9v0 java.lang.Integer), (r9v4 java.lang.Integer) binds: [B:24:0x0059, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$6(Y.AContinuationS14S0100100_40 r13, bolts.Task r14) {
        /*
            long r5 = r13.j1
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r0 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r0
            int r7 = r0.i
            java.lang.String r8 = "https://aweme.snssdk.com/aweme/v2/microapp/search_hint/"
            r4 = 0
            if (r14 == 0) goto L58
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L58
            int r0 = r0.status_code
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
        L1b:
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L5c
            java.lang.String r10 = r0.status_msg
        L25:
            java.lang.Exception r11 = r14.getError()
        L29:
            r12 = 2
            X.C20231413zB.LJJII(r5, r7, r8, r9, r10, r11, r12)
            r3 = 2131844077(0x7f115bed, float:1.9321537E38)
            if (r14 == 0) goto L6b
            java.lang.Object r2 = r14.getResult()
            com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppSearchHintResponse r2 = (com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppSearchHintResponse) r2
            if (r2 == 0) goto L6b
            java.lang.Object r1 = r13.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r1 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r1
            int r0 = r2.status_code
            if (r0 != 0) goto L61
            java.lang.String r0 = r2.getHint()
            if (r0 == 0) goto L61
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L61
            androidx.lifecycle.MutableLiveData<java.lang.String> r1 = r1.e
            java.lang.String r0 = r2.getHint()
            r1.setValue(r0)
            return r4
        L58:
            r9 = r4
            if (r14 == 0) goto L5c
            goto L1b
        L5c:
            r10 = r4
            if (r14 != 0) goto L25
            r11 = r4
            goto L29
        L61:
            androidx.lifecycle.MutableLiveData<java.lang.String> r1 = r1.e
            java.lang.String r0 = X.C817760Vvn.LJFF(r3)
            r1.setValue(r0)
            return r4
        L6b:
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r0 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r0
            androidx.lifecycle.MutableLiveData<java.lang.String> r1 = r0.e
            java.lang.String r0 = X.C817760Vvn.LJFF(r3)
            r1.setValue(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS14S0100100_40.then$6(Y.AContinuationS14S0100100_40, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[PHI: r9
      0x005a: PHI (r9v1 java.lang.Integer) = (r9v0 java.lang.Integer), (r9v4 java.lang.Integer) binds: [B:21:0x0057, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$7(Y.AContinuationS14S0100100_40 r13, bolts.Task r14) {
        /*
            long r5 = r13.j1
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r0 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r0
            int r7 = r0.i
            java.lang.String r8 = "https://aweme.snssdk.com/aweme/v2/microapp/record/list/"
            r4 = 0
            if (r14 == 0) goto L56
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L56
            int r0 = r0.status_code
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
        L1b:
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L5a
            java.lang.String r10 = r0.status_msg
        L25:
            java.lang.Exception r11 = r14.getError()
        L29:
            r12 = 2
            X.C20231413zB.LJJII(r5, r7, r8, r9, r10, r11, r12)
            if (r14 == 0) goto L55
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse r0 = (com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse) r0
            if (r0 == 0) goto L55
            java.lang.Object r3 = r13.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r3 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r3
            java.util.List r2 = r0.getLandingPageMiniAppListData()
            int r0 = r0.status_code
            if (r0 != 0) goto L55
            if (r2 == 0) goto L55
            r3.getClass()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.addAll(r2)
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo>> r0 = r3.b
            r0.setValue(r1)
        L55:
            return r4
        L56:
            r9 = r4
            if (r14 == 0) goto L5a
            goto L1b
        L5a:
            r10 = r4
            if (r14 != 0) goto L25
            r11 = r4
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS14S0100100_40.then$7(Y.AContinuationS14S0100100_40, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049 A[PHI: r8
      0x0049: PHI (r8v1 java.lang.Integer) = (r8v0 java.lang.Integer), (r8v4 java.lang.Integer) binds: [B:20:0x0046, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$8(Y.AContinuationS14S0100100_40 r12, bolts.Task r13) {
        /*
            long r4 = r12.j1
            java.lang.Object r0 = r12.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r0 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r0
            int r6 = r0.i
            java.lang.String r7 = "https://aweme.snssdk.com/aweme/v2/microapp/deep/relation/"
            r3 = 0
            if (r13 == 0) goto L45
            java.lang.Object r0 = r13.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L45
            int r0 = r0.status_code
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        L1b:
            java.lang.Object r0 = r13.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L49
            java.lang.String r9 = r0.status_msg
        L25:
            java.lang.Exception r10 = r13.getError()
        L29:
            r11 = 2
            X.C20231413zB.LJJII(r4, r6, r7, r8, r9, r10, r11)
            if (r13 == 0) goto L44
            java.lang.Object r2 = r13.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r2 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r2
            if (r2 == 0) goto L44
            java.lang.Object r1 = r12.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r1 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r1
            int r0 = r2.status_code
            if (r0 != 0) goto L44
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderListResponse> r0 = r1.c
            r0.setValue(r2)
        L44:
            return r3
        L45:
            r8 = r3
            if (r13 == 0) goto L49
            goto L1b
        L49:
            r9 = r3
            if (r13 != 0) goto L25
            r10 = r3
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS14S0100100_40.then$8(Y.AContinuationS14S0100100_40, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[PHI: r9
      0x005a: PHI (r9v1 java.lang.Integer) = (r9v0 java.lang.Integer), (r9v4 java.lang.Integer) binds: [B:21:0x0057, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$9(Y.AContinuationS14S0100100_40 r13, bolts.Task r14) {
        /*
            long r5 = r13.j1
            java.lang.Object r0 = r13.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r0 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r0
            int r7 = r0.i
            java.lang.String r8 = "https://aweme.snssdk.com/aweme/v2/microapp/solid_entrance/"
            r4 = 0
            if (r14 == 0) goto L56
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L56
            int r0 = r0.status_code
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
        L1b:
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto L5a
            java.lang.String r10 = r0.status_msg
        L25:
            java.lang.Exception r11 = r14.getError()
        L29:
            r12 = 2
            X.C20231413zB.LJJII(r5, r7, r8, r9, r10, r11, r12)
            if (r14 == 0) goto L55
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppDiamondListResponse r0 = (com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppDiamondListResponse) r0
            if (r0 == 0) goto L55
            java.lang.Object r3 = r13.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0 r3 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0) r3
            java.util.List r2 = r0.getMiniAppDiamondList()
            int r0 = r0.status_code
            if (r0 != 0) goto L55
            if (r2 == 0) goto L55
            r3.getClass()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.addAll(r2)
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppDiamondInfo>> r0 = r3.d
            r0.setValue(r1)
        L55:
            return r4
        L56:
            r9 = r4
            if (r14 == 0) goto L5a
            goto L1b
        L5a:
            r10 = r4
            if (r14 != 0) goto L25
            r11 = r4
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS14S0100100_40.then$9(Y.AContinuationS14S0100100_40, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6 A[PHI: r13
      0x00a6: PHI (r13v1 java.lang.Integer) = (r13v0 java.lang.Integer), (r13v4 java.lang.Integer) binds: [B:39:0x00a3, B:14:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$2(Y.AContinuationS14S0100100_40 r16, bolts.Task r17) {
        /*
            r4 = r16
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r0 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity) r0
            boolean r0 = r0.isViewValid()
            r8 = 0
            if (r0 == 0) goto L22
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r1 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity) r1
            boolean r0 = r1.w
            r3 = 1
            r5 = 0
            java.lang.String r2 = "MiniApp_ProfileBaseActivity"
            if (r0 == 0) goto L23
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "initRecentUsedData, item is dragging,give up refresh data"
            r1[r5] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)
        L22:
            return r8
        L23:
            long r9 = r4.j1
            int r11 = r1.F
            java.lang.String r12 = "https://aweme.snssdk.com/aweme/v2/microapp/discover/list/"
            if (r17 == 0) goto La2
            java.lang.Object r0 = r17.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto La2
            int r0 = r0.status_code
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
        L39:
            java.lang.Object r0 = r17.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto La6
            java.lang.String r14 = r0.status_msg
        L43:
            java.lang.Exception r15 = r17.getError()
        L47:
            r16 = r3
            X.C20231413zB.LJJII(r9, r11, r12, r13, r14, r15, r16)
            if (r17 == 0) goto Lab
            java.lang.Object r1 = r17.getResult()
            com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppBannerListResponse r1 = (com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppBannerListResponse) r1
            if (r1 == 0) goto Lab
            int r0 = r1.status_code
            if (r0 != 0) goto Lab
            java.util.List r7 = r1.getMicroAppInfoList()
            if (r7 == 0) goto Lab
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r0 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity) r0
            X.12qc r6 = r0.s
            if (r6 == 0) goto L22
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L22
            r0 = 10
            int r5 = r6.LIZJ(r0)
            r1 = -1
            if (r5 != r1) goto L84
            r0 = 9
            int r5 = r6.LIZJ(r0)
            if (r5 != r1) goto L84
            r0 = 4
            int r5 = r6.LIZJ(r0)
        L84:
            java.util.ArrayList<X.12qe> r1 = r6.LJI
            int r4 = r5 + 1
            X.12qe r0 = com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c.p
            r1.add(r4, r0)
            java.util.ArrayList<X.12qe> r3 = r6.LJI
            r2 = 2
            int r1 = r5 + 2
            X.12qZ r0 = new X.12qZ
            r0.<init>(r7)
            r3.add(r1, r0)
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c r0 = r6.LJII
            if (r0 == 0) goto L22
            r0.notifyItemRangeInserted(r4, r2)
            return r8
        La2:
            r13 = r8
            if (r17 == 0) goto La6
            goto L39
        La6:
            r14 = r8
            if (r17 != 0) goto L43
            r15 = r8
            goto L47
        Lab:
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "load order list error"
            r1[r5] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r2, r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS14S0100100_40.then$2(Y.AContinuationS14S0100100_40, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9 A[PHI: r6
      0x00c9: PHI (r6v1 java.lang.Integer) = (r6v0 java.lang.Integer), (r6v4 java.lang.Integer) binds: [B:27:0x00c5, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$4(Y.AContinuationS14S0100100_40 r10, bolts.Task r11) {
        /*
            long r2 = r10.j1
            java.lang.Object r0 = r10.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r0 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity) r0
            int r4 = r0.F
            java.lang.String r5 = "https://aweme.snssdk.com/aweme/v2/microapp/homepage_sidebar_guidance/info/"
            r1 = 0
            if (r11 == 0) goto Lc4
            java.lang.Object r0 = r11.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto Lc4
            int r0 = r0.status_code
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L1b:
            java.lang.Object r0 = r11.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            if (r0 == 0) goto Lc9
            java.lang.String r7 = r0.status_msg
        L25:
            java.lang.Exception r8 = r11.getError()
        L29:
            r9 = 1
            X.C20231413zB.LJJII(r2, r4, r5, r6, r7, r8, r9)
            if (r11 == 0) goto Lc3
            java.lang.Object r0 = r11.getResult()
            com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupResponse r0 = (com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupResponse) r0
            if (r0 == 0) goto Lc3
            java.lang.Object r3 = r10.l0
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r3 = (com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity) r3
            com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupInfo r4 = r0.getGuidancePopupInfo()
            if (r4 == 0) goto Lc3
            int r0 = r0.status_code
            if (r0 != 0) goto Lc1
            java.lang.String r0 = r4.getTitle()
            r5 = 0
            if (r0 == 0) goto Lc1
            int r0 = r0.length()
            if (r0 <= 0) goto Lc1
            r3.getClass()
            com.bytedance.dux.popupNotice.DuxPopupNotice$Companion r0 = com.bytedance.dux.popupNotice.DuxPopupNotice.Companion
            X.18Oh r0 = X.C21318818Oh.LIZIZ
            com.bytedance.dux.popupNotice.DuxPopupNotice$Builder r2 = new com.bytedance.dux.popupNotice.DuxPopupNotice$Builder
            r2.<init>(r3, r0)
            java.lang.String r0 = r4.getTitle()
            r2.setLeftTitle(r0)
            java.lang.String r0 = r4.getSubTitle()
            r2.setLeftSubTitle(r0)
            com.bytedance.lighten.loader.SmartImageView r1 = new com.bytedance.lighten.loader.SmartImageView
            r1.<init>(r3)
            java.lang.String r0 = r4.getImageUrl()
            com.bytedance.lighten.core.LightenImageRequestBuilder r0 = com.bytedance.lighten.core.Lighten.load(r0)
            r0.into(r1)
            r0.display()
            r2.setLeftView(r1)
            java.lang.String r0 = r4.getButtonMsg()
            r2.setRightTitle(r0)
            r2.setUseButtonStyleAtEnd(r9)
            r2.setOutsideTouchable(r5)
            r2.setEnableAutoDismiss(r5)
            r2.setAutoSwitchDayNight(r9)
            r0 = -20
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r9, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r2.setYOffset(r0)
            kotlin.jvm.internal.ALambdaS513S0200000_40 r1 = new kotlin.jvm.internal.ALambdaS513S0200000_40
            r0 = 39
            r1.<init>(r3, r4, r0)
            r2.setRightAction(r1)
            com.bytedance.dux.popupNotice.DuxPopupNotice r0 = r2.build()
            r0.show()
            int r0 = r3.F
            X.C20231413zB.LJIILL(r0)
        Lc1:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        Lc3:
            return r1
        Lc4:
            r6 = r1
            if (r11 == 0) goto Lc9
            goto L1b
        Lc9:
            r7 = r1
            if (r11 != 0) goto L25
            r8 = r1
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS14S0100100_40.then$4(Y.AContinuationS14S0100100_40, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0125 A[PHI: r17
      0x0125: PHI (r17v1 java.lang.Integer) = (r17v0 java.lang.Integer), (r17v4 java.lang.Integer) binds: [B:58:0x0121, B:14:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$3(Y.AContinuationS14S0100100_40 r20, bolts.Task r21) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS14S0100100_40.then$3(Y.AContinuationS14S0100100_40, bolts.Task):java.lang.Object");
    }

    public AContinuationS14S0100100_40(long j, h0 h0Var, int i) {
        this.$t = i;
        this.j1 = j;
        this.l0 = h0Var;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AContinuationS14S0100100_40(long r2, com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            switch(r5) {
                case 0: goto Le;
                case 1: goto Le;
                case 2: goto Le;
                case 3: goto Le;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.j1 = r2
            r0.l0 = r4
        La:
            r0.<init>()
            return
        Le:
            r0 = r1
            r0.l0 = r4
            r0.j1 = r2
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS14S0100100_40.<init>(long, com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity, int):void");
    }
}
