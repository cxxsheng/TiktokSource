package X;

import com.ss.android.ugc.aweme.dsp.common.arch.BaseFrequencyControl;
import com.ss.android.ugc.aweme.dsp.guide.frequencycontrol.MiniLunaProfileCardGuideFC;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.19ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21688719ne extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ BaseFrequencyControl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21688719ne(CoroutineExceptionHandler.Key key, MiniLunaProfileCardGuideFC miniLunaProfileCardGuideFC) {
        super(key);
        this.a = miniLunaProfileCardGuideFC;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        ((C21712719rW) this.a.e.getValue()).LIZIZ("save nature daily count record failed", null, th);
    }
}
