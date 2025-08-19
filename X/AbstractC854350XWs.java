package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XWs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC854350XWs implements ILiteComponentLifeCycle, LifecycleOwner {
    public final C0XX2 a;
    public final LifecycleRegistry b;
    public View c;

    public boolean LIZ() {
        return true;
    }

    public void LIZIZ() {
    }

    public View LIZLLL(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return null;
    }

    public void LJ() {
    }

    public void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIILIIL() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public void LJIJ() {
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    public AbstractC854350XWs(C0XX2 cContext) {
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        this.a = cContext;
        this.b = new LifecycleRegistry(this);
    }
}
