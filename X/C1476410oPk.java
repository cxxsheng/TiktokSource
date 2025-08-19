package X;

import android.content.Context;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476410oPk implements InterfaceC1474630oMs {
    public final C1521290pa8 LIZ;

    public C1476410oPk(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new C1521290pa8(context);
    }

    @Override // X.InterfaceC1474610oMq
    public final void LJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1521290pa8 c1521290pa8 = this.LIZ;
        c1521290pa8.getClass();
        if (!c1521290pa8.LIZJ.LJFF) {
            c1521290pa8.LIZJ.LJII(name);
        }
    }

    @Override // X.InterfaceC1474610oMq
    public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C1521290pa8 c1521290pa8 = this.LIZ;
        c1521290pa8.getClass();
        if (!c1521290pa8.LIZJ.LJFF) {
            c1521290pa8.LIZJ.LJ(name, provider);
        }
    }
}
