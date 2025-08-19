package com.bytedance.android.livesdk.chatroom.widget;

import X.C04E4;
import X.C0XNL;
import X.C1590920rOR;
import X.C1590940rOT;
import X.C1591220rOv;
import X.InterfaceC1591240rOx;
import X.InterfaceC1591310rP4;
import X.InterfaceC1591320rP5;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.chatroom.widget.touchtrans.IMotionEventViewGroupParent;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;

/* loaded from: classes27.dex */
public class LiveMessageRecyclerView extends RecyclerView {
    public float a;
    public float b;
    public float c;
    public float d;
    public int e;
    public boolean f;
    public int g;
    public WeakReference<IMotionEventViewGroupParent> h;
    public InterfaceC1591240rOx i;
    public InterfaceC1591310rP4 j;
    public InterfaceC1591320rP5 k;

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return super.getBottomFadingEdgeStrength();
    }

    public final void LJJ() {
        boolean z;
        LiveMessageRecyclerView liveMessageRecyclerView;
        RecyclerView.Adapter<?> adapter;
        C1590920rOR c1590920rOR;
        if (getVisibility() == 0 && getWindowVisibility() == 0 && isAttachedToWindow()) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1591310rP4 interfaceC1591310rP4 = this.j;
        if (interfaceC1591310rP4 != null) {
            TextMessageWidget textMessageWidget = ((C1591220rOv) interfaceC1591310rP4).LIZ;
            if (!z) {
                textMessageWidget.getClass();
            } else {
                if (!textMessageWidget.isViewValid() || (liveMessageRecyclerView = textMessageWidget.o) == null || (adapter = liveMessageRecyclerView.getAdapter()) == null || (c1590920rOR = textMessageWidget.f6663Y) == null) {
                    return;
                }
                c1590920rOR.LIZ(adapter);
            }
        }
    }

    public void setCanScrollUp(boolean z) {
        this.f = z;
    }

    public void setOnCustomVisibleChangedListener(InterfaceC1591310rP4 interfaceC1591310rP4) {
        this.j = interfaceC1591310rP4;
    }

    public void setOnHeightChangeListener(InterfaceC1591320rP5 interfaceC1591320rP5) {
        this.k = interfaceC1591320rP5;
    }

    public void setOnVisibilityChangedListener(InterfaceC1591240rOx interfaceC1591240rOx) {
        this.i = interfaceC1591240rOx;
    }

    public void setOverScrollTransEdge(int i) {
        this.g = i;
    }

    public void setScrollBehavior(int i) {
        this.e = i;
    }

    public void setTouchTransmitParent(WeakReference<IMotionEventViewGroupParent> weakReference) {
        this.h = weakReference;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        LJJ();
    }

    public void setTouchTransmitParent(IMotionEventViewGroupParent iMotionEventViewGroupParent) {
        this.h = new WeakReference<>(iMotionEventViewGroupParent);
    }

    public final void LJIJJLI(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter == null) {
            ALogger.w("textmessage", "on set adapter null");
            if (!MainThreadPostUtils.LIZ()) {
                SafetyGuard.ensureNotReachHere(new IllegalStateException("on set adapter null in sub thread"), "textmessage adapter null");
            }
        }
        super.setAdapter(adapter);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.LiveMessageRecyclerView", "com_bytedance_android_livesdk_chatroom_widget_LiveMessageRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        WeakReference<IMotionEventViewGroupParent> weakReference;
        IMotionEventViewGroupParent iMotionEventViewGroupParent;
        ViewParent parent;
        if (motionEvent.getAction() == 0) {
            ViewParent parent2 = getParent();
            while (true) {
                if (parent2 != null) {
                    if (!(parent2 instanceof C04E4)) {
                        parent2 = parent2.getParent();
                    } else {
                        ((C04E4) parent2).setDisallowInterceptOnce(true);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        int i = this.e;
        if (i != 1) {
            if (i != 2) {
                if (motionEvent.getAction() == 0 && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else {
                this.b = motionEvent.getY();
                if (motionEvent.getAction() == 0) {
                    float y = motionEvent.getY();
                    this.a = y;
                    this.d = y;
                    this.c = 0.0f;
                } else if (motionEvent.getAction() == 2) {
                    if (!canScrollVertically(1)) {
                        this.c += this.b - this.d;
                    } else {
                        this.c = 0.0f;
                    }
                    this.d = this.b;
                    if (Math.abs(this.c) > this.g && !canScrollVertically(1)) {
                        LJIJJLI(false);
                        if (getParent() != null && (weakReference = this.h) != null && (iMotionEventViewGroupParent = weakReference.get()) != null) {
                            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                            MotionEvent motionEventCreateLastPosMotionEvent = iMotionEventViewGroupParent.createLastPosMotionEvent();
                            motionEventCreateLastPosMotionEvent.setAction(0);
                            motionEventCreateLastPosMotionEvent.offsetLocation(0.0f, iMotionEventViewGroupParent.getViewTouchSlop() + 1.0f);
                            iMotionEventViewGroupParent.dispatchCustomTouchEvent(motionEventCreateLastPosMotionEvent);
                            motionEventCreateLastPosMotionEvent.recycle();
                            return zDispatchTouchEvent;
                        }
                    } else {
                        LJIJJLI(true);
                    }
                } else {
                    this.c = 0.0f;
                }
                return super.dispatchTouchEvent(motionEvent);
            }
        } else {
            this.b = motionEvent.getY();
            if (motionEvent.getAction() == 0) {
                this.a = motionEvent.getY();
            } else if (motionEvent.getAction() == 2) {
                float f = this.b - this.a;
                if (this.f) {
                    if (f < 0.0f && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) == 0) {
                        LJIJJLI(false);
                    } else {
                        LJIJJLI(true);
                    }
                } else if (Math.abs(f) > 0.0f && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) == 0) {
                    LJIJJLI(false);
                } else {
                    LJIJJLI(true);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public LiveMessageRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = 300;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        InterfaceC1591240rOx interfaceC1591240rOx = this.i;
        if (interfaceC1591240rOx != null) {
            interfaceC1591240rOx.LIZ();
        }
        LJJ();
    }

    public LiveMessageRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = 300;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        InterfaceC1591320rP5 interfaceC1591320rP5;
        super.onSizeChanged(i, i2, i3, i4);
        if (i4 != i2 && (interfaceC1591320rP5 = this.k) != null) {
            ((C1590940rOT) interfaceC1591320rP5).LIZ(i4, i2);
        }
    }
}
