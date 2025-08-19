package com.bytedance.android.livesdk.interactivity.chatchannel.widget.adapter.viewbinder;

import X.C04YG;
import X.C05F3;
import X.C0XF0;
import X.C1580910r8I;
import X.C1586100rGf;
import X.C1586350rH4;
import X.C1586360rH5;
import X.C1586370rH6;
import X.C1586410rHA;
import X.C1621630sBy;
import X.InterfaceC1162704Zy;
import X.InterfaceC1579180r5V;
import X.InterfaceC1586400rH9;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.BaseBundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.chatchannel.model.ChannelLinkUserInfo;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelRingView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS81S0201000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class ChannelMemberListItemViewBinder extends C0XF0<ChannelLinkUserInfo, ItemViewHolder> {
    public final InterfaceC1579180r5V b;
    public final InterfaceC1586400rH9 c;

    public static final class ItemViewHolder extends RecyclerView.ViewHolder {
        public final InterfaceC1579180r5V a;
        public final InterfaceC1586400rH9 b;
        public ChannelLinkUserInfo c;
        public ValueAnimator d;
        public final View e;
        public final HSImageView f;
        public final ChannelRingView g;
        public final ChannelRingView h;
        public final TextView i;
        public final TextView j;
        public final View k;
        public final HSImageView l;

        /* renamed from: m, reason: collision with root package name */
        public final View f6607m;
        public final HSImageView n;
        public final HSImageView o;
        public final View p;
        public final View q;
        public final View r;
        public final HSImageView s;

        public final void i2() {
            UtilityKotlinExtentionsKt.LJIL(this.g);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(1400L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(this, 46));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0rH7
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    UtilityKotlinExtentionsKt.LJIJI(this.a.g);
                }
            });
            this.d = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setRepeatCount(-1);
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }

        public static boolean h2(ChannelLinkUserInfo channelLinkUserInfo) {
            return Intrinsics.areEqual(channelLinkUserInfo.LIZ.getSecUid(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void l2(ChannelLinkUserInfo channelLinkUserInfo) {
            boolean z;
            boolean z2;
            int silenceStatus;
            IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel;
            UtilityKotlinExtentionsKt.LJIJI(this.f6607m);
            UtilityKotlinExtentionsKt.LJIJI(this.r);
            UtilityKotlinExtentionsKt.LJIJI(this.l);
            UtilityKotlinExtentionsKt.LJIJI(this.h);
            if (channelLinkUserInfo.LIZIZ.LIZIZ) {
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo = channelLinkUserInfo.LIZJ;
                if (linkUserInfo != null && linkUserInfo.getLinkStatus() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    UtilityKotlinExtentionsKt.LJIL(this.h);
                    UtilityKotlinExtentionsKt.LJIL(this.f6607m);
                    ChannelLinkUserInfo.LinkUserInfo linkUserInfo2 = channelLinkUserInfo.LIZJ;
                    if (linkUserInfo2 != null) {
                        silenceStatus = linkUserInfo2.getSilenceStatus();
                    } else {
                        silenceStatus = -1;
                    }
                    ChannelLinkUserInfo.LinkUserInfo linkUserInfo3 = channelLinkUserInfo.LIZJ;
                    if (linkUserInfo3 == null || (volumeLevel = linkUserInfo3.getVolumeLevel()) == null) {
                        volumeLevel = IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT;
                    }
                    int iLIZIZ = C1586350rH4.LIZIZ(silenceStatus, volumeLevel);
                    LiveAccessibilityHelper.LIZ(this.p, C1586350rH4.LIZJ(silenceStatus, volumeLevel));
                    ImageLoader.LIZIZ(this.n, iLIZIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, C05F3.LIZ(500L, new ALambdaS81S0201000_32(silenceStatus, this, channelLinkUserInfo, 2)));
                    LiveAccessibilityHelper.LIZIZ(this.q, C1621630sBy.LJJIII(R.string.__res_0x7f119339), true);
                    ImageLoader.LIZIZ(this.o, R.drawable.__res_0x7f087125);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 187)));
                    return;
                }
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo4 = channelLinkUserInfo.LIZJ;
                if (linkUserInfo4 != null && linkUserInfo4.getLinkStatus() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && channelLinkUserInfo.LIZIZ.LIZ == ChannelLinkUserInfo.ChannelUserRole.LinkApplicant) {
                    if (((Boolean) this.a.LIZ().c).booleanValue()) {
                        UtilityKotlinExtentionsKt.LJIL(this.r);
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(C1586410rHA.LIZ.getValue().LIZ());
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        this.s.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, null);
                        return;
                    }
                    UtilityKotlinExtentionsKt.LJIL(this.r);
                    UtilityKotlinExtentionsKt.LJIL(this.j);
                    this.j.setText(R.string.__res_0x7f11ae37);
                    i2();
                    LiveAccessibilityHelper.LIZIZ(this.r, C1621630sBy.LJJIII(R.string.__res_0x7f119334), true);
                    ImageLoader.LIZIZ(this.s, R.drawable.__res_0x7f087126);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 188)));
                    return;
                }
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo5 = channelLinkUserInfo.LIZJ;
                if (linkUserInfo5 != null && linkUserInfo5.getLinkStatus() == 1 && channelLinkUserInfo.LIZIZ.LIZ == ChannelLinkUserInfo.ChannelUserRole.LinkInvitee) {
                    UtilityKotlinExtentionsKt.LJIL(this.f6607m);
                    UtilityKotlinExtentionsKt.LJIL(this.h);
                    UtilityKotlinExtentionsKt.LJIL(this.j);
                    this.j.setText(R.string.__res_0x7f11ae38);
                    LiveAccessibilityHelper.LIZIZ(this.p, C1621630sBy.LJJIII(R.string.__res_0x7f11932e), true);
                    ImageLoader.LIZIZ(this.n, R.drawable.__res_0x7f087124);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 656)));
                    LiveAccessibilityHelper.LIZIZ(this.q, C1621630sBy.LJJIII(R.string.__res_0x7f119334), true);
                    ImageLoader.LIZIZ(this.o, R.drawable.__res_0x7f087126);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 657)));
                    return;
                }
                UtilityKotlinExtentionsKt.LJIL(this.h);
                UtilityKotlinExtentionsKt.LJIL(this.r);
                View view = this.r;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f119330));
                sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11932f));
                LiveAccessibilityHelper.LIZ(view, StringBuilderCache.release(sb));
                ImageLoader.LIZIZ(this.s, R.drawable.__res_0x7f087117);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 189)));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void k2(ChannelLinkUserInfo channelLinkUserInfo) {
            int i;
            int silenceStatus;
            IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel;
            if (((Boolean) this.a.LIZ().c).booleanValue()) {
                int i2 = C1586360rH5.LIZ[channelLinkUserInfo.LIZIZ.LIZ.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 == 5) {
                                    UtilityKotlinExtentionsKt.LJIL(this.h);
                                    UtilityKotlinExtentionsKt.LJIL(this.f6607m);
                                    UtilityKotlinExtentionsKt.LJIJI(this.r);
                                    UtilityKotlinExtentionsKt.LJIJI(this.l);
                                    UtilityKotlinExtentionsKt.LJIL(this.j);
                                    this.j.setText(R.string.__res_0x7f11ae32);
                                    LiveAccessibilityHelper.LIZIZ(this.p, C1621630sBy.LJJIII(R.string.__res_0x7f11932e), true);
                                    ImageLoader.LIZIZ(this.n, R.drawable.__res_0x7f087124);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 179)));
                                    LiveAccessibilityHelper.LIZIZ(this.q, C1621630sBy.LJJIII(R.string.__res_0x7f119334), true);
                                    ImageLoader.LIZIZ(this.o, R.drawable.__res_0x7f087126);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 180)));
                                    return;
                                }
                                return;
                            }
                            UtilityKotlinExtentionsKt.LJIJI(this.f6607m);
                            UtilityKotlinExtentionsKt.LJIJI(this.l);
                            UtilityKotlinExtentionsKt.LJIL(this.r);
                            UtilityKotlinExtentionsKt.LJIL(this.j);
                            this.j.setText(R.string.__res_0x7f11ae39);
                            i2();
                            LiveAccessibilityHelper.LIZ(this.r, C1621630sBy.LJJIII(R.string.__res_0x7f119334));
                            ImageLoader.LIZIZ(this.s, R.drawable.__res_0x7f087126);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 186)));
                            return;
                        }
                        UtilityKotlinExtentionsKt.LJIL(this.f6607m);
                        UtilityKotlinExtentionsKt.LJIJI(this.r);
                        UtilityKotlinExtentionsKt.LJIJI(this.l);
                        UtilityKotlinExtentionsKt.LJIL(this.j);
                        this.j.setText(R.string.__res_0x7f11ae37);
                        i2();
                        LiveAccessibilityHelper.LIZ(this.p, C1621630sBy.LJJIII(R.string.__res_0x7f11932e));
                        ImageLoader.LIZIZ(this.n, R.drawable.__res_0x7f087124);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 184)));
                        LiveAccessibilityHelper.LIZ(this.q, C1621630sBy.LJJIII(R.string.__res_0x7f119334));
                        ImageLoader.LIZIZ(this.o, R.drawable.__res_0x7f087126);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 185)));
                        return;
                    }
                    if (channelLinkUserInfo.LIZIZ.LIZIZ) {
                        UtilityKotlinExtentionsKt.LJIL(this.h);
                        UtilityKotlinExtentionsKt.LJIL(this.f6607m);
                        UtilityKotlinExtentionsKt.LJIJI(this.r);
                        UtilityKotlinExtentionsKt.LJIJI(this.l);
                        LiveAccessibilityHelper.LIZIZ(this.p, C1621630sBy.LJJIII(R.string.__res_0x7f119330), true);
                        ImageLoader.LIZIZ(this.n, R.drawable.__res_0x7f087117);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 181)));
                        LiveAccessibilityHelper.LIZIZ(this.q, C1621630sBy.LJJIII(R.string.__res_0x7f119339), true);
                        ImageLoader.LIZIZ(this.o, R.drawable.__res_0x7f087125);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 182)));
                        return;
                    }
                    UtilityKotlinExtentionsKt.LJIL(this.h);
                    UtilityKotlinExtentionsKt.LJIJI(this.f6607m);
                    UtilityKotlinExtentionsKt.LJIL(this.r);
                    UtilityKotlinExtentionsKt.LJIJI(this.l);
                    LiveAccessibilityHelper.LIZIZ(this.r, C1621630sBy.LJJIII(R.string.__res_0x7f119339), true);
                    ImageLoader.LIZIZ(this.s, R.drawable.__res_0x7f087125);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 183)));
                    return;
                }
                UtilityKotlinExtentionsKt.LJIL(this.h);
                UtilityKotlinExtentionsKt.LJIL(this.f6607m);
                UtilityKotlinExtentionsKt.LJIJI(this.r);
                UtilityKotlinExtentionsKt.LJIJI(this.l);
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo = channelLinkUserInfo.LIZJ;
                if (linkUserInfo != null) {
                    silenceStatus = linkUserInfo.getSilenceStatus();
                } else {
                    silenceStatus = 0;
                }
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo2 = channelLinkUserInfo.LIZJ;
                if (linkUserInfo2 == null || (volumeLevel = linkUserInfo2.getVolumeLevel()) == null) {
                    volumeLevel = IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT;
                }
                int iLIZIZ = C1586350rH4.LIZIZ(silenceStatus, volumeLevel);
                LiveAccessibilityHelper.LIZ(this.p, C1586350rH4.LIZJ(silenceStatus, volumeLevel));
                ImageLoader.LIZIZ(this.n, iLIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, C05F3.LIZ(500L, new ALambdaS81S0201000_32(silenceStatus, this, channelLinkUserInfo, 1)));
                LiveAccessibilityHelper.LIZIZ(this.q, C1621630sBy.LJJIII(R.string.__res_0x7f119339), true);
                ImageLoader.LIZIZ(this.o, R.drawable.__res_0x7f087125);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 178)));
                return;
            }
            UtilityKotlinExtentionsKt.LJIL(this.h);
            UtilityKotlinExtentionsKt.LJIJI(this.f6607m);
            UtilityKotlinExtentionsKt.LJIJI(this.r);
            UtilityKotlinExtentionsKt.LJIJI(this.l);
            ChannelLinkUserInfo.LinkUserInfo linkUserInfo3 = channelLinkUserInfo.LIZJ;
            if (linkUserInfo3 != null) {
                UtilityKotlinExtentionsKt.LJIL(this.l);
                linkUserInfo3.getSilenceStatus();
                IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel2 = linkUserInfo3.getVolumeLevel();
                Intrinsics.checkNotNullParameter(volumeLevel2, "volumeLevel");
                switch (C1586370rH6.LIZ[volumeLevel2.ordinal()]) {
                    case 1:
                        i = R.drawable.__res_0x7f08711e;
                        break;
                    case 2:
                        i = R.drawable.__res_0x7f08711f;
                        break;
                    case 3:
                        i = R.drawable.__res_0x7f087120;
                        break;
                    case 4:
                    case 5:
                        i = R.drawable.__res_0x7f087121;
                        break;
                    case 6:
                        i = R.drawable.__res_0x7f087122;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                ImageLoader.LIZIZ(this.l, i);
                HSImageView hSImageView = this.l;
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119337);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                LiveAccessibilityHelper.LIZ(hSImageView, strLJJIII);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, null);
        }

        public static void j2(ChannelLinkUserInfo channelLinkUserInfo, ChannelLinkUserInfo channelLinkUserInfo2) {
            ChannelLinkUserInfo.LinkUserInfo linkUserInfo;
            InterfaceC1162704Zy<Long> interfaceC1162704ZyTl1;
            Long value;
            ChannelLinkUserInfo.LinkUserInfo linkUserInfo2;
            ChannelLinkUserInfo.LinkUserInfo linkUserInfo3;
            Integer numValueOf;
            Integer numValueOf2;
            InterfaceC1162704Zy<Long> interfaceC1162704ZyTl12;
            Long value2;
            ChannelLinkUserInfo.LinkUserInfo linkUserInfo4;
            ChannelLinkUserInfo.LinkUserInfo linkUserInfo5;
            Integer numValueOf3;
            Integer numValueOf4;
            ChannelLinkUserInfo.LinkUserInfo linkUserInfo6;
            Integer numValueOf5;
            Integer numValueOf6;
            boolean z = true;
            if (channelLinkUserInfo2 != null && Intrinsics.areEqual(channelLinkUserInfo.LIZ.getSecUid(), channelLinkUserInfo2.LIZ.getSecUid())) {
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo7 = channelLinkUserInfo.LIZJ;
                if (linkUserInfo7 != null && linkUserInfo7.getLinkStatus() == 2 && (linkUserInfo6 = channelLinkUserInfo2.LIZJ) != null && linkUserInfo6.getLinkStatus() == 2) {
                    ChannelLinkUserInfo.LinkUserInfo linkUserInfo8 = channelLinkUserInfo.LIZJ;
                    if (linkUserInfo8 != null) {
                        numValueOf5 = Integer.valueOf(linkUserInfo8.getSilenceStatus());
                    } else {
                        numValueOf5 = null;
                    }
                    ChannelLinkUserInfo.LinkUserInfo linkUserInfo9 = channelLinkUserInfo2.LIZJ;
                    if (linkUserInfo9 != null) {
                        numValueOf6 = Integer.valueOf(linkUserInfo9.getSilenceStatus());
                    } else {
                        numValueOf6 = null;
                    }
                    if (Intrinsics.areEqual(numValueOf5, numValueOf6)) {
                        return;
                    }
                }
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo10 = channelLinkUserInfo.LIZJ;
                if ((linkUserInfo10 == null || linkUserInfo10.getLinkStatus() != 2) && ((linkUserInfo5 = channelLinkUserInfo2.LIZJ) == null || linkUserInfo5.getLinkStatus() != 2)) {
                    ChannelLinkUserInfo.LinkUserInfo linkUserInfo11 = channelLinkUserInfo.LIZJ;
                    if (linkUserInfo11 != null) {
                        numValueOf3 = Integer.valueOf(linkUserInfo11.getLinkStatus());
                    } else {
                        numValueOf3 = null;
                    }
                    ChannelLinkUserInfo.LinkUserInfo linkUserInfo12 = channelLinkUserInfo2.LIZJ;
                    if (linkUserInfo12 != null) {
                        numValueOf4 = Integer.valueOf(linkUserInfo12.getLinkStatus());
                    } else {
                        numValueOf4 = null;
                    }
                    if (Intrinsics.areEqual(numValueOf3, numValueOf4)) {
                        return;
                    }
                }
            }
            long jLongValue = -1;
            if ((channelLinkUserInfo2 != null && (linkUserInfo4 = channelLinkUserInfo2.LIZJ) != null && linkUserInfo4.getLinkStatus() == 2) || (linkUserInfo = channelLinkUserInfo.LIZJ) == null || linkUserInfo.getLinkStatus() != 2) {
                ChannelLinkUserInfo.LinkUserInfo linkUserInfo13 = channelLinkUserInfo.LIZJ;
                if (linkUserInfo13 != null && linkUserInfo13.getLinkStatus() == 1) {
                    return;
                }
                if (channelLinkUserInfo2 != null && (linkUserInfo2 = channelLinkUserInfo2.LIZJ) != null && linkUserInfo2.getLinkStatus() == 2 && (linkUserInfo3 = channelLinkUserInfo.LIZJ) != null && linkUserInfo3.getLinkStatus() == 2) {
                    ChannelLinkUserInfo.LinkUserInfo linkUserInfo14 = channelLinkUserInfo2.LIZJ;
                    if (linkUserInfo14 != null) {
                        numValueOf = Integer.valueOf(linkUserInfo14.getSilenceStatus());
                    } else {
                        numValueOf = null;
                    }
                    ChannelLinkUserInfo.LinkUserInfo linkUserInfo15 = channelLinkUserInfo.LIZJ;
                    if (linkUserInfo15 != null) {
                        numValueOf2 = Integer.valueOf(linkUserInfo15.getSilenceStatus());
                    } else {
                        numValueOf2 = null;
                    }
                    if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL != null && (interfaceC1162704ZyTl12 = roomContextLIZLLL.tl1()) != null && (value2 = interfaceC1162704ZyTl12.getValue()) != null) {
                            jLongValue = value2.longValue();
                        }
                        ChannelLinkUserInfo.LinkUserInfo linkUserInfo16 = channelLinkUserInfo.LIZJ;
                        if (linkUserInfo16 == null || linkUserInfo16.getSilenceStatus() != 0) {
                            z = false;
                        }
                        C1580910r8I.LJ(jLongValue, "panel", false, z);
                        return;
                    }
                }
                C1580910r8I.LIZIZ("livesdk_match_chat_member_voice_show", new HashMap());
                return;
            }
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (interfaceC1162704ZyTl1 = roomContextLIZLLL2.tl1()) != null && (value = interfaceC1162704ZyTl1.getValue()) != null) {
                jLongValue = value.longValue();
            }
            ChannelLinkUserInfo.LinkUserInfo linkUserInfo17 = channelLinkUserInfo.LIZJ;
            if (linkUserInfo17 == null || linkUserInfo17.getSilenceStatus() != 0) {
                z = false;
            }
            C1580910r8I.LJ(jLongValue, "panel", false, z);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(View itemView, InterfaceC1579180r5V chatChannel, InterfaceC1586400rH9 itemClickListener) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
            Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
            this.a = chatChannel;
            this.b = itemClickListener;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._30j_res_0x7f0ac28c);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3z5_res_0x7f0ac27a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.f = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3zv_res_0x7f0ac270);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.g = (ChannelRingView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3zz_res_0x7f0ac274);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.h = (ChannelRingView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._32t_res_0x7f0ac2e6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._326_res_0x7f0ac2f3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qg8);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lwd);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
            this.l = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.slw);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
            this.f6607m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.os6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
            this.n = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.right_btn);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
            this.o = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.onq);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
            this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_v_res_0x7f0a919c);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
            this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yfe);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
            this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yff);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
            this.s = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 655)));
        }
    }

    @Override // X.C0XF0
    public final void LJ(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // X.C0XF0
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        ItemViewHolder holder = (ItemViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ValueAnimator valueAnimator = holder.d;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
    }

    @Override // X.C0XF0
    public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, ChannelLinkUserInfo channelLinkUserInfo) {
        LJII((ItemViewHolder) viewHolder, channelLinkUserInfo);
    }

    public ChannelMemberListItemViewBinder(InterfaceC1579180r5V chatChannel, C1586100rGf itemClickListener) {
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.b = chatChannel;
        this.c = itemClickListener;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d26, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c);
    }

    public static void LJII(ItemViewHolder holder, ChannelLinkUserInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        User user = item.LIZ;
        ImageUtil.LJIIL(holder.f, user.getAvatarThumb());
        holder.i.setText(user.getNickName());
        if (item.LIZIZ.LIZ == ChannelLinkUserInfo.ChannelUserRole.Manager) {
            UtilityKotlinExtentionsKt.LJIL(holder.k);
        } else {
            UtilityKotlinExtentionsKt.LJIJI(holder.k);
        }
        UtilityKotlinExtentionsKt.LJIJI(holder.j);
        if (ItemViewHolder.h2(item)) {
            holder.l2(item);
            ItemViewHolder.j2(item, holder.c);
        } else {
            holder.k2(item);
        }
        LiveAccessibilityHelper.LIZ(holder.e, C1586350rH4.LIZLLL(item, holder.a));
        holder.c = item;
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        ItemViewHolder holder = (ItemViewHolder) viewHolder;
        ChannelLinkUserInfo item = (ChannelLinkUserInfo) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 0) {
            LJII(holder, item);
            return;
        }
        Object obj2 = payloads.get(payloads.size() - 1);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.os.Bundle");
        Iterator<String> it = ((BaseBundle) obj2).keySet().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), "payload_key_channel_user_item_user_info")) {
                holder.getClass();
                if (item.LIZIZ.LIZ == ChannelLinkUserInfo.ChannelUserRole.Manager) {
                    UtilityKotlinExtentionsKt.LJIL(holder.k);
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(holder.k);
                }
                UtilityKotlinExtentionsKt.LJIJI(holder.j);
                if (ItemViewHolder.h2(item)) {
                    holder.l2(item);
                    ItemViewHolder.j2(item, holder.c);
                } else {
                    holder.k2(item);
                }
                LiveAccessibilityHelper.LIZ(holder.e, C1586350rH4.LIZLLL(item, holder.a));
                holder.c = item;
            }
        }
    }
}
