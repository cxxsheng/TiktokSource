package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.draggablecomponent.DraggableConstraintLayout;
import com.bytedance.android.live.draggablecomponent.LiveAnchorTeleprompterView;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* renamed from: X.06O2, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06O2 extends LiveTetris implements C06O3<C06O6> {
    public DraggableConstraintLayout o;
    public final C1641206Nz p;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        C1641206Nz c1641206Nz = this.p;
        if (c1641206Nz != null) {
            c1641206Nz.c = this;
        }
    }

    public C06O2() {
        C1641206Nz c1641206Nz;
        C052M c052mLIZ = C1623650sFE.LIZ();
        if (c052mLIZ instanceof C1641206Nz) {
            c1641206Nz = (C1641206Nz) c052mLIZ;
        } else {
            c1641206Nz = null;
        }
        this.p = c1641206Nz;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        DraggableConstraintLayout draggableConstraintLayout = this.o;
        if (draggableConstraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            draggableConstraintLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(draggableConstraintLayout);
    }

    @Override // X.C06O3
    public final boolean LJIJJ(C052F c052f) {
        DraggableConstraintLayout draggableConstraintLayout = this.o;
        if (draggableConstraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            draggableConstraintLayout = null;
        }
        Sequence<View> sequenceLJII = UtilityKotlinExtentionsKt.LJII(draggableConstraintLayout);
        if (sequenceLJII != null) {
            Iterator<View> it = sequenceLJII.iterator();
            while (it.hasNext()) {
                Object tag = it.next().getTag();
                if (tag != null && tag.equals(c052f)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d4228);
        Intrinsics.checkNotNull(viewLIZJ, "null cannot be cast to non-null type com.bytedance.android.live.draggablecomponent.DraggableConstraintLayout");
        this.o = (DraggableConstraintLayout) viewLIZJ;
        ALogger.i("DraggableComponentTetris", "Tetris created");
        DraggableConstraintLayout draggableConstraintLayout = this.o;
        if (draggableConstraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return draggableConstraintLayout;
    }

    @Override // X.C06O3
    public final void LJJIFFI(LiveAnchorTeleprompterView liveAnchorTeleprompterView, Function0 finish) {
        View mView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (liveAnchorTeleprompterView != null && (mView = liveAnchorTeleprompterView.getMView()) != null) {
            ViewParent parent = mView.getParent();
            DraggableConstraintLayout draggableConstraintLayout = null;
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, mView);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = liveAnchorTeleprompterView.getDraggableConfig().LIZ;
            DraggableConstraintLayout draggableConstraintLayout2 = this.o;
            if (draggableConstraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                draggableConstraintLayout = draggableConstraintLayout2;
            }
            draggableConstraintLayout.addView(mView, layoutParams);
            Float f = liveAnchorTeleprompterView.getDraggableConfig().LIZIZ;
            if (f != null) {
                mView.setX(f.floatValue());
            }
            Float f2 = liveAnchorTeleprompterView.getDraggableConfig().LIZJ;
            if (f2 != null) {
                mView.setY(f2.floatValue());
            }
        }
        finish.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C06O3
    public final void LJIIIZ(C052F c052f, int i, Function0<Unit> finish) {
        C06O6 c06o6;
        Intrinsics.checkNotNullParameter(finish, "finish");
        DraggableConstraintLayout draggableConstraintLayout = this.o;
        if (draggableConstraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            draggableConstraintLayout = null;
        }
        Sequence<View> sequenceLJII = UtilityKotlinExtentionsKt.LJII(draggableConstraintLayout);
        if (sequenceLJII != null) {
            for (View view : sequenceLJII) {
                Object tag = view.getTag();
                if (tag != null && tag.equals(c052f)) {
                    if (view instanceof C06O6) {
                        c06o6 = (C06O6) view;
                    } else {
                        c06o6 = null;
                    }
                    LJJIII(c06o6, i, finish);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C06O3
    public final void LJJIII(C06O6 c06o6, int i, Function0<Unit> finish) {
        C052G c052g;
        String string;
        String str;
        C052F c052f;
        C06O6 c06o62;
        Intrinsics.checkNotNullParameter(finish, "finish");
        DraggableConstraintLayout draggableConstraintLayout = this.o;
        if (draggableConstraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            draggableConstraintLayout = null;
        }
        Sequence<View> sequenceLJII = UtilityKotlinExtentionsKt.LJII(draggableConstraintLayout);
        if (sequenceLJII != null) {
            for (View view : sequenceLJII) {
                if (Intrinsics.areEqual(view, c06o6)) {
                    if ((view instanceof C06O6) && (c06o62 = (C06O6) view) != null) {
                        c06o62.onDestroy();
                    }
                    DraggableConstraintLayout draggableConstraintLayout2 = this.o;
                    if (draggableConstraintLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        draggableConstraintLayout2 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(draggableConstraintLayout2, view);
                    C1641206Nz c1641206Nz = this.p;
                    if (c1641206Nz != null && (c052g = c1641206Nz.d) != null) {
                        C052I c052i = new C052I("livesdk_draggable_component_destroy");
                        if (c06o6 != null) {
                            string = Long.valueOf(c06o6.getIdentity()).toString();
                        } else {
                            string = null;
                        }
                        c052i.LIZIZ(string, "type");
                        Object tag = view.getTag();
                        if (!(tag instanceof C052F) || (c052f = (C052F) tag) == null || (str = c052f.LIZIZ) == null) {
                            str = "";
                        }
                        c052i.LIZIZ(str, Scene.SCENE_SERVICE);
                        c052i.LIZIZ(String.valueOf(i), MiPushCommandMessage.KEY_REASON);
                        c052g.LIZ(c052i.LIZ());
                    }
                }
            }
        }
        finish.invoke();
    }
}
