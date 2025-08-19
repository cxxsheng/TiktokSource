package X;

import com.bytedance.webx.context.IContextItem;

/* renamed from: X.0W8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC822490W8e<T extends IContextItem> {
    public T a;
    public C0W8Q b;

    public abstract AbstractC822500W8f LIZJ();

    public final C0W8Q LIZIZ() {
        if (this.b == null) {
            this.b = LIZJ().a;
        }
        return this.b;
    }

    public final T LIZ() {
        if (this.a == null) {
            this.a = (T) LIZJ().LIZ();
        }
        return this.a;
    }
}
