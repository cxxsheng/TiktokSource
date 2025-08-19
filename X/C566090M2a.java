package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0M2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566090M2a extends DmtStatusView {
    public final List<View> a;
    public final List<InterfaceC550730Lc4> b;
    public int c;
    public int d;
    public Integer e;
    public ViewGroup.LayoutParams f;
    public boolean g;

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public final DmtStatusView.Builder newBuilder() {
        return null;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public final boolean isLoading() {
        if (this.c == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public final boolean isShowingEmpty() {
        if (this.c == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public final boolean isReset() {
        if (this.c == -1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public final boolean isShowingError() {
        if (this.c == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public final void reset() {
        int i = this.c;
        if (i == -1) {
            return;
        }
        View view = (View) ((ArrayList) this.a).get(i);
        if (view != null) {
            view.setVisibility(8);
        }
        setVisibility(8);
        this.c = -1;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView, com.bytedance.ies.dmt.ui.common.IColorChangeListener
    public final void onColorModeChange(int i) {
        updateColorMode(i);
    }

    public void setLoadingViewLayoutParams(FrameLayout.LayoutParams layoutParams) {
        this.f = layoutParams;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public void setBuilder(DmtStatusView.Builder builder) {
    }

    public C566090M2a(Context context) {
        super(context);
        this.a = new ArrayList(3);
        this.b = new ArrayList(3);
        this.c = -1;
        this.d = -1;
        this.e = null;
        this.f = null;
        this.g = false;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.LazyDmtStatusView", "com_ss_android_ugc_aweme_feed_ui_LazyDmtStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public void setStatus(int i) {
        View view;
        int i2 = this.c;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0 && (view = (View) ((ArrayList) this.a).get(i2)) != null) {
            view.setVisibility(8);
        }
        if (i >= 0) {
            setVisibility(0);
            View viewLIZ = LIZ(i);
            if (viewLIZ != null) {
                viewLIZ.setVisibility(0);
            }
        } else {
            setVisibility(8);
        }
        this.c = i;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView, com.bytedance.ies.dmt.ui.widget.IScreenSizeView
    public void setUseScreenHeight(int i) {
        View view = (View) ((ArrayList) this.a).get(0);
        if (view instanceof DmtLoadingLayout) {
            ((DmtLoadingLayout) view).setUseScreenHeight(i);
        }
        View view2 = (View) ((ArrayList) this.a).get(1);
        if (view2 instanceof DmtDefaultView) {
            ((DmtDefaultView) view2).setUseScreenHeight(i);
        }
        View view3 = (View) ((ArrayList) this.a).get(2);
        if ((view3 instanceof DmtDefaultView) && !this.g) {
            ((DmtDefaultView) view3).setUseScreenHeight(i);
        }
        this.e = Integer.valueOf(i);
    }

    public final void updateColorMode(int i) {
        if (i >= 0 && this.d != i) {
            this.d = i;
            View view = (View) ((ArrayList) this.a).get(0);
            if (view instanceof DmtLoadingLayout) {
                ((DmtLoadingLayout) view).onColorModeChange(this.d);
            }
            View view2 = (View) ((ArrayList) this.a).get(1);
            if (view2 instanceof DmtDefaultView) {
                ((DmtDefaultView) view2).onColorModeChange(this.d);
            }
            View view3 = (View) ((ArrayList) this.a).get(2);
            if (view3 instanceof DmtDefaultView) {
                ((DmtDefaultView) view3).onColorModeChange(this.d);
            }
        }
    }

    public final View LIZ(int i) {
        ViewGroup.LayoutParams layoutParams;
        View viewLIZ = (View) ((ArrayList) this.a).get(i);
        if (viewLIZ == null && ((ArrayList) this.b).get(i) != null) {
            InterfaceC550730Lc4 interfaceC550730Lc4 = (InterfaceC550730Lc4) ((ArrayList) this.b).get(i);
            ((ArrayList) this.b).set(i, null);
            viewLIZ = interfaceC550730Lc4.LIZ(this);
            if ((viewLIZ instanceof DmtDefaultView) && getForceDarkTheme().booleanValue()) {
                ((DmtDefaultView) viewLIZ).LIZJ(Boolean.TRUE);
            }
            if (viewLIZ != null) {
                ((ArrayList) this.a).set(i, viewLIZ);
                Integer num = this.e;
                if (num != null) {
                    if (i == 0) {
                        if (viewLIZ instanceof DmtLoadingLayout) {
                            ((DmtLoadingLayout) viewLIZ).setUseScreenHeight(num.intValue());
                        }
                    } else if (i == 1) {
                        if (viewLIZ instanceof DmtDefaultView) {
                            ((DmtDefaultView) viewLIZ).setUseScreenHeight(num.intValue());
                        }
                    } else if (i == 2 && (viewLIZ instanceof DmtDefaultView) && !this.g) {
                        ((DmtDefaultView) viewLIZ).setUseScreenHeight(num.intValue());
                    }
                }
                int i2 = this.d;
                if (i2 > 0) {
                    if (i == 0) {
                        if (viewLIZ instanceof DmtLoadingLayout) {
                            ((DmtLoadingLayout) viewLIZ).onColorModeChange(i2);
                        }
                    } else if (i == 1) {
                        if (viewLIZ instanceof DmtDefaultView) {
                            ((DmtDefaultView) viewLIZ).onColorModeChange(i2);
                        }
                    } else if (i == 2 && (viewLIZ instanceof DmtDefaultView)) {
                        ((DmtDefaultView) viewLIZ).onColorModeChange(i2);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, new FrameLayout.LayoutParams(-1, -1));
                if (i == 0 && (layoutParams = this.f) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
                }
                viewLIZ.setVisibility(8);
                addView(viewLIZ);
            }
        }
        return viewLIZ;
    }

    public final void LIZIZ(InterfaceC550730Lc4 interfaceC550730Lc4, InterfaceC550730Lc4 interfaceC550730Lc42, InterfaceC550730Lc4 interfaceC550730Lc43) {
        ((ArrayList) this.a).add(0, null);
        ((ArrayList) this.a).add(1, null);
        ((ArrayList) this.a).add(2, null);
        ((ArrayList) this.b).add(0, interfaceC550730Lc4);
        ((ArrayList) this.b).add(1, interfaceC550730Lc42);
        ((ArrayList) this.b).add(2, interfaceC550730Lc43);
        if (this.d < 0) {
            this.d = C1485805kz.LIZ.LIZ;
        }
    }
}
