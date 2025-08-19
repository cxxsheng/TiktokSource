package X;

import android.content.Context;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qhT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564280qhT {
    public static final String LIZJ;
    public final C1564290qhU LIZ;
    public GeckoClient LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        String str = File.separator;
        sb.append(str);
        sb.append(".dynamic");
        sb.append(str);
        sb.append("gecko");
        sb.append(str);
        LIZJ = StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        if (this.LIZIZ != null) {
            return true;
        }
        C1564290qhU c1564290qhU = this.LIZ;
        c1564290qhU.getClass();
        Context context = c1564290qhU.LIZIZ;
        String str = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        GeckoConfig.Builder builder = new GeckoConfig.Builder(context);
        String[] strArr = c1564290qhU.LIZJ;
        if (strArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessKeys");
            strArr = null;
        }
        builder.accessKey((String[]) Arrays.copyOf(strArr, strArr.length));
        builder.appId(c1564290qhU.LJFF);
        builder.deviceId(c1564290qhU.LIZ);
        String str2 = c1564290qhU.LIZLLL;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appVersion");
            str2 = null;
        }
        builder.appVersion(str2);
        String str3 = c1564290qhU.LJ;
        if (str3 != null) {
            str = str3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        }
        builder.resRootDir(new File(str));
        builder.host("gecko.zijieapi.com");
        Executor executor = c1564290qhU.LJI;
        if (executor != null) {
            builder.checkUpdateExecutor(executor);
        }
        Executor executor2 = c1564290qhU.LJII;
        if (executor2 != null) {
            builder.updateExecutor(executor2);
        }
        String[] strArr2 = c1564290qhU.LJIIIIZZ;
        if (strArr2 != null) {
            builder.allLocalAccessKeys((String[]) Arrays.copyOf(strArr2, strArr2.length));
        }
        GeckoClient geckoClientCreate = GeckoClient.create(builder.build());
        Intrinsics.checkNotNullExpressionValue(geckoClientCreate, "create(builder.build())");
        this.LIZIZ = geckoClientCreate;
        return true;
    }

    public C1564280qhT(C1564290qhU buildAdapter) {
        Intrinsics.checkNotNullParameter(buildAdapter, "buildAdapter");
        this.LIZ = buildAdapter;
    }
}
