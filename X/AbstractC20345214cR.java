package X;

import com.ss.android.ugc.aweme.preload.ILoaderType;
import com.ss.android.ugc.aweme.preload.Schedulers;

/* renamed from: X.14cR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC20345214cR implements InterfaceC20345914cY<InterfaceC20344614cL> {
    public final int LIZ;

    @Override // X.InterfaceC20345914cY
    public boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC20345914cY
    public final int LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC20345914cY
    public ILoaderType LIZLLL() {
        return ILoaderType.UNDEFINE;
    }

    @Override // X.InterfaceC20345914cY
    public InterfaceC20345714cW scheduler() {
        return Schedulers.LIZIZ;
    }

    public AbstractC20345214cR(int i) {
        this.LIZ = i;
    }
}
