package X;

import com.bytedance.android.shopping.api.ligo.api.event.LigoEvent;
import java.io.Serializable;

/* renamed from: X.1Gjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2344841Gjn<T extends Serializable> extends LigoEvent {
    public final T LIZIZ;

    public AbstractC2344841Gjn() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC2344841Gjn(String str, Serializable serializable) {
        super(str);
        this.LIZIZ = serializable;
    }
}
