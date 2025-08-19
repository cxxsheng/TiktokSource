package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400120mQh implements QModel, C09CC {
    public final OISeekbarModel a;
    public final InterfaceC1399020mOv b;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.C09CC
    public final OISeekbarModel getSeekbarModel() {
        return this.a;
    }

    @Override // X.C09CC
    public final InterfaceC1399020mOv getSeekbarPlayerModel() {
        return this.b;
    }

    public C1400120mQh(OISeekbarModel model, InterfaceC1399020mOv interfaceC1399020mOv) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        this.b = interfaceC1399020mOv;
    }
}
