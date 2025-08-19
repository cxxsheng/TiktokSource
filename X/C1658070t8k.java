package X;

import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658070t8k implements C09CC {
    public final OISeekbarModel a;
    public final InterfaceC1399020mOv b;

    @Override // X.C09CC
    public final OISeekbarModel getSeekbarModel() {
        return this.a;
    }

    @Override // X.C09CC
    public final InterfaceC1399020mOv getSeekbarPlayerModel() {
        return this.b;
    }

    public C1658070t8k(C1IEY oSeekbarModel, C1658060t8j oSeekbarPlayerModel) {
        Intrinsics.checkNotNullParameter(oSeekbarModel, "oSeekbarModel");
        Intrinsics.checkNotNullParameter(oSeekbarPlayerModel, "oSeekbarPlayerModel");
        this.a = oSeekbarModel;
        this.b = oSeekbarPlayerModel;
    }
}
