package X;

import android.text.TextUtils;
import com.minigame.merge.miniapp.prefetch.PrefetchResponse;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JT5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JT5 {
    public String LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Map<String, String> LJ;
    public PrefetchResponse LJFF;

    public final String LIZ() {
        String str = this.LIZ;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("url");
        return null;
    }

    public C0JT5(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 441));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 440));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 439));
        HashMap map = new HashMap();
        this.LJ = map;
        this.LIZ = url;
        TextUtils.isEmpty("GET");
        map.put("content-type", "application/json");
    }
}
