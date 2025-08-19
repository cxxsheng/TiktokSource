package X;

import com.alibaba.android.vlayout.graduallyrender.LinearGraduallyRenderLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295391EmE {
    public final QUIModule LIZ;
    public QModel LIZIZ;

    public C2295391EmE(QUIModule module, LinearGraduallyRenderLayout parentView) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZ = module;
        parentView.attachComponent(new C2295401EmF(this));
    }
}
