package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedane.aweme.map.api.IMarker;
import com.bytedane.aweme.map.api.OnRouteDrawFinishListener;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.bytedane.aweme.map.api.service.CameraChangeListener;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.160p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC207476160p extends FrameLayout implements ByteXGenericLifecycleObserver {
    public IMapStrategy a;
    public boolean b;
    public boolean c;
    public List<IMarker> d;
    public boolean e;
    public boolean f;
    public boolean g;
    public float h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final IMapStrategy getAMap() {
        return this.a;
    }

    public final float getCurZoom() {
        return this.h;
    }

    public final List<IMarker> getRouteMarkers() {
        return this.d;
    }

    public final boolean getShowRoute() {
        return this.c;
    }

    public final void set3DMap(boolean z) {
        this.b = z;
    }

    public final void setAMap(IMapStrategy iMapStrategy) {
        this.a = iMapStrategy;
    }

    public final void setChangeByZoom(boolean z) {
        this.g = z;
    }

    public final void setCurZoom(float f) {
        this.h = f;
    }

    public final void setInvokeByMove(boolean z) {
        this.f = z;
    }

    public final void setInvokeByZoom(boolean z) {
        this.e = z;
    }

    public final void setRouteMarkers(List<IMarker> list) {
        this.d = list;
    }

    public final void setShowRoute(boolean z) {
        this.c = z;
    }

    public final void setRotateGesturesEnabled(boolean z) {
        IMapStrategy iMapStrategy = this.a;
        if (iMapStrategy != null) {
            iMapStrategy.setRotateGesturesEnabled(z);
        }
    }

    public final void setOnCameraChangeListener(CameraChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMapStrategy iMapStrategy = this.a;
        if (iMapStrategy != null) {
            iMapStrategy.addCameraChangeListener(listener);
        }
    }

    public final void setRouteDrawFinishListener(OnRouteDrawFinishListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMapStrategy iMapStrategy = this.a;
        if (iMapStrategy != null) {
            iMapStrategy.addRouteDrawFinishListener(listener);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.map.im.bas148", "com_ss_android_ugc_aweme_map_impl_BasePoiMapLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC207476160p(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC207476160p(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new ArrayList();
        this.h = 11.0f;
    }

    public final IMarker LIZ(Bitmap bitmap, double d, double d2, float f) {
        IMapStrategy iMapStrategy;
        if (bitmap != null && (iMapStrategy = this.a) != null) {
            return iMapStrategy.addMarker(bitmap, d, d2, 0.0f, 1.0f, false, f, 0.5f, 0.5f);
        }
        return null;
    }

    public static void LIZLLL(AbstractC207476160p abstractC207476160p, RoutePlan routePlan, boolean z, int i) {
        boolean z2;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (routePlan == null) {
            abstractC207476160p.getClass();
            return;
        }
        List<IMarker> list = abstractC207476160p.d;
        if (list != null && !list.isEmpty()) {
            List<IMarker> list2 = abstractC207476160p.d;
            Intrinsics.checkNotNull(list2);
            for (IMarker iMarker : list2) {
                IMapStrategy iMapStrategy = abstractC207476160p.a;
                if (iMapStrategy != null) {
                    iMapStrategy.removeMarker(iMarker);
                }
            }
            List<IMarker> list3 = abstractC207476160p.d;
            if (list3 != null) {
                list3.clear();
            }
        }
        abstractC207476160p.e = true;
        abstractC207476160p.f = true;
        IMapStrategy iMapStrategy2 = abstractC207476160p.a;
        if (iMapStrategy2 == null) {
            return;
        }
        iMapStrategy2.switchRoute(routePlan, z, z2);
    }

    public final IMarker LIZIZ(View view, double d, double d2, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(view, "view");
        IMapStrategy iMapStrategy = this.a;
        if (iMapStrategy != null) {
            return iMapStrategy.addMarker(view, d, d2, f, 0.5f, f3);
        }
        return null;
    }

    public final void LIZJ(double d, double d2, double d3, double d4, int i, int i2, int i3, int i4, int i5) {
        this.e = true;
        this.f = true;
        IMapStrategy iMapStrategy = this.a;
        if (iMapStrategy != null) {
            iMapStrategy.moveCameraToBounds(d, d2, d3, d4, i, i2, i3, i4, i5);
        }
    }
}
