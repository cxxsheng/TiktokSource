package X;

import Y.ACListenerS42S0100000_4;
import Y.AObjectS175S0100000_38;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.model.RecommendReasonRevealParams;
import com.ss.android.ugc.aweme.profile.experiment.ProfileMoreItemsSettings;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.ui.ProfileCancelFollowDialogFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileMoreFragmentV3;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.social.relation.ConnectedRelationView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.10VJ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10VJ extends C10TV {
    public final String d = "PandaConnectedRelation";
    public View e;
    public ConnectedRelationView f;
    public ProfileCancelFollowDialogFragment g;
    public User h;

    @Override // X.C10TV
    public final boolean LJJLIIIJ() {
        return true;
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        ConnectedRelationView connectedRelationView = this.f;
        if (connectedRelationView != null) {
            connectedRelationView.setVisibility(8);
        }
        ConnectedRelationView connectedRelationView2 = this.f;
        if (connectedRelationView2 != null) {
            connectedRelationView2.l = null;
            connectedRelationView2.h = "";
            connectedRelationView2.i = "";
            connectedRelationView2.LIZJ();
        }
    }

    public final ProfileMoreItemViewModel LJJLJ() {
        BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
        if (basePandaFragmentLJJJIL != null) {
            ProfileMoreItemViewModel.Companion.getClass();
            return ProfileMoreItemViewModel.Companion.LIZ(basePandaFragmentLJJJIL);
        }
        return null;
    }

    public final void LJJLJLI() {
        ArrayList<Aweme> arrayListLJL;
        FragmentManager childFragmentManager;
        ProfileMoreItemViewModel profileMoreItemViewModelLJJLJ;
        Aweme aweme;
        JSONObject jSONObject;
        Bundle bundle;
        ProfileMoreItemViewModel profileMoreItemViewModelLJJLJ2;
        Object obj;
        String str;
        if (LJJIJIIJI() == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(LJJIJIIJI())) {
            DmtToast.makeNegativeToast(LJJIJIIJI(), R.string.network_unavailable).show();
            return;
        }
        User user = this.h;
        if (user != null && this.f != null) {
            ConnectedRelationView.LJ(user, "others_homepage_relation_click");
        }
        ProfileMoreItemViewModel profileMoreItemViewModelLJJLJ3 = LJJLJ();
        if (profileMoreItemViewModelLJJLJ3 != null) {
            profileMoreItemViewModelLJJLJ3.setUser(this.h);
        }
        ProfileMoreItemViewModel profileMoreItemViewModelLJJLJ4 = LJJLJ();
        FragmentManager childFragmentManager2 = null;
        String str2 = null;
        if (profileMoreItemViewModelLJJLJ4 != null) {
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            if (c19348710g6LJJJJLL != null) {
                str = c19348710g6LJJJJLL.LJI;
            } else {
                str = null;
            }
            profileMoreItemViewModelLJJLJ4.setPreviousPage(str);
        }
        ProfileMoreItemViewModel profileMoreItemViewModelLJJLJ5 = LJJLJ();
        if (profileMoreItemViewModelLJJLJ5 != null) {
            profileMoreItemViewModelLJJLJ5.Rl1(LJJIJLIJ());
        }
        ProfileMoreItemViewModel profileMoreItemViewModelLJJLJ6 = LJJLJ();
        if (profileMoreItemViewModelLJJLJ6 != null) {
            profileMoreItemViewModelLJJLJ6.setEnterFrom("others_homepage");
        }
        ProfileMoreItemViewModel profileMoreItemViewModelLJJLJ7 = LJJLJ();
        if (profileMoreItemViewModelLJJLJ7 != null) {
            profileMoreItemViewModelLJJLJ7.Vl1("follow_button_more");
        }
        ProfileMoreItemViewModel profileMoreItemViewModelLJJLJ8 = LJJLJ();
        boolean z = false;
        if (profileMoreItemViewModelLJJLJ8 != null) {
            profileMoreItemViewModelLJJLJ8.Nl1(false);
        }
        ProfileMoreItemViewModel profileMoreItemViewModelLJJLJ9 = LJJLJ();
        if (profileMoreItemViewModelLJJLJ9 != null) {
            profileMoreItemViewModelLJJLJ9.Kl1(Integer.valueOf(C19358210hd.LIZ(LJJJJLL())));
        }
        Lazy lazy = ProfileMoreItemsSettings.LIZ;
        if (ProfileMoreItemsSettings.LIZ()) {
            if (this.h != null) {
                PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) LJJIJ(PandaProfileUserPager.class);
                if (pandaProfileUserPager != null) {
                    arrayListLJL = pandaProfileUserPager.LJL();
                } else {
                    arrayListLJL = null;
                }
                ProfileMoreFragmentV3 profileMoreFragmentV3 = new ProfileMoreFragmentV3();
                ProfileMoreItemViewModel profileMoreItemViewModelLJJLJ10 = LJJLJ();
                if (profileMoreItemViewModelLJJLJ10 != null) {
                    C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
                    if (c19348710g6LJJJJLL2 != null) {
                        profileMoreItemViewModelLJJLJ10.setEnterFrom(c19348710g6LJJJJLL2.LJIJ);
                        profileMoreItemViewModelLJJLJ10.Cl1(c19348710g6LJJJJLL2.LIZJ);
                        profileMoreItemViewModelLJJLJ10.setRequestId(c19348710g6LJJJJLL2.LJIIIIZZ);
                        profileMoreItemViewModelLJJLJ10.Tl1(c19348710g6LJJJJLL2.LIZ);
                        Bundle bundle2 = c19348710g6LJJJJLL2.LJLILLLLZI;
                        if (bundle2 != null) {
                            Intrinsics.checkNotNull(bundle2);
                            if (bundle2.getBoolean("from_rec_large_card")) {
                                z = true;
                            }
                        }
                        profileMoreItemViewModelLJJLJ10.Ll1(z);
                        profileMoreItemViewModelLJJLJ10.Vl1("profile_more");
                    }
                    profileMoreItemViewModelLJJLJ10.setEnterMethod("fd_relation");
                }
                try {
                    C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
                    if (c19348710g6LJJJJLL3 != null) {
                        aweme = c19348710g6LJJJJLL3.LIZIZ;
                    } else {
                        aweme = null;
                    }
                    if (C1975207hj.LIZ(aweme)) {
                        jSONObject = new JSONObject();
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                        Intrinsics.checkNotNull(awemeRawAdLIZIZ);
                        jSONObject.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
                        jSONObject.put("cid", String.valueOf(awemeRawAdLIZIZ.getCreativeId()));
                        String str3 = "0";
                        if (awemeRawAdLIZIZ.isHardAd()) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        jSONObject.put("is_soft_ad", obj);
                        if (awemeRawAdLIZIZ.isDoubleStock()) {
                            str3 = ProfileManager.VERSION;
                        }
                        jSONObject.put("is_double_stock", str3);
                    } else {
                        jSONObject = null;
                    }
                    ProfileMoreItemViewModel profileMoreItemViewModelLJJLJ11 = LJJLJ();
                    if (profileMoreItemViewModelLJJLJ11 != null) {
                        profileMoreItemViewModelLJJLJ11.Gl1(jSONObject);
                    }
                    C19348710g6 c19348710g6LJJJJLL4 = LJJJJLL();
                    if (c19348710g6LJJJJLL4 != null && (bundle = c19348710g6LJJJJLL4.LJLILLLLZI) != null) {
                        Intrinsics.checkNotNull(bundle);
                        String string = bundle.getString("event_map_json");
                        if (string != null && (profileMoreItemViewModelLJJLJ2 = LJJLJ()) != null) {
                            profileMoreItemViewModelLJJLJ2.Rl1(new JSONObject(string));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.pan9", "spromordi", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (arrayListLJL != null && (profileMoreItemViewModelLJJLJ = LJJLJ()) != null) {
                    profileMoreItemViewModelLJJLJ.Dl1(arrayListLJL);
                }
                try {
                    BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
                    if (basePandaFragmentLJJJIL != null && (childFragmentManager = basePandaFragmentLJJJIL.getChildFragmentManager()) != null) {
                        profileMoreFragmentV3.show(childFragmentManager, "ProfileMoreFragmentV3");
                    }
                } catch (IllegalStateException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pan.pan9", "spromordi", "java/lang/IllegalStateException", ProfileManager.VERSION);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
                eventMapBuilderNewBuilder.appendParam("enter_method", "fd_relation");
                C19348710g6 c19348710g6LJJJJLL5 = LJJJJLL();
                if (c19348710g6LJJJJLL5 != null) {
                    str2 = c19348710g6LJJJJLL5.LJJIIZI;
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
                User user2 = this.h;
                Intrinsics.checkNotNull(user2);
                eventMapBuilderNewBuilder.appendParam("relation_tag", user2.getFollowStatus());
                eventMapBuilderNewBuilder.appendParam("is_friend", C19288910Ro.LIZ(this.h));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_more_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaConnectedRelation", "com.ss.android.ugc.aweme.profile.panda.PandaConnectedRelation", "showProfileMoreDialog", "()V", "0");
                return;
            }
            return;
        }
        if (this.g == null) {
            this.g = new ProfileCancelFollowDialogFragment();
        }
        try {
            ProfileCancelFollowDialogFragment profileCancelFollowDialogFragment = this.g;
            if (profileCancelFollowDialogFragment != null) {
                profileCancelFollowDialogFragment.setFromProfession();
            }
            ProfileCancelFollowDialogFragment profileCancelFollowDialogFragment2 = this.g;
            if (profileCancelFollowDialogFragment2 != null) {
                BasePandaFragment basePandaFragmentLJJJIL2 = LJJJIL();
                if (basePandaFragmentLJJJIL2 != null) {
                    childFragmentManager2 = basePandaFragmentLJJJIL2.getChildFragmentManager();
                }
                profileCancelFollowDialogFragment2.show(childFragmentManager2, "ProfileCancelFollowDialogFragment", this.h);
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.pan.pan9", "scan1foldi", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e3);
        }
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.h = user;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRelationUpdateEvent(C10VL event) {
        User user;
        ConnectedRelationView connectedRelationView;
        ConnectedRelationView connectedRelationView2;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (!TextUtils.isEmpty(str) && (user = this.h) != null && TextUtils.equals(str, user.getUid())) {
            int i = event.LIZJ;
            if (i == 4 && (connectedRelationView = this.f) != null && ViewExtensionsKt.isVisibile(connectedRelationView) && (connectedRelationView2 = this.f) != null && !connectedRelationView2.LIZLLL(null)) {
                return;
            }
            String str2 = event.LIZIZ;
            ConnectedRelationView connectedRelationView3 = this.f;
            if (connectedRelationView3 != null) {
                connectedRelationView3.LJFF(i, str2);
            }
            if (i == 0 && !C19315810an.LIZJ(this.h)) {
                ConnectedRelationView connectedRelationView4 = this.f;
                if (connectedRelationView4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(connectedRelationView4, null);
                }
                ConnectedRelationView connectedRelationView5 = this.f;
                if (connectedRelationView5 != null) {
                    connectedRelationView5.setContentDescription(str2);
                    return;
                }
                return;
            }
            ConnectedRelationView connectedRelationView6 = this.f;
            if (connectedRelationView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(connectedRelationView6, new ACListenerS42S0100000_4(this, 480));
            }
            ConnectedRelationView connectedRelationView7 = this.f;
            if (connectedRelationView7 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(",按钮");
                connectedRelationView7.setContentDescription(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        Object value;
        Intrinsics.checkNotNullParameter(user, "user");
        this.h = user;
        String str5 = "";
        if (user.isBlock && !SettingsManager.getInstance().getBooleanValue("show_connected_relation_when_block", false)) {
            ConnectedRelationView connectedRelationView = this.f;
            if (connectedRelationView != null) {
                connectedRelationView.setVisibility(8);
            }
        } else {
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            if (c19348710g6LJJJJLL != null) {
                i = c19348710g6LJJJJLL.LJJJJLL;
            } else {
                i = 0;
            }
            C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
            if (c19348710g6LJJJJLL2 == null || (str = c19348710g6LJJJJLL2.LJJLIIIIJ) == null) {
                str = "";
            }
            String recommendReason = C19391710n2.LIZIZ.LJIJJLI(user.recommendTemplate, C19294910Tw.LJFF(user), user.recommendReasonData, new RecommendReasonRevealParams(user));
            if (i != 1 && str.length() != 0 && !TextUtils.isEmpty(str)) {
                Iterator<String> it = AnonymousClass0101.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (true) {
                    if (it.hasNext()) {
                        String next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        if (new Regex(next).matches(str)) {
                            break;
                        }
                    } else {
                        int recommendIconType = user.getRecommendIconType();
                        if (recommendIconType == 0 || recommendIconType == 4) {
                            recommendReason = str;
                        }
                    }
                }
            }
            boolean zLJI = C19294910Tw.LJI(user);
            ConnectedRelationView connectedRelationView2 = this.f;
            if (connectedRelationView2 != null) {
                connectedRelationView2.setVisibility(8);
            }
            if (!TextUtils.isEmpty(recommendReason) && (!zLJI || user.getDisplayCommonRelationType() == 1)) {
                C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
                if (c19348710g6LJJJJLL3 != null) {
                    str2 = c19348710g6LJJJJLL3.LJIJ;
                } else {
                    str2 = null;
                }
                if (TextUtils.equals(str2, "relation_common_node_page")) {
                    recommendReason = "";
                }
                ConnectedRelationView connectedRelationView3 = this.f;
                if (connectedRelationView3 != null) {
                    connectedRelationView3.LIZ(user, recommendReason, str);
                }
                if (user.getRecommendIconType() != 0 || C19315810an.LIZJ(this.h)) {
                    ConnectedRelationView connectedRelationView4 = this.f;
                    if (connectedRelationView4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(connectedRelationView4, new ACListenerS42S0100000_4(this, 479));
                    }
                    ConnectedRelationView connectedRelationView5 = this.f;
                    if (connectedRelationView5 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(recommendReason);
                        sb.append(",按钮");
                        connectedRelationView5.setContentDescription(StringBuilderCache.release(sb));
                    }
                    TrackerAttributionWrapper.LIZLLL("fd_relation_show", "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "mobDoubleFollowRelationShow", "()V", ProfileManager.VERSION);
                }
                if (user.getDisplayCommonRelationType() == 1) {
                    Intrinsics.checkNotNullParameter(recommendReason, "recommendReason");
                    if (C19315810an.LJFF(user)) {
                        str3 = "unfollow";
                    } else if (C19315810an.LIZLLL(user)) {
                        str3 = "single";
                    } else if (!C19315810an.LIZJ(user)) {
                        str3 = "";
                    } else {
                        str3 = "friends";
                    }
                    Regex regex = new Regex("\\d+个朋友关注了Ta$");
                    Regex regex2 = new Regex("\\d+个你关注的人关注了Ta$");
                    if (regex.containsMatchIn(recommendReason)) {
                        str4 = "common_friend";
                    } else if (!regex2.containsMatchIn(recommendReason)) {
                        str4 = "";
                    } else {
                        str4 = "common_follow";
                    }
                    Regex regex3 = new Regex("\\d+");
                    if (regex3.containsMatchIn(recommendReason)) {
                        value = ((MatchResult) SequencesKt___SequencesKt.last(Regex.findAll$default(regex3, recommendReason, 0, 2, null))).getValue();
                    } else {
                        value = 0;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
                    eventMapBuilderNewBuilder.appendParam("follow_type", str3);
                    eventMapBuilderNewBuilder.appendParam("rec_reason", recommendReason);
                    eventMapBuilderNewBuilder.appendParam("rec_type", "1000_more_common_node");
                    eventMapBuilderNewBuilder.appendParam("node_type", str4);
                    eventMapBuilderNewBuilder.appendParam("node_num", value);
                    eventMapBuilderNewBuilder.appendParam("rec_uid", user.getUid());
                    eventMapBuilderNewBuilder.appendParam("rec_user_fans_num", user.getFansCount());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("others_homepage_relation_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "mobOthersHomepageRelationShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", ProfileManager.VERSION);
                }
            } else {
                ConnectedRelationView connectedRelationView6 = this.f;
                if (connectedRelationView6 != null) {
                    connectedRelationView6.l = null;
                    connectedRelationView6.h = "";
                    connectedRelationView6.i = "";
                    connectedRelationView6.LIZJ();
                }
            }
        }
        C19348710g6 c19348710g6LJJJJLL4 = LJJJJLL();
        if (c19348710g6LJJJJLL4 != null) {
            String str6 = c19348710g6LJJJJLL4.LJJI;
            if (!TextUtils.isEmpty(str6) && c19348710g6LJJJJLL4.LJJJJLL != 1) {
                String strLJIJJLI = C19391710n2.LIZIZ.LJIJJLI(user.recommendTemplate, C19294910Tw.LJFF(user), user.recommendReasonData, null);
                String str7 = c19348710g6LJJJJLL4.LJJLIIIIJ;
                if (str7 != null) {
                    str5 = str7;
                }
                if (TextUtils.equals(strLJIJJLI, str5)) {
                    if (TextUtils.isEmpty(strLJIJJLI)) {
                        RelationService.INSTANCE.mobService().LIZ(3, c19348710g6LJJJJLL4.LJI, str6);
                        return;
                    } else {
                        RelationService.INSTANCE.mobService().LIZ(2, c19348710g6LJJJJLL4.LJI, str6);
                        return;
                    }
                }
                RelationService.INSTANCE.mobService().LIZ(1, c19348710g6LJJJJLL4.LJI, str6);
            }
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        ConnectedRelationView connectedRelationView;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.e = viewGroup;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewGroup != null) {
            connectedRelationView = (ConnectedRelationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.exd);
        } else {
            connectedRelationView = null;
        }
        this.f = connectedRelationView;
        if (connectedRelationView != null) {
            layoutParams = connectedRelationView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.setMarginStart(UnitUtils.dp2px(15.0d));
        }
        ConnectedRelationView connectedRelationView2 = this.f;
        if (connectedRelationView2 != null) {
            layoutParams2 = connectedRelationView2.getLayoutParams();
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.bottomMargin = UnitUtils.dp2px(6.0d);
        }
        LJJLIIJ(new AObjectS175S0100000_38(this, 128));
        return this.e;
    }
}
