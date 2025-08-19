package X;

import com.bytedance.wave.core.WaveNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882410yya extends AbstractC753930Tb2 {
    public AbstractC1882440yyd a;
    public C0R93 b;
    public final Function1<Object, AbstractC1882440yyd> c;

    /* JADX WARN: Multi-variable type inference failed */
    public C1882410yya(Function1<Object, ? extends AbstractC1882440yyd> isWaitFinish) {
        Intrinsics.checkNotNullParameter(isWaitFinish, "isWaitFinish");
        this.c = isWaitFinish;
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZIZ(Object info) {
        Intrinsics.checkNotNullParameter(info, "info");
        AbstractC1882440yyd abstractC1882440yydInvoke = this.c.invoke(info);
        if (abstractC1882440yydInvoke != null) {
            C0R93 c0r93 = this.b;
            if (c0r93 != null) {
                Intrinsics.checkNotNull(c0r93);
                if (abstractC1882440yydInvoke instanceof C1882430yyc) {
                    C1882430yyc c1882430yyc = (C1882430yyc) abstractC1882440yydInvoke;
                    c0r93.LIZIZ(c1882430yyc.LIZ, c1882430yyc.LIZIZ);
                } else if (abstractC1882440yydInvoke instanceof C1882420yyb) {
                    C1882420yyb c1882420yyb = (C1882420yyb) abstractC1882440yydInvoke;
                    c0r93.LIZJ(c1882420yyb.LIZIZ, c1882420yyb.LIZ);
                }
                this.b = null;
                return;
            }
            this.a = abstractC1882440yydInvoke;
        }
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        AbstractC1882440yyd abstractC1882440yyd = this.a;
        if (abstractC1882440yyd != null) {
            if (abstractC1882440yyd instanceof C1882430yyc) {
                C1882430yyc c1882430yyc = (C1882430yyc) abstractC1882440yyd;
                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(c1882430yyc.LIZ, c1882430yyc.LIZIZ);
            } else if (abstractC1882440yyd instanceof C1882420yyb) {
                C1882420yyb c1882420yyb = (C1882420yyb) abstractC1882440yyd;
                WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                startNodeCallback.LIZJ(c1882420yyb.LIZIZ, c1882420yyb.LIZ);
            }
            this.a = null;
            return;
        }
        this.b = nodeCallback;
    }
}
