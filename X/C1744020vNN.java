package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.send.NoUrlModeException;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.send.UploadImageFailException;
import io.reactivex.Emitter;
import io.reactivex.ObservableEmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744020vNN implements InterfaceC558330LoK {
    public final /* synthetic */ AbstractC1744010vNM<T> a;

    /* JADX INFO: Incorrect field signature: TT; */
    public final /* synthetic */ BaseContent b;
    public final /* synthetic */ ObservableEmitter<C579520MhP<T>> c;
    public final /* synthetic */ C579520MhP<T> d;
    public final /* synthetic */ C1847130y3g e;

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        InterfaceC2397151Ily interfaceC2397151Ily = this.a;
        Object input = this.d;
        C1847130y3g shareContext = this.e;
        Throwable uploadImageFailException = new UploadImageFailException(c558620Lon);
        Emitter emitter = this.c;
        Intrinsics.checkNotNull(emitter);
        interfaceC2397151Ily.getClass();
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        emitter.onError(uploadImageFailException);
        emitter.onComplete();
    }

    @Override // X.InterfaceC558330LoK
    public final void LJIILL(UrlModel urlModel, String str, boolean z) {
        if (urlModel != null) {
            this.a.LJ(this.b, urlModel);
            this.c.onNext(this.d);
            this.c.onComplete();
            return;
        }
        InterfaceC2397151Ily interfaceC2397151Ily = this.a;
        Object input = this.d;
        C1847130y3g shareContext = this.e;
        Throwable noUrlModeException = new NoUrlModeException();
        Emitter emitter = this.c;
        Intrinsics.checkNotNull(emitter);
        interfaceC2397151Ily.getClass();
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        emitter.onError(noUrlModeException);
        emitter.onComplete();
    }

    /* JADX WARN: Incorrect types in method signature: (LX/0vNM<TT;>;TT;Lio/reactivex/ObservableEmitter<LX/0MhP<TT;>;>;LX/0MhP<TT;>;LX/0y3g;)V */
    public C1744020vNN(AbstractC1744010vNM abstractC1744010vNM, BaseContent baseContent, ObservableEmitter observableEmitter, C579520MhP c579520MhP, C1847130y3g c1847130y3g) {
        this.a = abstractC1744010vNM;
        this.b = baseContent;
        this.c = observableEmitter;
        this.d = c579520MhP;
        this.e = c1847130y3g;
    }
}
