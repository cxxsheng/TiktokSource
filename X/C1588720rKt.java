package X;

import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieDrawable;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.interactivity.textmessage.model.AudioChatTextMessage;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0rKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588720rKt extends AbstractC1588890rLA implements C04AJ {
    public final InterfaceC1588860rL7<AbstractC1587520rIx<?>> b;
    public final boolean c;
    public final InterfaceC1588880rL9 d;
    public final Lazy e;
    public final Function0<AudioChatTextMessage> f;
    public final View.OnClickListener g;
    public final Lazy h;
    public final Lazy i;
    public AbstractC1587520rIx<?> j;
    public final View k;
    public final NoMoreSpaceTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f3467m;
    public final ImageView n;
    public boolean o;
    public boolean p;
    public boolean q;

    @Override // X.AbstractC1588890rLA
    public final void attachToWindow() {
        this.o = true;
        j2();
    }

    @Override // X.AbstractC1588890rLA
    public final void detachFromWindow() {
        this.o = false;
        j2();
    }

    public final void j2() {
        Spanned spanned;
        CharSequence text = this.l.getText();
        if ((text instanceof Spanned) && (spanned = (Spanned) text) != null) {
            AbstractC1587520rIx<?> abstractC1587520rIx = this.j;
            if ((abstractC1587520rIx instanceof AudioChatTextMessage) && abstractC1587520rIx != null) {
                if (((IAudioChatMessage) abstractC1587520rIx.LIZIZ).getReadStatus() == 2 && this.o) {
                    LottieDrawable lottieDrawableLIZ = C857290XdM.LIZ(spanned);
                    if (lottieDrawableLIZ != null) {
                        lottieDrawableLIZ.playAnimation();
                    }
                    this.p = true;
                } else {
                    LottieDrawable lottieDrawableLIZ2 = C857290XdM.LIZ(spanned);
                    if (lottieDrawableLIZ2 != null) {
                        lottieDrawableLIZ2.pauseAnimation();
                    }
                    this.p = false;
                }
                if (!this.p && !this.q) {
                    this.l.setAlwaysInvalidate(false);
                } else {
                    this.l.setAlwaysInvalidate(true);
                }
            }
        }
    }

    @Override // X.C04AJ
    public void onDispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        AudioChatTextMessage audioChatTextMessageInvoke = this.f.invoke();
        if (audioChatTextMessageInvoke != null) {
            int action = ev.getAction();
            if (action != 0) {
                if (action != 1 && action != 3) {
                    return;
                }
                i2(audioChatTextMessageInvoke, false);
                return;
            }
            i2(audioChatTextMessageInvoke, true);
        }
    }

    public final void i2(AudioChatTextMessage message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        View view = this.k;
        if (view == null) {
            return;
        }
        C1588470rKU.LJFF(C1588470rKU.LIZ(z, message, this.d), view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1588720rKt(View itemView, InterfaceC1588860rL7 processor, C1589640rMN c1589640rMN) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.b = processor;
        this.c = true;
        this.d = c1589640rMN;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(303));
        this.f = new ALambdaS863S0100000_32(this, 348);
        this.g = processor.LIZJ(new InterfaceC1589290rLo() { // from class: X.0rJ2
            @Override // X.InterfaceC1589290rLo
            public final void onViewClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                AudioChatTextMessage audioChatTextMessageInvoke = this.LIZ.f.invoke();
                if (audioChatTextMessageInvoke != null) {
                    audioChatTextMessageInvoke.LJJIJIIJI();
                }
            }

            @Override // X.InterfaceC1589290rLo
            public final boolean LIZ(View view, InterfaceC1581150r8g action, ClickableSpan span) {
                IBaseUser user;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(span, "span");
                if (action instanceof C1587610rJ6) {
                    AudioChatTextMessage audioChatTextMessageInvoke = this.LIZ.f.invoke();
                    if (audioChatTextMessageInvoke != null) {
                        C944170aZI.LIZJ("Audio Message Click");
                        RxBus.LIZJ().LIZ(new C1588690rKq(((IAudioChatMessage) audioChatTextMessageInvoke.LIZIZ).getAudioUrl(), ((IAudioChatMessage) audioChatTextMessageInvoke.LIZIZ).getAudioPath(), ((IAudioChatMessage) audioChatTextMessageInvoke.LIZIZ).getAudioDuration(), ((IAudioChatMessage) audioChatTextMessageInvoke.LIZIZ).getContent()));
                        audioChatTextMessageInvoke.LJJIL("business");
                    }
                    return true;
                }
                if (action instanceof InterfaceC1587600rJ5) {
                    AudioChatTextMessage audioChatTextMessageInvoke2 = this.LIZ.f.invoke();
                    if (audioChatTextMessageInvoke2 != null && (user = ((InterfaceC1587600rJ5) action).getUser()) != null) {
                        UserProfileEvent userProfileEvent = new UserProfileEvent(user);
                        userProfileEvent.setClickUserPosition("audio_chat_message");
                        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
                        RxBus.LIZJ().LIZ(userProfileEvent);
                        audioChatTextMessageInvoke2.LJJIL("text_user");
                    }
                    return true;
                }
                return false;
            }
        });
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 349));
        this.h = lazy;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 118));
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a6_);
        NoMoreSpaceTextView noMoreSpaceTextView = (NoMoreSpaceTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content);
        this.l = noMoreSpaceTextView;
        this.f3467m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a7h);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a7a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, (View.OnClickListener) lazy.getValue());
        this.n = imageView;
        noMoreSpaceTextView.setMovementMethod(C1214250hau.LIZ());
        noMoreSpaceTextView.setHighlightColor(0);
    }

    @Override // X.AbstractC1588890rLA
    public final void h2(AbstractC1587520rIx<?> message, int i, C1588990rLK c1588990rLK) {
        boolean z;
        String idString;
        String str;
        InterfaceC1589330rLs interfaceC1589330rLs;
        Intrinsics.checkNotNullParameter(message, "message");
        this.j = message;
        this.k.setTag(R.id._1d__res_0x7f0ab26b, message);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, this.g);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.k, (View.OnLongClickListener) this.i.getValue());
        KeyEvent.Callback callback = this.k;
        if ((callback instanceof InterfaceC1589330rLs) && (interfaceC1589330rLs = (InterfaceC1589330rLs) callback) != null) {
            interfaceC1589330rLs.setDispatchCallback(this);
        }
        AudioChatTextMessage audioChatTextMessage = (AudioChatTextMessage) message;
        int sendStatus = ((IAudioChatMessage) audioChatTextMessage.LIZIZ).getSendStatus();
        if (sendStatus != 0) {
            if (sendStatus != 1) {
                if (sendStatus == 2) {
                    final ImageView imageView = this.f3467m;
                    UIUtils.setViewVisibility(imageView, 0);
                    TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0rLb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            imageView.startAnimation((Animation) this.e.getValue());
                        }
                    });
                    UIUtils.setViewVisibility(this.n, 8);
                }
            } else {
                UIUtils.setViewVisibility(this.n, 0);
                UIUtils.setViewVisibility(this.f3467m, 8);
            }
        } else {
            UIUtils.setViewVisibility(this.n, 8);
            ImageView imageView2 = this.f3467m;
            UIUtils.setViewVisibility(imageView2, 8);
            imageView2.clearAnimation();
        }
        C1589280rLn c1589280rLnLIZ = this.b.LIZ(message, new C1589400rLz(true), new InterfaceC1589170rLc<AbstractC1587520rIx<?>>() { // from class: X.0rL4
            @Override // X.InterfaceC1589170rLc
            public final void LIZ(AbstractC1587520rIx<?> message2, C1589280rLn rendResult) {
                Intrinsics.checkNotNullParameter(message2, "message");
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                if (Intrinsics.areEqual(this.LIZ.k.getTag(R.id._1d__res_0x7f0ab26b), message2)) {
                    this.LIZ.l.setText(rendResult.LIZ);
                    this.LIZ.j2();
                }
            }
        });
        C1586990rI6 c1586990rI6 = c1589280rLnLIZ.LIZIZ;
        if (c1586990rI6 != null) {
            z = c1586990rI6.LIZ;
        } else {
            z = false;
        }
        this.q = z;
        NoMoreSpaceTextView noMoreSpaceTextView = this.l;
        CharSequence charSequence = c1589280rLnLIZ.LIZ;
        if (charSequence == null) {
            charSequence = "";
        }
        noMoreSpaceTextView.setText(charSequence);
        j2();
        C1586990rI6 c1586990rI62 = c1589280rLnLIZ.LIZIZ;
        if (c1586990rI62 != null && (str = c1586990rI62.LIZLLL) != null && !TextUtils.isEmpty(str)) {
            LiveAccessibilityHelper.LIZIZ(this.l, str, false);
        } else {
            C1592560rR5 c1592560rR5 = C1592560rR5.LIZ;
            Spannable spannable = c1589280rLnLIZ.LIZ;
            NoMoreSpaceTextView noMoreSpaceTextView2 = this.l;
            c1592560rR5.getClass();
            C1592560rR5.LIZ(spannable, noMoreSpaceTextView2, null);
        }
        if (c1588990rLK != null) {
            NoMoreSpaceTextView contentView = this.l;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            c1588990rLK.LIZ(contentView, true);
            ImageView sendingView = this.f3467m;
            Intrinsics.checkNotNullExpressionValue(sendingView, "sendingView");
            C1588990rLK.LIZIZ(c1588990rLK, sendingView);
            ImageView failView = this.n;
            Intrinsics.checkNotNullExpressionValue(failView, "failView");
            C1588990rLK.LIZIZ(c1588990rLK, failView);
        }
        i2(audioChatTextMessage, false);
        if (this.c && !((HashMap) message.LJIILIIL).containsKey("show_tag_for_anchor_fans_icon_show_logger")) {
            Map<String, String> mShowTagMap = message.LJIILIIL;
            Intrinsics.checkNotNullExpressionValue(mShowTagMap, "mShowTagMap");
            ((HashMap) mShowTagMap).put("show_tag_for_anchor_fans_icon_show_logger", "null");
            C1586990rI6 c1586990rI63 = c1589280rLnLIZ.LIZIZ;
            if (c1586990rI63 != null && (c1586990rI63.LIZIZ || c1586990rI63.LIZJ)) {
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                HashMap map = new HashMap();
                IBaseUser iBaseUserLJJIFFI = message.LJJIFFI();
                String str2 = "0";
                if (iBaseUserLJJIFFI == null || (idString = iBaseUserLJJIFFI.getIdString()) == null) {
                    idString = "0";
                }
                map.put("user_id", idString);
                map.put("show_type", UGCMonitor.EVENT_COMMENT);
                if (c1586990rI63.LIZIZ) {
                    str2 = ProfileManager.VERSION;
                }
                map.put("is_mutual", str2);
                middlewareLiveLoggerInst.sendLog("livesdk_fans_tag_show", map, new Object[0]);
            }
        }
        this.b.LIZIZ(message);
    }
}
