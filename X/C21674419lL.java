package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.DBHelper;
import io.reactivex.functions.Consumer;

/* renamed from: X.19lL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21674419lL<T> implements Consumer {
    public static final C21674419lL<T> a = new C21674419lL<>();

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        try {
            DBHelper.getInstance(ApplicationHolder.getApplication()).insertEventWithCache(null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.all4.InitApplog$Companion$initInsertEventCache$2$eventCacheConsumer$1", "accept", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
