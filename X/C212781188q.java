package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

/* renamed from: X.188q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212781188q {
    public static final void LIZ(Context context, Disposable disposable) {
        AnnouncementDataSource announcementDataSourceLIZJ;
        CompositeDisposable compositeDisposable;
        if (disposable != null && (announcementDataSourceLIZJ = AnnouncementDataSource.Companion.LIZJ(context)) != null && (compositeDisposable = announcementDataSourceLIZJ.e) != null) {
            compositeDisposable.add(disposable);
        }
    }
}
