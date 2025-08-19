package X;

import com.bytedance.android.live.network.response.ExtraResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.17pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21191717pg implements Function1 {
    public static final C21191717pg a = new C21191717pg();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (extraResponse != null) {
            if (extraResponse.LIZJ != 0) {
                return Unit.INSTANCE;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }
}
