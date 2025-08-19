package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.19ra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21713119ra extends C21712719rW {
    public static final C21713119ra LIZIZ = new C21713119ra();

    public C21713119ra() {
        super("LunaPay");
    }

    public final void LJ(String tag, Function0<String> info) throws JSONException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append('-');
        sb.append(info.invoke());
        LIZJ(StringBuilderCache.release(sb), null);
    }
}
