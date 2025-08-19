package X;

import com.bytedance.webx.context.IContextItem;
import com.bytedance.webx.event.EventManager;

/* renamed from: X.0W8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC822500W8f<T> implements IContextItem {
    public static final C822540W8j f = new C822540W8j();
    public C0W8Q a;
    public String c;
    public boolean e;
    public final boolean b = true;
    public boolean d = true;

    public abstract void LIZJ();

    public boolean LIZIZ() {
        return this.d;
    }

    public final IContextItem LIZ() {
        return (IContextItem) ((C0W92) this.a).LIZIZ;
    }

    public final void LIZLLL(String str, AbstractC822490W8e abstractC822490W8e, int i) {
        EventManager.LIZJ(this.a, str, abstractC822490W8e, i);
    }
}
