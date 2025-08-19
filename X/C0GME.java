package X;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GME, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GME extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C0GMF a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GME(CoroutineExceptionHandler.Key key, C0GMF c0gmf) {
        super(key);
        this.a = c0gmf;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        Context context = this.a.LIZ.LIZ;
        CreativeStyleToastFactory.LIZJ(context, ContextCompat.getString(context, R.string.__res_0x7f112a8a));
    }
}
