package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.PipeLineBackendPipeLine4;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC580110MiM<T extends BaseContent> implements SendSliceFactory<T> {
    public abstract InterfaceC2397151Ily<C579520MhP<T>, C579520MhP<T>> LJI();

    public InterfaceC2397151Ily<C579520MhP<T>, C579520MhP<T>> LJ() {
        C1743640vMl c1743640vMl = C1743640vMl.LIZ;
        Intrinsics.checkNotNull(c1743640vMl, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<T of com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.send.BasicUploadSendSlice>, com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<T of com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.send.BasicUploadSendSlice>>");
        return c1743640vMl;
    }

    public InterfaceC2397151Ily<C579520MhP<T>, C579520MhP<T>> LJFF() {
        C1847140y3h c1847140y3h = C1847140y3h.LIZ;
        Intrinsics.checkNotNull(c1847140y3h, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<T of com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.send.BasicUploadSendSlice>, com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<T of com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.send.BasicUploadSendSlice>>");
        return c1847140y3h;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<T>, C579520MhP<T>> LIZLLL() {
        C579160Mgp first = new InterfaceC2397151Ily<C579520MhP<?>, C579520MhP<?>>() { // from class: X.0Mgp
            @Override // X.InterfaceC2397151Ily
            public final Observable<C579520MhP<?>> LIZ(C579520MhP<?> input, C1847130y3g shareContext) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                SharePackage sharePackage = shareContext.LIZJ;
                Context contextLIZJ = shareContext.LIZLLL.get();
                if (contextLIZJ == null) {
                    contextLIZJ = C1740710vI2.LIZJ();
                }
                if (!sharePackage.getExtras().getBoolean("key_no_read_external_storage", false)) {
                    PhotoPermissionChecker.newInstance().getClass();
                    if (!PhotoPermissionChecker.LJ()) {
                        C1745020vOz.LIZIZ(contextLIZJ, R.string.__res_0x7f11454d, 0, 12);
                        Observable<C579520MhP<?>> observableError = Observable.error(new RuntimeException("storage permission not granted"));
                        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                        return observableError;
                    }
                }
                Observable<C579520MhP<?>> observableJust = Observable.just(input);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
        Intrinsics.checkNotNull(first, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<T of com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.send.BasicUploadSendSlice>, com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<T of com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.send.BasicUploadSendSlice>>");
        InterfaceC2397151Ily<C579520MhP<T>, C579520MhP<T>> backend = LJFF();
        InterfaceC2397151Ily<C579520MhP<T>, C579520MhP<T>> backend2 = LJI();
        InterfaceC2397151Ily<C579520MhP<T>, C579520MhP<T>> backend3 = LJ();
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(backend2, "backend2");
        Intrinsics.checkNotNullParameter(backend3, "backend3");
        return new PipeLineBackendPipeLine4(first, backend, backend2, backend3);
    }
}
