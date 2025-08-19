package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0X8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847930X8a extends QLiveData<Boolean> {
    public final void LIZ(Boolean bool) {
        super.setValue(bool);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData
    public final void setValue(Boolean bool) {
        super.setValue(bool);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData
    public final void postValue(Boolean bool) {
        final Boolean bool2 = bool;
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0X8b
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Handler handlerMain = QExecutor.INSTANCE.main();
                final C847930X8a c847930X8a = this.a;
                final Boolean bool3 = bool2;
                handlerMain.post(new Runnable() { // from class: X.0X8c
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c847930X8a.LIZ(bool3);
                    }
                });
            }
        });
    }
}
