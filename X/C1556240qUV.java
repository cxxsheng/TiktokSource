package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qUV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556240qUV {
    public String LIZ;
    public LifecycleOwner LIZIZ;
    public Aweme LIZJ;
    public Map<String, String> LIZLLL;

    public C1556240qUV() {
        this(0);
    }

    public /* synthetic */ C1556240qUV(int i) {
        this("", null, null);
    }

    public C1556240qUV(String url, LifecycleOwner lifecycleOwner, Aweme aweme) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = aweme;
        this.LIZLLL = MapsKt__MapsKt.emptyMap();
    }
}
