package X;

import com.bytedance.android.livesdk.player.LivePlayerClient;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZY4, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZY4 implements InterfaceC1152904We {
    public final LivePlayerClient LIZ;
    public final ConcurrentHashMap<Class<? extends C07W2>, C07W2> LIZIZ;

    public C0ZY4(LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = client;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    @Override // X.InterfaceC1152904We
    public final <T extends C07W2> T LIZ(Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C07W2 c07w2 = this.LIZIZ.get(type);
        if (c07w2 instanceof C07W2) {
            return (T) c07w2;
        }
        return null;
    }
}
