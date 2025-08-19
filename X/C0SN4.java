package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SN4, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SN4 implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public ImageView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public View i;
    public View j;
    public C0SN3 k;
    public InterfaceC674110QPm l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2176m;
    public boolean n;
    public C0SN8 o;
    public final C0SN5 p;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        LIZLLL();
    }

    public final void LIZLLL() {
        ImageView imageView = this.d;
        if (imageView != null) {
            LIZIZ(imageView, C722920SHf.LIZLLL((NLEEditorContext) this.f2176m.getValue()));
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            LIZIZ(imageView2, C722920SHf.LIZJ((NLEEditorContext) this.f2176m.getValue()));
        }
    }

    public C0SN4(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.f2176m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1360));
        this.p = new C0SN5(this);
    }

    public final void LIZ(boolean z) {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            imageView2.setEnabled(z);
        }
        ImageView imageView3 = this.d;
        if (imageView3 != null) {
            imageView3.setEnabled(z);
        }
        ImageView imageView4 = this.e;
        if (imageView4 != null) {
            imageView4.setEnabled(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r9) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SN4.LIZJ(int):void");
    }

    public static void LIZIZ(View view, boolean z) {
        if (!z) {
            view.setClickable(false);
            view.setAlpha(0.34f);
            view.setEnabled(false);
        } else {
            view.setClickable(true);
            view.setAlpha(1.0f);
            view.setEnabled(true);
        }
    }
}
