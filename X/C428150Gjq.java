package X;

import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditImagesDownloadComponent;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Gjq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428150Gjq extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ ReeditImagesDownloadComponent a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C428150Gjq(CoroutineExceptionHandler.Key key, ReeditImagesDownloadComponent reeditImagesDownloadComponent) {
        super(key);
        this.a = reeditImagesDownloadComponent;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        this.a.f = false;
        this.a.e.LIZIZ(th);
    }
}
