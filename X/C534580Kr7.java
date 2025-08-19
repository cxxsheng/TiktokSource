package X;

import com.bytedance.creationkit.jni.INPPreprocessCustomInfoCallback;
import com.bytedance.creationkit.jni.NPCustomRequestInfo;
import com.bytedance.creationkit.jni.NPError;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Kr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534580Kr7 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ INPPreprocessCustomInfoCallback a;
    public final /* synthetic */ NPCustomRequestInfo b;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback = this.a;
        String templateID = this.b.getTemplateID();
        NPError nPError = new NPError();
        nPError.setMsg(th.getMessage());
        iNPPreprocessCustomInfoCallback.onFailure(templateID, nPError);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C534580Kr7(CoroutineExceptionHandler.Key key, INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, NPCustomRequestInfo nPCustomRequestInfo) {
        super(key);
        this.a = iNPPreprocessCustomInfoCallback;
        this.b = nPCustomRequestInfo;
    }
}
