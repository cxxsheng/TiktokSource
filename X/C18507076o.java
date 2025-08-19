package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.076o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18507076o {
    public static final Single<Bitmap> LIZ(final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Single<Bitmap> singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: X.076n
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<Bitmap> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final String str = url;
                ImageLoader.LJIJI(str, 0, 0, new InterfaceC1611690rvw() { // from class: X.076m
                    @Override // X.InterfaceC1611690rvw
                    public final void onFailed() {
                        SingleEmitter<Bitmap> singleEmitter = emitter;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unknown error while loading bitmap, url=");
                        sb.append(str);
                        singleEmitter.tryOnError(new Exception(StringBuilderCache.release(sb)));
                    }

                    @Override // X.InterfaceC1611690rvw
                    public final void onSuccess(Bitmap bitmap) {
                        if (bitmap != null) {
                            emitter.onSuccess(bitmap);
                            return;
                        }
                        SingleEmitter<Bitmap> singleEmitter = emitter;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bitmap is null, url=");
                        sb.append(str);
                        singleEmitter.tryOnError(new Exception(StringBuilderCache.release(sb)));
                    }
                });
            }
        }).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }
}
