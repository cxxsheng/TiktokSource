package X;

import X.InterfaceC1055830dTO;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1055280dSV<E extends InterfaceC1055830dTO> extends AbstractC1055520dSt<Object, C1055130dSG> {
    public final String b;
    public final C1055130dSG c;
    public E d;
    public final C1055440dSl e;

    public void LIZJ() {
    }

    public void LJI(boolean z) {
    }

    public final boolean isViewValid() {
        Fragment fragment = this.c.e;
        if (fragment != null) {
            return fragment.isAdded();
        }
        return true;
    }

    @Override // 
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public void LIZLLL(C1055440dSl viewProvider) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1055280dSV(C1055130dSG context, String str) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = str;
        this.c = context;
        this.e = new C1055440dSl(this);
    }

    public final void LJIIIIZZ(Class clazz, InterfaceC829830WaA ability) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        C1055130dSG c1055130dSG = this.c;
        LifecycleOwner lifecycleOwner = c1055130dSG.e;
        if (lifecycleOwner != null || (lifecycleOwner = c1055130dSG.b) != null) {
            C1056400dUJ.LIZLLL(clazz, ability, lifecycleOwner);
        }
    }
}
