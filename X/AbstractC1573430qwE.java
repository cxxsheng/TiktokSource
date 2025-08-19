package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1573430qwE<T extends QModel> implements C0YXR<T> {
    public Fragment LIZ;
    public Function0<? extends T> LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public void LIZIZ() {
    }

    @Override // X.C0YXR
    public final void initialize(Function0<? extends T> modelFactory) {
        Intrinsics.checkNotNullParameter(modelFactory, "modelFactory");
        if (this.LIZLLL) {
            return;
        }
        this.LIZIZ = modelFactory;
        if (this.LIZJ) {
            LIZIZ();
        }
        this.LIZLLL = true;
    }

    public static void LIZ(AbstractC1573420qwD abstractC1573420qwD, Fragment fragment, Function0 modelFactory) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(modelFactory, "modelFactory");
        abstractC1573420qwD.LIZ = fragment;
        abstractC1573420qwD.LIZJ = true;
        abstractC1573420qwD.initialize(modelFactory);
    }
}
