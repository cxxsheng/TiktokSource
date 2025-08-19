package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageTyper;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277851Dz2 extends C1E16 {
    public final View a;
    public final HSImageView b;
    public final HSImageView c;
    public final TextView d;
    public final TextView e;
    public final SimpleDraweeView f;
    public String g;
    public final String h;
    public final FormatLiveServiceLogic i;
    public final FormatLiveLogServiceLogic j;
    public final IFormatLiveMessageApi k;
    public C1E1A l;

    /* renamed from: m, reason: collision with root package name */
    public ViewTreeObserverOnGlobalLayoutListenerC2277391DyI f4753m;
    public int n;
    public final String o;
    public final C2277861Dz3 p;

    @Override // X.C1E16
    public final void onViewDetachedFromWindow() {
        i2();
        C1E1A c1e1a = this.l;
        if (c1e1a != null) {
            c1e1a.LJIILLIIL = null;
            FormatLiveMessageTyper formatLiveMessageTyper = c1e1a.LJIJ;
            if (formatLiveMessageTyper != null) {
                formatLiveMessageTyper.LIZJ = null;
            }
        }
    }

    public final void i2() {
        try {
            ViewTreeObserverOnGlobalLayoutListenerC2277391DyI viewTreeObserverOnGlobalLayoutListenerC2277391DyI = this.f4753m;
            Unit unit = null;
            if (viewTreeObserverOnGlobalLayoutListenerC2277391DyI != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC2277391DyI);
                this.f4753m = null;
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.l.ri.int1.cleanscreen.mes.vh.FormatLiveChatMsgViewHolderV2", "removeHeightChangeListener", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1E16
    public final void unbind() {
        Animatable animatable;
        this.b.setImageURI("");
        this.d.setText("");
        this.e.setText("");
        DraweeController controller = this.f.getController();
        if (controller != null && (animatable = controller.getAnimatable()) != null) {
            animatable.stop();
        }
        this.f.setController(null);
        this.n = 0;
        i2();
        this.g = null;
    }

    @Override // X.C1E16
    public final void onViewAttachedToWindow() {
        int i;
        Spannable spannable;
        CharSequence charSequence;
        C1E1A c1e1a = this.l;
        if (c1e1a != null) {
            i = c1e1a.LJIIZILJ;
        } else {
            i = 2;
        }
        String str = this.o;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewAttachedToWindow ");
        sb.append(i);
        sb.append(" curTyperText：");
        C1E1A c1e1a2 = this.l;
        SpannableString spannableString = null;
        if (c1e1a2 != null) {
            spannable = c1e1a2.LJIILL;
        } else {
            spannable = null;
        }
        sb.append((Object) spannable);
        sb.append(" text: ");
        C1E1A c1e1a3 = this.l;
        if (c1e1a3 != null) {
            spannableString = c1e1a3.LIZ;
        }
        sb.append((Object) spannableString);
        ALogger.i(str, StringBuilderCache.release(sb));
        C1E1A c1e1a4 = this.l;
        if (c1e1a4 != null) {
            if (c1e1a4.LJIILIIL || c1e1a4.LJIJJ) {
                TextView textView = this.e;
                if (c1e1a4 == null || (charSequence = c1e1a4.LJIILL) == null) {
                    charSequence = "";
                }
                textView.setText(charSequence);
                C1E1A c1e1a5 = this.l;
                if (c1e1a5 != null) {
                    C2277861Dz3 streamObserver = this.p;
                    Intrinsics.checkNotNullParameter(streamObserver, "streamObserver");
                    c1e1a5.LJIILLIIL = streamObserver;
                    FormatLiveMessageTyper formatLiveMessageTyper = c1e1a5.LJIJ;
                    if (formatLiveMessageTyper != null) {
                        formatLiveMessageTyper.LIZJ = streamObserver;
                    }
                }
                this.f4753m = new ViewTreeObserverOnGlobalLayoutListenerC2277391DyI(this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.a.getViewTreeObserver(), this.f4753m);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.1Dz3] */
    public C2277851Dz2(View msgView) {
        super(msgView);
        Intrinsics.checkNotNullParameter(msgView, "msgView");
        this.a = msgView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(msgView, R.id.kvz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(msgView, R.id.kvw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(msgView, R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(msgView, R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(msgView, R.id.wz7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/format-client-resource/format_live_explain_subtitle_loading_anim.webp");
        this.h = StringBuilderCache.release(sb);
        Context context = msgView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RipsScene ripsScene = RipsScene.FamiliarList;
        this.i = (FormatLiveServiceLogic) RipsDslKt.getRipsService(context, FormatLiveServiceLogic.class, ripsScene);
        Context context2 = msgView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.j = (FormatLiveLogServiceLogic) RipsDslKt.getRipsService(context2, FormatLiveLogServiceLogic.class, ripsScene);
        Context context3 = msgView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.k = (IFormatLiveMessageApi) RipsDslKt.getRipsService(context3, IFormatLiveMessageApi.class, ripsScene);
        this.o = "FormatLiveChatMsgViewHolderV2";
        this.p = new C1E1M() { // from class: X.1Dz3
            @Override // X.C1E1M
            public final void LIZ() {
            }

            @Override // X.C1E1M
            public final void LIZIZ() {
                ALogger.i(this.LIZ.o, "onStreamEnd");
                this.LIZ.i2();
                C2277851Dz2 c2277851Dz2 = this.LIZ;
                C1E1A c1e1a = c2277851Dz2.l;
                SpannableString spannableString = null;
                if (c1e1a != null) {
                    c1e1a.LJIILLIIL = null;
                    FormatLiveMessageTyper formatLiveMessageTyper = c1e1a.LJIJ;
                    if (formatLiveMessageTyper != null) {
                        formatLiveMessageTyper.LIZJ = null;
                    }
                }
                TextView textView = c2277851Dz2.e;
                if (c1e1a != null) {
                    spannableString = c1e1a.LIZ;
                }
                textView.setText(spannableString);
            }

            @Override // X.C1E1M
            public final void LIZJ() {
                ALogger.i(this.LIZ.o, "onStreamInterrupt");
                this.LIZ.i2();
                C2277851Dz2 c2277851Dz2 = this.LIZ;
                C1E1A c1e1a = c2277851Dz2.l;
                SpannableString spannableString = null;
                if (c1e1a != null) {
                    c1e1a.LJIILLIIL = null;
                    FormatLiveMessageTyper formatLiveMessageTyper = c1e1a.LJIJ;
                    if (formatLiveMessageTyper != null) {
                        formatLiveMessageTyper.LIZJ = null;
                    }
                }
                TextView textView = c2277851Dz2.e;
                if (c1e1a != null) {
                    spannableString = c1e1a.LIZ;
                }
                textView.setText(spannableString);
            }

            @Override // X.C1E1M
            public final void LIZLLL(Spannable data) {
                Intrinsics.checkNotNullParameter(data, "data");
                String str = this.LIZ.o;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onStreamUpdate ");
                sb2.append((Object) data);
                ALogger.d(str, StringBuilderCache.release(sb2));
                this.LIZ.e.setText(data);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    @Override // X.C1E16
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage r11) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2277851Dz2.h2(com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage):void");
    }
}
