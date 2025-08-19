package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03B6, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C03B6 extends AbstractC886003Rn<Object> {
    public static final ThreadSafeLinkedHashMap<String, JSONObject> c = new ThreadSafeLinkedHashMap<>(5);
    public final AbstractC8302036b b;

    public abstract String LJIIIZ();

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.b;
    }

    public C03B6(AbstractC8302036b selector) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        this.b = selector;
    }
}
