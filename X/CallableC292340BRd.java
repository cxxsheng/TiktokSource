package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0BRd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class CallableC292340BRd<V> implements Callable {
    public static final CallableC292340BRd<V> a = new CallableC292340BRd<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).initDownloadCacheImmediately();
        return Unit.INSTANCE;
    }
}
