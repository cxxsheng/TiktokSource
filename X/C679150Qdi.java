package X;

import Y.AObjectS73S0200000_16;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.types.mimoji.scanface.ScanFaceViewModel;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qdi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679150Qdi {
    public final InterfaceC679160Qdj LIZ;
    public final C679140Qdh LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public int LJ;
    public Disposable LJFF;

    public final void LIZIZ() {
        int i = this.LJ;
        int i2 = this.LIZLLL;
        if (i == i2) {
            return;
        }
        this.LJ = i2;
        this.LIZ.LJ();
        C679140Qdh c679140Qdh = this.LIZIZ;
        FrameLayout frameLayout = c679140Qdh.LIZ;
        View view = c679140Qdh.LIZIZ;
        TextView textView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurView");
            view = null;
        }
        frameLayout.addView(view);
        View view2 = c679140Qdh.LIZIZ;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurView");
            view2 = null;
        }
        view2.setVisibility(0);
        TextView textView2 = c679140Qdh.LIZJ;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
        } else {
            textView = textView2;
        }
        textView.setText(R.string.__res_0x7f112200);
    }

    public final void LIZ(boolean z, boolean z2) {
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        int i = this.LJ;
        int i2 = this.LIZJ;
        if (i == i2) {
            return;
        }
        this.LJ = i2;
        C679140Qdh c679140Qdh = this.LIZIZ;
        View view = c679140Qdh.LIZIZ;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurView");
            view = null;
        }
        view.setVisibility(8);
        FrameLayout frameLayout = c679140Qdh.LIZ;
        View view3 = c679140Qdh.LIZIZ;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurView");
        } else {
            view2 = view3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view2);
        this.LIZ.LJIILL(z, z2);
    }

    public C679150Qdi(AppCompatActivity activity, ObjectContainer diContainer, FrameLayout containerView, C0RTQ listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = new C679140Qdh(containerView);
        this.LIZJ = 1;
        this.LIZLLL = 2;
        this.LJ = 1;
        ((LiveData) ((ScanFaceViewModel) C0R63.LIZJ(diContainer, activity).get(ScanFaceViewModel.class)).a.getValue()).observe(C0R66.LJIIIIZZ(diContainer, activity), new AObjectS73S0200000_16(activity, this, 1));
    }
}
