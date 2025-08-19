package X;

import com.ss.android.ugc.pendant_base.new_pendant_frame.base.NewPendantFactoryImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fMO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1128370fMO {
    public String a = "";

    public final C1128560fMh LJFF() {
        InterfaceC1128400fMR interfaceC1128400fMRLIZ = NewPendantFactoryImpl.LJ().LIZ(this.a);
        if (interfaceC1128400fMRLIZ instanceof C1128560fMh) {
            return (C1128560fMh) interfaceC1128400fMRLIZ;
        }
        return null;
    }

    public final void setKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = key;
    }
}
