package com.bytedance.android.live.liveinteract.view;

import X.C0XNL;
import X.C274780Aj3;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.ContributeShowResponse;
import com.bytedance.android.live.liveinteract.plantform.model.GuestHonorInfo;
import com.bytedance.android.live.liveinteract.plantform.model.HonorIconContent;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GuestHonorView extends LinearLayout {
    public LinearLayout a;
    public TextView b;
    public IBaseUser c;

    public final LinearLayout getLlHonorList() {
        return this.a;
    }

    public final IBaseUser getMUser() {
        return this.c;
    }

    public final TextView getTvhHnorCount() {
        return this.b;
    }

    public final void setLlHonorList(LinearLayout linearLayout) {
        this.a = linearLayout;
    }

    public final void setMUser(IBaseUser iBaseUser) {
        this.c = iBaseUser;
    }

    public final void setTvhHnorCount(TextView textView) {
        this.b = textView;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.v.GuestHonorView", "com_bytedance_android_live_liveinteract_view_GuestHonorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuestHonorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3e40, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-2, UtilityKotlinExtentionsKt.LJIIJ(16)));
        setGravity(16);
        setOrientation(0);
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pj3);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2fo_res_0x7f0ab8ed);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS41S0100000_3(this, 71));
    }

    public final void LIZ(ContributeShowResponse.OwnerHonorInfo ownerHonorInfo, IBaseUser iBaseUser) {
        List<GuestHonorInfo> hitGuestHonorInfoList;
        IImageModel icon;
        this.c = iBaseUser;
        if (ownerHonorInfo == null) {
            return;
        }
        LinearLayout linearLayout = this.a;
        if (linearLayout != null && (hitGuestHonorInfoList = ownerHonorInfo.getHitGuestHonorInfoList()) != null) {
            if (hitGuestHonorInfoList.size() > 3) {
                TextView textView = this.b;
                if (textView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(hitGuestHonorInfoList.size() - 3);
                    sb.append('+');
                    textView.setText(StringBuilderCache.release(sb));
                }
                TextView textView2 = this.b;
                if (textView2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView2);
                }
            }
            int iMin = Math.min(3, hitGuestHonorInfoList.size());
            for (int i = 0; i < iMin; i++) {
                HSImageView hSImageView = new HSImageView(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(14), UtilityKotlinExtentionsKt.LJIIJ(14));
                layoutParams.leftMargin = UtilityKotlinExtentionsKt.LJIIJ(2);
                layoutParams.bottomMargin = UtilityKotlinExtentionsKt.LJIIJ(2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
                linearLayout.addView(hSImageView);
                HonorIconContent iconList = hitGuestHonorInfoList.get(i).getIconList();
                if (iconList != null) {
                    icon = iconList.getIcon();
                } else {
                    icon = null;
                }
                ImageLoader.LJFF(hSImageView, icon);
            }
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_page", "link_panel"), TuplesKt.to("user_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr()));
        TalkRoomLogUtils.LLIFFJFJJ(mapMutableMapOf);
        MiddlewareLiveLogger.inst().sendLog("livesdk_chatroom_audiencehornor_entrance_show", mapMutableMapOf, IRoom.class, C274780Aj3.class);
    }
}
