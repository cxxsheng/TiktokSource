package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bmz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC991100bmz implements InterfaceC991220bnB {
    public final C991430bnW LIZ;
    public final LifecycleOwner LIZIZ;

    @Override // X.InterfaceC991220bnB
    public void LIZ(List list, boolean z, boolean z2) {
    }

    @Override // X.InterfaceC991220bnB
    public boolean LIZIZ(View rootView, C992170boi vm) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(vm, "vm");
        return false;
    }

    @Override // X.InterfaceC991220bnB
    public boolean LIZJ(C992170boi vm, ViewGroup itemView, boolean z, int i) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return false;
    }

    @Override // X.InterfaceC991220bnB
    public boolean LIZLLL(C992170boi vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        return false;
    }

    @Override // X.InterfaceC991220bnB
    public void onInit() {
    }

    @Override // X.InterfaceC991220bnB
    public void onPageResume() {
    }

    public AbstractC991100bmz(C991430bnW guessLikeContext) {
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        this.LIZ = guessLikeContext;
        this.LIZIZ = guessLikeContext.a.getLifeCycleOwner();
    }
}
