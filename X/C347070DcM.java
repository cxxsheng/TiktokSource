package X;

import Y.ACallableS394S0100000_7;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C347070DcM {
    public final String LIZ;
    public final HashMap<String, String> LIZIZ;

    public final void LIZIZ() {
        LIZ("data_type", "commerce_data");
        LIZ("EVENT_ORIGIN_FEATURE", "TEMAI");
        Single.fromCallable(new ACallableS394S0100000_7((C347080DcN) this, 0)).subscribeOn(Schedulers.io()).subscribe();
    }

    public C347070DcM(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = new HashMap<>();
    }

    public final void LIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            this.LIZIZ.put(key, str);
        }
    }
}
