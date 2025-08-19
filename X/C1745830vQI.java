package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.bullet.IMBulletService;
import com.ss.android.ugc.aweme.im.bullet.api.IBulletService;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745830vQI {
    public static void LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IBulletService iBulletServiceLJIILIIL = IMBulletService.LJIILIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onKitViewDestroy:uri:");
        sb.append(uri);
        iBulletServiceLJIILIIL.LJIIL(StringBuilderCache.release(sb));
    }

    public static void LJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IBulletService iBulletServiceLJIILIIL = IMBulletService.LJIILIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadUriSuccess:uri:");
        sb.append(uri);
        iBulletServiceLJIILIIL.LJIIL(StringBuilderCache.release(sb));
    }

    public static void LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IBulletService iBulletServiceLJIILIIL = IMBulletService.LJIILIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onKitViewCreate:uri:");
        sb.append(uri);
        sb.append(",thread:");
        sb.append(ThreadMethodProxy.currentThread());
        iBulletServiceLJIILIIL.LJIIL(StringBuilderCache.release(sb));
    }

    public static void LIZJ(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IBulletService iBulletServiceLJIILIIL = IMBulletService.LJIILIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail:uri:");
        sb.append(uri);
        sb.append(",e:");
        sb.append(e);
        iBulletServiceLJIILIIL.LJI("", "", "onLoadFail", "onLoadFail", StringBuilderCache.release(sb));
    }

    public static void LIZLLL(Uri uri, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        IBulletService iBulletServiceLJIILIIL = IMBulletService.LJIILIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadModelSuccess:uri:");
        sb.append(uri);
        sb.append(",thread:");
        sb.append(ThreadMethodProxy.currentThread());
        iBulletServiceLJIILIIL.LJIIL(StringBuilderCache.release(sb));
    }
}
