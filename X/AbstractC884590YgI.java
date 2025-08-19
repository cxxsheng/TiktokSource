package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC884590YgI<FeedList> extends C901390ZHq implements InterfaceC884600YgJ<FeedList> {
    public FeedList d;
    public AbstractC901320ZHj<?> e;
    public Function1<Object, Unit> f;

    @Override // X.InterfaceC884600YgJ
    public final void LJIIIZ(Function1<Object, Unit> scrollToMethod) {
        Intrinsics.checkNotNullParameter(scrollToMethod, "scrollToMethod");
        this.f = scrollToMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC884600YgJ
    public final void setData(FeedList feedlist) {
        C1196770h8i<C0ZJ2> c1196770h8i;
        this.d = feedlist;
        AbstractC901320ZHj<?> abstractC901320ZHj = this.e;
        if (abstractC901320ZHj != null) {
            C901330ZHk c901330ZHk = abstractC901320ZHj.a;
            if (c901330ZHk != null && (c1196770h8i = c901330ZHk.LJII) != null) {
                c1196770h8i.LIZ.remove(abstractC901320ZHj);
            }
            abstractC901320ZHj.c.clear();
        }
        C898510Z6o data = (C898510Z6o) feedlist;
        Intrinsics.checkNotNullParameter(data, "data");
        C0YI3 c0yi3LJIJJ = ((C0YI4) this).LJIJJ(data);
        if (c0yi3LJIJJ != null) {
            C901330ZHk context = LJIILLIIL();
            Intrinsics.checkNotNullParameter(context, "context");
            c0yi3LJIJJ.a = context;
            C1196770h8i<C0ZJ2> c1196770h8i2 = context.LJII;
            if (c1196770h8i2 != null) {
                c1196770h8i2.LIZ(context.LIZIZ, c0yi3LJIJJ);
            }
        } else {
            c0yi3LJIJJ = null;
        }
        this.e = c0yi3LJIJJ;
    }
}
