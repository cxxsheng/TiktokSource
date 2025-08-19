package X;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZZC, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZZC implements C0ZZE {
    public final ILivePlayerClient LIZ;

    @Override // X.C0ZZE
    public final ILivePlayerClient get() {
        return this.LIZ;
    }

    public C0ZZC(ILivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = client;
    }
}
