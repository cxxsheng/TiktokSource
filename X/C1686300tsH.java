package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;

/* renamed from: X.0tsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686300tsH implements InterfaceC1686320tsJ, QModel, InterfaceC945440abL {

    @SerializedName("aweme")
    public Aweme a;

    @Override // X.C09CC
    public final InterfaceC1399020mOv getSeekbarPlayerModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.InterfaceC1686310tsI
    public final C2372809Bj getAwemeInfo() {
        return new C2372809Bj(this.a);
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new C1686240tsB(this);
    }

    @Override // X.C09CC
    public final OISeekbarModel getSeekbarModel() {
        return new C1IEX(this);
    }

    public final void LIZ(Aweme aweme) {
        this.a = aweme;
    }
}
