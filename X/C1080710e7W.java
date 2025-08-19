package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.SchoolConfig;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.widget.genericbtn.school.FeedSchoolBottomBtnType;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e7W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080710e7W extends AbstractC816780VuD {
    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        if (videoItemParams != null) {
            C816770VuC.LIZLLL(this, videoItemParams);
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        SchoolService.INSTANCE.LJIILLIIL().observe(fragment, new C513330Jxw(new ALambdaS903S0100000_19(this, 665)));
    }

    public final boolean W(VideoItemParams videoItemParams) {
        Aweme aweme;
        String eventType;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null) {
            return false;
        }
        SchoolService schoolService = SchoolService.INSTANCE;
        SchoolConfig schoolConfig = schoolService.getSchoolConfig();
        if (!schoolConfig.isEnabled() || (eventType = videoItemParams.getEventType()) == null || ((!Intrinsics.areEqual(eventType, "homepage_hot") && !Intrinsics.areEqual(eventType, "homepage_familiar")) || !schoolService.shouldShowSchoolDaily() || !schoolService.LJIILJJIL(aweme))) {
            return false;
        }
        if (!schoolService.LJIJJLI(this.a, aweme, Integer.valueOf(videoItemParams.getPageType()), videoItemParams.getEventType())) {
            return false;
        }
        if (Intrinsics.areEqual(schoolService.schoolVerifyState().getValue(), Boolean.TRUE)) {
            return schoolConfig.getShootBottomBtnEnabled();
        }
        return schoolConfig.getSettingBottomBtnEnabled();
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (BottomActionReverseConfig.LIZIZ(videoItemParams.getAweme(), this.f2351m.LIZ(videoItemParams), videoItemParams.getEventType(), null)) {
            return false;
        }
        if ((videoItemParams.LJJJJIZL() && FamiliarFeedService.INSTANCE.isHideAwemeIntroInBarrageMode(videoItemParams.getAweme())) || !AccountProxyService.get().userService().isLogin()) {
            return false;
        }
        return W(videoItemParams);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (r0 == null) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<com.ss.android.ugc.aweme.widget.genericbtn.school.FeedSchoolBottomBtnType, X.C1HHM> V(com.ss.android.ugc.aweme.feed.model.VideoItemParams r10) {
        /*
            r9 = this;
            java.lang.String r6 = "FeedBottomGenericButton"
            java.lang.String r5 = "msg"
            boolean r0 = r9.W(r10)
            r8 = 0
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.school.api.SchoolService r0 = com.ss.android.ugc.aweme.school.api.SchoolService.INSTANCE
            androidx.lifecycle.LiveData r0 = r0.schoolVerifyState()
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.widget.genericbtn.school.FeedSchoolBottomBtnType r7 = com.ss.android.ugc.aweme.widget.genericbtn.school.FeedSchoolBottomBtnType.SHOOT_SCHOOL
        L1f:
            if (r7 == 0) goto L95
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.widget.genericbtn.util.FeedGenericButtonConfigFetcher.LIZ
            java.lang.String r4 = r7.getKey()
            java.lang.String r0 = "configKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L42
            java.util.Map<java.lang.String, X.1HHM> r3 = com.ss.android.ugc.aweme.widget.genericbtn.util.FeedGenericButtonConfigFetcher.LIZIZ
            boolean r0 = r3.containsKey(r4)
            if (r0 == 0) goto L43
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.Object r0 = r3.get(r4)
            if (r0 != 0) goto L6a
        L42:
            return r8
        L43:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.widget.genericbtn.util.FeedGenericButtonConfigFetcher.LIZ
            java.lang.Object r1 = r0.getValue()
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1
            if (r1 == 0) goto L42
            goto L51
        L4e:
            com.ss.android.ugc.aweme.widget.genericbtn.school.FeedSchoolBottomBtnType r7 = com.ss.android.ugc.aweme.widget.genericbtn.school.FeedSchoolBottomBtnType.JOIN_SCHOOL
            goto L1f
        L51:
            com.ss.android.ugc.aweme.utils.GsonProvider r0 = com.ss.android.ugc.aweme.utils.GsonProvider.CC.get()     // Catch: java.lang.Exception -> L75
            com.google.gson.Gson r2 = r0.getGson()     // Catch: java.lang.Exception -> L75
            com.google.gson.JsonElement r1 = r1.get(r4)     // Catch: java.lang.Exception -> L75
            java.lang.Class<X.1HHM> r0 = X.C1HHM.class
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> L75
            X.1HHM r0 = (X.C1HHM) r0     // Catch: java.lang.Exception -> L75
            if (r0 == 0) goto L6f
            r3.put(r4, r0)     // Catch: java.lang.Exception -> L75
        L6a:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r7, r0)
            return r0
        L6f:
            java.lang.String r0 = "generic_config_error, Cannot get config from settings. Config is null"
            com.ss.android.agilelogger.ALog.i(r6, r0)     // Catch: java.lang.Exception -> L75
            return r8
        L75:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.w.gen10.uti.fee187"
            java.lang.String r0 = "gbutcon"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r4)
            java.lang.String r1 = "Cannot get config from settings. "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r0 = O.O.C(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r5)
            com.ss.android.agilelogger.ALog.i(r6, r0)
            return r8
        L95:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1080710e7W.V(com.ss.android.ugc.aweme.feed.model.VideoItemParams):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0150  */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0e6Q] */
    @Override // X.AbstractC816780VuD, X.InterfaceC816740Vu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleModuleVisibility(int r19) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1080710e7W.handleModuleVisibility(int):boolean");
    }

    public static void X(VideoItemParams videoItemParams, FeedSchoolBottomBtnType feedSchoolBottomBtnType, String str) {
        String str2;
        Integer numValueOf;
        User author;
        if (videoItemParams == null) {
            return;
        }
        int i = C1080720e7X.LIZ[feedSchoolBottomBtnType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str2 = "post_story";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str2 = "join_campus";
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("group_id", videoItemParams.getAweme().getGroupId());
        pairArr[1] = TuplesKt.to("enter_from", videoItemParams.getEventType());
        pairArr[2] = TuplesKt.to("action_type", str);
        pairArr[3] = TuplesKt.to("button_type", str2);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            numValueOf = Integer.valueOf(author.getFollowStatus());
        } else {
            numValueOf = null;
        }
        pairArr[4] = TuplesKt.to("relation_tag", String.valueOf(numValueOf));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("campus_circle_button", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.widget.genericbtn.school.FeedBottomSchoolButtonActionPresenter", "com.ss.android.ugc.aweme.widget.genericbtn.school.FeedBottomSchoolButtonActionPresenter", "mobBtn", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Lcom/ss/android/ugc/aweme/widget/genericbtn/school/FeedSchoolBottomBtnType;Ljava/lang/String;)V", "0");
    }
}
