package X;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B6Z, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1B6Z {
    public final InterfaceC2203521B5v a;

    public void LIZ() {
    }

    public void LJIIIZ(C1690660tzJ c1690660tzJ) {
    }

    public void LJIIJ(C1690660tzJ c1690660tzJ) {
    }

    public void LJIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public void LJIILIIL(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    public void LJIILJJIL(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
    }

    public void LJIILL() {
    }

    public void LJIJ() {
    }

    public void LJIJJLI(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void Pf(InterfaceC202449143g interfaceC202449143g) {
    }

    public void handlePageResume(boolean z) {
    }

    public void handlePageStop(boolean z) {
    }

    public boolean nf(boolean z) {
        return false;
    }

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void setUserVisibleHint(boolean z) {
    }

    public final FragmentActivity LIZIZ() {
        return this.a.getActivity();
    }

    public final C1686390tsQ LIZJ() {
        return this.a.LIZJ();
    }

    public final C2Feed LIZLLL() {
        return this.a.LIZIZ();
    }

    public final MLVideoChannelFragment LJ() {
        return this.a.getFragment();
    }

    public final LifecycleOwner LJI() {
        return this.a.getLifecycleOwner();
    }

    public final C1B52 LJIIIIZZ() {
        return this.a.getViewModel();
    }

    public C1B6Z(InterfaceC2203521B5v mlVideoContext) {
        Intrinsics.checkNotNullParameter(mlVideoContext, "mlVideoContext");
        this.a = mlVideoContext;
    }
}
