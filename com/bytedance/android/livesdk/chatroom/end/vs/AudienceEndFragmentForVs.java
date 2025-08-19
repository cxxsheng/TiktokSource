package com.bytedance.android.livesdk.chatroom.end.vs;

import X.AnonymousClass0701;
import X.C04YA;
import X.C071K;
import X.C071L;
import X.C07JV;
import X.C1503405np;
import X.C1696306dq;
import X.C1706606fV;
import X.C1766306p8;
import X.C274780Aj3;
import X.InterfaceC1296404vX;
import X.InterfaceC1766906pE;
import X.InterfaceC1923107Yk;
import Y.ACListenerS41S0100000_3;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.end.vs.VSEndTraceHelper;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdk.vs.model.VSRoom;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AudienceEndFragmentForVs extends C04YA implements InterfaceC1296404vX, InterfaceC1766906pE {
    public IRoom c;
    public boolean d;
    public DataCenter e;
    public Function0<Boolean> f;
    public Bundle g;
    public RecyclableWidgetManager h;
    public View j;
    public C1766306p8 k;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/end/vs/AudienceEndFragmentForVs";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AudienceEndFragmentForVs";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "";
    }

    @Override // X.InterfaceC1296404vX
    public final void onHideFragment() {
    }

    @Override // X.InterfaceC1296404vX
    public final void onHideInteractionFragment() {
    }

    @Override // X.InterfaceC1296404vX
    public final Fragment self() {
        return this;
    }

    @Override // X.InterfaceC1296404vX
    public final void setMicRoomNotLoyalUser(boolean z) {
    }

    @Override // X.InterfaceC1296404vX
    public final View backToMainView() {
        return this.j;
    }

    @Override // X.InterfaceC1296404vX
    public final IRoom getCurRoom() {
        return this.c;
    }

    @Override // X.InterfaceC1296404vX
    public final boolean fragmentIsVisible() {
        return isVisible();
    }

    @Override // X.InterfaceC1296404vX
    public final boolean onBackPressed() {
        Function0<Boolean> function0 = this.f;
        if (function0 == null || !function0.invoke().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1296404vX
    public final void setDataCenter(DataCenter dataCenter) {
        this.e = dataCenter;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        DataCenter dataCenter = this.e;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_live_end_fragment_visible", Boolean.valueOf(z));
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        DisplayMetrics displayMetrics;
        C1766306p8 c1766306p8;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (FoldScreenUtils.LJFF() && (displayMetrics = getResources().getDisplayMetrics()) != null && (c1766306p8 = this.k) != null) {
            c1766306p8.LIZ.updateScreenMetrics(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        if (C1503405np.LIZIZ && C1503405np.LIZJ) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            Window window = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            C071L c071l = C071K.LIZJ;
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            if (C1503405np.LIZJ()) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                c071l.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
                window.setStatusBarColor(0);
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
                c071l.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-1025));
                window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
            }
        }
        super.onCreate(bundle);
        if (this.c == null) {
            ALogger.i("AudienceEndFragmentForVs", "room is null!!!");
            return;
        }
        AnonymousClass0701.LJFF().LJIILJJIL(this, new ALambdaS833S0100000_2(this, 68));
        AnonymousClass0701.LJFF().LJIIZILJ(this, new ALambdaS887S0100000_3(this, 203));
        MiddlewareLiveLogger.inst().sendLog("livesdk_client_finish_show", IRoom.class, new C274780Aj3());
        FoldScreenUtils.LIZ();
    }

    @Override // X.InterfaceC1766906pE
    public final void TO(ILiveRecordService.PublishStatus status, int i) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == ILiveRecordService.PublishStatus.PUBLISH_FINISH && !this.d) {
            ToastUtil.centerToast(R.string.__res_0x7f11a440);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        long id;
        String anchorId;
        IImageModel avatarLarge;
        IBaseUser owner;
        EndContainerWidgetForVs endContainerWidgetForVs;
        String secUid;
        String str2;
        Room roomLJIJI;
        VSRoom vSRoom;
        EpisodeExtraInfo episodeExtra;
        EpisodeMod episodeMod;
        String string;
        Long id2;
        IRoom iRoom;
        VSRoom vSRoom2;
        EpisodeExtraInfo episodeExtra2;
        Room roomLJIJI2;
        VSRoom vSRoom3;
        EpisodeExtraInfo episodeExtra3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclableWidgetManager recyclableWidgetManagerGV = RecyclableWidgetManager.GV(this, getView());
        this.h = recyclableWidgetManagerGV;
        recyclableWidgetManagerGV.setDataCenter(this.e);
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.e, null);
        String str3 = "";
        if (c07jvLJIJI == null || (roomLJIJI2 = c07jvLJIJI.LJIJI()) == null || (vSRoom3 = (VSRoom) roomLJIJI2.castToOrNull(VSRoom.class)) == null || (episodeExtra3 = vSRoom3.getEpisodeExtra()) == null || (str = episodeExtra3.finishUrl) == null) {
            str = "";
        }
        if (str.length() == 0 && ((iRoom = this.c) == null || (vSRoom2 = (VSRoom) iRoom.castToOrNull(VSRoom.class)) == null || (episodeExtra2 = vSRoom2.getEpisodeExtra()) == null || (str = episodeExtra2.finishUrl) == null)) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url-");
        sb.append(str);
        ALogger.i("AudienceEndFragmentForVs", StringBuilderCache.release(sb));
        if (str.length() > 0) {
            InterfaceC1923107Yk interfaceC1923107YkLJIIIIZZ = AnonymousClass0701.LJIIIIZZ();
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            DataCenter dataCenter = this.e;
            Intrinsics.checkNotNull(dataCenter);
            String strValueOf = String.valueOf(interfaceC1923107YkLJIIIIZZ.LJIILJJIL(uri, dataCenter));
            IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
            if (iMiddlewareHostBusiness != null) {
                Uri.Builder builderBuildUpon = Uri.parse(strValueOf).buildUpon();
                if (iMiddlewareHostBusiness.isEnablePersonalRecommend()) {
                    builderBuildUpon.appendQueryParameter("is_enable_personal_recommend", ProfileManager.VERSION);
                } else {
                    builderBuildUpon.appendQueryParameter("is_enable_personal_recommend", "0");
                }
                strValueOf = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(strValueOf, "toString(...)");
            }
            IRoom iRoom2 = this.c;
            if (iRoom2 != null) {
                Uri uri2 = Uri.parse(strValueOf);
                Set<String> queryParameterNames = uri2.getQueryParameterNames();
                Uri.Builder builderBuildUpon2 = uri2.buildUpon();
                for (Map.Entry<String, String> entry : AnonymousClass0701.LJIIJJI().LJIIIIZZ(iRoom2).entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!queryParameterNames.contains(key) && !TextUtils.isEmpty(entry.getValue())) {
                        builderBuildUpon2.appendQueryParameter(key, value);
                    }
                }
                Map<String, String> map = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).getMap();
                if (map != null) {
                    for (Map.Entry<String, String> entry2 : map.entrySet()) {
                        if (!queryParameterNames.contains(entry2.getKey()) && !TextUtils.isEmpty(entry2.getValue())) {
                            builderBuildUpon2.appendQueryParameter(entry2.getKey(), entry2.getValue());
                        }
                    }
                }
                Map<String, String> map2 = MiddlewareLiveLogger.inst().getFilter(IRoom.class).getMap();
                if (map2 != null && (!map2.containsKey("room_id") || StringUtils.equal(map2.get("room_id"), String.valueOf(iRoom2.getId())))) {
                    for (Map.Entry<String, String> entry3 : map2.entrySet()) {
                        if (!queryParameterNames.contains(entry3.getKey()) && !TextUtils.isEmpty(entry3.getValue())) {
                            builderBuildUpon2.appendQueryParameter(entry3.getKey(), entry3.getValue());
                        }
                    }
                }
                String anchorId2 = iRoom2.getAnchorId();
                if (!queryParameterNames.contains("anchor_id") && !TextUtils.isEmpty(anchorId2)) {
                    anchorId2.toString();
                    builderBuildUpon2.appendQueryParameter("anchor_id", anchorId2);
                }
                IBaseUser owner2 = iRoom2.getOwner();
                if (owner2 == null || (secUid = owner2.getSecUid()) == null) {
                    secUid = "";
                }
                if (!queryParameterNames.contains("sec_anchor_id") && !TextUtils.isEmpty(secUid)) {
                    builderBuildUpon2.appendQueryParameter("sec_anchor_id", secUid);
                }
                String currentUserId = C1696306dq.LIZ().getCurrentUserId();
                if (!queryParameterNames.contains("user_id") && !TextUtils.isEmpty(currentUserId)) {
                    builderBuildUpon2.appendQueryParameter("user_id", currentUserId);
                }
                C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(this.e, null);
                if (c07jvLJIJI2 != null && (roomLJIJI = c07jvLJIJI2.LJIJI()) != null && (vSRoom = (VSRoom) roomLJIJI.castToOrNull(VSRoom.class)) != null && (episodeExtra = vSRoom.getEpisodeExtra()) != null) {
                    EpisodeMod episodeMod2 = episodeExtra.mod;
                    if ((episodeMod2 != null && episodeMod2.episodeStage == 2) || ((episodeMod = episodeExtra.episodeMod) != null && episodeMod.episodeStage == 2)) {
                        IEpisodeExtraInfo episodeExtra4 = iRoom2.getEpisodeExtra();
                        if (episodeExtra4 == null || (id2 = episodeExtra4.getId()) == null || (string = id2.toString()) == null) {
                            string = "";
                        }
                        builderBuildUpon2.appendQueryParameter("target_episode_id", string);
                    }
                    if (episodeExtra.seasonCoverVertical != null) {
                        builderBuildUpon2.appendQueryParameter("season_cover_vertical", GsonProtectorUtils.toJson(GsonHelper.get(), episodeExtra.seasonCoverVertical));
                    }
                }
                builderBuildUpon2.appendQueryParameter("enable_latch", ProfileManager.VERSION).build();
                DataCenter dataCenter2 = this.e;
                if (dataCenter2 != null) {
                    str2 = (String) dataCenter2.get("comment_id", "");
                } else {
                    str2 = null;
                }
                if (!TextUtils.isEmpty(str2)) {
                    builderBuildUpon2.appendQueryParameter("insert_comment_id", str2);
                }
                strValueOf = builderBuildUpon2.build().toString();
                Intrinsics.checkNotNullExpressionValue(strValueOf, "toString(...)");
            }
            RecyclableWidgetManager recyclableWidgetManager = this.h;
            if (recyclableWidgetManager != null) {
                endContainerWidgetForVs = (EndContainerWidgetForVs) recyclableWidgetManager.wV(R.id._45a_res_0x7f0ac999, EndContainerWidgetForVs.class, false, new Serializable[]{strValueOf, this.c});
            } else {
                endContainerWidgetForVs = null;
            }
            Intrinsics.checkNotNull(endContainerWidgetForVs, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.end.vs.hybrid.WidgetHybridContainer");
            C1766306p8 c1766306p8 = new C1766306p8(endContainerWidgetForVs);
            this.k = c1766306p8;
            c1766306p8.LIZJ = this.g;
            c1766306p8.LIZIZ = this.e;
            c1766306p8.LIZLLL = getContext();
            C1766306p8 c1766306p82 = this.k;
            if (c1766306p82 != null) {
                c1766306p82.LJ = new ALambdaS833S0100000_2(this, 69);
            }
        } else {
            VSEndTraceHelper.EventType eventType = VSEndTraceHelper.EventType.FINISH_URL_EMPTY;
            IRoom iRoom3 = this.c;
            if (iRoom3 != null) {
                id = iRoom3.getId();
            } else {
                id = 0;
            }
            IRoom iRoom4 = this.c;
            if (iRoom4 != null && (anchorId = iRoom4.getAnchorId()) != null) {
                str3 = anchorId;
            }
            VSEndTraceHelper.LIZ(eventType, "", id, str3, C1696306dq.LIZ().getCurrentUserId());
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_g_res_0x7f0ac46c);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS41S0100000_3(this, 108));
        }
        UIUtils.getScreenWidth(getContext());
        if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
            UIUtils.updateLayoutMargin(null, -3, -C1503405np.LIZ(getContext()), -3, -3);
        }
        IRoom iRoom5 = this.c;
        if (iRoom5 != null && (owner = iRoom5.getOwner()) != null) {
            avatarLarge = owner.getAvatarLarge();
        } else {
            avatarLarge = null;
        }
        ImageLoader.LJIIIZ(null, avatarLarge, new LiveBlurProcessor(5, 1.0f, null));
        ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).onLiveEnd();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bf1, viewGroup, false);
    }

    @Override // X.InterfaceC1296404vX
    public final void Vp(IRoom iRoom, Function0 function0, Bundle bundle) {
        boolean zBooleanValue;
        Boolean bool;
        this.c = iRoom;
        this.f = function0;
        this.g = bundle;
        C1706606fV.LIZ().LIZLLL(getArguments(), this.e);
        DataCenter dataCenter = this.e;
        IRoom iRoom2 = DataCenterExtensionsKt.LIZ;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.d = zBooleanValue;
    }
}
