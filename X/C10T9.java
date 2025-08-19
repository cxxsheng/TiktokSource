package X;

import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileHotFilterBubbleExperiment;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.model.PostTabFragmentViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.bubble.ProfilePostTabFilterGuideBubbleV2Manager;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10T9, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10T9 extends C10TV implements C08V0, C10TC {
    public View e;
    public User h;
    public C2168908Uy d;
    public final C2168908Uy f = this.d;
    public final String g = "PandaHotFilter";
    public Boolean i = Boolean.FALSE;
    public final C10TA j = new Runnable() { // from class: X.10TA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C10T9 c10t9 = this.a;
            View view = c10t9.e;
            if (view != null) {
                ProfilePostTabFilterGuideBubbleV2Manager profilePostTabFilterGuideBubbleV2ManagerLIZIZ = c10t9.LJJIZ().q.LIZIZ();
                C10T8 listener = c10t9.k;
                profilePostTabFilterGuideBubbleV2ManagerLIZIZ.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                profilePostTabFilterGuideBubbleV2ManagerLIZIZ.LIZLLL.add(listener);
                ProfileBubbleManager profileBubbleManager = c10t9.LJJIZ().q;
                profileBubbleManager.getClass();
                final ProfilePostTabFilterGuideBubbleV2Manager profilePostTabFilterGuideBubbleV2ManagerLIZIZ2 = profileBubbleManager.LIZIZ();
                profilePostTabFilterGuideBubbleV2ManagerLIZIZ2.LIZJ = view;
                if (view.getWidth() != 0) {
                    profilePostTabFilterGuideBubbleV2ManagerLIZIZ2.LJ.invoke();
                } else {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.10TB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            profilePostTabFilterGuideBubbleV2ManagerLIZIZ2.LJ.invoke();
                        }
                    });
                }
            }
        }
    };
    public final C10T8 k = new C10TE() { // from class: X.10T8
        @Override // X.C10TE
        public final void onShown() {
            String str;
            String str2;
            C10T9 c10t9 = this.LIZ;
            User user = c10t9.h;
            if (user != null) {
                if (c10t9.LJJJLIIL()) {
                    str = "personal_homepage";
                } else {
                    str = "others_homepage";
                }
                String uid = user.getUid();
                Intrinsics.checkNotNull(uid);
                C2168908Uy c2168908Uy = c10t9.d;
                if (c2168908Uy != null && c2168908Uy.getCurrentPos() == 1) {
                    str2 = "most_liked";
                } else {
                    str2 = "most_recent";
                }
                Intrinsics.checkNotNullParameter(uid, "uid");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                eventMapBuilderNewBuilder.appendParam("sort_method", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("output_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.ProfilePostTabFilterUtils", "com.ss.android.ugc.aweme.profile.tab.ProfilePostTabFilterUtils", "showOutputBubble", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            }
            this.LIZ.i = Boolean.TRUE;
        }
    };

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.g;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.f;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        this.h = null;
        ProfilePostTabFilterGuideBubbleV2Manager profilePostTabFilterGuideBubbleV2ManagerLIZIZ = LJJIZ().q.LIZIZ();
        C10T8 listener = this.k;
        profilePostTabFilterGuideBubbleV2ManagerLIZIZ.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (profilePostTabFilterGuideBubbleV2ManagerLIZIZ.LIZLLL.contains(listener)) {
            profilePostTabFilterGuideBubbleV2ManagerLIZIZ.LIZLLL.remove(listener);
        }
        C2168908Uy c2168908Uy = this.d;
        if (c2168908Uy != null) {
            c2168908Uy.setVisibility(8);
        }
        this.i = Boolean.FALSE;
    }

    @Override // X.C10TC
    public final Map<String, String> la0() {
        int i;
        String str;
        HashMap map = new HashMap();
        C2168908Uy c2168908Uy = this.d;
        boolean z = true;
        if (c2168908Uy != null && c2168908Uy.getVisibility() == 0) {
            i = 1;
        } else {
            i = 0;
        }
        map.put("is_out", String.valueOf(i));
        C2168908Uy c2168908Uy2 = this.d;
        if (c2168908Uy2 == null || c2168908Uy2.getCurrentPos() != 1) {
            z = false;
        }
        if (z) {
            str = "most_liked";
        } else {
            str = "most_recent";
        }
        map.put("sort_method", str);
        return map;
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        View view;
        String str;
        Intrinsics.checkNotNullParameter(user, "user");
        this.h = user;
        if (C10RQ.LIZ(user, LJJJLIIL())) {
            C2168908Uy c2168908Uy = this.d;
            if (c2168908Uy != null) {
                c2168908Uy.setVisibility(0);
                View view2 = (View) CollectionsKt___CollectionsKt.getOrNull(c2168908Uy.b, 0);
                if (view2 != null) {
                    c2168908Uy.LIZ(view2, Boolean.FALSE);
                }
                User user2 = this.h;
                if (user2 != null) {
                    if (LJJJLIIL()) {
                        str = "personal_homepage";
                    } else {
                        str = "others_homepage";
                    }
                    String uid = user2.getUid();
                    Intrinsics.checkNotNull(uid);
                    C10SK.LIZIZ(user2.getFollowStatus(), user2.getFansCount(), str, uid, true);
                }
            }
            if (((Boolean) ProfileHotFilterBubbleExperiment.LIZ.getValue()).booleanValue() && C10RQ.LIZIZ(this.h, LJJJLIIL()) && (view = this.e) != null) {
                TimonTransmit.android_view_View_postDelayed(view, this.j, 200L);
                return;
            }
            return;
        }
        C2168908Uy c2168908Uy2 = this.d;
        if (c2168908Uy2 == null) {
            return;
        }
        c2168908Uy2.setVisibility(8);
    }

    @Override // X.C08V0
    public final void LJIIIZ(int i, C2169008Uz groupItem) {
        AbstractC19287710Rc abstractC19287710RcLJFF;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(groupItem, "groupItem");
        try {
            ProfileTabManager profileTabManagerLJIILJJIL = LJJIZ().LJIILJJIL();
            if (profileTabManagerLJIILJJIL != null && (abstractC19287710RcLJFF = profileTabManagerLJIILJJIL.LJFF(0)) != null) {
                PostTabFragmentViewModel.Companion.getClass();
                PostTabFragmentViewModel postTabFragmentViewModelLIZ = PostTabFragmentViewModel.Companion.LIZ(abstractC19287710RcLJFF);
                if (postTabFragmentViewModelLIZ != null) {
                    if (groupItem.LIZIZ == 1) {
                        postTabFragmentViewModelLIZ.Yk1().postValue(3);
                    } else {
                        postTabFragmentViewModelLIZ.Yk1().postValue(0);
                    }
                }
                LJJIZ().q.LIZIZ().LIZ();
                String str3 = C10TL.LIZIZ;
                C10TK.LIZ().LIZ.storeBoolean("profile_guide_post_tab_filter_clicked_v2", true);
                User user = this.h;
                if (user != null) {
                    if (LJJJLIIL()) {
                        str = "personal_homepage";
                    } else {
                        str = "others_homepage";
                    }
                    String uid = user.getUid();
                    Intrinsics.checkNotNull(uid);
                    int followStatus = user.getFollowStatus();
                    int fansCount = user.getFansCount();
                    if (i == 1) {
                        str2 = "most_liked";
                    } else {
                        str2 = "most_recent";
                    }
                    C10SK.LIZ(str, uid, followStatus, fansCount, str2, this.i, true);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.hotfilter.PandaHotFilter", "onItemSelected", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C10TV.LJJIIJ(this, C10TC.class, this);
        if (viewGroup != null) {
            Context context = viewGroup.getContext();
            if (context != null) {
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams.topToTop = R.id.wn6;
                layoutParams.bottomToBottom = R.id.wn6;
                layoutParams.endToEnd = 0;
                C2168908Uy c2168908Uy = new C2168908Uy(context);
                c2168908Uy.setId(R.id.s1a);
                SceneContextHookUtil.setViewInvokePoint(c2168908Uy, "com.ss.android.ugc.aweme.profile.panda.hotfilter.PandaHotFilter.initProfileHorizontalGroup()");
                c2168908Uy.setVisibility(8);
                viewGroup.addView(c2168908Uy, layoutParams);
                this.d = c2168908Uy;
            }
            Context context2 = viewGroup.getContext();
            if (context2 != null) {
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams((int) UIUtils.dip2Px(38.0f), (int) UIUtils.dip2Px(22.0f));
                layoutParams2.topToTop = R.id.s1a;
                layoutParams2.bottomToBottom = R.id.s1a;
                layoutParams2.endToEnd = 0;
                View view = new View(context2);
                view.setId(R.id.s1b);
                SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.profile.panda.hotfilter.PandaHotFilter.initAnchorView()");
                view.setVisibility(4);
                view.setClickable(false);
                view.setFocusableInTouchMode(false);
                view.setFocusable(false);
                viewGroup.addView(view, layoutParams2);
                this.e = view;
            }
        }
        C2168908Uy c2168908Uy2 = this.d;
        if (c2168908Uy2 != null) {
            String string = activity.getResources().getString(R.string.__res_0x7f1170bf);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = activity.getResources().getString(R.string.__res_0x7f1170be);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c2168908Uy2.LIZJ(CollectionsKt__CollectionsKt.arrayListOf(new C2169008Uz(string, 0, true), new C2169008Uz(string2, 1, false)));
            c2168908Uy2.setSelectedListener(this);
            c2168908Uy2.setClickCondition(new ALambdaS869S0100000_38(this, 580));
        }
        LJJLIIJ(new AObjectS175S0100000_38(this, 131));
        return viewGroup;
    }
}
