package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.StoryPictureViewHolderMobFrequencySetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.StoryPicReadSendStatusController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.UploadReadSendStatusUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.WaitCollShootView;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomScrollTaskServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.ImPictureInlineResetExperiment;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLongCoverRatioExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressTextView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImChatFpsReportUseDropFrameExperiment;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Mab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C575300Mab extends BasicViewHolder<C0MKM> {
    public final int M4;
    public SmartImageView N4;
    public DmtTextView O4;
    public View P4;
    public View Q4;
    public ImageView R4;
    public CircleProgressTextView S4;
    public StoryPictureContent T4;
    public ViewOnAttachStateChangeListenerC579670Mhe U4;
    public C1703080uJL V4;
    public final AdapterController<Message> W4;
    public final AbstractC1714740uc9 X4;
    public final ChatRoomScrollTaskServiceLogic Y4;
    public TextView Z4;
    public View a5;
    public FrameLayout b5;
    public C0MZV c5;
    public WaitCollShootView d5;
    public boolean e5;
    public int f5;
    public UrlModel g5;
    public C0MZH h5;
    public LinearLayout i5;
    public SmartImageView j5;
    public DuxTextView k5;
    public C575360Mah l5;
    public C1752620vbF m5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0753 A[PHI: r4 r21
      0x0753: PHI (r4v3 com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel) = 
      (r4v2 com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel)
      (r4v11 com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel)
     binds: [B:311:0x074f, B:240:0x05b8] A[DONT_GENERATE, DONT_INLINE]
      0x0753: PHI (r21v1 boolean) = (r21v0 boolean), (r21v4 boolean) binds: [B:311:0x074f, B:240:0x05b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:386:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r38, int r39, java.util.List r40) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C575300Mab.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C1702090uHk O2() {
        return new C0MT1();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    public final void F4() {
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 156));
        }
    }

    public final void G4() {
        ViewGroup.LayoutParams layoutParams;
        TextView textView = this.Z4;
        if (textView != null && (layoutParams = textView.getLayoutParams()) != null) {
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                if (this.g2) {
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    layoutParams2.rightToRight = 0;
                    layoutParams2.leftToLeft = -1;
                } else {
                    ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams;
                    layoutParams3.leftToLeft = 0;
                    layoutParams3.rightToRight = -1;
                }
            }
        } else {
            layoutParams = null;
        }
        TextView textView2 = this.Z4;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams);
        }
    }

    public final void H4() {
        String inlinePic;
        IMLog.i("storyPictureVh, showInlinePicture");
        C575360Mah c575360Mah = this.l5;
        if (c575360Mah != null) {
            c575360Mah.LJIIJJI = SystemClock.elapsedRealtimeNanos();
        }
        SmartImageView smartImageView = this.N4;
        StoryPictureContent storyPictureContent = this.T4;
        if (storyPictureContent != null) {
            inlinePic = storyPictureContent.getInlinePic();
        } else {
            inlinePic = null;
        }
        C1752400vat.LJIIIIZZ(smartImageView, inlinePic, UGCMonitor.TYPE_PHOTO, this.h5);
        C575360Mah c575360Mah2 = this.l5;
        if (c575360Mah2 != null) {
            c575360Mah2.LJIIL = SystemClock.elapsedRealtimeNanos();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r3() {
        if (j3() == null) {
            if (this.S4 != null) {
                C1702090uHk c1702090uHkL3 = l3();
                Intrinsics.checkNotNull(c1702090uHkL3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.StorySendStatusManager");
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                this.U4 = C0MT1.LJI((C0MT1) c1702090uHkL3, itemView);
            }
            ViewOnAttachStateChangeListenerC579670Mhe viewOnAttachStateChangeListenerC579670Mhe = this.U4;
            if (viewOnAttachStateChangeListenerC579670Mhe != null) {
                viewOnAttachStateChangeListenerC579670Mhe.g = l3();
                return;
            }
            return;
        }
        InterfaceC1702120uHn interfaceC1702120uHnJ3 = j3();
        if (interfaceC1702120uHnJ3 == null) {
            return;
        }
        interfaceC1702120uHnJ3.LIZJ(this, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        super.unbind();
        ViewOnAttachStateChangeListenerC579670Mhe viewOnAttachStateChangeListenerC579670Mhe = this.U4;
        if (viewOnAttachStateChangeListenerC579670Mhe != null) {
            viewOnAttachStateChangeListenerC579670Mhe.LJ();
        }
        this.e5 = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismissTask onUnbind ");
        sb.append(this.m5);
        sb.append(' ');
        sb.append(this);
        IMLog.LIZIZ("storyPictureVh", StringBuilderCache.release(sb));
        ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic = this.Y4;
        if (chatRoomScrollTaskServiceLogic != null) {
            chatRoomScrollTaskServiceLogic.LJIIZILJ(this.m5);
        }
        this.m5 = null;
    }

    public final void E4() {
        SmartImageView smartImageView;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        SmartImageView smartImageView2 = this.N4;
        if (smartImageView2 != null && (hierarchy2 = smartImageView2.getHierarchy()) != null) {
            hierarchy2.reset();
        }
        if (ImPictureInlineResetExperiment.LIZ() && (smartImageView = this.N4) != null && (hierarchy = smartImageView.getHierarchy()) != null) {
            hierarchy.setPlaceholderImage(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040)));
        }
        this.e5 = true;
        ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic = this.Y4;
        if (chatRoomScrollTaskServiceLogic != null) {
            chatRoomScrollTaskServiceLogic.LJIIZILJ(this.m5);
        }
        this.m5 = null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        StoryPictureContent storyPictureContent;
        StoryPictureContent.MicroGameData microGameData;
        AbsSingleServiceCombineLogic absSingleServiceCombineLogic;
        super.onAttachedToWindow();
        if (this.C1 != null) {
            y4("chat_picture_share_show");
        }
        Context context = this.itemView.getContext();
        if (context != null && (absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) RipsDslKt.getRipsService(context, AbsSingleServiceCombineLogic.class, RipsScene.ChatRoom)) != null) {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            absSingleServiceCombineLogic.onStrangerViewHolderAttach(context2, Z2(), this.g2);
        }
        EventBusWrapper.register(this);
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) baseContent) != null && (microGameData = storyPictureContent.getMicroGameData()) != null) {
            if (Intrinsics.areEqual(microGameData.getAnchorType(), "2")) {
                new C1746160vQp(microGameData, "").report();
            }
            if (Intrinsics.areEqual(microGameData.getAnchorType(), ProfileManager.VERSION)) {
                B4("mp_show");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void s3() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        GradientDrawable gradientDrawable;
        Drawable background;
        C1703080uJL c1703080uJL;
        SmartImageView smartImageView;
        DmtTextView dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ImageView imageView;
        CircleProgressTextView circleProgressTextView;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        LinearLayout linearLayout;
        super.s3();
        Drawable drawableMutate = null;
        if (H2(R.id.content) != null) {
            View view2 = this.y;
            if (view2 != null) {
                smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tc8);
            } else {
                smartImageView = null;
            }
            this.N4 = smartImageView;
            View view3 = this.y;
            if (view3 != null) {
                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.p2r);
            } else {
                dmtTextView = null;
            }
            this.O4 = dmtTextView;
            View view4 = this.y;
            if (view4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.x66);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            this.P4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View view5 = this.y;
            if (view5 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.y_y_res_0x7f0aa49b);
            } else {
                imageView = null;
            }
            this.R4 = imageView;
            View view6 = this.y;
            if (view6 != null) {
                circleProgressTextView = (CircleProgressTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.u2_);
            } else {
                circleProgressTextView = null;
            }
            this.S4 = circleProgressTextView;
            View view7 = this.y;
            if (view7 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.qs__res_0x7f0a6f5d);
            } else {
                textView = null;
            }
            this.Z4 = textView;
            View view8 = this.y;
            if (view8 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.tck);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            this.a5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View view9 = this.y;
            if (view9 != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.content_layout);
            } else {
                frameLayout = null;
            }
            this.b5 = frameLayout;
            View view10 = this.y;
            if (view10 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.k_b);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
            }
            this.d5 = new WaitCollShootView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            u4(this.y);
            View view11 = this.y;
            if (view11 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.o9p);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
            }
            this.Q4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View view12 = this.y;
            if (view12 != null) {
                linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id.b8x);
            } else {
                linearLayout = null;
            }
            this.i5 = linearLayout;
        } else {
            this.S4 = (CircleProgressTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.u2_);
            this.N4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tc8);
            this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.p2r);
            View view13 = this.itemView;
            if (view13 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id.x66);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.P4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.R4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y_y_res_0x7f0aa49b);
            this.Z4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qs__res_0x7f0a6f5d);
            this.a5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tck);
            this.b5 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
            this.d5 = new WaitCollShootView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_b));
            u4(this.itemView);
            this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o9p);
            this.i5 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b8x);
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            view = contentViewContainer.LIZ;
        } else {
            view = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("图片,");
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(view, StringBuilderCache.release(sb));
        this.V4 = new C1703080uJL();
        DmtTextView dmtTextView2 = this.O4;
        if (dmtTextView2 != null) {
            dmtTextView2.setShadowLayer(8.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8f000000"));
        }
        if (this.x != null && (c1703080uJL = this.V4) != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            c1703080uJL.LIZJ(itemView);
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            LinearLayout linearLayout2 = this.i5;
            if (linearLayout2 != null && (background = linearLayout2.getBackground()) != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL()});
                LinearLayout linearLayout3 = this.i5;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(gradientDrawable);
                }
            }
        }
    }

    public void p4(View v) {
        List<Message> listEmptyList;
        Intrinsics.checkNotNullParameter(v, "v");
        Message messageZ2 = Z2();
        AdapterController<Message> adapterController = this.W4;
        if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        AbstractC1714740uc9 abstractC1714740uc9 = this.X4;
        SessionInfo sessionInfo = this.n4;
        boolean z = this.itemView.getContext() instanceof FragmentActivity;
        C1732430v4g.LJIIIIZZ(messageZ2, v, false, listEmptyList, abstractC1714740uc9, sessionInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C575300Mab(View itemView) throws Resources.NotFoundException {
        int dimensionPixelSize;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (ABIMExperienceOptPart1.LJFF()) {
            AhaUtil.Companion.getClass();
            dimensionPixelSize = C1865690yXc.LIZ(ABIMExperienceOptPart1.LJIIJJI());
        } else {
            dimensionPixelSize = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
        }
        this.M4 = dimensionPixelSize;
        this.X4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        this.f5 = -1;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.W4 = (AdapterController) InjectionViewModelKt.LIZIZ(context, "DelegateAdapter");
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        InjectionViewModelKt.LIZIZ(context2, "recycler_view");
        if (ImAbChatRoomScrollOptimizeV1.LIZIZ()) {
            Context context3 = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            this.Y4 = (ChatRoomScrollTaskServiceLogic) RipsDslKt.getRipsService(context3, ChatRoomScrollTaskServiceLogic.class, RipsScene.ChatRoom);
        }
    }

    public final void B4(String str) {
        String paramForSpecial;
        String id;
        StoryPictureContent storyPictureContent;
        StoryPictureContent.MicroGameData microGameData;
        BaseContent baseContent = this.C1;
        String title = null;
        if ((baseContent instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) baseContent) != null && (microGameData = storyPictureContent.getMicroGameData()) != null) {
            paramForSpecial = microGameData.getParamForSpecial();
            id = microGameData.getId();
            title = microGameData.getTitle();
        } else {
            paramForSpecial = null;
            id = null;
        }
        String microGameScene = PlatformAbility.LIZIZ.getShare().getMicroGameScene();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("_param_for_special", paramForSpecial);
        c1849320y7D.LJJIFFI("mp_id", id);
        c1849320y7D.LJJIFFI("mp_name", title);
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, microGameScene);
        c1849320y7D.LJJIFFI("launch_from", "chat");
        c1849320y7D.LJJIFFI("location", "screenshot_card_anchor");
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    public final void u4(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C0MZV c0mzv;
        View view2;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rma);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.c5 = new C0MZV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 646));
        }
        if (ABIMExperienceOptPart1.LJFF() && (c0mzv = this.c5) != null && (view2 = c0mzv.LIZ) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(ABIMExperienceOptPart1.LJIIIZ());
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL()});
            view2.setBackground(gradientDrawable);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        StoryPictureContent storyPictureContent;
        Long createTimestampLong;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (isWallpaperFinalSet() && LightCameraInteractiveHelper.LJII(Z2())) {
            View view = this.v;
            if (view != null) {
                C1707880uR5.LIZLLL(view);
            }
            View view2 = this.a5;
            if (view2 != null) {
                C1707880uR5.LJFF(view2);
                return;
            }
            return;
        }
        StoryPictureContent storyPictureContent2 = this.T4;
        if (storyPictureContent2 != null && storyPictureContent2.getType() == 2703) {
            View view3 = this.v;
            if (view3 != null) {
                C1707880uR5.LIZLLL(view3);
            }
            View view4 = this.a5;
            if (view4 == null) {
                return;
            }
            C1707880uR5.LIZLLL(view4);
            return;
        }
        C576290McC c576290McC = this.T1;
        if (c576290McC != null && c576290McC.LJIIIIZZ) {
            View view5 = this.v;
            if (view5 != null) {
                C1707880uR5.LIZLLL(view5);
            }
            View view6 = this.a5;
            if (view6 == null) {
                return;
            }
            C1707880uR5.LJFF(view6);
            return;
        }
        if (C0MZA.LIZ()) {
            BaseContent baseContent = this.C1;
            if ((baseContent instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) baseContent) != null && (createTimestampLong = storyPictureContent.getCreateTimestampLong()) != null && createTimestampLong.longValue() > 0) {
                View view7 = this.v;
                if (view7 != null) {
                    C1707880uR5.LIZLLL(view7);
                }
                View view8 = this.a5;
                if (view8 != null) {
                    C1707880uR5.LJFF(view8);
                }
                C1722330uoO.LJII(this.Z4, Boolean.valueOf(C1722330uoO.LIZ), null);
                return;
            }
        }
        if (w3()) {
            View view9 = this.v;
            if (view9 != null) {
                C1707880uR5.LIZLLL(view9);
            }
            View view10 = this.a5;
            if (view10 != null) {
                C1707880uR5.LJFF(view10);
            }
            C1722330uoO.LJII(this.Z4, Boolean.valueOf(C1722330uoO.LIZ), null);
            return;
        }
        View view11 = this.a5;
        if (view11 != null) {
            C1707880uR5.LIZLLL(view11);
        }
        super.n4(msg);
    }

    public final void y4(String eventName) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap map = new HashMap();
        if (x3(Z2())) {
            str = "group";
        } else {
            str = "private";
        }
        map.put("chat_type", str);
        map.put("group_owner_type", C1854550yFe.LJJII(this.n4));
        map.put("group_type", C1854550yFe.LJJIII(this.n4));
        map.put("server_message_id", String.valueOf(Z2().getMsgId()));
        map.put("conversation_id", Z2().getConversationId());
        map.put("relation_tag", String.valueOf(C575930Mbc.LIZ(this.n4)));
        if (this.g2) {
            str2 = "sender";
        } else {
            str2 = "receiver";
        }
        map.put("user_role", str2);
        if (C1709040uSx.LJI(Z2())) {
            str3 = "ai_clone";
        } else {
            BaseContent baseContent = this.C1;
            Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent");
            if (((StoryPictureContent) baseContent).getFromGallery() == 1) {
                str3 = "upload";
            } else {
                str3 = "shoot";
            }
        }
        map.put("picture_source", str3);
        map.put("from_user_id", C1709040uSx.LIZ(Z2()));
        if (C1709040uSx.LJII(Z2())) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        map.put("is_from_group_ai", str4);
        C1866710yZG.LJFF(eventName, map);
    }

    public final void o4(boolean z) {
        long jLongValue;
        String string;
        ViewGroup.LayoutParams layoutParams;
        StoryPictureContent storyPictureContent;
        Long createTimestampLong;
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) baseContent) != null && (createTimestampLong = storyPictureContent.getCreateTimestampLong()) != null) {
            jLongValue = createTimestampLong.longValue();
        } else {
            jLongValue = -1;
        }
        int iLJII = 0;
        if (LightCameraInteractiveHelper.LJII(Z2())) {
            TextView textView = this.Z4;
            if (textView != null) {
                textView.setVisibility(0);
            }
            G4();
            if (z) {
                TextView textView2 = this.Z4;
                if (textView2 != null) {
                    textView2.setText(C0FEA.LIZ(R.string.__res_0x7f11439b));
                }
            } else {
                TextView textView3 = this.Z4;
                if (textView3 != null) {
                    textView3.setText(C0FEA.LIZ(R.string.__res_0x7f11439a));
                }
            }
            iLJII = DuxUnitExtensionKt.LJII(4.0f);
            m4(this.Z4, null);
        } else if (C0MZA.LIZ() && jLongValue > 0) {
            TextView textView4 = this.Z4;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            G4();
            TextView textView5 = this.Z4;
            if (textView5 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0FEA.LIZ(R.string.__res_0x7f11443b));
                sb.append(C0FEA.LIZIZ(R.string.__res_0x7f114d31, TimeUtils.getOnlyYear(jLongValue * 1000)));
                textView5.setText(StringBuilderCache.release(sb));
            }
            iLJII = DuxUnitExtensionKt.LJII(4.0f);
            m4(this.Z4, null);
        } else if (w3()) {
            TextView textView6 = this.Z4;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
            G4();
            TextView textView7 = this.Z4;
            if (textView7 != null) {
                if (z) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    string = platformAbility.getBrand().getString(R.string.__res_0x7f114847, platformAbility.getBrand().getDefaultMapForMoment());
                } else {
                    PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                    string = platformAbility2.getBrand().getString(R.string.__res_0x7f114848, platformAbility2.getBrand().getDefaultMapForMoment());
                }
                textView7.setText(string);
            }
            iLJII = DuxUnitExtensionKt.LJII(4.0f);
            m4(this.Z4, null);
        } else {
            TextView textView8 = this.Z4;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
        }
        FrameLayout frameLayout = this.b5;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null && (layoutParams instanceof ConstraintLayout.LayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iLJII;
            FrameLayout frameLayout2 = this.b5;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC1702310uI6
    public final InterfaceC2170908Vs C(Message message, C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new StoryPicReadSendStatusController(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.C0MT0
    public final C0MYI LLJ(BasicViewHolder<?> vh, C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new UploadReadSendStatusUI(vh, stateContext);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(baseContent, this, context) { // from class: X.0MKU
            public final /* synthetic */ BaseContent LJIIJ;
            public final /* synthetic */ C575300Mab LJIIJJI;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIIIZZ(View v) {
                StoryPictureContent storyPictureContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIJ;
                if ((baseContent2 instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) baseContent2) != null) {
                    storyPictureContent.getPicturePath(this.LJIIIZ);
                }
                Context context2 = this.LJIIJJI.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Activity activityLJIJI = IMExtKt.LJIJI(context2);
                if (activityLJIJI != null) {
                    PlatformAbility.LIZIZ.getAvTools().LJIJJ(activityLJIJI, this.LJIIJJI.Z2(), this.LJIIJ);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this.LJIIIZ, baseContent);
                this.LJIIJ = baseContent;
                this.LJIIJJI = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void r4(View view, boolean z) {
        String strLIZ = C0MZW.LIZ(this.C1, z);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1738940vFB.LIZ.LIZ(strLIZ, context, Z2(), this.n4, this.T4, null, "sticker_shoot");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1709500uTh P3(final com.bytedance.im.core.model.Message r9, final com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r10) {
        /*
            r8 = this;
            java.lang.String r0 = "message"
            r2 = r9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r4 = 1
            boolean r0 = X.C574620MYv.LIZJ(r2, r4)
            r5 = r8
            if (r0 == 0) goto L2f
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJLL(r2)
            if (r0 != 0) goto L2f
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r1 = r5.T4
            com.bytedance.im.core.model.Message r0 = r5.Z2()
            boolean r0 = X.C580980Mjl.LIZ(r0, r1)
            if (r0 == 0) goto L2f
        L20:
            android.view.View r0 = r5.itemView
            android.content.Context r6 = r0.getContext()
            boolean r7 = r5.u2
            X.0MSw r1 = new X.0MSw
            r3 = r10
            r1.<init>(r3, r4, r5, r6, r7)
            return r1
        L2f:
            r4 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C575300Mab.P3(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):X.0uTh");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.base.model.UrlModel q4(com.bytedance.im.core.model.Message r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = r3.C1
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil.LJIIIIZZ(r0)
            r2 = 1
            if (r0 == 0) goto L32
            android.util.LruCache<java.lang.String, java.lang.String> r0 = X.C0MGX.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r1 = r3.T4
            r0 = 0
            java.lang.String r1 = X.C0MGX.LIZLLL(r1, r4, r0)
        L14:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1.LIZJ()
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r0 = r3.T4
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getUrl(r5, r2)
        L22:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = X.C0MGX.LJ(r0, r1)
            return r0
        L27:
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r0 = r3.T4
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getUrl(r5)
            goto L22
        L30:
            r0 = 0
            goto L22
        L32:
            android.util.LruCache<java.lang.String, java.lang.String> r0 = X.C0MGX.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r0 = r3.T4
            java.lang.String r1 = X.C0MGX.LIZLLL(r0, r4, r2)
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C575300Mab.q4(com.bytedance.im.core.model.Message, java.lang.String):com.ss.android.ugc.aweme.base.model.UrlModel");
    }

    public final void v4(final FrescoLoadParams frescoLoadParams, String str) {
        String str2;
        if (C1752400vat.LJII(frescoLoadParams)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("storyPictureVh, loadFrescoWithInlineIfNeed ");
            sb.append(C405980FpB.LIZ(frescoLoadParams.LIZJ));
            IMLog.i(StringBuilderCache.release(sb));
            C575350Mag.LIZIZ(this.l5, "inline_cache");
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        if (str != null && StringsKt__StringsJVMKt.endsWith(str, LiveAudienceAvatarConfig.V1, true)) {
            C575350Mag.LIZIZ(this.l5, "local");
        } else {
            C575360Mah c575360Mah = this.l5;
            if (str == null) {
                str2 = "inline";
            } else {
                str2 = "inline_local";
            }
            C575350Mag.LIZIZ(c575360Mah, str2);
            H4();
            frescoLoadParams.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0vb2
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                    final AnimatedDrawable2 animatedDrawable2;
                    GenericDraweeHierarchy hierarchy;
                    final ImageInfo imageInfo = (ImageInfo) obj;
                    SmartImageView smartImageView = this.LIZ.N4;
                    if (smartImageView != null && (hierarchy = smartImageView.getHierarchy()) != null) {
                        hierarchy.setPlaceholderImage(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.itemView.getContext(), R.color.__res_0x7f060040)));
                    }
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        if (ImChatFpsReportUseDropFrameExperiment.LIZ()) {
                            final FrescoLoadParams frescoLoadParams2 = frescoLoadParams;
                            animatedDrawable2.setDrawListener(new InterfaceC1891030zCU() { // from class: X.0vb8
                                @Override // X.InterfaceC1891030zCU
                                public final void LIZ(boolean z, long j, long j2, long j3) {
                                    List<Long> list = ImDropMonitor.LIZ;
                                    long j4 = 1000;
                                    ImDropMonitor.LIZIZ(ActionType.ANIMATION_DRAW, j * j4 * j4, j4 * j2 * j4, new ALambdaS311S0300000_37(frescoLoadParams2, animatedDrawable2, imageInfo, 33));
                                }
                            });
                        }
                        if (ImAbChatRoomScrollOptimizeV1.LIZIZ()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("dismissTask onSet2 ");
                            sb2.append(this.LIZ.m5);
                            IMLog.i("storyPictureVh", StringBuilderCache.release(sb2));
                            C575300Mab c575300Mab = this.LIZ;
                            ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic = c575300Mab.Y4;
                            if (chatRoomScrollTaskServiceLogic != null) {
                                chatRoomScrollTaskServiceLogic.LJIIZILJ(c575300Mab.m5);
                            }
                            this.LIZ.m5 = C1752610vbE.LIZ(animatedDrawable2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("commit onSet2 ");
                            sb3.append(this.LIZ.m5);
                            sb3.append(' ');
                            sb3.append(this);
                            IMLog.i("storyPictureVh", StringBuilderCache.release(sb3));
                            C575300Mab c575300Mab2 = this.LIZ;
                            ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic2 = c575300Mab2.Y4;
                            if (chatRoomScrollTaskServiceLogic2 != null) {
                                chatRoomScrollTaskServiceLogic2.LJIILLIIL(c575300Mab2.m5);
                            }
                        }
                    }
                }
            });
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("storyPictureVh, loadFrescoWithInlineIfNeed2 ");
        sb2.append(C405980FpB.LIZ(frescoLoadParams.LIZJ));
        IMLog.i(StringBuilderCache.release(sb2));
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    @Override // X.AbstractC577610MeK
    public final void j2(InterfaceC1702790uIs item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.j2(item, i, payloads);
        o4(true);
    }

    public final String s4(Message message, boolean z, boolean z2) {
        String str;
        String str2;
        StoryPictureContent storyPictureContent = this.T4;
        boolean z3 = false;
        if (storyPictureContent != null && storyPictureContent.getType() == 2703) {
            z3 = true;
        }
        StringBuilder sb = new StringBuilder(message.getUuid());
        if (z2) {
            str = "_hasLocal=1";
        } else {
            str = "_hasLocal=0";
        }
        sb.append(str);
        if (z3) {
            if (z) {
                str2 = "_originGif=1";
            } else {
                str2 = "_originGif=0";
            }
            sb.append(str2);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void C4(boolean z, boolean z2, boolean z3) {
        if (((Number) StoryPictureViewHolderMobFrequencySetting.LIZ.getValue()).intValue() > 0 && System.currentTimeMillis() % ((Number) r1.getValue()).intValue() == 0) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJI(Boolean.valueOf(z), "is_reused");
            c1849320y7D.LJI(Boolean.valueOf(z2), "is_skipped");
            c1849320y7D.LJI(Boolean.valueOf(z3), "is_reset");
            c1849320y7D.LJIL(this.f5, "reused_count");
            C1866710yZG.LJFF("story_picture_view_holder_reuse_info", c1849320y7D.builder());
        }
    }

    @Override // X.AbstractC577610MeK
    public final void i2(InterfaceC1702790uIs item, int i, List payloads) {
        AbsSingleServiceCombineLogic absSingleServiceCombineLogic;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.i2(item, i, payloads);
        Context context = this.itemView.getContext();
        if (context != null && (absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) RipsDslKt.getRipsService(context, AbsSingleServiceCombineLogic.class, RipsScene.ChatRoom)) != null) {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Boolean boolShowReportWarningIfShould = absSingleServiceCombineLogic.showReportWarningIfShould(context2, Z2(), null);
            if (boolShowReportWarningIfShould != null && boolShowReportWarningIfShould.booleanValue() && !CommonExtKt.LJJJLL(Z2())) {
                Q3();
            }
        }
        o4(false);
    }

    public final void w4(final Message message, final StoryPictureContent storyPictureContent, final EncryptUrlModel encryptUrlModel, boolean z, final String str, final boolean z2, final String str2, Drawable drawable, Drawable drawable2, boolean z3) {
        String str3;
        C1746200vQt c1746200vQt;
        Bitmap.Config config;
        boolean z4;
        ScalingUtils.ScaleType scaleType;
        List<C1746200vQt> listLJIIJJI;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        IMLog.i("storyPictureVh, loadPicture");
        if (!z) {
            IMLog.i("storyPictureVh, loadPicture1");
            if (encryptUrlModel == null) {
                IMLog.i("storyPictureVh, loadPicture2");
                IMLog.LIZJ("encryptUrlModel null");
                E4();
                return;
            } else {
                H4();
                C575360Mah c575360Mah = this.l5;
                if (c575360Mah != null) {
                    c575360Mah.LJFF = true;
                }
                encryptUrlModel.fetchUrlList(str, new InterfaceC558320LoJ() { // from class: X.0Mad
                    @Override // X.InterfaceC558320LoJ
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Failed fetching url_list! oid = ");
                        sb.append(encryptUrlModel.getOid());
                        sb.append(", size: ");
                        sb.append(str);
                        IMLog.LIZJ(StringBuilderCache.release(sb));
                        IMLog.i("storyPictureVh, loadPicture5");
                        final C575300Mab c575300Mab = this;
                        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0Maj
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c575300Mab.E4();
                            }
                        });
                    }

                    @Override // X.InterfaceC558320LoJ
                    public final void LIZ(C408980Fu1 result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        IMLog.i("storyPictureVh, loadPicture3");
                        StoryPictureContent storyPictureContent2 = storyPictureContent;
                        if (storyPictureContent2 == null) {
                            IMLog.i("storyPictureVh, loadPicture4");
                            IMLog.LIZJ("content null");
                            this.E4();
                        } else {
                            this.w4(message, storyPictureContent2, encryptUrlModel, true, str, z2, str2, null, null, true);
                            message.updateContent(storyPictureContent);
                            Message message2 = message;
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            C1736770vBg.LJJIFFI(message2, UpdateMessageParam.LJIIJ);
                        }
                    }
                });
                IMLog.i("storyPictureVh, loadPicture6");
                return;
            }
        }
        C575350Mag.LIZJ(this.l5, str);
        SmartImageView smartImageView = this.N4;
        if (smartImageView != null && (hierarchy2 = smartImageView.getHierarchy()) != null) {
            hierarchy2.setOverlayImage(drawable);
        }
        SmartImageView smartImageView2 = this.N4;
        if (smartImageView2 != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
            hierarchy.setProgressBarImage(drawable2);
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.N4);
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setUrlModel(q4(message, str));
        this.g5 = frescoLoadParams.LIZJ;
        if (this.g2) {
            str3 = "IMPictureSend";
        } else {
            str3 = "IMPictureRecv";
        }
        frescoLoadParams.setCallerId(str3);
        C577040MdP c577040MdP = (C577040MdP) this.v2;
        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
        } else {
            c1746200vQt = null;
        }
        if (storyPictureContent != null && !ImLongCoverRatioExperiment.LIZ(storyPictureContent.getWidth(), storyPictureContent.getHeight())) {
            C575410Mam.LIZ(this.N4, frescoLoadParams, c1746200vQt);
        }
        String str4 = LongPictureLoadUtil.LIZ;
        if (LongPictureLoadUtil.LJIIIZ(storyPictureContent)) {
            C0MZH c0mzh = this.h5;
            if (c0mzh == null || (scaleType = c0mzh.LIZLLL) == null) {
                if (LongPictureLoadUtil.LJIIIIZZ(storyPictureContent)) {
                    scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                } else {
                    scaleType = ScalingUtils.ScaleType.FOCUS_CROP;
                }
            }
            frescoLoadParams.LJJIJIIJIL = scaleType;
            frescoLoadParams.LJII = 10240.0f;
            C575410Mam.LIZ(this.N4, frescoLoadParams, c1746200vQt);
        }
        if (z2) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        frescoLoadParams.setConfig(config);
        if (z2 && !ImAbChatRoomScrollOptimizeV1.LIZIZ()) {
            z4 = true;
        } else {
            z4 = false;
        }
        frescoLoadParams.setAutoPlayAnimations(z4);
        frescoLoadParams.setFrescoDisplayListener(new C1752480vb1(this, message, z2));
        frescoLoadParams.LJIIL = new InterfaceC1893170zFw() { // from class: X.0Mae
            @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
            }

            @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, com.bytedance.lighten.core.ImageInfo imageInfo) {
            }

            @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
            }

            @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
            }

            @Override // X.InterfaceC1893170zFw, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, com.bytedance.lighten.core.ImageInfo imageInfo, Animatable animatable) {
                C575300Mab c575300Mab = this.LIZIZ;
                View view2 = c575300Mab.itemView;
                Message message2 = message;
                view2.setTag(c575300Mab.s4(message2, z2, C0MGX.LJI(message2, null, false, 6)));
            }
        };
        if (!TextUtils.isEmpty(str2)) {
            IMLog.i("storyPictureVh, loadPicture7");
            frescoLoadParams.setLowUrl(str2);
            if (!z3 && c1746200vQt != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("storyPictureVh, loadPicture8, ");
                sb.append(C405980FpB.LIZ(c1746200vQt.LIZ));
                IMLog.i(StringBuilderCache.release(sb));
                C575350Mag.LIZIZ(this.l5, "lowUrl_preload");
                ImFrescoHelper.LJIIIZ(c1746200vQt, this.N4, frescoLoadParams, null, null, false);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("storyPictureVh, loadPicture9, ");
            sb2.append(C405980FpB.LIZ(frescoLoadParams.LIZJ));
            sb2.append('}');
            IMLog.i(StringBuilderCache.release(sb2));
            C575350Mag.LIZIZ(this.l5, "lowUrl");
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        IMLog.i("storyPictureVh, loadPicture10");
        LruCache<String, String> lruCache = C0MGX.LIZ;
        String strLIZLLL = C0MGX.LIZLLL(storyPictureContent, message, true);
        String strLIZ = C0MGX.LIZ(strLIZLLL);
        if (!TextUtils.isEmpty(strLIZ)) {
            frescoLoadParams.setLowUrl(strLIZ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("storyPictureVh, loadPicture11 param.lowWidth ");
            sb3.append(frescoLoadParams.LJIILL);
            sb3.append(" param.lowHeight ");
            sb3.append(frescoLoadParams.LJIILLIIL);
            IMLog.i(StringBuilderCache.release(sb3));
            MediaHelper.INSTANCE.getClass();
            if (MediaHelper.LIZIZ > 0 && MediaHelper.LIZJ > 0) {
                frescoLoadParams.LJIILL = MediaHelper.LIZIZ;
                frescoLoadParams.LJIILLIIL = MediaHelper.LIZJ;
            }
            IMLog.i("storyPictureVh, loadPicture11");
            v4(frescoLoadParams, strLIZLLL);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("storyPictureVh, loadPicture14 param.lowWidth ");
        sb4.append(frescoLoadParams.LJIILL);
        sb4.append(" param.lowHeight ");
        sb4.append(frescoLoadParams.LJIILLIIL);
        IMLog.i(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("storyPictureVh, loadPicture14 lastWidth ");
        MediaHelper.INSTANCE.getClass();
        sb5.append(MediaHelper.LIZIZ);
        sb5.append(" lastHeight ");
        sb5.append(MediaHelper.LIZJ);
        IMLog.i(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("storyPictureVh, loadPicture14 param.width ");
        sb6.append(frescoLoadParams.LJFF);
        sb6.append(" height ");
        sb6.append(frescoLoadParams.LJI);
        IMLog.i(StringBuilderCache.release(sb6));
        IMLog.i("storyPictureVh, loadPicture14");
        v4(frescoLoadParams, null);
    }
}
