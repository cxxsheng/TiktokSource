package X;

import com.bytedance.live.zdanmaku.DanmakuController;
import com.bytedance.live.zdanmaku.data.Danmaku;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.0re6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600630re6 {
    public InterfaceC1602180rgb LIZ = new InterfaceC1602180rgb() { // from class: X.0rfK
        @Override // X.InterfaceC1602180rgb
        public final void LIZIZ(String str, Throwable th) {
        }
    };
    public C1600820reP LIZIZ = new C1600820reP();
    public final Map<Class<?>, AbstractC1601670rfm<?>> LIZJ = new HashMap();
    public Executor LIZLLL;

    public final void LIZIZ(Class cls, AbstractC1601670rfm abstractC1601670rfm) {
        ((HashMap) this.LIZJ).put(cls, abstractC1601670rfm);
    }

    public final <T extends Danmaku> C1601800rfz<T> LIZ(InterfaceC1636200sZT interfaceC1636200sZT, InterfaceC1601310rfC<T> interfaceC1601310rfC, InterfaceC1601970rgG<T> interfaceC1601970rgG) {
        return new C1601800rfz<>(interfaceC1636200sZT, this.LIZ, this.LIZIZ, this.LIZJ, new DanmakuController(interfaceC1601310rfC, interfaceC1601970rgG), this.LIZLLL);
    }
}
