package X;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC933230aHe {
    public final InterfaceC931920aFX a;
    public final TransmitHandler b;

    public boolean LIZ(boolean z) {
        return false;
    }

    public void LJFF(boolean z) {
    }

    public void LJI(boolean z) {
    }

    public void LJII(C1690660tzJ c1690660tzJ) {
    }

    public void LJIIIIZZ(C1690660tzJ c1690660tzJ) {
    }

    public void LJIIIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public void LJIIJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    public void LJIIJJI(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
    }

    public void LJIIL() {
    }

    public void LJIILIIL() {
    }

    public void LJIILJJIL(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void LJIILL(InterfaceC202449143g interfaceC202449143g) {
    }

    public void LJIILLIIL(boolean z) {
    }

    public boolean LJIIZILJ(boolean z) {
        return false;
    }

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public final FragmentActivity LIZIZ() {
        return this.a.getActivity();
    }

    public final C933440aHz LIZJ() {
        return this.a.LIZJ();
    }

    public final LiveTabFeedCommonViewModel LIZLLL() {
        return this.a.LIZ();
    }

    public final LifecycleOwner LJ() {
        return this.a.getLifeCycleOwner();
    }

    public AbstractC933230aHe(InterfaceC931920aFX mLiveTabChannelContext) {
        Intrinsics.checkNotNullParameter(mLiveTabChannelContext, "mLiveTabChannelContext");
        this.a = mLiveTabChannelContext;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsLiveTabFeedChannelComponent_<init>_uiHandler");
        this.b = transmitHandler;
    }
}
