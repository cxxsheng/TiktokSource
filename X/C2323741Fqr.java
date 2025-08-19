package X;

import android.content.Context;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323741Fqr extends SlcCreateViewInfo {
    public final C2323751Fqs LIZ;
    public final String LIZIZ;
    public final WeakReference<Context> LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2323741Fqr(String url, String name, String version, C2323751Fqs key, String str, WeakReference<Context> weakReference) {
        super(url, name, version);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = str;
        this.LIZJ = weakReference;
    }
}
