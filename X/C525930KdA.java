package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.als.recommend.AlbumRecommendLogicComponent;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0KdA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525930KdA extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ AlbumRecommendLogicComponent a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C525930KdA(CoroutineExceptionHandler.Key key, AlbumRecommendLogicComponent albumRecommendLogicComponent) {
        super(key);
        this.a = albumRecommendLogicComponent;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search error: ");
        sb.append(Log.getStackTraceString(th));
        c1868270ybm.LJFF("AlbumRecommendApi", StringBuilderCache.release(sb));
        this.a.f = false;
        this.a.e = null;
    }
}
