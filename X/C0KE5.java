package X;

import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveJsbAbilityContextXBridge3Impl;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KE5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KE5 {
    public static final AtomicInteger LIZLLL = new AtomicInteger(40000);
    public static final ConcurrentHashMap<String, C0KE5> LJ = new ConcurrentHashMap<>();
    public final String LIZ;
    public InterfaceC1602890rhk LIZIZ;
    public final CompositeDisposable LIZJ = new CompositeDisposable();

    public C0KE5(String str) {
        this.LIZ = str;
    }

    public final void LIZ(LiveJsbAbilityContextXBridge3Impl context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C524120KaF c524120KaF = C524120KaF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveHybridLiteMessageManager(");
        sb.append(this.LIZ);
        sb.append(")#disconnectLongLink >>>");
        C524120KaF.LIZ(c524120KaF, StringBuilderCache.release(sb));
        InterfaceC1602890rhk interfaceC1602890rhk = this.LIZIZ;
        if (interfaceC1602890rhk != null) {
            interfaceC1602890rhk.release();
        }
        this.LIZIZ = null;
        this.LIZJ.dispose();
    }
}
