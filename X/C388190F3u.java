package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0F3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388190F3u extends C0FK7 implements C0FI0 {
    public Function3<? super InterfaceC387420F0v, ? super C0F3U, ? super C0F43, ? extends InterfaceC387300F0j> n;

    @Override // X.C0FI0
    public final /* synthetic */ int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZ(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZIZ(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZLLL(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZJ(this, c0f11, c0f4z, i);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutModifierImpl(measureBlock=");
        sb.append(this.n);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C388190F3u(Function3<? super InterfaceC387420F0v, ? super C0F3U, ? super C0F43, ? extends InterfaceC387300F0j> function3) {
        this.n = function3;
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        return this.n.invoke(interfaceC387420F0v, c0f3u, new C0F43(j));
    }
}
