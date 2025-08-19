package X;

import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.preload.Preloader;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798420VDp extends Preloader<OneLoginPhoneBean> {
    public C798410VDo LIZIZ;

    @Override // com.ss.android.ugc.aweme.account.preload.Preloader
    public final int LIZIZ() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.account.preload.Preloader
    public final long LIZ() {
        return TimeUnit.SECONDS.toMillis(3L);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0VDo] */
    @Override // com.ss.android.ugc.aweme.account.preload.Preloader
    public final void LJ(final Function1<? super OneLoginPhoneBean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = new C0V1Q() { // from class: X.0VDo
            @Override // X.C0V1Q
            public final void LIZ(Object obj, C0V1C c0v1c) {
                callback.invoke(obj);
                this.LIZIZ = null;
            }
        };
        C0V8Q.LIZ().LIZLLL(this.LIZIZ);
    }
}
