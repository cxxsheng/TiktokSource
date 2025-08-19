package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ila, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259310ila {
    @JvmStatic
    public static final void LIZ(String tag, String name, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("find error when dispatching ");
        sb.append(name);
        AdALogHelper.LIZLLL(tag, StringBuilderCache.release(sb), th);
        EnsureManager.ensureNotReachHere(th, tag, MapsKt__MapsKt.hashMapOf(new Pair("lifecycle_stage", name)));
    }
}
