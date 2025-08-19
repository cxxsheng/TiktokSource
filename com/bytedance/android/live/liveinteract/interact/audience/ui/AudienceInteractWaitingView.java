package com.bytedance.android.live.liveinteract.interact.audience.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes23.dex */
public class AudienceInteractWaitingView extends FrameLayout {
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.ui.AudienceInteractWaitingView", "com_bytedance_android_live_liveinteract_interact_audience_ui_AudienceInteractWaitingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AudienceInteractWaitingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d4200, this);
    }

    public final void LIZ(IBaseUser iBaseUser, List list) {
        ArrayList arrayList = new ArrayList();
        IImageModel avatarThumb = iBaseUser.getAvatarThumb();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IAnchorLinkUserBridge iAnchorLinkUserBridge = (IAnchorLinkUserBridge) it.next();
                if (iAnchorLinkUserBridge.getUser() != null && !Objects.equals(iAnchorLinkUserBridge.getUser().getIdString(), iBaseUser.getIdString())) {
                    arrayList.add(iAnchorLinkUserBridge);
                } else if (iAnchorLinkUserBridge.getUser() != null && Objects.equals(iAnchorLinkUserBridge.getUser().getIdString(), iBaseUser.getIdString()) && iAnchorLinkUserBridge.getUser().isAnonymous()) {
                    avatarThumb = iAnchorLinkUserBridge.getUser().getAvatarThumb();
                }
            }
        }
        if (Lists.isEmpty(arrayList)) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sir);
            imageView.setVisibility(0);
            ImageUtil.LJIIL(imageView, avatarThumb);
        } else if (arrayList.size() == 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3mm_res_0x7f0ac059).setVisibility(0);
            ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3mq_res_0x7f0ac05d), avatarThumb);
            ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3mr_res_0x7f0ac05e), ((IAnchorLinkUserBridge) arrayList.get(0)).getUser().getAvatarThumb());
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0hd_res_0x7f0aac91).setVisibility(0);
            ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0hh_res_0x7f0aac95), avatarThumb);
            ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0hi_res_0x7f0aac96), ((IAnchorLinkUserBridge) arrayList.get(0)).getUser().getAvatarThumb());
        }
    }
}
