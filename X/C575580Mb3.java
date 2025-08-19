package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575580Mb3 extends BasicViewHolder<C0MUU> {
    public ImageView M4;
    public TextView N4;
    public ImageView O4;
    public ViewGroup P4;
    public FrameLayout Q4;
    public final C1722340uoP R4;
    public final float S4;
    public final float T4;
    public View U4;
    public final float V4;
    public final float W4;
    public final float X4;
    public final float Y4;
    public String Z4;
    public int a5;
    public int b5;
    public final C1751100vYn c5;
    public final C1750950vYY d5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean I3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return !C539450Kyy.LIZJ(Z2());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean J3() {
        if (this.n4 != null && !this.g2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1751100vYn c1751100vYn = this.c5;
        if (c1751100vYn != null) {
            c1751100vYn.LJIILLIIL(this.d5);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1751100vYn c1751100vYn = this.c5;
        if (c1751100vYn != null) {
            c1751100vYn.LIZ(this.d5);
        }
        C1746440vRH.LJ().LJI(Z2());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        ImageView imageView;
        ImageView imageView2;
        TextView textView;
        Drawable background;
        super.s3();
        this.P4 = (ViewGroup) H2(R.id.content);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null && (background = contentViewContainer.LIZ.getBackground()) != null) {
            background.setAutoMirrored(true);
        }
        View view = this.itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4zs_res_0x7f0ac8b7);
        } else {
            imageView = null;
        }
        this.O4 = imageView;
        View view2 = this.itemView;
        if (view2 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._40b_res_0x7f0ac8ce);
        } else {
            imageView2 = null;
        }
        this.M4 = imageView2;
        View view3 = this.itemView;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._40c_res_0x7f0ac8cf);
        } else {
            textView = null;
        }
        this.N4 = textView;
        View view4 = this.itemView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._40v_res_0x7f0ac8e2);
        }
        this.U4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.Q4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
        ContentViewContainer contentViewContainer2 = this.x;
        if (contentViewContainer2 != null) {
            contentViewContainer2.LIZLLL(new ACListenerS50S0100000_13(this, BalanceExecutionNormalLow.ID));
            this.V1.LJIIL(this.x);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        View view = this.v;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
        if (isWallpaperFinalSet()) {
            C0MZ8 c0mz8 = this.V1;
            ContentViewContainer contentViewContainer = this.x;
            c0mz8.getClass();
            C0MZ8.LJIILIIL(contentViewContainer);
            FrameLayout frameLayout = this.Q4;
            if (frameLayout != null) {
                frameLayout.setBackgroundResource(R.drawable.im_bg_msg_card_wallpaper_mask);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.Q4;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.setBackgroundResource(0);
    }

    public final void o4(int i) {
        ViewGroup.LayoutParams layoutParams;
        int i2;
        if (i > 0 && i <= 60) {
            ImageView imageView = this.O4;
            if (imageView != null) {
                layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    if (i < 3) {
                        i2 = (int) this.T4;
                    } else if (i <= 10) {
                        i2 = (int) (this.T4 + (((this.V4 * this.W4) * (i - 2)) / 8.0f));
                    } else if (i <= 50) {
                        float f = this.T4;
                        float f2 = this.V4;
                        i2 = (int) (f + (this.W4 * f2) + (((f2 * this.X4) * (i - 10)) / 40));
                    } else {
                        float f3 = this.T4;
                        float f4 = this.V4;
                        i2 = (int) (f3 + ((this.W4 + this.X4) * f4) + (((f4 * this.Y4) * (i - 50)) / 10));
                    }
                    float f5 = i2;
                    float f6 = this.S4;
                    if (f5 > f6) {
                        i2 = (int) f6;
                    }
                    layoutParams.width = i2;
                }
            } else {
                layoutParams = null;
            }
            ImageView imageView2 = this.O4;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if (r2 != false) goto L19;
     */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i4(com.bytedance.im.core.model.Message r5) {
        /*
            r4 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r4.n4
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo
            r2 = 0
            if (r0 == 0) goto L1d
            com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r1 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r1
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJJLIIIJJI(r1)
            if (r0 == 0) goto L1d
            boolean r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJIILL(r5)
            if (r0 == 0) goto L1d
            r2 = 1
        L1d:
            boolean r0 = r4.u2
            X.0MYS r3 = com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper.LIZ(r0)
            if (r3 == 0) goto L52
            X.0uoP r1 = r4.R4
            if (r1 == 0) goto L53
            boolean r0 = r4.u2
            if (r0 == 0) goto L53
            android.widget.ImageView r0 = r4.O4
            if (r0 == 0) goto L34
            r0.setBackground(r1)
        L34:
            if (r2 == 0) goto L6b
        L36:
            int r0 = r3.LJJIJ
            r4.a5 = r0
            int r0 = r3.LJJIIZI
            r4.b5 = r0
            android.widget.TextView r2 = r4.N4
            if (r2 == 0) goto L52
            android.content.Context r1 = r2.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r0 = r3.LJJIII
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
        L52:
            return
        L53:
            r4.isWallpaperFinalSet()
            if (r2 == 0) goto L62
            android.widget.ImageView r1 = r4.O4
            if (r1 == 0) goto L36
            int r0 = r3.LJJIIJ
            r1.setBackgroundResource(r0)
            goto L36
        L62:
            android.widget.ImageView r1 = r4.O4
            if (r1 == 0) goto L6b
            int r0 = r3.LIZ
            r1.setBackgroundResource(r0)
        L6b:
            int r0 = r3.LJIJ
            r4.a5 = r0
            int r0 = r3.LJIIZILJ
            r4.b5 = r0
            android.widget.TextView r2 = r4.N4
            if (r2 == 0) goto L52
            android.content.Context r1 = r2.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r0 = r3.LIZLLL
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C575580Mb3.i4(com.bytedance.im.core.model.Message):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0Mb4
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(context, message, baseContent) { // from class: X.0Mb7
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler
            public final void LJIJJLI(Message toDeleteMessage) {
                Intrinsics.checkNotNullParameter(toDeleteMessage, "toDeleteMessage");
                super.LJIJJLI(toDeleteMessage);
                C1746440vRH.LJ().LIZJ(toDeleteMessage, "GeneralVoiceViewHolder.provideHandler");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0vYY] */
    public C575580Mb3(View itemView, RecyclerView recyclerView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        float fDip2Px = UIUtils.dip2Px(C1740710vI2.LIZJ(), 244.0f);
        this.S4 = fDip2Px;
        float fDip2Px2 = UIUtils.dip2Px(C1740710vI2.LIZJ(), 72.0f);
        this.T4 = fDip2Px2;
        UIUtils.dip2Px(C1740710vI2.LIZJ(), 3.0f);
        this.W4 = 0.5625f;
        this.X4 = 0.3125f;
        this.Y4 = 0.125f;
        this.Z4 = "";
        this.a5 = R.drawable.im_animate_play_voice_black;
        this.b5 = R.drawable.im_ic_im_voice_black_three;
        this.d5 = new InterfaceC1751380vZF() { // from class: X.0vYY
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
                String str = "";
                if (status != AudioPlayStatus.PLAY_ON_COMPLETE && status != AudioPlayStatus.PLAY_STOP && status != AudioPlayStatus.PLAY_ON_ERROR) {
                    if (status == AudioPlayStatus.PLAY_PREPARE_START || status == AudioPlayStatus.PLAY_PREPARE_SUCCESS || status == AudioPlayStatus.PLAY_START) {
                        C575580Mb3 c575580Mb3 = this.LIZ;
                        String str2 = info.LIZIZ;
                        if (str2 != null) {
                            str = str2;
                        }
                        c575580Mb3.Z4 = str;
                        return;
                    }
                    return;
                }
                this.LIZ.Z4 = "";
            }
        };
        this.V4 = fDip2Px - fDip2Px2;
        this.R4 = new C1722340uoP(recyclerView, itemView, this.O4);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.c5 = (C1751100vYn) InjectionViewModelKt.LIZIZ(context, "audio_helper");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Object layoutParams3;
        View view;
        Drawable background;
        CharSequence text;
        View view2;
        Drawable background2;
        Drawable background3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = item.LIZ;
        if (message != null && message.isSelf()) {
            Message message2 = item.LIZ;
            Intrinsics.checkNotNullParameter(message2, "<set-?>");
            this.v1 = message2;
            C1702090uHk.LIZLLL(l3(), Z2());
            if (item.LIZIZ == 0) {
                i4(Z2());
                TextView textView = this.N4;
                if (textView != null) {
                    textView.setText("");
                }
                ImageView imageView = this.M4;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                o4(1);
                Z2().setMsgStatus(5);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.3f);
                alphaAnimation.setDuration(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                alphaAnimation.setFillAfter(true);
                alphaAnimation.setFillBefore(false);
                alphaAnimation.setInterpolator(new LinearInterpolator());
                alphaAnimation.setRepeatMode(2);
                alphaAnimation.setRepeatCount(-1);
                ContentViewContainer contentViewContainer = this.x;
                if (contentViewContainer != null) {
                    Intrinsics.checkNotNull(alphaAnimation);
                    contentViewContainer.LIZ.startAnimation(alphaAnimation);
                    return;
                }
                return;
            }
        }
        super.r2(item, i, payloads);
        AudioContent audioContent = (AudioContent) item.LIZIZ;
        FrameLayout.LayoutParams layoutParams4 = null;
        if (audioContent != null) {
            int i2 = ((int) audioContent.duration) / 1000;
            Message message3 = item.LIZ;
            if (true ^ TextUtils.equals(message3.getUuid(), this.Z4)) {
                ImageView imageView2 = this.M4;
                if (imageView2 != null) {
                    background2 = imageView2.getBackground();
                } else {
                    background2 = null;
                }
                if (background2 instanceof AnimationDrawable) {
                    ImageView imageView3 = this.M4;
                    if (imageView3 != null) {
                        background3 = imageView3.getBackground();
                    } else {
                        background3 = null;
                    }
                    Intrinsics.checkNotNull(background3, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                    ((AnimationDrawable) background3).stop();
                }
                ImageView imageView4 = this.M4;
                if (imageView4 != null) {
                    imageView4.setBackgroundResource(this.b5);
                }
            } else {
                ImageView imageView5 = this.M4;
                if (imageView5 != null) {
                    imageView5.setBackgroundResource(this.a5);
                }
                ImageView imageView6 = this.M4;
                if (imageView6 != null) {
                    background = imageView6.getBackground();
                } else {
                    background = null;
                }
                Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                ((AnimationDrawable) background).start();
            }
            o4(i2);
            TextView textView2 = this.N4;
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i2);
                sb.append("''");
                textView2.setText(StringBuilderCache.release(sb));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "语音消息");
            TextView textView3 = this.N4;
            if (textView3 != null) {
                text = textView3.getText();
            } else {
                text = null;
            }
            spannableStringBuilder.append(text);
            spannableStringBuilder.append((CharSequence) "秒");
            C1435805cv.LIZJ(this.P4, spannableStringBuilder.toString());
            if (this.g2) {
                LruCache<String, C1744800vOd> lruCache = C1727060uw1.LIZ;
                String uuid = message3.getUuid();
                Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                C1744800vOd c1744800vOdLIZ = C1727060uw1.LIZ(uuid);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = c1744800vOdLIZ.LIZ;
                if (l != null && c1744800vOdLIZ.LIZJ == null) {
                    Intrinsics.checkNotNull(l);
                    if (jCurrentTimeMillis > l.longValue()) {
                        Long l2 = c1744800vOdLIZ.LIZ;
                        Intrinsics.checkNotNull(l2);
                        c1744800vOdLIZ.LIZJ = Long.valueOf(jCurrentTimeMillis - l2.longValue());
                    }
                }
                ImageView imageView7 = this.M4;
                if (imageView7 != null) {
                    imageView7.setVisibility(0);
                }
                ContentViewContainer contentViewContainer2 = this.x;
                if (contentViewContainer2 != null) {
                    view2 = contentViewContainer2.LIZ;
                } else {
                    view2 = null;
                }
                C308080Bvf.LIZJ(view2);
            }
        }
        Message message4 = item.LIZ;
        if (message4.getLocalExt().get("isPlayed") != null && Intrinsics.areEqual(message4.getLocalExt().get("isPlayed"), ProfileManager.VERSION)) {
            View view3 = this.U4;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        } else {
            View view4 = this.U4;
            if (view4 != null) {
                view4.setVisibility(0);
            }
        }
        if (this.u2 && (view = this.U4) != null) {
            view.setVisibility(8);
        }
        ImageView imageView8 = this.M4;
        if (imageView8 != null) {
            layoutParams = imageView8.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        TextView textView4 = this.N4;
        if (textView4 != null) {
            layoutParams3 = textView4.getLayoutParams();
        } else {
            layoutParams3 = null;
        }
        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
            layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        }
        if (this.g2) {
            ImageView imageView9 = this.M4;
            if (imageView9 != null) {
                imageView9.setRotation(0.0f);
            }
            if (layoutParams2 != null) {
                layoutParams2.gravity = 8388629;
            }
            if (layoutParams4 != null) {
                layoutParams4.gravity = 8388627;
            }
        } else {
            ImageView imageView10 = this.M4;
            if (imageView10 != null) {
                imageView10.setRotation(180.0f);
            }
            if (layoutParams2 != null) {
                layoutParams2.gravity = 8388627;
            }
            if (layoutParams4 != null) {
                layoutParams4.gravity = 8388629;
            }
        }
        ImageView imageView11 = this.M4;
        if (imageView11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView11, layoutParams2);
        }
        TextView textView5 = this.N4;
        if (textView5 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView5, layoutParams4);
    }
}
