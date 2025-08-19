package X;

import Y.ACListenerS21S0300000_20;
import Y.AObjectS87S0200000_33;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.ProfileShareAwemeListViewModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.ProfileBottomTipView;
import com.ss.android.ugc.aweme.profile.util.UnPeekLiveData;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19434410tv extends AbstractC19824012aZ<View> {
    public final List<Aweme> e = new ArrayList();

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    public static String LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile_has_shown_change_music_bar_aid_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static void LJI(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("snackbar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.changemusic.ProfileChangeMusicTask", "com.ss.android.ugc.aweme.profile.changemusic.ProfileChangeMusicTask", "mobSnackBarClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null) {
            C549160LYx.LIZ(this, false);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProfileChangeMusicTask_runAsyncTask");
        transmitHandler.post(new Runnable(this) { // from class: X.0Kdv
            public CallbackRunnable _d_p;
            public final /* synthetic */ C19434410tv b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                UnPeekLiveData<List<Aweme>> unPeekLiveData = ((ProfileShareAwemeListViewModel) ViewModelProviders.of(fragmentActivityLIZJ).get(ProfileShareAwemeListViewModel.class)).awemePostListLiveEvent;
                unPeekLiveData.observe(fragmentActivityLIZJ, new AObjectS87S0200000_33(unPeekLiveData, this.b, 29));
            }
        });
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(CameraPositionSearchWaitTime.DEFAULT)) {
            return true;
        }
        if (ABManager.getInstance().getIntValue(true, "ban_music_change_show_bar_in_profile", 31744, 1) != 1 || !C427410Gie.LIZ()) {
            return false;
        }
        Keva repo = Keva.getRepo("PROFILE_SHOWED_CHANGE_MUSIC_INFO");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile_showed_change_music_bar_time_");
        sb.append(AccountProxyService.userService().getCurUserId());
        if (System.currentTimeMillis() - repo.getLong(StringBuilderCache.release(sb), 0L) >= 86400000) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        final ProfileBottomTipView profileBottomTipViewLJIIJJI;
        String string;
        UrlModel urlModel;
        String mid;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null) {
            return null;
        }
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null) {
            profileBottomTipViewLJIIJJI = myProfileGuideWidgetLIZJ.LJIIJJI();
        } else {
            profileBottomTipViewLJIIJJI = null;
        }
        List<Aweme> data = this.e;
        final ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38(this, fragmentActivityLIZJ, 70);
        Intrinsics.checkNotNullParameter(data, "data");
        if (profileBottomTipViewLJIIJJI != null) {
            ArrayList arrayList = (ArrayList) data;
            int size = arrayList.size();
            if (size == 1) {
                if (((Aweme) arrayList.get(0)).isNoRightAndShouldTell()) {
                    LJII(1, Boolean.TRUE);
                    string = profileBottomTipViewLJIIJJI.getContext().getString(R.string.__res_0x7f116faa);
                } else {
                    LJII(1, Boolean.FALSE);
                    string = profileBottomTipViewLJIIJJI.getContext().getString(R.string.__res_0x7f116fa8);
                }
            } else {
                LJII(size, null);
                string = profileBottomTipViewLJIIJJI.getContext().getString(R.string.__res_0x7f116fa9, Integer.valueOf(size));
            }
            Intrinsics.checkNotNull(string);
            SpannableString spannableString = new SpannableString(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(-65536), spannableString.length() - 3, spannableString.length(), 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, spannableString.length(), 33);
            RemoteImageView iconView = profileBottomTipViewLJIIJJI.getIconView();
            if (iconView != null && (hierarchy = iconView.getHierarchy()) != null) {
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setCornersRadius(PandaViewUtils.LJIIL(4.0f));
                hierarchy.setRoundingParams(roundingParams);
            }
            Video video = ((Aweme) arrayList.get(0)).getVideo();
            if (video != null) {
                urlModel = (UrlModel) C1902270zUc.LIZJ(video).second;
            } else {
                urlModel = null;
            }
            profileBottomTipViewLJIIJJI.setIconImage(urlModel);
            profileBottomTipViewLJIIJJI.setTipContent(spannableString);
            profileBottomTipViewLJIIJJI.setClickListener(new C05MP() { // from class: X.0WF3
                @Override // X.C05MP
                public final void onCloseClick() {
                    profileBottomTipViewLJIIJJI.LIZIZ(24.0f, 24.0f, 16.0f, 0.0f);
                    C828910WWw.LIZIZ(profileBottomTipViewLJIIJJI);
                    this.getClass();
                    C19434410tv.LJI("close");
                }

                @Override // X.C05MP
                public final void onItemClick() {
                    aLambdaS563S0200000_38.invoke();
                    profileBottomTipViewLJIIJJI.LIZIZ(24.0f, 24.0f, 16.0f, 0.0f);
                    C828910WWw.LIZIZ(profileBottomTipViewLJIIJJI);
                    this.getClass();
                    C19434410tv.LJI("replace");
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(profileBottomTipViewLJIIJJI, new ACListenerS21S0300000_20(aLambdaS563S0200000_38, profileBottomTipViewLJIIJJI, this, 28));
            profileBottomTipViewLJIIJJI.LIZIZ(30.0f, 40.0f, 10.0f, 11.0f);
            ViewGroup.LayoutParams layoutParams = profileBottomTipViewLJIIJJI.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                int i = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                Context context2 = profileBottomTipViewLJIIJJI.getContext();
                c14he.getClass();
                marginLayoutParams.bottomMargin = C14HE.LJFF(context2) + PandaViewUtils.LJIIL(4.0f);
            }
            C2386431INi.LIZ(profileBottomTipViewLJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(profileBottomTipViewLJIIJJI.getContext(), R.color.__res_0x7f06012a), PandaViewUtils.LJIIL(12.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(profileBottomTipViewLJIIJJI.getContext(), R.color.__res_0x7f06000c), PandaViewUtils.LJIIL(8.0f), PandaViewUtils.LJIIL(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(profileBottomTipViewLJIIJJI.getContext(), R.color.LineReverse2));
            C828910WWw.LIZ(profileBottomTipViewLJIIJJI);
            Keva repo = Keva.getRepo("PROFILE_SHOWED_CHANGE_MUSIC_INFO");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("profile_showed_change_music_bar_time_");
            sb.append(AccountProxyService.userService().getCurUserId());
            repo.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
            String[] stringArray = Keva.getRepo("PROFILE_SHOWED_CHANGE_MUSIC_INFO").getStringArray(LJFF(), new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                String aid = aweme.getAid();
                if (aid != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(aid);
                    Music music = aweme.getMusic();
                    if (music != null) {
                        mid = music.getMid();
                    } else {
                        mid = null;
                    }
                    sb2.append(mid);
                    String strRelease = StringBuilderCache.release(sb2);
                    if (strRelease != null) {
                        mutableList.add(strRelease);
                    }
                }
            }
            Keva.getRepo("PROFILE_SHOWED_CHANGE_MUSIC_INFO").storeStringArray(LJFF(), (String[]) mutableList.toArray(new String[0]));
        }
        Fragment fragmentLJ = context.LJ();
        if (fragmentLJ != null) {
            ((C19347610fv) ViewModelProviders.of(fragmentLJ).get(C19347610fv.class)).b.observe(fragmentActivityLIZJ, new C511270Juc(new ALambdaS511S0200000_38(myProfileGuideWidgetLIZJ, this, 108)));
        }
        if (myProfileGuideWidgetLIZJ == null) {
            return null;
        }
        return myProfileGuideWidgetLIZJ.LJIIJJI();
    }

    public static void LJII(int i, Boolean bool) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("offline_item_cnt", i);
        if (bool != null) {
            eventMapBuilderNewBuilder.appendParam("is_mute", bool.booleanValue() ? 1 : 0);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("snackbar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.changemusic.ProfileChangeMusicTask", "com.ss.android.ugc.aweme.profile.changemusic.ProfileChangeMusicTask", "mobSnackBarShow", "(Ljava/lang/Boolean;I)V", "0");
    }
}
