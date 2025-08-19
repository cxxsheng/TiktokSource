package X;

import com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0EiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376150EiA implements CoroutineExceptionHandler {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final CoroutineContext.Key<?> d;
    public final /* synthetic */ NoticeDetailDataExtension e;

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key<?> getKey() {
        return this.d;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        return (E) CoroutineExceptionHandler.DefaultImpls.get(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        return CoroutineExceptionHandler.DefaultImpls.minusKey(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineExceptionHandler.DefaultImpls.plus(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineExceptionHandler.DefaultImpls.fold(this, r, function2);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext context, Throwable exception) {
        Exception exc;
        Exception exc2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Exception exc3 = null;
        if (this.a) {
            NoticeDetailDataExtension noticeDetailDataExtension = this.e;
            noticeDetailDataExtension.state.LIZ = false;
            InterfaceC2264641Ddj detailPageView = noticeDetailDataExtension.getDetailPageView();
            if (exception instanceof Exception) {
                exc2 = (Exception) exception;
            } else {
                exc2 = null;
            }
            detailPageView.showLoadError(exc2);
        }
        if (this.b) {
            NoticeDetailDataExtension noticeDetailDataExtension2 = this.e;
            noticeDetailDataExtension2.state.LIZIZ = false;
            InterfaceC2264641Ddj detailPageView2 = noticeDetailDataExtension2.getDetailPageView();
            if (exception instanceof Exception) {
                exc = (Exception) exception;
            } else {
                exc = null;
            }
            detailPageView2.showLoadMoreError(exc);
        }
        if (this.c) {
            NoticeDetailDataExtension noticeDetailDataExtension3 = this.e;
            noticeDetailDataExtension3.state.LIZJ = false;
            InterfaceC2264641Ddj detailPageView3 = noticeDetailDataExtension3.getDetailPageView();
            if (exception instanceof Exception) {
                exc3 = (Exception) exception;
            }
            detailPageView3.showLoadLatestError(exc3);
        }
    }

    public C376150EiA(NoticeDetailDataExtension noticeDetailDataExtension, boolean z, boolean z2, boolean z3, int i) {
        CoroutineExceptionHandler.Key key;
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        z3 = (i & 4) != 0 ? false : z3;
        if ((i & 8) != 0) {
            key = CoroutineExceptionHandler.Key;
        } else {
            key = null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        this.e = noticeDetailDataExtension;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = key;
    }
}
