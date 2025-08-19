package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewGroupManager;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0akQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951070akQ<V extends View> extends AbstractC951020akL<ISlcViewManager, V> {
    @Override // X.AbstractC951020akL
    public final int LIZJ() {
        return LayoutParamExtensionsKt.LJFF(((ISlcViewManager) this.LIZ).getView());
    }

    @Override // X.AbstractC951020akL
    public final int LIZLLL() {
        return LayoutParamExtensionsKt.LJI(((ISlcViewManager) this.LIZ).getView());
    }

    @Override // X.AbstractC951020akL
    public final Object LJ() {
        return ((ISlcViewManager) this.LIZ).LIZ("is_separate");
    }

    @Override // X.AbstractC951020akL
    public final void LJI() {
        ((ISlcViewManager) this.LIZ).getView().setVisibility(8);
    }

    @Override // X.AbstractC951020akL
    public final int LIZIZ() {
        T t2 = this.LIZ;
        if (t2 instanceof ISlcViewGroupManager) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewGroupManager");
            return ((ISlcViewGroupManager) t2).getChildCount();
        }
        return 0;
    }

    @Override // X.AbstractC951020akL
    public final int LJFF() {
        int width;
        View view;
        ViewGroup.LayoutParams layoutParams;
        View view2;
        if (((ISlcViewManager) this.LIZ).getView() instanceof TextView) {
            View view3 = ((ISlcViewManager) this.LIZ).getView();
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) view3;
            return (int) textView.getPaint().measureText(textView.getText().toString());
        }
        ISlcViewManager iSlcViewManager = (ISlcViewManager) this.LIZ;
        int i = 0;
        if (iSlcViewManager != null && (view2 = iSlcViewManager.getView()) != null) {
            width = view2.getWidth();
        } else {
            width = 0;
        }
        ISlcViewManager iSlcViewManager2 = (ISlcViewManager) this.LIZ;
        if (iSlcViewManager2 != null && (view = iSlcViewManager2.getView()) != null && (layoutParams = view.getLayoutParams()) != null) {
            i = layoutParams.width;
        }
        return Math.max(width, i);
    }

    @Override // X.AbstractC951020akL
    public final AbstractC951020akL<ISlcViewManager, ? extends View> LIZ(int i) {
        Object objCreateFailure;
        ISlcViewGroupManager iSlcViewGroupManager;
        try {
            T t2 = this.LIZ;
            if ((t2 instanceof ISlcViewGroupManager) && (iSlcViewGroupManager = (ISlcViewGroupManager) t2) != null) {
                objCreateFailure = iSlcViewGroupManager.getChildAt(i);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.dsl1.sl.v.sli21", "gchi1at", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        BaseSlcViewManager baseSlcViewManager = (BaseSlcViewManager) objCreateFailure;
        if (baseSlcViewManager == null) {
            return null;
        }
        return new C951070akQ(baseSlcViewManager.getView(), baseSlcViewManager);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C951070akQ(View view, ISlcViewManager delegate) {
        super(view, delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
    }
}
