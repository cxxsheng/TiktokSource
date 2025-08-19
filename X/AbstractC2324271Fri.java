package X;

import android.view.View;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2324271Fri<T> extends AbstractC2294591Ekw<T> {
    public final C2324281Frj a;
    public T b;

    public View i2() {
        return null;
    }

    @Override // X.AbstractC2294591Ekw, X.InterfaceC2294611Eky
    public int LJIIL() {
        if (this.a.LIZIZ) {
            return C047S.LIZ(8);
        }
        return 0;
    }

    @Override // X.AbstractC2294591Ekw, X.InterfaceC2294611Eky
    public int LJJZ() {
        if (this.a.LIZ) {
            return C047S.LIZ(8);
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2324271Fri(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = new C2324281Frj();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2294591Ekw
    public void onBind(T t2) {
        AbstractC2324341Frp abstractC2324341Frp;
        this.b = t2;
        if ((t2 instanceof AbstractC2324341Frp) && (abstractC2324341Frp = (AbstractC2324341Frp) t2) != null) {
            this.a.LIZ(i2(), abstractC2324341Frp);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2294591Ekw
    public void h2(T t2, List<Object> payloads) {
        AbstractC2324341Frp abstractC2324341Frp;
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((t2 instanceof AbstractC2324341Frp) && (abstractC2324341Frp = (AbstractC2324341Frp) t2) != null) {
            this.a.LIZ(i2(), abstractC2324341Frp);
        }
    }
}
