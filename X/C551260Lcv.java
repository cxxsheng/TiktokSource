package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551260Lcv extends C551490LdI<InterfaceC551280Lcx> implements InterfaceC551280Lcx {
    public final Function0<List<InterfaceC551280Lcx>> c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC551280Lcx) it.next()).finish();
        }
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        for (Object obj : LIZIZ()) {
            if (((InterfaceC551280Lcx) obj).onBackPressed()) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC551280Lcx) it.next()).dispatchTouchEvent(ev);
        }
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC551280Lcx) it.next()).onConfigurationChanged(newConfig);
        }
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC551280Lcx) it.next()).onSaveInstanceState(outState);
        }
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC551280Lcx) it.next()).onWindowFocusChanged(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C551260Lcv(FragmentActivity activity, Function0<? extends List<? extends InterfaceC551280Lcx>> getComponents) {
        super(activity, LifecycleOwnerType.ACTIVITY, getComponents);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(getComponents, "getComponents");
        this.c = getComponents;
    }
}
