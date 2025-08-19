package X;

import Y.ACListenerS71S0100000_34;
import Y.AObjectS171S0100000_34;
import Y.AObjectS513S0100000_34;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.ABImAwemeReplyEmojiExp;
import com.ss.android.ugc.aweme.im.abtest.IMAwemeShareCardCancelAvatarClickExp;
import com.ss.android.ugc.aweme.im.abtest.IMAwemeShareCardWithAuthorInfo;
import com.ss.android.ugc.aweme.im.abtest.IMCarLiveCardSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.pineapple.PineappleVideoRedPacketViewModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.share.ShareAwemeConfig;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupReplyAndCommentServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.im.sdk.view.RecyclerViewGradualItemLayout;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeReplyEmojiListViewModel;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732540v4r extends BasicViewHolder<C0MYF> implements Observer<Long> {
    public final int M4;
    public final int N4;
    public String O4;
    public FrameLayout P4;
    public View Q4;
    public RemoteImageView R4;
    public TextView S4;
    public TextView T4;
    public SmartImageView U4;
    public RelativeLayout V4;
    public ImageView W4;
    public KeepSurfaceTextureView X4;
    public View Y4;
    public View Z4;
    public FrameLayout a5;
    public DuxTextView b5;
    public C1733070v5i c5;
    public C1702860uIz d5;
    public RemoteImageView e5;
    public ShareAwemeContent f5;
    public ViewGroup g5;
    public final C1732590v4w h5;
    public final ShareAwemeConfig i5;
    public boolean j5;
    public FrameLayout k5;
    public InterfaceC1732730v5A l5;
    public C1732510v4o m5;
    public C1732550v4s n5;
    public C0MYF o5;
    public View p5;
    public String q5;
    public final SessionInfo r5;
    public final AbstractC1714740uc9 s5;
    public final AdapterController<Message> t5;
    public final GroupReplyAndCommentServiceLogic u5;
    public final AObjectS171S0100000_34 v5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:42|(6:50|(1:52)|53|503|56|59)|54|53|503|56|59) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01b8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01b9, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sha.sha74", "bicovim", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0828  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r28, int r29, java.util.List r30) {
        /*
            Method dump skipped, instructions count: 2816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1732540v4r.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final ContentViewContainer N2() {
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rl5);
        Intrinsics.checkNotNullParameter(view, "view");
        return new ContentViewContainer(view);
    }

    public final boolean r4() {
        if (this.H1 == null || C1729600v07.LJJIII(this.v1)) {
            return false;
        }
        Set<Long> set = C1707000uPf.LIZ;
        if (!C1707000uPf.LIZIZ(this.v1, this.f5, this.u2)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        super.unbind();
        if (ABImAwemeReplyEmojiExp.LIZJ()) {
            C1708670uSM c1708670uSM = (C1708670uSM) this.z4.getValue();
            AwemeReplyEmojiListViewModel awemeReplyEmojiListViewModel = c1708670uSM.a;
            awemeReplyEmojiListViewModel.getClass();
            awemeReplyEmojiListViewModel.bl1().removeObserver(c1708670uSM);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        String itemId;
        ShareAwemeContent shareAwemeContent;
        super.onDetachedFromWindow();
        C575930Mbc.LJFF(this.r5, this.itemView, this.v5);
        PineappleVideoRedPacketViewModel pineappleVideoRedPacketViewModelLIZ = C1729060uzF.LIZ(this.itemView.getContext());
        if (pineappleVideoRedPacketViewModelLIZ != null) {
            ((HashSet) pineappleVideoRedPacketViewModelLIZ.c.getValue()).remove(this);
            C0MYF c0myf = this.o5;
            if (c0myf == null || (shareAwemeContent = (ShareAwemeContent) c0myf.LIZIZ) == null || (itemId = shareAwemeContent.getItemId()) == null) {
                itemId = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDetachFromWindow: ");
            sb.append(itemId);
            IMLog.LIZ(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        C1732780v5F c1732780v5F;
        int conversationType;
        String conversationId;
        ShareAwemeContent shareAwemeContent;
        String itemId;
        C1732780v5F c1732780v5F2;
        C1732780v5F c1732780v5F3;
        super.onAttachedToWindow();
        this.j5 = false;
        C575930Mbc.LJ(this.r5, this.itemView, this.v5, new AObjectS513S0100000_34(this, 1));
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1849290y7A shopping = platformAbility.getShopping();
        ShareAwemeContent shareAwemeContent2 = this.f5;
        C1732550v4s c1732550v4s = this.n5;
        if (c1732550v4s != null) {
            c1732780v5F = c1732550v4s.LJII;
        } else {
            c1732780v5F = null;
        }
        String str = "";
        String strLIZIZ = C1732760v5D.LIZIZ(shareAwemeContent2, c1732780v5F, this.v1, "");
        platformAbility.getShopping().LJIJJ();
        Message message = this.v1;
        if (message != null) {
            conversationType = message.getConversationType();
        } else {
            conversationType = IMEnum.ConversationType.SINGLE_CHAT;
        }
        Message message2 = this.v1;
        if (message2 == null) {
            conversationId = "";
        } else {
            conversationId = message2.getConversationId();
        }
        shopping.LJJIIZ(conversationType, strLIZIZ, UGCMonitor.TYPE_VIDEO, conversationId);
        C1732550v4s c1732550v4s2 = this.n5;
        if (c1732550v4s2 != null && c1732550v4s2.LJIIL == 3 && (c1732780v5F2 = c1732550v4s2.LJII) != null && c1732780v5F2.getVisibility() == 0 && (c1732780v5F3 = this.n5.LJII) != null) {
            platformAbility.getShopping().LJIJJLI("product_entrance_show", c1732780v5F3.j, c1732780v5F3.k);
        }
        PineappleVideoRedPacketViewModel pineappleVideoRedPacketViewModelLIZ = C1729060uzF.LIZ(this.itemView.getContext());
        if (pineappleVideoRedPacketViewModelLIZ != null) {
            C0MYF c0myf = this.o5;
            if (c0myf != null && (shareAwemeContent = (ShareAwemeContent) c0myf.LIZIZ) != null && (itemId = shareAwemeContent.getItemId()) != null) {
                str = itemId;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAttachToWindow: ");
            sb.append(str);
            IMLog.LIZ(StringBuilderCache.release(sb));
            if (str.length() != 0) {
                ((HashSet) pineappleVideoRedPacketViewModelLIZ.c.getValue()).add(this);
            }
        }
        if (!C391090FEy.LIZ(this.v1, "sdk_share_card_show")) {
            w4("sdk_share_card_show");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() throws Throwable {
        super.s3();
        this.P4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rl5);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_container);
        this.a5 = frameLayout;
        if (frameLayout != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.itemView.getContext()), R.layout.__res_0x7f0d19ad, this.a5, false);
            FrameLayout frameLayout2 = this.a5;
            if (frameLayout2 != null) {
                frameLayout2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        }
        View view = this.y;
        if (view != null) {
            s4(view);
            u4(this.y);
        } else {
            s4(this.itemView);
            u4(this.itemView);
        }
        KeepSurfaceTextureView keepSurfaceTextureView = this.X4;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setSurfaceTextureListener(new C0M17() { // from class: X.0v56
                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                    this.a.getClass();
                }
            });
        }
        if (IMAwemeShareCardWithAuthorInfo.LIZ()) {
            if (this.R4 != null && !((Boolean) IMAwemeShareCardCancelAvatarClickExp.LIZ.getValue()).booleanValue()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.R4, new ACListenerS71S0100000_34(this, 27));
            }
        } else {
            View view2 = this.Q4;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS71S0100000_34(this, 28));
            }
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS71S0100000_34(this, 29));
            if (!IMAwemeShareCardWithAuthorInfo.LIZ()) {
                this.V1.LJIIJ(this.R4, this.S4);
            }
            this.V1.LJIIL(contentViewContainer);
        }
    }

    public final void v4() {
        ShareAwemeContent.PoiTrackParams poiTrackParams;
        String str;
        String str2;
        boolean z;
        String strValueOf = String.valueOf(this.v1.getSender());
        this.j5 = true;
        ShareAwemeContent shareAwemeContent = this.f5;
        String itemId = null;
        if (shareAwemeContent != null) {
            poiTrackParams = shareAwemeContent.getPoiTrackParams();
        } else {
            poiTrackParams = null;
        }
        HashMap map = new HashMap();
        o4(map);
        if (C1709040uSx.LJI(this.v1)) {
            str = "ai_clone";
        } else {
            str = "share_video";
        }
        if (x3(this.v1)) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        String strValueOf2 = String.valueOf(0);
        String conversationId = this.v1.getConversationId();
        boolean z2 = this.g2;
        String str3 = this.q5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.v1.getMsgId());
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        ShareAwemeContent shareAwemeContent2 = this.f5;
        if (shareAwemeContent2 != null) {
            itemId = shareAwemeContent2.getItemId();
        }
        SessionInfo sessionInfo = this.r5;
        boolean zBooleanValue = this.v1.isGraphicOrVideoSync().booleanValue();
        String strLIZIZ = C575930Mbc.LIZIZ(this.v1);
        ShareAwemeContent shareAwemeContent3 = this.f5;
        if ((shareAwemeContent3 == null || !shareAwemeContent3.isStory()) && !this.v1.isStoryWork().booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        C1750010vX2.LIZ(new C1750020vX3("chat_video_share_show", str2, strValueOf2, conversationId, str, z2, str3, strRelease, false, itemId, strValueOf, sessionInfo, poiTrackParams, false, "0", zBooleanValue, strLIZIZ, z, C575930Mbc.LIZ(this.r5), Boolean.valueOf(C575930Mbc.LIZLLL(this.v1)), map, false, C1732790v5G.LIZJ(this.v1), C1709040uSx.LJIILL(this.v1)));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message message) {
        j4(message);
        if (isWallpaperFinalSet()) {
            C0MZ8 c0mz8 = this.V1;
            ContentViewContainer contentViewContainer = this.x;
            c0mz8.getClass();
            C0MZ8.LJIILIIL(contentViewContainer);
            FrameLayout frameLayout = this.P4;
            if (frameLayout != null) {
                frameLayout.setBackgroundResource(R.drawable.im_bg_msg_card_wallpaper_mask);
                return;
            }
            return;
        }
        this.V1.LJIIL(this.x);
        FrameLayout frameLayout2 = this.P4;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.setBackgroundResource(0);
    }

    public final void o4(Map<String, String> map) {
        Object obj;
        boolean zIsAwemeMention = this.f5.isAwemeMention();
        String str = ProfileManager.VERSION;
        if (zIsAwemeMention) {
            ((HashMap) map).put("is_publish_with_mention", ProfileManager.VERSION);
        }
        if (!C1709040uSx.LJII(this.v1)) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        HashMap map2 = (HashMap) map;
        map2.put("is_from_group_ai", obj);
        map2.put("from_user_id", C1709040uSx.LIZ(this.v1));
        map2.put("aweme_type", String.valueOf(this.f5.getAwemeType()));
        if (PlatformAbility.LIZIZ.getShare().isMarkTimeShareReceiverEnable()) {
            if (this.f5.getShareWithTime() <= 0) {
                str = "0";
            }
            map2.put("share_with_timestamp", str);
            map2.put("percent_duration", String.valueOf(this.f5.getShareWithTime() * 1000));
            map2.put("enter_from", "chat");
            map2.put(PushMessageHelper.MESSAGE_TYPE, "share_video");
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String conversationId;
        Map<String, String> localExt;
        if (this.v1.getCreatedAt() >= ((Long) obj).longValue() && !ProfileManager.VERSION.equals(this.v1.getLocalExt().get("l:aweme_reply_and_comment_emoji_is_clicked")) && r4()) {
            ViewGroup viewGroup = this.g5;
            Message message = this.v1;
            C1732590v4w awemeReplyAndCommentManager = this.h5;
            Intrinsics.checkNotNullParameter(awemeReplyAndCommentManager, "awemeReplyAndCommentManager");
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                if (message == null || (conversationId = message.getConversationId()) == null) {
                    conversationId = "";
                }
                C552970Lfg.LIZIZ(message, conversationId);
                if (message != null && (localExt = message.getLocalExt()) != null) {
                    localExt.put("l:aweme_reply_and_comment_emoji_list_is_show", ProfileManager.VERSION);
                }
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
                return;
            }
            return;
        }
        C552970Lfg.LIZ(this.g5, this.v1, null);
    }

    public final void s4(View view) {
        Drawable background;
        this.Y4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.crj);
        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pfz);
        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e3o);
        this.S4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4__res_0x7f0a254e);
        this.T4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e51);
        View view2 = this.Y4;
        if (view2 != null && (background = view2.getBackground()) != null) {
            background.setAutoMirrored(true);
        }
    }

    public final void t4(View view) {
        this.b5 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._19s_res_0x7f0ab75f);
        if (this.f5.getLongVideoInfo() == null) {
            DuxTextView duxTextView = this.b5;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            C1733070v5i c1733070v5i = this.c5;
            if (c1733070v5i != null) {
                c1733070v5i.setVisibility(8);
                return;
            }
            return;
        }
        String labelText = this.f5.getLongVideoInfo().getLabelText();
        if (this.b5 != null) {
            if (!TextUtils.equals(labelText, "正片") && !TextUtils.equals(labelText, "")) {
                this.b5.setVisibility(0);
                if (this.f5.getLongVideoInfo().label != 2 && this.f5.getLongVideoInfo().label != 3) {
                    this.b5.setBackgroundResource(R.drawable.im_bg_badge_radius_2);
                    this.b5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.ConstTextInverse));
                } else {
                    this.b5.setBackgroundResource(R.drawable.im_bg_share_long_video_label_pay);
                    this.b5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f0610de));
                }
                this.b5.setText(labelText);
            } else {
                this.b5.setVisibility(8);
            }
        }
        if (this.c5 == null) {
            this.c5 = new C1733070v5i((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lcj));
        }
        C1733070v5i c1733070v5i2 = this.c5;
        if (c1733070v5i2 != null) {
            c1733070v5i2.setVisibility(0);
            C1733070v5i c1733070v5i3 = this.c5;
            Z2();
            c1733070v5i3.LIZJ(this.f5.getLongVideoInfo());
        }
    }

    public final void u4(View view) throws Resources.NotFoundException {
        SmartImageView smartImageView;
        this.U4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e33);
        KeepSurfaceTextureView keepSurfaceTextureView = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4f__res_0x7f0ac5a7);
        this.X4 = keepSurfaceTextureView;
        C1749930vWu.LJFF(ZoomUtils.LJ(view.getContext(), 8.0d), keepSurfaceTextureView);
        this.W4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.na__res_0x7f0a59ae);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2mq_res_0x7f0aba0d);
        this.e5 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.th__res_0x7f0a806b);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4oo_res_0x7f0ac6f7);
        this.k5 = frameLayout;
        if (frameLayout != null) {
            this.l5 = PlatformAbility.LIZIZ.getHotspotFeed().LIZ(this.k5);
        }
        this.Z4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e5d);
        AnimationUtils.loadAnimation(view.getContext(), R.anim.__res_0x7f0101bd);
        C1732510v4o c1732510v4o = new C1732510v4o();
        this.m5 = c1732510v4o;
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            C1732510v4o.LJ(c1732510v4o, view, contentViewContainer);
        }
        C1732550v4s c1732550v4s = new C1732550v4s();
        this.n5 = c1732550v4s;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rl5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RecyclerViewGradualItemLayout) {
            c1732550v4s.LIZIZ = (RecyclerViewGradualItemLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_layout);
            c1732550v4s.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            RelativeLayout relativeLayout = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.e33);
            } else {
                smartImageView = null;
            }
            c1732550v4s.LIZJ = smartImageView;
            View view2 = c1732550v4s.LIZ;
            if (view2 != null) {
                relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.crj);
            }
            c1732550v4s.LIZLLL = relativeLayout;
        }
        this.p5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_layout);
        this.V4 = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4dv_res_0x7f0ac544);
    }

    public final void w4(String str) {
        ShareAwemeContent shareAwemeContent = this.f5;
        if (shareAwemeContent != null && shareAwemeContent.getLongVideoInfo() != null) {
            return;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        SessionInfo sessionInfo = this.r5;
        if (sessionInfo != null) {
            if (sessionInfo.isSingleChat()) {
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJJIFFI("chat_type", "private");
                c1849320y7D.LJJIFFI("to_user_id", this.r5.getSingleChatFromUserId());
            } else {
                C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D2.LJJIFFI("chat_type", "group");
                c1849320y7D2.LJJIFFI("to_user_id", this.r5.getConversationId());
            }
        }
        Message message = this.v1;
        if (message != null) {
            C1849320y7D c1849320y7D3 = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D3.LJIJJLI(message.getConversationShortId(), "conversation_id");
            c1849320y7D3.LJIJJLI(this.v1.getMsgId(), "message_id");
        }
        C1849320y7D c1849320y7D4 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D4.LJJIFFI("scene_type", "medium_video");
        c1849320y7D4.LJJIFFI("card_key", "share_medium_video");
        c1849320y7D4.LJJIFFI("card_type", "share_medium_video_normal");
        ShareAwemeContent shareAwemeContent2 = this.f5;
        if (shareAwemeContent2 != null) {
            c1849320y7D4.LJJIFFI("author_id", shareAwemeContent2.getUser());
        }
        C1866710yZG.LJFF(str, c1849320y7D4.builder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0267 A[PHI: r2
      0x0267: PHI (r2v2 'itemView' android.view.View) = 
      (r2v1 'itemView' android.view.View)
      (r2v1 'itemView' android.view.View)
      (r2v1 'itemView' android.view.View)
      (r2v17 'itemView' android.view.View)
     binds: [B:70:0x015e, B:72:0x0164, B:74:0x016a, B:78:0x017b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0283  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q4(X.C0MYF r13) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1732540v4r.q4(X.0MYF):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        final boolean zLJIIIIZZ = C1732790v5G.LJIIIIZZ(message);
        final boolean z = !message.disableReply().booleanValue();
        final Context context = this.itemView.getContext();
        final boolean z2 = this.u2;
        return new C575070MaE(context, message, baseContent, z2) { // from class: X.0Mi4
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return zLJIIIIZZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (zLJIIIIZZ && super.LJFF()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                if (zLJIIIIZZ && z) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (zLJIIIIZZ && super.LJIL()) {
                    return true;
                }
                return false;
            }
        };
    }

    public C1732540v4r(View view, ShareAwemeConfig shareAwemeConfig) {
        super(view);
        this.M4 = UnitUtils.dp2px(224.0d);
        this.N4 = UnitUtils.dp2px(168.0d);
        this.O4 = "";
        ZoomUtils.LJ(this.itemView.getContext(), 84.0d);
        this.h5 = new C1732590v4w();
        this.j5 = false;
        this.q5 = "";
        this.r5 = (SessionInfo) InjectionViewModelKt.LIZIZ(this.itemView.getContext(), "sessionInfo");
        this.s5 = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(this.itemView.getContext(), "message_model");
        this.t5 = (AdapterController) InjectionViewModelKt.LIZIZ(this.itemView.getContext(), "DelegateAdapter");
        this.u5 = (GroupReplyAndCommentServiceLogic) RipsDslKt.getRipsService(this.itemView.getContext(), GroupReplyAndCommentServiceLogic.class, RipsScene.ChatRoom);
        this.v5 = new AObjectS171S0100000_34(this, 85);
        this.i5 = shareAwemeConfig;
    }

    @Override // X.AbstractC577610MeK
    public final void i2(InterfaceC1702790uIs interfaceC1702790uIs, int i, List list) {
        super.i2(interfaceC1702790uIs, i, list);
    }

    public final void p4(ShareAwemeContent shareAwemeContent, String str, UrlModel urlModel) {
        boolean z;
        TextView textView;
        ShareAwemeContent shareAwemeContent2;
        ShareAwemeContent.LongVideoInfo longVideoInfo;
        String str2;
        ShareAwemeContent shareAwemeContent3;
        ShareAwemeContent.LongVideoInfo longVideoInfo2;
        String str3;
        if ((!IMAwemeShareCardWithAuthorInfo.LIZ() || ((shareAwemeContent3 = this.f5) != null && (longVideoInfo2 = shareAwemeContent3.getLongVideoInfo()) != null && (str3 = longVideoInfo2.title) != null && !str3.equals(""))) && (((Boolean) IMCarLiveCardSetting.LIZ.getValue()).booleanValue() || !C1732760v5D.LIZ(this.v1, this.f5))) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ImFrescoHelper.LIZ(this.R4, urlModel, "ShareAwemeAutoPlayViewHolder");
            RemoteImageView remoteImageView = this.R4;
            if (remoteImageView != null) {
                remoteImageView.setTag(50331648, 4);
                this.R4.setTag(100663296, shareAwemeContent);
                this.R4.setVisibility(0);
            }
        } else {
            RemoteImageView remoteImageView2 = this.R4;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(8);
            }
        }
        if (((!IMAwemeShareCardWithAuthorInfo.LIZ() || ((shareAwemeContent2 = this.f5) != null && (longVideoInfo = shareAwemeContent2.getLongVideoInfo()) != null && (str2 = longVideoInfo.title) != null && !str2.equals(""))) && (((Boolean) IMCarLiveCardSetting.LIZ.getValue()).booleanValue() || !C1732760v5D.LIZ(this.v1, this.f5))) || (textView = this.S4) == null) {
            TextView textView2 = this.S4;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            textView.setText(str);
            this.S4.setTag(50331648, 4);
            this.S4.setTag(100663296, shareAwemeContent);
            this.S4.setVisibility(0);
            C1732760v5D.LIZ(this.v1, this.f5);
            TextView textView3 = this.S4;
            textView3.setShadowLayer(8.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView3.getContext(), R.color.__res_0x7f060f08));
        }
        C1435805cv.LIZJ(this.Q4, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC1702770uIq
    public final void mobBindTime(long j, long j2, int i, int i2, Boolean bool, Message message) {
        super.mobBindTime(j, j2, i, i2, bool, message);
        C1724700usD.LJIIIIZZ(String.valueOf(8), String.valueOf(((BaseContent) this.v2.LIZIZ).getType()), String.valueOf(i), String.valueOf(this.a));
    }
}
