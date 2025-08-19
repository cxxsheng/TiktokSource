package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.dsp.ImAbDspMusicViewHolderOptExp;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mhv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579840Mhv extends BasicViewHolder<C579770Mho> {
    public static final String T4;
    public LinearLayout M4;
    public RelativeLayout N4;
    public RemoteImageView O4;
    public DmtTextView P4;
    public DmtTextView Q4;
    public RemoteImageView R4;
    public AnimationImageView S4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Lazy<Boolean> lazy = DspMusicStateManager.LJ;
        C579910Mi2.LJII(Z2());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimationImageView animationImageView = this.S4;
        if (animationImageView != null) {
            animationImageView.cancelAnimation();
        }
    }

    static {
        String str;
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            str = "soundwave_white.json";
        } else {
            str = "soundwave_black.json";
        }
        T4 = str;
    }

    public final boolean o4() {
        DspMusicContent dspMusicContent;
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof DspMusicContent) && (dspMusicContent = (DspMusicContent) baseContent) != null) {
            Lazy<Boolean> lazy = DspMusicStateManager.LJ;
            return !C579910Mi2.LJ(Z2(), dspMusicContent);
        }
        return false;
    }

    public final DspMusicStateManager p4() {
        InterfaceC1714880ucN dspMusicStateManager;
        ChatListLogic chatListLogic;
        ListLogicApi listLogicApi = this.L0;
        if ((listLogicApi instanceof ChatListLogic) && (chatListLogic = (ChatListLogic) listLogicApi) != null) {
            dspMusicStateManager = chatListLogic.getDspMusicStateManager();
        } else {
            dspMusicStateManager = null;
        }
        if (!(dspMusicStateManager instanceof DspMusicStateManager)) {
            return null;
        }
        return (DspMusicStateManager) dspMusicStateManager;
    }

    public final void q4() {
        DspMusicContent dspMusicContent;
        BaseContent baseContent = this.C1;
        if (baseContent instanceof DspMusicContent) {
            dspMusicContent = (DspMusicContent) baseContent;
        } else {
            dspMusicContent = null;
        }
        Lazy<Boolean> lazy = DspMusicStateManager.LJ;
        String strLIZJ = C579910Mi2.LIZJ(Z2(), dspMusicContent);
        C579910Mi2.LJI(Z2());
        if (C579910Mi2.LJ(Z2(), dspMusicContent)) {
            EventBusWrapper.post(new C1714900ucP(Z2(), strLIZJ));
        } else {
            DmtToast.makeNeutralToast(this.itemView.getContext(), R.string.__res_0x7f114a46, 1).show();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.M4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gkk);
        this.N4 = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gkm);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
        this.O4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rqz);
        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rth);
        this.Q4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rq6);
        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rtv);
        if (!ImAbDspMusicViewHolderOptExp.LIZ()) {
            AnimationImageView animationImageView = (AnimationImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rty);
            this.S4 = animationImageView;
            if (animationImageView != null) {
                animationImageView.setAnimation(T4);
            }
            AnimationImageView animationImageView2 = this.S4;
            if (animationImageView2 != null) {
                animationImageView2.setRepeatCount(-1);
            }
        } else {
            RemoteImageView remoteImageView = this.R4;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            AnimationImageView animationImageView3 = this.S4;
            if (animationImageView3 != null) {
                animationImageView3.setVisibility(8);
            }
        }
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new DebounceOnClickListener() { // from class: X.0Mi0
                {
                    super(1000L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    this.a.q4();
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C579840Mhv(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(this.u2).LJIIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(message, baseContent, this, context, z) { // from class: X.0Mhy
            public final /* synthetic */ C579840Mhv LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                if (ImRefMsgUIOptExp.LIZ()) {
                    return true;
                }
                return this instanceof C0MFT;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (!this.LJIIIZ.o4() && super.LJFF()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                if (!this.LJIIIZ.o4() && (!(this instanceof C570260MIb))) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (!this.LJIIIZ.o4() && super.LJIL()) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        Message message = item.LIZ;
        DspMusicContent dspMusicContent = (DspMusicContent) item.LIZIZ;
        if (dspMusicContent != null) {
            Lazy<Boolean> lazy = DspMusicStateManager.LJ;
            if (C579910Mi2.LJ(message, dspMusicContent)) {
                LinearLayout linearLayout = this.M4;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                RelativeLayout relativeLayout = this.N4;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                C577040MdP c577040MdP = (C577040MdP) this.v2;
                PlaybackState playbackStateLJII = null;
                if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                    ImFrescoHelper.LJIIIZ(c1746200vQt, this.O4, null, null, null, false);
                } else {
                    C555440Ljf c555440Ljf = new C555440Ljf(this.O4);
                    c555440Ljf.LIZ.setUrlModel(dspMusicContent.getCoverUrlModel());
                    c555440Ljf.LIZ("cause_DspMusicViewHolder");
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                }
                DmtTextView dmtTextView = this.P4;
                if (dmtTextView != null) {
                    dmtTextView.setText(dspMusicContent.getMusicName());
                }
                DmtTextView dmtTextView2 = this.Q4;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(dspMusicContent.getMusicAuthorName());
                }
                DmtTextView dmtTextView3 = this.P4;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(dspMusicContent.getMusicName());
                }
                DspMusicStateManager dspMusicStateManagerP4 = p4();
                if (dspMusicStateManagerP4 != null) {
                    playbackStateLJII = dspMusicStateManagerP4.LJII(message);
                }
                int i2 = -1;
                if (ImAbDspMusicViewHolderOptExp.LIZ()) {
                    if (playbackStateLJII != null && (i2 = C579860Mhx.LIZ[playbackStateLJII.ordinal()]) == 1) {
                        RemoteImageView remoteImageView = this.R4;
                        if (remoteImageView != null) {
                            remoteImageView.setBackgroundResource(R.drawable.im_share_music_dsp_pause_icon);
                        }
                        RemoteImageView remoteImageView2 = this.R4;
                        if (remoteImageView2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView2, new ACListenerS40S0100000_2(this, 4616));
                            return;
                        }
                        return;
                    }
                    if (i2 != 2) {
                        RemoteImageView remoteImageView3 = this.R4;
                        if (remoteImageView3 != null) {
                            remoteImageView3.setBackgroundResource(R.drawable.im_share_music_dsp_play_icon2);
                        }
                        RemoteImageView remoteImageView4 = this.R4;
                        if (remoteImageView4 == null) {
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView4, new ACListenerS40S0100000_2(this, 4618));
                        return;
                    }
                    RemoteImageView remoteImageView5 = this.R4;
                    if (remoteImageView5 != null) {
                        remoteImageView5.setBackgroundResource(R.drawable.im_share_music_dsp_play_icon2);
                    }
                    RemoteImageView remoteImageView6 = this.R4;
                    if (remoteImageView6 == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView6, new ACListenerS40S0100000_2(this, 4617));
                    return;
                }
                if (playbackStateLJII != null) {
                    int i3 = C579860Mhx.LIZ[playbackStateLJII.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            RemoteImageView remoteImageView7 = this.R4;
                            if (remoteImageView7 != null) {
                                remoteImageView7.setVisibility(8);
                            }
                            AnimationImageView animationImageView = this.S4;
                            if (animationImageView != null) {
                                animationImageView.setVisibility(0);
                            }
                            AnimationImageView animationImageView2 = this.S4;
                            if (animationImageView2 == null) {
                                return;
                            }
                            animationImageView2.pauseAnimation();
                            return;
                        }
                    } else {
                        RemoteImageView remoteImageView8 = this.R4;
                        if (remoteImageView8 != null) {
                            remoteImageView8.setVisibility(8);
                        }
                        AnimationImageView animationImageView3 = this.S4;
                        if (animationImageView3 != null) {
                            animationImageView3.setVisibility(0);
                        }
                        AnimationImageView animationImageView4 = this.S4;
                        if (animationImageView4 != null) {
                            animationImageView4.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.TextPrimary));
                        }
                        AnimationImageView animationImageView5 = this.S4;
                        if (animationImageView5 == null) {
                            return;
                        }
                        animationImageView5.playAnimation();
                        return;
                    }
                }
                AnimationImageView animationImageView6 = this.S4;
                if (animationImageView6 != null) {
                    animationImageView6.cancelAnimation();
                }
                AnimationImageView animationImageView7 = this.S4;
                if (animationImageView7 != null) {
                    animationImageView7.setVisibility(8);
                }
                RemoteImageView remoteImageView9 = this.R4;
                if (remoteImageView9 == null) {
                    return;
                }
                remoteImageView9.setVisibility(0);
                return;
            }
            Q3();
            LinearLayout linearLayout2 = this.M4;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            RelativeLayout relativeLayout2 = this.N4;
            if (relativeLayout2 == null) {
                return;
            }
            relativeLayout2.setVisibility(8);
        }
    }
}
