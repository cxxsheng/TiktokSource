package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0X8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847960X8d extends QLiveData<Boolean> {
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
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0X8e
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Handler handlerMain = QExecutor.INSTANCE.main();
                final C847960X8d c847960X8d = this.a;
                final Boolean bool3 = bool2;
                handlerMain.post(new Runnable() { // from class: X.0X8f
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c847960X8d.LIZ(bool3);
                    }
                });
            }
        });
    }
}
