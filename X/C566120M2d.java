package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.IScreenSizeView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M2d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566120M2d extends DmtStatusView {
    public int a;
    public final Map<Integer, C566130M2e> b;

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView, com.bytedance.ies.dmt.ui.widget.IScreenSizeView
    public void setUseScreenHeight(int i) {
        this.a = i;
        super.setUseScreenHeight(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C566120M2d(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.FollowLazyDmtStatusView", "com_ss_android_ugc_aweme_feed_widget_FollowLazyDmtStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public void setStatus(int i) {
        C566130M2e c566130M2eRemove;
        if (getStatusView(i) == null && (c566130M2eRemove = this.b.remove(Integer.valueOf(i))) != null) {
            DmtStatusView.Builder builderNewBuilder = newBuilder();
            View viewLIZIZ = c566130M2eRemove.LIZIZ();
            if (viewLIZIZ != 0) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    builderNewBuilder.LJII(viewLIZIZ);
                                }
                            } else {
                                builderNewBuilder.LJFF(viewLIZIZ);
                            }
                        } else {
                            builderNewBuilder.setErrorView(viewLIZIZ);
                        }
                    } else {
                        builderNewBuilder.setEmptyView(viewLIZIZ);
                    }
                } else {
                    builderNewBuilder.LJIIIZ(viewLIZIZ);
                }
                int i2 = this.a;
                if (i2 >= 0 && (viewLIZIZ instanceof IScreenSizeView)) {
                    ((IScreenSizeView) viewLIZIZ).setUseScreenHeight(i2);
                }
            } else {
                DmtDefaultStatus dmtDefaultStatusLIZ = c566130M2eRemove.LIZ();
                if (dmtDefaultStatusLIZ != 0) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i == 4) {
                                        builderNewBuilder.LJIIIIZZ(dmtDefaultStatusLIZ);
                                    }
                                } else {
                                    builderNewBuilder.LJI(dmtDefaultStatusLIZ);
                                }
                            } else {
                                builderNewBuilder.setErrorViewStatus(dmtDefaultStatusLIZ);
                            }
                        } else {
                            builderNewBuilder.setEmptyViewStatus(dmtDefaultStatusLIZ);
                        }
                        int i3 = this.a;
                        if (i3 >= 0 && (dmtDefaultStatusLIZ instanceof IScreenSizeView)) {
                            ((IScreenSizeView) dmtDefaultStatusLIZ).setUseScreenHeight(i3);
                        }
                    } else {
                        throw new IllegalStateException("loading 不支持设置 Status");
                    }
                }
            }
            setBuilder(builderNewBuilder);
        }
        super.setStatus(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C566120M2d(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.b = new LinkedHashMap();
    }
}
