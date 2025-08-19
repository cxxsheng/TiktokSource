package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.07e2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1952307e2 {
    public final Uri LIZ;
    public String LIZIZ;
    public String LIZJ;

    public final void LIZ() throws Exception {
        List listSplit$default;
        String path = this.LIZ.getPath();
        if (path != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null)) != null) {
            if (listSplit$default.size() >= 3) {
                this.LIZIZ = (String) listSplit$default.get(1);
                this.LIZJ = (String) listSplit$default.get(2);
                return;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("schema error!!! schema is ");
                sb.append(this.LIZ);
                throw new Exception(StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("schema error!!! schema is ");
        sb2.append(this.LIZ);
        throw new Exception(StringBuilderCache.release(sb2));
    }

    public C1952307e2(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        this.LIZIZ = "";
        this.LIZJ = "";
    }
}
