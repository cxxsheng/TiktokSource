package X;

import Y.ACListenerS43S0100000_6;
import Y.ATListenerS616S0100000_6;
import android.content.Context;
import android.graphics.Outline;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.moreliveentrance.LiveTabForceRefreshStyle;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.resolution.IResolutionService;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0B1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C285800B1z extends FrameLayout {
    public final C0B20 a;
    public final Room b;
    public ILivePlayerClient c;
    public AbsLivePlayerView d;
    public View e;
    public ViewGroup f;
    public RecyclerView g;
    public FrameLayout h;
    public FrameLayout i;
    public TextView j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f1370m;

    public void LIZIZ() {
    }

    public void LJI() {
    }

    public void LJII() {
    }

    public final Room getFirstRoom() {
        return this.b;
    }

    public final ILivePlayerClient getMPlayerClient() {
        return this.c;
    }

    public final ViewGroup getPlayerViewContainer() {
        return this.f;
    }

    public final RecyclerView getSkylightRecyclerView() {
        return this.g;
    }

    public final C0B20 getViewParams() {
        return this.a;
    }

    public String getTabLiveGuideAnchorIds() {
        String string = this.a.LJIIIZ.getString("tablive_guide_anchor_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void LJFF() {
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Map<String, String> commonMobParams = getCommonMobParams();
        commonMobParams.put("guide_scene", this.a.LIZJ);
        commonMobParams.put("guide_position", String.valueOf(this.a.LIZIZ + 1));
        middlewareLiveLoggerInst.sendLog("livesdk_leavescene_tablive_guide_show", commonMobParams, new Object[0]);
        LJI();
    }

    public final void LJIIIIZZ() {
        String str;
        C0ZUV pullStreamResolution;
        String compoundStreamData = this.b.getCompoundStreamData();
        if (compoundStreamData == null) {
            return;
        }
        LiveRequest.Builder builder = new LiveRequest.Builder();
        builder.streamData(compoundStreamData);
        LiveMode streamType = this.b.getStreamType();
        Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
        builder.LIZJ(C0ZTC.LIZ(streamType));
        IResolutionService iResolutionService = (IResolutionService) ServiceManager.getService(IResolutionService.class);
        if (iResolutionService == null || (pullStreamResolution = iResolutionService.getPullStreamResolution(this.b.getRoomId(), this.b.getStreamUrl(), true)) == null || (str = pullStreamResolution.LIZ) == null) {
            str = "origin";
        }
        builder.LIZIZ = str;
        builder.mute(this.a.LJIIIIZZ);
        LiveRequest liveRequestBuild = builder.build();
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.stream(liveRequestBuild, null);
        }
    }

    public final Map<String, String> getCommonMobParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from_merge", this.a.LIZLLL);
        linkedHashMap.put("enter_method", this.a.LJ);
        linkedHashMap.put("action_type", "draw");
        linkedHashMap.put("request_id", this.a.LJFF);
        String str = this.f1370m;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            linkedHashMap.put("tablive_guide_id", str);
        }
        String tabLiveGuideAnchorIds = getTabLiveGuideAnchorIds();
        if ((!StringsKt__StringsKt.isBlank(tabLiveGuideAnchorIds)) && tabLiveGuideAnchorIds != null) {
            linkedHashMap.put("tablive_guide_anchor_id", tabLiveGuideAnchorIds);
        }
        return linkedHashMap;
    }

    public final void LIZLLL() {
        int i;
        ViewGroup viewGroup;
        RecyclerView recyclerView;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Context context = getContext();
        String pageSoure = this.a.LIZ;
        Intrinsics.checkNotNullParameter(pageSoure, "pageSoure");
        if (Intrinsics.areEqual(pageSoure, "inner_card")) {
            i = R.layout.__res_0x7f0d3c50;
        } else if (Intrinsics.areEqual(pageSoure, "end_page")) {
            i = R.layout.__res_0x7f0d3b3f;
        } else {
            i = -1;
        }
        View viewInflate = FrameLayout.inflate(context, i, this);
        this.e = viewInflate;
        TextView textView = null;
        if (viewInflate != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pr2);
        } else {
            viewGroup = null;
        }
        this.f = viewGroup;
        View view = this.e;
        if (view != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sh2);
        } else {
            recyclerView = null;
        }
        this.g = recyclerView;
        View view2 = this.e;
        if (view2 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j7q);
        } else {
            frameLayout = null;
        }
        this.h = frameLayout;
        View view3 = this.e;
        if (view3 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.f8k);
        } else {
            frameLayout2 = null;
        }
        this.i = frameLayout2;
        View view4 = this.e;
        if (view4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.zwr);
        }
        this.j = textView;
        ViewGroup viewGroup2 = this.f;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS43S0100000_6(this, 632));
        }
        FrameLayout frameLayout3 = this.h;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, new ACListenerS43S0100000_6(this, 633));
        }
        FrameLayout frameLayout4 = this.i;
        if (frameLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout4, new ACListenerS43S0100000_6(this, 634));
        }
        View view5 = this.e;
        if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.jx0)) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ATListenerS616S0100000_6(this, 13));
        }
        long roomId = this.b.getRoomId();
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.curRoomPlayer(roomId, false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        LivePlayerView livePlayerViewLJJLIIJ = iLivePlatformPlayerCurRoomPlayer.LJJLIIJ(context2, roomId, true, false, false, true);
        livePlayerViewLJJLIIJ.setClipToOutline(true);
        livePlayerViewLJJLIIJ.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0B23
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view6, Outline outline) {
                if (view6 != null) {
                    C285800B1z c285800B1z = this.LIZ;
                    if (outline != null) {
                        outline.setRoundRect(0, 0, view6.getWidth(), view6.getHeight(), UIUtils.dip2Px(view6.getContext(), c285800B1z.getViewParams().LJII));
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerViewLJJLIIJ, layoutParams);
        livePlayerViewLJJLIIJ.getRenderView().setLayoutParams(layoutParams);
        livePlayerViewLJJLIIJ.setScaleType(2);
        this.d = livePlayerViewLJJLIIJ;
        this.c = livePlayerViewLJJLIIJ.getClient();
        ViewGroup viewGroup3 = this.f;
        if (viewGroup3 != null) {
            viewGroup3.addView(this.d, 0);
        }
    }

    public final void setMPlayerClient(ILivePlayerClient iLivePlayerClient) {
        this.c = iLivePlayerClient;
    }

    public final void setPlayerViewContainer(ViewGroup viewGroup) {
        this.f = viewGroup;
    }

    public final void setSkylightRecyclerView(RecyclerView recyclerView) {
        this.g = recyclerView;
    }

    public final void LIZJ(Bundle insertParams) {
        Intrinsics.checkNotNullParameter(insertParams, "insertParams");
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness != null) {
            Context context = getContext();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_method", this.a.LJI);
            String str = this.a.LIZ;
            Bundle bundle = new Bundle();
            bundle.putString("guide_scene", this.a.LIZJ);
            bundle.putAll(insertParams);
            iMiddlewareHostBusiness.enterLiveChannel(context, linkedHashMap, str, bundle, true, true, LiveTabForceRefreshStyle.REFRESH_FULL);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.tabliveguide.AbsTabliveGuidePlayerView", "com_bytedance_android_livesdk_widget_tabliveguide_AbsTabliveGuidePlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(String mainText, String subText) {
        View view;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(mainText, "mainText");
        Intrinsics.checkNotNullParameter(subText, "subText");
        if (mainText.length() > 0 && (textView2 = this.j) != null) {
            textView2.setText(mainText);
        }
        if (subText.length() > 0 && (view = this.e) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.shx)) != null) {
            textView.setText(subText);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C285800B1z(Context context, C0B20 viewParams, Room firstRoom) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewParams, "viewParams");
        Intrinsics.checkNotNullParameter(firstRoom, "firstRoom");
        this.a = viewParams;
        this.b = firstRoom;
        this.k = String.valueOf(firstRoom.getRoomId());
        String ownerUserIdString = firstRoom.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        this.l = ownerUserIdString;
        this.f1370m = viewParams.LJIIIZ.getString("tablive_guide_id", "");
    }

    public final void LJ(String clickArea, String roomId, String anchorId) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Map<String, String> commonMobParams = getCommonMobParams();
        commonMobParams.put("room_id", roomId);
        commonMobParams.put("anchor_id", anchorId);
        commonMobParams.put("click_area", clickArea);
        commonMobParams.put("guide_scene", this.a.LIZJ);
        commonMobParams.put("guide_position", String.valueOf(this.a.LIZIZ + 1));
        middlewareLiveLoggerInst.sendLog("livesdk_tablive_guide_click", commonMobParams, new Object[0]);
    }
}
