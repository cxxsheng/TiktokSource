package X;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.ss.ugc.android.editor.components.album.selector.view.SelectViewType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ugn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782980Ugn {
    public final ViewGroup LIZ;
    public final LifecycleOwner LIZIZ;
    public final C2183901ASj LIZJ;
    public final C0CV2 LIZLLL;
    public final Function1<Integer, Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;
    public ViewGroup LJII;
    public TextView LJIIIIZZ;
    public TextView LJIIIZ;
    public TextView LJIIJ;
    public SelectViewType LJIIJJI;

    public final void LIZ(SelectViewType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.LJIIJJI == type) {
            return;
        }
        this.LJIIJJI = type;
        int i = C775390UNa.LIZ[type.ordinal()];
        TextView textView = null;
        if (i != 1) {
            if (i == 2) {
                TextView textView2 = this.LJIIIIZZ;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmTV");
                    textView2 = null;
                }
                textView2.setVisibility(8);
                TextView textView3 = this.LJIIIZ;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addTV");
                } else {
                    textView = textView3;
                }
                textView.setVisibility(0);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        TextView textView4 = this.LJIIIIZZ;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmTV");
            textView4 = null;
        }
        textView4.setVisibility(0);
        TextView textView5 = this.LJIIIZ;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addTV");
        } else {
            textView = textView5;
        }
        textView.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C782980Ugn(ViewGroup root, LifecycleOwner lifecycleOwner, C2183901ASj materialSelectModel, C0CV2 c0cv2, Function1<? super Integer, Unit> selectorMeasureListener, Function0<Unit> confirmClickListener, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(materialSelectModel, "materialSelectModel");
        Intrinsics.checkNotNullParameter(selectorMeasureListener, "selectorMeasureListener");
        Intrinsics.checkNotNullParameter(confirmClickListener, "confirmClickListener");
        this.LIZ = root;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = materialSelectModel;
        this.LIZLLL = c0cv2;
        this.LJ = selectorMeasureListener;
        this.LJFF = confirmClickListener;
        this.LJI = function0;
        this.LJIIJJI = SelectViewType.CONFIRM;
    }
}
