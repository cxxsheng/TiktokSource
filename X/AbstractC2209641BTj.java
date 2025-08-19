package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2209641BTj extends ViewModel implements InterfaceC1020910cZ4 {
    public abstract C1BQJ Yk1();

    public void onDestroyView() {
        Yk1().onDestroyView();
    }

    public Fragment getCurFragment() {
        return Yk1().getCurFragment();
    }

    @Override // X.InterfaceC1020910cZ4
    public String sc() {
        return Yk1().sc();
    }

    public void lR0(Bundle bundle) {
        Yk1().lR0(bundle);
    }

    @Override // X.InterfaceC1020910cZ4
    public Fragment F3(String str) {
        return Yk1().F3(str);
    }

    @Override // X.InterfaceC1020910cZ4
    public void Wh(InterfaceC2209471BSs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Yk1().Wh(listener);
    }

    public Fragment cQ0(String str) {
        return Yk1().cQ0(str);
    }

    @Override // X.InterfaceC1020910cZ4
    public void x7(InterfaceC2209471BSs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Yk1().x7(listener);
    }

    public final void GW(String tag, TabRouteConfig routeConfig) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        Yk1().GW(tag, routeConfig);
    }
}
