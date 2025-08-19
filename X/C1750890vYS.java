package X;

import X.C1751290vZ6;
import X.C1751630vZe;
import X.C503630JiI;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ABIMVoiceLengthOptSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.AudioSireCell$callback$1;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressTextView;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import kotlin.jvm.internal.ALambdaS308S0300000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vYS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1750890vYS extends AbstractC576280McB {
    public static final int w = (int) UExKt.dp(56);
    public ViewGroup i;
    public ImageView j;
    public ImageView k;
    public CircleProgressTextView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f3729m;
    public AudioPlayStatus n;
    public final C1751100vYn o;
    public final C1719100ujB p;
    public Message q;
    public AudioContent r;
    public final AudioSireCell$callback$1 s;

    /* renamed from: t, reason: collision with root package name */
    public final C0MYS f3730t;
    public boolean u;
    public float v;

    @Override // X.AbstractC576280McB
    public final void LJIIIZ() {
        C1751100vYn c1751100vYn = this.o;
        if (c1751100vYn != null) {
            c1751100vYn.LJIILLIIL(this.s);
        }
    }

    @Override // X.AbstractC576280McB
    public final void LJIILL() {
        this.g = null;
        this.u = false;
        this.q = null;
        this.r = null;
    }

    @Override // X.AbstractC576280McB
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        C1751100vYn c1751100vYn = this.o;
        if (c1751100vYn != null) {
            c1751100vYn.LIZ(this.s);
        }
        C1746440vRH.LJ().LJI(this.q);
    }

    public final void LJIJJLI() {
        this.n = AudioPlayStatus.DEFAULT;
        LJIL(null, Integer.valueOf(LJJIII()));
        LJJ(1.0f);
    }

    public int LJJII() {
        LJJIIJ();
        if (C1865790yXm.LJIILJJIL()) {
            return R.drawable.im_audio_pause_icon_receive_black_opt;
        }
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            return R.drawable.im_audio_pause_icon_receive_new;
        }
        return R.drawable.im_audio_pause_icon_opt;
    }

    public int LJJIII() {
        LJJIIJ();
        if (C1865790yXm.LJIILJJIL()) {
            return R.drawable.im_audio_play_icon_receive_black_opt;
        }
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            return R.drawable.im_audio_play_icon_receive_new;
        }
        return R.drawable.im_audio_play_icon_opt;
    }

    public void LJIJJ() {
        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
        if (interfaceC576170Mc0 != null && interfaceC576170Mc0.isWallpaperFinalSet()) {
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.setImageResource(this.f3730t.LIZJ);
                return;
            }
            return;
        }
        ContextCompat.getDrawable(this.f, this.f3730t.LIZ);
    }

    @Override // X.AbstractC576280McB
    public void LJFF() throws Throwable {
        ViewGroup viewGroup;
        ImageView imageView;
        ImageView imageView2;
        CircleProgressTextView circleProgressTextView;
        super.LJFF();
        View view = this.d;
        DmtTextView dmtTextView = null;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4zt_res_0x7f0ac8b8);
        } else {
            viewGroup = null;
        }
        this.i = viewGroup;
        View view2 = this.d;
        if (view2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yf__res_0x7f0a9fc6);
        } else {
            imageView = null;
        }
        this.j = imageView;
        View view3 = this.d;
        if (view3 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._40i_res_0x7f0ac8d5);
        } else {
            imageView2 = null;
        }
        this.k = imageView2;
        View view4 = this.d;
        if (view4 != null) {
            circleProgressTextView = (CircleProgressTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._40g_res_0x7f0ac8d3);
        } else {
            circleProgressTextView = null;
        }
        this.l = circleProgressTextView;
        View view5 = this.d;
        if (view5 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._40p_res_0x7f0ac8dc);
        }
        this.f3729m = dmtTextView;
    }

    public void LJJIIJ() {
        ViewGroup.LayoutParams layoutParams;
        ImageView imageView = this.k;
        ConstraintLayout.LayoutParams layoutParams2 = null;
        if (imageView != null) {
            layoutParams = imageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        }
        int iDp = (int) UExKt.dp(8);
        if (layoutParams2 != null) {
            layoutParams2.setMarginStart(iDp);
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = iDp;
            if (ABIMExperienceOptPart1.LJIILJJIL()) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = iDp;
                layoutParams2.topToTop = 0;
                layoutParams2.bottomToBottom = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) UExKt.dp(24);
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) UExKt.dp(24);
            }
        }
        ImageView imageView2 = this.k;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams2);
        }
    }

    @Override // X.AbstractC576280McB
    public final void LJIILIIL() {
        Message message = this.q;
        if (message != null) {
            C1724700usD.LJIILJJIL(message);
            C576790Md0.LJIIJ(this.f, this.g);
            C1751100vYn c1751100vYn = this.o;
            if (c1751100vYn != null) {
                c1751100vYn.LJIILIIL.LJI = C1746570vRU.LIZLLL(message);
            }
            int i = C1750910vYU.LIZ[this.n.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    C1730830v26.LIZ();
                    C1751100vYn c1751100vYn2 = this.o;
                    if (c1751100vYn2 != null) {
                        c1751100vYn2.LJIJJ(message, "audioSireCell click");
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("event_type", "play");
                    C1866710yZG.LJFF("audio_message_play", c1849320y7D.builder());
                    return;
                }
                C1751100vYn c1751100vYn3 = this.o;
                if (c1751100vYn3 != null) {
                    c1751100vYn3.LJIIZILJ(message, 0.0f);
                }
                C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D2.LJJIFFI("event_type", "play");
                C1866710yZG.LJFF("audio_message_play", c1849320y7D2.builder());
                return;
            }
            C1751100vYn c1751100vYn4 = this.o;
            if (c1751100vYn4 != null) {
                c1751100vYn4.LJIILL();
            }
            C1849320y7D c1849320y7D3 = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D3.LJJIFFI("event_type", "pause");
            C1866710yZG.LJFF("audio_message_play", c1849320y7D3.builder());
        }
    }

    public final void LJJ(float f) {
        DmtTextView dmtTextView = this.f3729m;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.TextPrimary));
        }
        DmtTextView dmtTextView2 = this.f3729m;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(LJJIFFI(Float.valueOf(f)));
        }
    }

    public void LJJI(int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
            }
        } else {
            layoutParams = null;
        }
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
        }
    }

    public final String LJJIFFI(Float f) {
        long j;
        if (f != null && !Intrinsics.areEqual(f, 0.0f)) {
            AudioContent audioContent = this.r;
            if (audioContent != null) {
                j = audioContent.duration;
            } else {
                j = 0;
            }
            float fFloatValue = j * f.floatValue();
            if (((Boolean) ABIMVoiceLengthOptSetting.LIZ.getValue()).booleanValue() && fFloatValue > 0.0f && fFloatValue < 1000.0f) {
                fFloatValue = 1000.0f;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append((int) (fFloatValue / 1000));
            sb.append("\"");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('0');
        sb2.append("\"");
        return StringBuilderCache.release(sb2);
    }

    public final void LJIL(Double d, Integer num) {
        if (num != null) {
            ImageView imageView = this.k;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                imageView2.setImageResource(num.intValue());
            }
        } else {
            ImageView imageView3 = this.k;
            if (imageView3 != null) {
                imageView3.setVisibility(4);
            }
        }
        if (d != null) {
            CircleProgressTextView circleProgressTextView = this.l;
            if (circleProgressTextView != null) {
                circleProgressTextView.setVisibility(0);
            }
            CircleProgressTextView circleProgressTextView2 = this.l;
            if (circleProgressTextView2 != null) {
                circleProgressTextView2.setProgress(d.doubleValue());
                return;
            }
            return;
        }
        CircleProgressTextView circleProgressTextView3 = this.l;
        if (circleProgressTextView3 == null) {
            return;
        }
        circleProgressTextView3.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0106  */
    @Override // X.AbstractC576280McB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZ(com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r9, X.C1702080uHj r10) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1750890vYS.LIZ(com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint, X.0uHj):void");
    }

    public final void LJJIIJZLJL(AudioPlayStatus audioPlayStatus, C1751290vZ6 c1751290vZ6) {
        String uuid;
        C1719100ujB c1719100ujB;
        float f;
        String conversationId;
        RefMsgHint refMsgHint;
        Message currentMsg;
        AudioPlayStatus audioPlayStatus2 = this.n;
        Message message = this.q;
        String str = c1751290vZ6.LIZIZ;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(str, uuid)) {
            this.n = audioPlayStatus;
            switch (C1750910vYU.LIZ[audioPlayStatus.ordinal()]) {
                case 1:
                case 2:
                case 7:
                case 8:
                    if (!this.u) {
                        this.u = true;
                        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
                        if (interfaceC576170Mc0 != null && (currentMsg = interfaceC576170Mc0.getCurrentMsg()) != null) {
                            conversationId = currentMsg.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                        if (conversationLJII != null && (refMsgHint = this.g) != null) {
                            C1745320vPT.LIZ().LJFF(refMsgHint.getRefMsgId(), conversationLJII, new IRequestListener<Message>() { // from class: X.0vYZ
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError iMError) {
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onSuccess(Message message2) {
                                    Message message3 = message2;
                                    if (message3 != null) {
                                        C1746570vRU.LJI(message3, true);
                                    }
                                }
                            });
                        }
                    }
                    LJIL(null, Integer.valueOf(LJJII()));
                    C1751420vZJ c1751420vZJ = c1751290vZ6.LJ;
                    if (c1751420vZJ != null) {
                        f = c1751420vZJ.LIZLLL;
                    } else {
                        f = 0.0f;
                    }
                    LJJ(f);
                    break;
                case 3:
                    LJIL(null, Integer.valueOf(LJJIII()));
                    LJJ(1.0f);
                    break;
                case 4:
                    if (audioPlayStatus2 != AudioPlayStatus.DOWN_PROGRESS && audioPlayStatus2 != AudioPlayStatus.DOWN_COMPLETE) {
                        LJIL(Double.valueOf(0.0d), null);
                        LJJ(1.0f);
                        break;
                    }
                    break;
                case 5:
                    LJIL(Double.valueOf(0.0d), null);
                    LJJ(1.0f);
                    break;
                case 6:
                    if (c1751290vZ6.LJFF) {
                        LJIL(Double.valueOf(100.0d), null);
                    } else {
                        LJIL(null, Integer.valueOf(LJJIII()));
                    }
                    LJJ(1.0f);
                    break;
                case 9:
                case 10:
                case 11:
                case 12:
                    LJIJJLI();
                    break;
            }
        } else {
            AudioPlayStatus audioPlayStatus3 = this.n;
            if (audioPlayStatus3 != AudioPlayStatus.DOWN_START && audioPlayStatus3 != AudioPlayStatus.DOWN_PROGRESS && audioPlayStatus3 != AudioPlayStatus.DOWN_COMPLETE && audioPlayStatus3 != AudioPlayStatus.DOWN_ERROR && audioPlayStatus3 != AudioPlayStatus.DEFAULT) {
                LJIJJLI();
            }
        }
        AudioPlayStatus audioPlayStatus4 = this.n;
        if (audioPlayStatus2 != audioPlayStatus4) {
            AudioPlayStatus audioPlayStatus5 = AudioPlayStatus.PLAY_PROGRESS;
            if ((audioPlayStatus2 == audioPlayStatus5 || audioPlayStatus2 == AudioPlayStatus.PLAY_PAUSE || audioPlayStatus4 == audioPlayStatus5 || audioPlayStatus4 == AudioPlayStatus.PLAY_PAUSE) && (c1719100ujB = this.p) != null) {
                c1719100ujB.LIZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.AudioSireCell$callback$1] */
    public C1750890vYS(ViewGroup parentView, int i, int i2) {
        super(parentView, i, i2);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.n = AudioPlayStatus.DEFAULT;
        this.o = (C1751100vYn) InjectionViewModelKt.LIZIZ(this.f, "audio_helper");
        this.p = (C1719100ujB) InjectionViewModelKt.LIZIZ(this.f, "audio_touch_helper");
        this.s = new InterfaceC1751380vZF() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.AudioSireCell$callback$1
            @Override // X.InterfaceC1751380vZF
            public final void LIZIZ(AudioRecordStatus status, C1751630vZe info) {
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(info, "info");
            }

            @Override // X.InterfaceC1751380vZF
            public final boolean LIZLLL(AudioTextStatus status, String str) {
                Intrinsics.checkNotNullParameter(status, "status");
                return false;
            }

            @Override // X.InterfaceC1751380vZF
            public final void LIZJ(AudioPlayStatus status, C1751290vZ6 info) {
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(info, "info");
                C503630JiI.LIZLLL(new ALambdaS308S0300000_34(this.LIZ, status, info, 7));
            }
        };
        this.f3730t = MessageCellStyleHelper.LIZ(false);
    }
}
