package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903240zWB extends AbstractC753930Tb2 {
    public final C1903250zWC a;
    public final C1903280zWF b;
    public final String c;

    public C1903240zWB(C1903250zWC input, C1903280zWF output) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = input;
        this.b = output;
        this.c = "LoadGeckoResourceTask";
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (this.a.LJFF.invoke().booleanValue()) {
            this.b.LIZ.invoke(this.a.LJ.invoke());
            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
            return;
        }
        String strInvoke = this.a.LIZ.invoke();
        String strInvoke2 = this.a.LIZIZ.invoke();
        String strInvoke3 = this.a.LIZJ.invoke();
        String strInvoke4 = this.a.LIZLLL.invoke();
        if (strInvoke.length() != 0 && strInvoke2.length() != 0 && strInvoke3.length() != 0) {
            C1903270zWE.LIZ.LIZ(new C1903260zWD(strInvoke, strInvoke2, strInvoke3, strInvoke4), new C1903230zWA(this, (WaveNode.StartNodeCallback) nodeCallback));
            return;
        }
        this.b.LIZ.invoke(this.a.LJ.invoke());
        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[LoadGeckoResourceTask] useBackup, Invalid Param: ");
        sb.append(strInvoke);
        sb.append(", ");
        sb.append(strInvoke2);
        sb.append(", ");
        sb.append(strInvoke3);
        C0RLB.LIZ(str, StringBuilderCache.release(sb));
    }
}
