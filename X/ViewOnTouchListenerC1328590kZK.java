package X;

import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kZK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewOnTouchListenerC1328590kZK implements View.OnTouchListener, WeakHandler.IHandler {
    public final List<C2405221Iyz> a;
    public final InterfaceC1328610kZM b;
    public final InterfaceC1328600kZL c;
    public float d;
    public float e;
    public final int f;
    public final int g;
    public final int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public MotionEvent l;

    /* renamed from: m, reason: collision with root package name */
    public MotionEvent f3194m;
    public int n;
    public final WeakHandler o;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 0) {
            InterfaceC1328600kZL interfaceC1328600kZL = this.c;
            InterfaceC1328610kZM interfaceC1328610kZM = this.b;
            if (interfaceC1328610kZM != null) {
                interfaceC1328610kZM.getCurPosition();
            }
            Intrinsics.checkNotNull(message.obj, "null cannot be cast to non-null type android.view.MotionEvent");
            interfaceC1328600kZL.LJIIIZ();
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf;
        WeakHandler weakHandler;
        Message messageObtainMessage;
        long eventTime;
        WeakHandler weakHandler2;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                WeakHandler weakHandler3 = this.o;
                if (weakHandler3 != null && QmiHandler.hasMessages2(weakHandler3, 0) && (weakHandler2 = this.o) != null) {
                    QmiHandler.removeMessages2(weakHandler2, 0);
                }
                MotionEvent motionEvent2 = this.l;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.l = MotionEvent.obtain(motionEvent);
                this.j = true;
                this.i = true;
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                this.n = -1;
                Iterator it = CollectionsKt__ReversedViewsKt.asReversed(this.a).iterator();
                if (!it.hasNext()) {
                    return false;
                }
                it.next().getClass();
                InterfaceC1328610kZM interfaceC1328610kZM = this.b;
                if (interfaceC1328610kZM != null) {
                    interfaceC1328610kZM.getCurPosition();
                    throw null;
                }
                throw null;
            }
            if (numValueOf.intValue() == 2) {
                int x = (int) (motionEvent.getX() - this.d);
                int y = (int) (motionEvent.getY() - this.e);
                int i = (x * x) + (y * y);
                if (i > this.g || Math.abs(x) >= this.f) {
                    this.j = false;
                    WeakHandler weakHandler4 = this.o;
                    if (weakHandler4 != null) {
                        QmiHandler.removeMessages2(weakHandler4, 0);
                    }
                }
                if (i > this.h) {
                    this.i = false;
                    return false;
                }
            } else if (numValueOf.intValue() == 1 && this.j) {
                this.k = false;
                MotionEvent motionEvent3 = this.l;
                MotionEvent motionEvent4 = this.f3194m;
                if (motionEvent3 != null && motionEvent4 != null && motionEvent != null && this.i) {
                    long eventTime2 = motionEvent.getEventTime() - motionEvent4.getEventTime();
                    if (eventTime2 <= ViewConfiguration.getDoubleTapTimeout() && eventTime2 >= 40) {
                        int x2 = ((int) motionEvent3.getX()) - ((int) motionEvent.getX());
                        int y2 = ((int) motionEvent3.getY()) - ((int) motionEvent.getY());
                        if ((x2 * x2) + (y2 * y2) < this.h) {
                            this.k = true;
                            InterfaceC1328600kZL interfaceC1328600kZL = this.c;
                            InterfaceC1328610kZM interfaceC1328610kZM2 = this.b;
                            if (interfaceC1328610kZM2 != null) {
                                interfaceC1328610kZM2.getCurPosition();
                            }
                            interfaceC1328600kZL.LJ(this.n, this.l);
                        }
                    }
                }
                if (!this.k && this.l != null && motionEvent != null && this.j && (weakHandler = this.o) != null && (messageObtainMessage = weakHandler.obtainMessage(0)) != null) {
                    messageObtainMessage.obj = this.l;
                    WeakHandler weakHandler5 = this.o;
                    if (weakHandler5 != null) {
                        long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout() - motionEvent.getEventTime();
                        MotionEvent motionEvent5 = this.l;
                        if (motionEvent5 != null) {
                            eventTime = motionEvent5.getEventTime();
                        } else {
                            eventTime = 0;
                        }
                        weakHandler5.sendMessageDelayed(messageObtainMessage, doubleTapTimeout + eventTime);
                    }
                }
                MotionEvent motionEvent6 = this.f3194m;
                if (motionEvent6 != null) {
                    motionEvent6.recycle();
                }
                this.f3194m = MotionEvent.obtain(motionEvent);
                return false;
            }
        }
        return false;
    }

    public ViewOnTouchListenerC1328590kZK(FragmentActivity activity, List interactStickers, InteractStickerParams interactStickerParams, InterfaceC1328610kZM interfaceC1328610kZM, InterfaceC1328600kZL clickHandle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(interactStickers, "interactStickers");
        Intrinsics.checkNotNullParameter(clickHandle, "clickHandle");
        this.a = interactStickers;
        this.b = interfaceC1328610kZM;
        this.c = clickHandle;
        int scaledDoubleTapSlop = ViewConfiguration.get(activity).getScaledDoubleTapSlop();
        int scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop() * 3;
        this.f = scaledTouchSlop;
        this.g = scaledTouchSlop * scaledTouchSlop;
        this.h = scaledDoubleTapSlop * scaledDoubleTapSlop;
        this.n = -1;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "WidgetOnTouchListener_<init>_mHandler");
        this.o = weakHandler;
    }
}
