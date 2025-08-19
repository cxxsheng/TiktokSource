package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Koi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC533090Koi implements InterfaceC8174031d {
    public final InterfaceC687550QrG a;

    @Override // X.InterfaceC8174031d
    public List<Integer> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(41);
    }

    public AbstractC533090Koi(InterfaceC687550QrG cameraApiComponent) {
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        this.a = cameraApiComponent;
    }

    public final void LIZJ(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEffectMsg::msg=");
        sb.append(msg);
        C1G59.LIZLLL(c418520GMl, "BaseEffectHandler", StringBuilderCache.release(sb));
        this.a.l0().getEffectController().LIZJ(41, 0L, i, msg);
    }
}
