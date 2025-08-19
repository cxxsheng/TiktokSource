package X;

import Y.ACListenerS26S0200000_13;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.utils.SystemContentExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0MFU, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MFU extends BasicViewHolder<C0MKE> {
    public String M4;
    public RemoteImageView N4;
    public TextView O4;
    public TextView P4;
    public SmartImageView Q4;
    public TextView R4;
    public ImageView S4;
    public ImageView T4;
    public TextView U4;
    public View V4;
    public C1732510v4o W4;
    public final AbstractC1714740uc9 X4;
    public final AdapterController<Message> Y4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final ContentViewContainer N2() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rl5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return new ContentViewContainer(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View view = this.y;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            p4(view);
        } else {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            p4(itemView);
        }
        if (this.g2) {
            this.M4 = "IMSharePicSend";
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP, android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            o4(this, view);
        } else {
            OperateMonitor.onClick(view, C0MFU.class.getName());
            o4(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MFU(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = "IMSharePicRecv";
        this.X4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        this.Y4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
    }

    public final void p4(View view) {
        Drawable background;
        this.V4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.crj);
        this.N4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e3o);
        this.O4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4__res_0x7f0a254e);
        this.P4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4g);
        this.Q4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e33);
        this.R4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e41);
        this.S4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e5d);
        this.T4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e6e);
        this.U4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e51);
        View view2 = this.V4;
        if (view2 != null && (background = view2.getBackground()) != null) {
            background.setAutoMirrored(true);
        }
        this.W4 = new C1732510v4o();
        this.V1.LJIIJ(this.P4, this.N4, this.O4);
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        }
        TextView textView = this.P4;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS26S0200000_13(this, view, 40));
        }
        TextView textView2 = this.O4;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        }
        RemoteImageView remoteImageView = this.N4;
        if (remoteImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final boolean zLJIIIIZZ = C1732790v5G.LJIIIIZZ(message);
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(message, baseContent, zLJIIIIZZ, context, z) { // from class: X.0MFV
            public final /* synthetic */ boolean LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (this.LJIIIZ && super.LJFF()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                if (this.LJIIIZ && (!(this instanceof C570260MIb))) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (this.LJIIIZ && super.LJIL()) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public static void o4(C0MFU c0mfu, View v) throws JSONException {
        ShareAwemeContent shareAwemeContent;
        c0mfu.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        super.onClick(v);
        if (Intrinsics.areEqual(v, c0mfu.O4) || Intrinsics.areEqual(v, c0mfu.N4)) {
            BaseContent baseContent = c0mfu.C1;
            if ((baseContent instanceof ShareAwemeContent) && (shareAwemeContent = (ShareAwemeContent) baseContent) != null) {
                C1732430v4g.LIZIZ(shareAwemeContent);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c0mfu.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sha.SharePictureViewHolder", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_share_SharePictureViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        SharePictureContent sharePictureContent;
        TextView textView;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof SharePictureContent) && (sharePictureContent = (SharePictureContent) baseContent) != null) {
            int awemeType = sharePictureContent.getAwemeType();
            if (awemeType != 0 && awemeType != 23) {
                ImageView imageView = this.T4;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ImageView imageView2 = this.S4;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                TextView textView2 = this.P4;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            } else {
                ImageView imageView3 = this.T4;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                ImageView imageView4 = this.S4;
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
                TextView textView3 = this.P4;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                if (awemeType == 23 && (textView = this.R4) != null) {
                    textView.setVisibility(0);
                }
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.Q4);
            frescoLoadParams.setUrlModel(sharePictureContent.getCoverUrl());
            frescoLoadParams.setCallerId(this.M4);
            frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
            C555440Ljf c555440Ljf = new C555440Ljf(this.N4);
            c555440Ljf.LIZ.setUrlModel(sharePictureContent.getContentThumb());
            c555440Ljf.LIZ("cause_SharePictureViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            TextView textView4 = this.O4;
            if (textView4 != null) {
                textView4.setText(sharePictureContent.getContentName());
            }
            C1732790v5G c1732790v5G = C1732790v5G.LIZ;
            Message messageZ2 = Z2();
            c1732790v5G.getClass();
            String strLJ = C1732790v5G.LJ(messageZ2);
            if (strLJ == null) {
                strLJ = sharePictureContent.getTitle();
            }
            if (!TextUtils.isEmpty(strLJ)) {
                TextView textView5 = this.U4;
                if (textView5 != null) {
                    textView5.setText(strLJ);
                }
                TextView textView6 = this.U4;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
            } else {
                TextView textView7 = this.U4;
                if (textView7 != null) {
                    textView7.setVisibility(8);
                }
            }
            if (awemeType != 0 && awemeType != 2) {
                TextView textView8 = this.P4;
                if (textView8 != null) {
                    textView8.setVisibility(8);
                }
            } else {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = sharePictureContent.getUser();
                c0ff8.LIZ.LIZIZ = sharePictureContent.getSecUid();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "ShareAwemeReceiveViewHolder-bind";
                IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS486S0200000_13(this, sharePictureContent, 72));
            }
            C0MRP c0mrp = this.x2;
            if (c0mrp != null) {
                String strValueOf = String.valueOf(Z2().getSender());
                String secSender = Z2().getSecSender();
                c0mrp.a = strValueOf;
                c0mrp.b = secSender;
            }
            C1732510v4o c1732510v4o = this.W4;
            if (c1732510v4o != null) {
                c1732510v4o.LIZ(this.itemView, item.LIZ, sharePictureContent, payloads);
            }
        }
        if (C1729600v07.LJJIFFI(Z2()) && !C332801At.LIZ().LIZLLL) {
            SystemContentExtKt.LIZ(Z2());
        }
    }
}
