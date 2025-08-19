package X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LfL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552760LfL {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return Lighten.LIZ().LJI(Uri.parse(url), "c2_bottom_tab_entrance_cache_key");
    }

    public static Drawable LIZ(String url) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(url, "url");
        Drawable drawableCreateFromPath = null;
        if (!LIZIZ(url)) {
            return null;
        }
        File fileLIZIZ = Lighten.LIZ().LIZIZ(Uri.parse(url), "c2_bottom_tab_entrance_cache_key");
        if (!fileLIZIZ.exists()) {
            return null;
        }
        try {
            drawableCreateFromPath = Drawable.createFromPath(fileLIZIZ.getAbsolutePath());
            ALog.d("C2BottomTabEntranceCacheManager", "decodeIconResDrawable createFromPath " + drawableCreateFromPath + ", " + url);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2r.ent.bot34.dat.C2BottomTabEntranceCacheManager", "decodeIconResDrawable", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("C2BottomTabEntranceCacheManager", "decodeIconResDrawable createFromPath failed: ".concat(url), thM1869exceptionOrNullimpl);
        }
        return drawableCreateFromPath;
    }

    public static void LIZJ(final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (LIZIZ(url)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preFetchIconRes start: ");
        sb.append(url);
        ALog.d("C2BottomTabEntranceCacheManager", StringBuilderCache.release(sb));
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
        lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
        lightenImageRequestBuilderLoad.callerId("c2_bottom_tab_entrance");
        lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
        lightenImageRequestBuilderLoad.LJJJJI = "c2_bottom_tab_entrance_cache_key";
        lightenImageRequestBuilderLoad.LJJJLIIL = true;
        lightenImageRequestBuilderLoad.download(new ImageDownloadListener() { // from class: X.0LfM
            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCanceled() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preFetchIconRes onCanceled: ");
                sb2.append(url);
                ALog.d("C2BottomTabEntranceCacheManager", StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCompleted(File file) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preFetchIconRes onCompleted: ");
                sb2.append(url);
                ALog.d("C2BottomTabEntranceCacheManager", StringBuilderCache.release(sb2));
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onFailed(Throwable th) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preFetchIconRes onFailed: ");
                sb2.append(url);
                ALog.e("C2BottomTabEntranceCacheManager", StringBuilderCache.release(sb2), th);
            }
        });
    }
}
