package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.14Ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20275014Ev extends C21712719rW {
    public static final C20275014Ev LIZIZ = new C20275014Ev();

    public C20275014Ev() {
        super("music_card");
    }

    public final void LJ(String tag, String messsage) throws JSONException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messsage, "messsage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append('-');
        sb.append(messsage);
        LIZJ(StringBuilderCache.release(sb), null);
    }
}
