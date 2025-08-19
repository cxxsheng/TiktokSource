package X;

import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C895710YyE implements QModel {
    public final ChainLifecycleOwner a;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C895710YyE(ChainLifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = owner;
    }
}
