package X;

import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPP2FastSpeedConfig;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tVA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class ViewOnTouchListenerC1671970tVA implements View.OnTouchListener {
    public static final long j = C0UMS.LIZ();
    public final View a;
    public InterfaceC1671980tVB b;
    public View.OnClickListener c;
    public MotionEvent d;
    public float e;
    public float f;
    public boolean g;
    public boolean h;
    public final HandlerC1671960tV9 i;

    public final void LIZ() {
        this.g = false;
        if (QmiHandler.hasMessages2(this.i, 1)) {
            QmiHandler.removeMessages2(this.i, 1);
        }
        this.h = false;
        if (QmiHandler.hasMessages2(this.i, 2)) {
            QmiHandler.removeMessages2(this.i, 2);
        }
    }

    public ViewOnTouchListenerC1671970tVA(View originView) {
        Intrinsics.checkNotNullParameter(originView, "originView");
        this.a = originView;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0tV9
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                Float fValueOf = null;
                if (i != 1) {
                    if (i == 2) {
                        ViewOnTouchListenerC1671970tVA viewOnTouchListenerC1671970tVA = this.r;
                        viewOnTouchListenerC1671970tVA.h = true;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("enterLongPressMode, cur y: ");
                        MotionEvent motionEvent = viewOnTouchListenerC1671970tVA.d;
                        if (motionEvent != null) {
                            fValueOf = Float.valueOf(motionEvent.getY());
                        }
                        sb.append(fValueOf);
                        StringBuilderCache.release(sb);
                        return;
                    }
                    return;
                }
                ViewOnTouchListenerC1671970tVA viewOnTouchListenerC1671970tVA2 = this.r;
                MotionEvent motionEvent2 = viewOnTouchListenerC1671970tVA2.d;
                if (motionEvent2 == null) {
                    return;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent2.getDownTime(), motionEvent2.getEventTime(), motionEvent2.getAction(), viewOnTouchListenerC1671970tVA2.e, viewOnTouchListenerC1671970tVA2.f, motionEvent2.getMetaState());
                motionEventObtain.setAction(0);
                Intrinsics.checkNotNull(motionEventObtain);
                viewOnTouchListenerC1671970tVA2.g = true;
                HandlerC1671960tV9 handlerC1671960tV9 = viewOnTouchListenerC1671970tVA2.i;
                handlerC1671960tV9.sendMessageDelayed(handlerC1671960tV9.obtainMessage(2), LPP2FastSpeedConfig.LIZIZ());
                InterfaceC1671980tVB interfaceC1671980tVB = viewOnTouchListenerC1671970tVA2.b;
                if (interfaceC1671980tVB != null) {
                    interfaceC1671980tVB.onTouchEvent(motionEventObtain);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("enterPreLongPressMode, down y: ");
                sb2.append(motionEventObtain.getY());
                sb2.append(", cur y: ");
                MotionEvent motionEvent3 = viewOnTouchListenerC1671970tVA2.d;
                if (motionEvent3 != null) {
                    fValueOf = Float.valueOf(motionEvent3.getY());
                }
                sb2.append(fValueOf);
                StringBuilderCache.release(sb2);
            }
        };
        QmiHandler.setName2(transmitHandler, "SpeedControlTouchDetector_<init>");
        this.i = (HandlerC1671960tV9) transmitHandler;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(originView, this);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        boolean z;
        View.OnClickListener onClickListener;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        this.d = event;
        int actionMasked = event.getActionMasked();
        if (actionMasked != 1 && actionMasked != 3) {
            z = false;
            if (actionMasked == 0) {
                LIZ();
                HandlerC1671960tV9 handlerC1671960tV9 = this.i;
                handlerC1671960tV9.sendMessageDelayed(handlerC1671960tV9.obtainMessage(1), j);
                this.e = event.getX();
                this.f = event.getY();
                System.currentTimeMillis();
            }
        } else {
            z = true;
        }
        if (this.h) {
            InterfaceC1671980tVB interfaceC1671980tVB = this.b;
            if (interfaceC1671980tVB != null) {
                interfaceC1671980tVB.onTouchEvent(event);
            }
        } else if (!this.g && actionMasked == 1 && (onClickListener = this.c) != null) {
            onClickListener.onClick(this.a);
        }
        if (z) {
            LIZ();
            InterfaceC1671980tVB interfaceC1671980tVB2 = this.b;
            if (interfaceC1671980tVB2 != null) {
                interfaceC1671980tVB2.onTouchEvent(event);
            }
        }
        return true;
    }
}
