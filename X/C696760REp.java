package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0REp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696760REp implements InterfaceC696770REq {
    public final List<InterfaceC696770REq> a;
    public Effect b;

    /* JADX WARN: Multi-variable type inference failed */
    public C696760REp(List<? extends InterfaceC696770REq> matcher) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        this.a = matcher;
    }

    @Override // X.InterfaceC696770REq
    public final boolean LLJLIL(int i, int i2, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<InterfaceC696770REq> list = this.a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((InterfaceC696770REq) it.next()).LLJLIL(i, i2, effect)) {
                    this.b = effect;
                    return true;
                }
            }
        }
        return false;
    }
}
