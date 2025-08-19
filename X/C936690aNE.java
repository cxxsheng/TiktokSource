package X;

import com.bytedance.android.livesdk.message.model.BackupSeiModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aNE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936690aNE implements InterfaceC936750aNK {
    public final InterfaceC936770aNM LIZ;
    public final C936760aNL LIZIZ;
    public final C936720aNH LIZJ;
    public boolean LIZLLL;
    public List<BackupSeiModel> LJ;

    @Override // X.InterfaceC936750aNK
    public final List<BackupSeiModel> LIZIZ() {
        return this.LJ;
    }

    public C936690aNE(InterfaceC936770aNM callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = new C936760aNL(this);
        this.LIZJ = new C936720aNH(this);
        this.LIZLLL = true;
        this.LJ = new ArrayList();
    }

    @Override // X.InterfaceC936750aNK
    public final void LIZ(BackupSeiModel seiModel, long j, long j2) {
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        this.LIZ.LIZ(seiModel, j, j2);
    }
}
