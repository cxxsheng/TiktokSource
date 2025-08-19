package X;

import X.C1847130y3g;
import X.C579520MhP;
import X.C579970Mi8;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mi8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579970Mi8 implements InterfaceC2397151Ily<SharePackage, C579520MhP<BaseContent>> {
    public static final C579970Mi8 LIZ = new C579970Mi8();
    public static final String LIZIZ = IImFetchBulletDataCallback.class.getCanonicalName();

    @Override // X.InterfaceC2397151Ily
    public final Observable<C579520MhP<BaseContent>> LIZ(SharePackage sharePackage, final C1847130y3g shareContext) {
        final SharePackage input = sharePackage;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Observable<C579520MhP<BaseContent>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.dataready.WaitSharePackageDataReadySlice$FetchBulletDataPipeLine$procedure$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C579520MhP<BaseContent>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (input.getExtras().containsKey(C579970Mi8.LIZIZ)) {
                    Serializable serializable = input.getExtras().getSerializable(IImFetchBulletDataCallback.class.getCanonicalName());
                    Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.lang.Class<com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback>");
                    ((IImFetchBulletDataCallback) ((Class) serializable).newInstance()).onDataNotReady(input, new ALambdaS486S0200000_13(shareContext, (C1847130y3g) it, (ObservableEmitter<C579520MhP<BaseContent>>) 108));
                } else {
                    if (!shareContext.LJFF.isEmpty()) {
                        IImShareCallback iImShareCallback = (IImShareCallback) CollectionsKt___CollectionsKt.firstOrNull((List) shareContext.LJFF);
                        if (iImShareCallback == null) {
                            it.onComplete();
                            return;
                        } else {
                            iImShareCallback.onDataNotReady(input, new ALambdaS486S0200000_13(shareContext, (C1847130y3g) it, (ObservableEmitter<C579520MhP<BaseContent>>) 109));
                            return;
                        }
                    }
                    it.onComplete();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }
}
