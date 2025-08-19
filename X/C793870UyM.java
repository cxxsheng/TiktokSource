package X;

import com.ss.android.ugc.aweme.account.log.AccountLog;
import io.reactivex.MaybeEmitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0UyM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793870UyM {
    public static final <T> void LIZ(MaybeEmitter<T> maybeEmitter, Function0<Unit> function0) {
        if (!maybeEmitter.isDisposed()) {
            function0.invoke();
        } else {
            AccountLog.LIZJ("CheckQrCodeStatusTransformer", "emitter is disposed");
        }
    }
}
