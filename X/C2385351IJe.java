package X;

import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.RequestLevel;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385351IJe<T> implements InterfaceC2385431IJm<T> {
    public final InterfaceC2385431IJm<T> LIZ;
    public final ConcurrentMap<String, CopyOnWriteArrayList<InterfaceC1101530ef6<T>>> LIZIZ;

    public C2385351IJe(C2385391IJi delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
        this.LIZIZ = new ConcurrentHashMap();
    }

    @Override // X.InterfaceC2385431IJm
    public final void LIZ(InterfaceC1101530ef6<T> consumer, InterfaceC2385461IJp context, RequestLevel requestLevel) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestLevel, "requestLevel");
        final String strLIZJ = context.LIZJ();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((ConcurrentHashMap) this.LIZIZ).get(strLIZJ);
        if (copyOnWriteArrayList == null) {
            CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
            copyOnWriteArrayList2.add(consumer);
            ((ConcurrentHashMap) this.LIZIZ).put(strLIZJ, copyOnWriteArrayList2);
            context.LIZ("InlineMultiplexProducer call next");
            this.LIZ.LIZ(new InterfaceC1101530ef6<T>(this) { // from class: X.0efC
                public final /* synthetic */ C2385351IJe<T> LIZ;

                @Override // X.InterfaceC1101530ef6
                public final void onResult(T t2) {
                    CopyOnWriteArrayList copyOnWriteArrayList3 = (CopyOnWriteArrayList) ((ConcurrentHashMap) this.LIZ.LIZIZ).get(strLIZJ);
                    if (copyOnWriteArrayList3 != null) {
                        Iterator it = copyOnWriteArrayList3.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1101530ef6) it.next()).onResult(t2);
                        }
                    }
                    ((ConcurrentHashMap) this.LIZ.LIZIZ).remove(strLIZJ);
                }

                {
                    this.LIZ = this;
                }
            }, context, RequestLevel.FullFetch);
            return;
        }
        context.LIZ("InlineMultiplexProducer wait");
        copyOnWriteArrayList.add(consumer);
    }
}
