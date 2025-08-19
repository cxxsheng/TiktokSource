package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.soloktv.activity.SoloKtvTemplateActivity;
import com.bytedance.android.live.soloktv.viewmodel.SoloTemplateViewModel;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pnl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC659900Pnl {
    public final FragmentActivity LIZ;
    public final ViewGroup LIZIZ;
    public final SoloTemplateViewModel LIZJ;
    public ViewGroup LIZLLL;
    public final CompositeDisposable LJ;

    public abstract int LIZIZ();

    public abstract void LIZJ();

    public final ViewGroup LIZ() {
        ViewGroup viewGroup = this.LIZLLL;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    public AbstractC659900Pnl(SoloKtvTemplateActivity ac, ViewGroup container, SoloTemplateViewModel vm) {
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LIZ = ac;
        this.LIZIZ = container;
        this.LIZJ = vm;
        this.LJ = new CompositeDisposable();
        View viewInflate = LayoutInflater.from(container.getContext()).inflate(LIZIZ(), (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.LIZLLL = viewGroup;
        LIZJ();
    }
}
