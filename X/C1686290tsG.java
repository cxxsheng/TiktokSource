package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686290tsG implements InterfaceC1686320tsJ, QModel, InterfaceC945440abL {
    public final C1682640tmN a;

    @Override // X.C09CC
    public final InterfaceC1399020mOv getSeekbarPlayerModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new C1686240tsB(this);
    }

    @Override // X.C09CC
    public final OISeekbarModel getSeekbarModel() {
        return new C1IEX(this);
    }

    @Override // X.InterfaceC1686310tsI
    public final C2372809Bj getAwemeInfo() {
        return new C2372809Bj(this.a.LIZ);
    }

    public C1686290tsG(C1682640tmN awemeInfo) {
        Intrinsics.checkNotNullParameter(awemeInfo, "awemeInfo");
        this.a = awemeInfo;
    }
}
