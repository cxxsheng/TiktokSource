package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06KT, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06KT extends LiveTetris implements View.OnClickListener, Observer {
    public ViewGroup o;
    public ViewModel p;
    public Room q;
    public C06KU r;

    public abstract ViewModel LJJJJIZL(FragmentActivity fragmentActivity);

    public abstract ConstraintLayout LJJJJJ(C1699506eM c1699506eM);

    public abstract C06KU LJJJJJL();

    public abstract void LJJJJL();

    @Override // androidx.lifecycle.Observer
    /* renamed from: LJJJJLL, reason: merged with bridge method [inline-methods] */
    public void onChanged(KVData kVData) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public void onDestroy() {
        super.onDestroy();
    }

    public void LJJJIL() {
        C06KU c06ku = this.r;
        if (c06ku != null) {
            c06ku.LIZ();
        }
    }

    public void LJJJJLI() {
        C06KU c06ku = this.r;
        if (c06ku != null) {
            c06ku.LIZLLL();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onStart() {
        super.onStart();
        LJJJJ();
    }

    public final ViewGroup LJJJJI() {
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public void LJJIJLIJ() {
        Context context;
        LayerContext layerContextLJJIJIIJI = LJJIJIIJI();
        if (layerContextLJJIJIIJI != null) {
            context = layerContextLJJIJIIJI.LIZ;
        } else {
            context = null;
        }
        if (context instanceof FragmentActivity) {
            this.p = LJJJJIZL((FragmentActivity) context);
            C06KU c06kuLJJJJJL = LJJJJJL();
            this.r = c06kuLJJJJJL;
            if (c06kuLJJJJJL != null) {
                c06kuLJJJJJL.LJ(this.p);
            }
            LJJJJL();
            LJJJIL();
        }
    }

    public void LJJJJ() {
        Room room;
        DataCenter dataCenter;
        MiddlewareBaseLayerContext middlewareBaseLayerContext = (MiddlewareBaseLayerContext) LJJIJIIJI();
        DataCenter dataCenter2 = null;
        if (middlewareBaseLayerContext != null && (dataCenter = middlewareBaseLayerContext.getDataCenter()) != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        this.q = room;
        C06KU c06ku = this.r;
        if (c06ku != null) {
            MiddlewareBaseLayerContext middlewareBaseLayerContext2 = (MiddlewareBaseLayerContext) LJJIJIIJI();
            if (middlewareBaseLayerContext2 != null) {
                dataCenter2 = middlewareBaseLayerContext2.getDataCenter();
            }
            c06ku.LIZIZ(room, dataCenter2);
        }
    }

    public final boolean isScreenPortrait() {
        MiddlewareBaseLayerContext middlewareBaseLayerContext = (MiddlewareBaseLayerContext) LJJIJIIJI();
        DataCenter dataCenter = null;
        if (middlewareBaseLayerContext != null && middlewareBaseLayerContext.getDataCenter() != null) {
            MiddlewareBaseLayerContext middlewareBaseLayerContext2 = (MiddlewareBaseLayerContext) LJJIJIIJI();
            if (middlewareBaseLayerContext2 != null) {
                dataCenter = middlewareBaseLayerContext2.getDataCenter();
            }
            Intrinsics.checkNotNull(dataCenter);
            Object obj = dataCenter.get("data_is_portrait", (String) Boolean.FALSE);
            Intrinsics.checkNotNull(obj);
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ConstraintLayout constraintLayoutLJJJJJ = LJJJJJ(inflater);
        Intrinsics.checkNotNullParameter(constraintLayoutLJJJJJ, "<set-?>");
        this.o = constraintLayoutLJJJJJ;
        LJJJJLI();
        return LJJJJI();
    }
}
