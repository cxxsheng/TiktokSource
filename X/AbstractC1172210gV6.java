package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.SearchParamsRefactorHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gV6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1172210gV6 implements InterfaceC1172230gV8 {
    public final String LIZ;
    public final C1172120gUx<C1172020gUn> LIZIZ;

    @Override // X.InterfaceC1172230gV8
    public final String getScene() {
        return this.LIZ;
    }

    public AbstractC1172210gV6(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        C1172120gUx<C1172020gUn> c1172120gUx = new C1172120gUx<>();
        this.LIZIZ = c1172120gUx;
        if (C0ZCZ.LIZ(scene)) {
            SearchParamsRefactorHelper.LIZIZ(c1172120gUx);
        }
        c1172120gUx.LIZIZ();
    }
}
