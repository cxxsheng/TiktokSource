package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10rF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19417810rF extends AbstractC19417710rE {
    public final View a;

    @Override // X.AbstractC19417710rE
    public final void h2(C19417410rB model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19417810rF(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
    }
}
