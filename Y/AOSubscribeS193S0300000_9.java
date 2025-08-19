package Y;

import X.C0G4W;
import X.C0G4X;
import X.C1FPE;
import X.C2227308hI;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class AOSubscribeS193S0300000_9 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS193S0300000_9 aOSubscribeS193S0300000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ((UrlModel) aOSubscribeS193S0300000_9.l0));
        C1FPE c1fpe = (C1FPE) aOSubscribeS193S0300000_9.l1;
        Intrinsics.checkNotNull(lightenImageRequestBuilderLoad);
        c1fpe.LJIILJJIL(lightenImageRequestBuilderLoad);
        lightenImageRequestBuilderLoad.into((SmartImageView) aOSubscribeS193S0300000_9.l2);
        lightenImageRequestBuilderLoad.callerId("NewPendant");
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0GSw
            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                ObservableEmitter<String> observableEmitter = emitter;
                Intrinsics.checkNotNull(th);
                observableEmitter.tryOnError(th);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                emitter.onNext("");
            }
        });
    }

    public static final void subscribe$1(AOSubscribeS193S0300000_9 aOSubscribeS193S0300000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C0G4W c0g4w = (C0G4W) aOSubscribeS193S0300000_9.l0;
        c0g4w.LIZIZ.LJIIIZ(new IModFavoriteList() { // from class: X.0G4S
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
            public final void onFail(ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onError(e.getException());
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<String> list) {
                if (!emitter.isDisposed()) {
                    if (list != null) {
                        ObservableEmitter<List<String>> observableEmitter = emitter;
                        observableEmitter.onNext(list);
                        observableEmitter.onComplete();
                        return;
                    }
                    emitter.onError(new IllegalArgumentException("modify favorite sticker failed"));
                }
            }
        }, c0g4w.LIZ, CollectionsKt__CollectionsJVMKt.listOf(((Ref.ObjectRef) aOSubscribeS193S0300000_9.l1).element), ((C0G4X) aOSubscribeS193S0300000_9.l2).LIZIZ);
    }

    public AOSubscribeS193S0300000_9(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
