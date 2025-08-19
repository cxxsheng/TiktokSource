package X;

import android.util.LruCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.RequestLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IJf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385361IJf implements InterfaceC2385431IJm<String> {
    public final InterfaceC2385431IJm<String> LIZ;
    public final LruCache<String, String> LIZIZ;

    public C2385361IJf(C2385351IJe delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
        this.LIZIZ = new LruCache<>(10);
    }

    @Override // X.InterfaceC2385431IJm
    public final void LIZ(final InterfaceC1101530ef6<String> consumer, final InterfaceC2385461IJp context, RequestLevel requestLevel) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestLevel, "requestLevel");
        final String strLIZJ = context.LIZJ();
        String str = this.LIZIZ.get(strLIZJ);
        if (str == null) {
            if (requestLevel == RequestLevel.UntilMemoryCache) {
                context.LIZ("InlineMemoryCacheProducer onResult null because of request level");
                consumer.onResult(null);
                return;
            } else {
                context.LIZ("InlineMemoryCacheProducer call next");
                this.LIZ.LIZ(new InterfaceC1101530ef6<String>() { // from class: X.0z1R
                    @Override // X.InterfaceC1101530ef6
                    public final void onResult(String str2) {
                        context.LIZ("InlineMemoryCacheProducer onResult put into cache");
                        if (str2 != null) {
                            this.LIZIZ.put(strLIZJ, str2);
                        }
                        consumer.onResult(str2);
                    }
                }, context, RequestLevel.FullFetch);
                return;
            }
        }
        context.LIZ("InlineMemoryCacheProducer onResult hit cache");
        consumer.onResult(str);
    }
}
