package X;

import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566100M2b extends DmtStatusView {
    public final List<View> a;
    public final List<InterfaceC566110M2c> b;
    public int c;
    public int d;
    public Integer e;
    public boolean f;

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
        View view = (View) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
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

    public final void setInterceptSetUseScreenHeight(boolean z) {
        this.f = z;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public void setBuilder(DmtStatusView.Builder builder) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.opt.SeriesLazyStatusView", "com_ss_android_ugc_aweme_playlet_optimize_SeriesLazyStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView, com.bytedance.ies.dmt.ui.widget.IScreenSizeView
    public void setUseScreenHeight(int i) {
        View view = (View) CollectionsKt___CollectionsKt.getOrNull(this.a, 0);
        if (view instanceof DmtLoadingLayout) {
            ((DmtLoadingLayout) view).setUseScreenHeight(i);
        }
        View view2 = (View) CollectionsKt___CollectionsKt.getOrNull(this.a, 1);
        if (view2 instanceof DmtDefaultView) {
            ((DmtDefaultView) view2).setUseScreenHeight(i);
        }
        View view3 = (View) CollectionsKt___CollectionsKt.getOrNull(this.a, 2);
        if ((view3 instanceof DmtDefaultView) && !this.f) {
            ((DmtDefaultView) view3).setUseScreenHeight(i);
        }
        this.e = Integer.valueOf(i);
    }

    public final void updateColorMode(int i) {
        if (i >= 0 && this.d != i) {
            this.d = i;
            View view = (View) CollectionsKt___CollectionsKt.getOrNull(this.a, 0);
            if (view instanceof DmtLoadingLayout) {
                ((DmtLoadingLayout) view).onColorModeChange(this.d);
            }
            View view2 = (View) CollectionsKt___CollectionsKt.getOrNull(this.a, 1);
            if (view2 instanceof DmtDefaultView) {
                ((DmtDefaultView) view2).onColorModeChange(this.d);
            }
            View view3 = (View) CollectionsKt___CollectionsKt.getOrNull(this.a, 2);
            if (view3 instanceof DmtDefaultView) {
                ((DmtDefaultView) view3).onColorModeChange(this.d);
            }
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public void setStatus(int i) {
        View view;
        int i2 = this.c;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0 && (view = (View) CollectionsKt___CollectionsKt.getOrNull(this.a, i2)) != null) {
            view.setVisibility(8);
        }
        if (i >= 0) {
            setVisibility(0);
            View viewLIZ = (View) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
            if (viewLIZ == null) {
                if (CollectionsKt___CollectionsKt.getOrNull(this.b, i) != null) {
                    InterfaceC566110M2c interfaceC566110M2c = (InterfaceC566110M2c) ((ArrayList) this.b).get(i);
                    ((ArrayList) this.b).set(i, null);
                    Intrinsics.checkNotNull(interfaceC566110M2c);
                    viewLIZ = interfaceC566110M2c.LIZ();
                    if ((viewLIZ instanceof DmtDefaultView) && getForceDarkTheme().booleanValue()) {
                        ((DmtDefaultView) viewLIZ).LIZJ(Boolean.TRUE);
                    }
                    if (viewLIZ != null) {
                        ((ArrayList) this.a).set(i, viewLIZ);
                        Integer num = this.e;
                        if (num != null) {
                            if (i == 0) {
                                if (viewLIZ instanceof DmtLoadingLayout) {
                                    Intrinsics.checkNotNull(num);
                                    ((DmtLoadingLayout) viewLIZ).setUseScreenHeight(num.intValue());
                                }
                            } else if (i == 1) {
                                if (viewLIZ instanceof DmtDefaultView) {
                                    Intrinsics.checkNotNull(num);
                                    ((DmtDefaultView) viewLIZ).setUseScreenHeight(num.intValue());
                                }
                            } else if (i == 2 && (viewLIZ instanceof DmtDefaultView) && !this.f) {
                                Intrinsics.checkNotNull(num);
                                ((DmtDefaultView) viewLIZ).setUseScreenHeight(num.intValue());
                            }
                        }
                        int i3 = this.d;
                        if (i3 > 0) {
                            if (i == 0) {
                                if (viewLIZ instanceof DmtLoadingLayout) {
                                    ((DmtLoadingLayout) viewLIZ).onColorModeChange(i3);
                                }
                            } else if (i == 1) {
                                if (viewLIZ instanceof DmtDefaultView) {
                                    ((DmtDefaultView) viewLIZ).onColorModeChange(i3);
                                }
                            } else if (i == 2 && (viewLIZ instanceof DmtDefaultView)) {
                                ((DmtDefaultView) viewLIZ).onColorModeChange(i3);
                            }
                        }
                        viewLIZ.setVisibility(8);
                        addView(viewLIZ);
                        viewLIZ.setVisibility(0);
                    }
                }
            } else {
                viewLIZ.setVisibility(0);
            }
        } else {
            setVisibility(8);
        }
        this.c = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C566100M2b(FragmentActivity context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList(3);
        this.b = new ArrayList(3);
        this.c = -1;
        this.d = -1;
    }

    public final void LIZ(C550870LcI c550870LcI, C0M2O c0m2o, InterfaceC566110M2c interfaceC566110M2c) {
        ((ArrayList) this.a).add(0, null);
        ((ArrayList) this.a).add(1, null);
        ((ArrayList) this.a).add(2, null);
        ((ArrayList) this.b).add(0, c550870LcI);
        ((ArrayList) this.b).add(1, c0m2o);
        ((ArrayList) this.b).add(2, interfaceC566110M2c);
        if (this.d < 0) {
            this.d = C1485805kz.LIZ.LIZ;
        }
    }
}
