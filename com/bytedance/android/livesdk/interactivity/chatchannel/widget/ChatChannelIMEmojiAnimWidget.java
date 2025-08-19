package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.C1578490r4O;
import X.C1580320r7L;
import X.InterfaceC1579000r5D;
import X.InterfaceC1580200r79;
import X.InterfaceC1580710r7y;
import X.InterfaceC1606650rno;
import X.InterfaceC1702406ep;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelIMEmojiAnimWidget;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelIMEmojiAnimWidget extends RoomRecyclableWidget {
    public ViewGroup a;
    public InterfaceC1580200r79 b;
    public Disposable d;
    public final CompositeDisposable c = new CompositeDisposable();
    public long e = -1;
    public final Lazy f = LazyKt__LazyJVMKt.lazy((ChatChannelIMEmojiAnimWidget$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelIMEmojiAnimWidget$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ChatChannelIMEmojiAnimWidget$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final C1580320r7L g = new InterfaceC1606650rno() { // from class: X.0r7L
        @Override // X.InterfaceC1606650rno
        public final /* synthetic */ void LIZIZ(Map map) {
        }

        @Override // X.InterfaceC1606650rno
        public final /* synthetic */ void onFirstFrame() {
        }

        @Override // X.InterfaceC1606650rno
        public final void onEnd() {
            this.LIZ.Ig("player end");
        }

        @Override // X.InterfaceC1606650rno
        public final void onStart() {
            this.LIZ.Ig("player start");
        }

        @Override // X.InterfaceC1606650rno
        public final void onStop() {
            this.LIZ.Ig("player stop");
        }

        @Override // X.InterfaceC1606650rno
        public final void LIZ(int i, int i2) {
            ChatChannelIMEmojiAnimWidget chatChannelIMEmojiAnimWidget = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFileLoaded with=");
            sb.append(i);
            sb.append(" height=");
            sb.append(i2);
            chatChannelIMEmojiAnimWidget.Ig(StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC1606650rno
        public final void LIZJ(float f, float f2, float f3, float f4) {
            float fLJIIIZ;
            float f5;
            ChatChannelIMEmojiAnimWidget chatChannelIMEmojiAnimWidget = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateTextEffectPosition. w=");
            sb.append(f);
            sb.append(" h=");
            sb.append(f2);
            sb.append(" x=");
            sb.append(f3);
            sb.append(" y=");
            sb.append(f4);
            chatChannelIMEmojiAnimWidget.Ig(StringBuilderCache.release(sb));
            float fLJIL = 0.0f;
            if (f > 0.0f && f2 > 0.0f) {
                ViewGroup viewGroup = this.LIZ.a;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playerView");
                    viewGroup = null;
                }
                if (PadConfigUtils.LIZJ()) {
                    if (OrientationUtils.LJIIL()) {
                        fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(155);
                        f5 = 0.3f;
                    } else {
                        fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(155);
                        f5 = 0.5f;
                    }
                    fLJIL = f5 * fLJIIIZ;
                } else if (this.LIZ.isScreenPortrait()) {
                    fLJIL = (C1621630sBy.LJIL() - f2) + UtilityKotlinExtentionsKt.LJIIIZ(155);
                }
                viewGroup.setTranslationY(fLJIL);
            }
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38ce;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Kg("onUnload");
        this.b = null;
        this.c.clear();
        QmiHandler.removeCallbacksAndMessages2((Handler) this.f.getValue(), null);
    }

    public final void Ig(String str) {
        ALogger.i("ChatChannelIMEmojiAnimWidget", str);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.dch);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void Kg(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release. reason=");
        sb.append(str);
        Ig(StringBuilderCache.release(sb));
        this.e = -1L;
        InterfaceC1580200r79 interfaceC1580200r79 = this.b;
        if (interfaceC1580200r79 != null) {
            interfaceC1580200r79.release();
        }
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1580710r7y interfaceC1580710r7yLIZ;
        InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epMS;
        Ig("onLoad");
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (interfaceC1580710r7yLIZ = C1578490r4O.LIZ(dataContext)) != null && (interfaceC1702406epMS = interfaceC1580710r7yLIZ.MS()) != null) {
            interfaceC1702406epMS.LIZ(new ALambdaS916S0100000_32(this, 617));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Jg(long r5) {
        /*
            r4 = this;
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onChannelPageVisible. curChannelId="
            r2.append(r0)
            long r0 = r4.e
            r2.append(r0)
            java.lang.String r0 = " channelId="
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r4.Ig(r0)
            long r1 = r4.e
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L24
            return
        L24:
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 > 0) goto L3e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "invalid channelId "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.Kg(r0)
            return
        L3e:
            r4.e = r5
            io.reactivex.disposables.Disposable r0 = r4.d
            if (r0 == 0) goto L47
            r0.dispose()
        L47:
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r4.getDataContext()
            X.0r5D r0 = com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils.LIZIZ(r0)
            if (r0 == 0) goto L81
            X.0r5V r0 = r0.PB(r5)
            if (r0 == 0) goto L81
            X.0r6C r0 = r0.LJIL()
            if (r0 == 0) goto L81
            com.bytedance.android.live.core.arch.mvvm.PropertyOwner<X.0r6I> r1 = r0.d
            r1.getClass()
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.subscribeOn(r0)
            if (r3 == 0) goto L81
            kotlin.jvm.internal.ALambdaS916S0100000_32 r2 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 614(0x266, float:8.6E-43)
            r2.<init>(r4, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 290(0x122, float:4.06E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
        L7e:
            r4.d = r0
            return
        L81:
            r0 = 0
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelIMEmojiAnimWidget.Jg(long):void");
    }
}
