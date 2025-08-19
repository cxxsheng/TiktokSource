package X;

import com.bytedance.android.livesdk.ktvimpl.mv.MvServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653690Pdk implements InterfaceC653770Pds {
    public Long LIZ;
    public Long LIZIZ;
    public int LIZJ;
    public String LIZLLL;

    @Override // X.InterfaceC653770Pds
    public final C653690Pdk LIZ() {
        this.LIZJ = 1;
        return this;
    }

    public final MvServiceImpl LIZIZ() {
        Long l = this.LIZIZ;
        MvServiceImpl mvServiceImpl = new MvServiceImpl(this.LIZ, this.LIZJ);
        mvServiceImpl.LJIIIIZZ = l;
        mvServiceImpl.LIZ = this.LIZLLL;
        return mvServiceImpl;
    }

    public final C653690Pdk LIZJ(String dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.LIZLLL = dir;
        return this;
    }
}
