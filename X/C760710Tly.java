package X;

import com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Tly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760710Tly extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ SingleLiveToMp4Convertor a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C760710Tly(CoroutineExceptionHandler.Key key, SingleLiveToMp4Convertor singleLiveToMp4Convertor) {
        super(key);
        this.a = singleLiveToMp4Convertor;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C1G59.LJIIIIZZ(C20726415wp.LIZIZ, "SingleLiveToMp4Convertor", th);
        Function1<File, Unit> function1 = this.a.LJFF;
        if (function1 != null) {
            function1.invoke(null);
        }
    }
}
