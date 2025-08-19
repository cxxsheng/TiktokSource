package X;

import X.C20065113Wc;
import com.ss.android.ugc.aweme.player.sdk.api.CallbackType;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCallback;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813980Vph<T extends C20065113Wc> extends PlayerCallback<T> {
    public final ConcurrentHashMap<String, CopyOnWriteArraySet<InterfaceC791210Uu4<T>>> LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C813980Vph(CallbackType callbackType) {
        super(callbackType);
        Intrinsics.checkNotNullParameter(callbackType, "callbackType");
        this.LIZJ = new ConcurrentHashMap<>();
    }

    public final void LIZJ(String str, InterfaceC791210Uu4<T> interfaceC791210Uu4) {
        CopyOnWriteArraySet<InterfaceC791210Uu4<T>> copyOnWriteArraySetPutIfAbsent;
        if (str != null && interfaceC791210Uu4 != null) {
            ConcurrentHashMap<String, CopyOnWriteArraySet<InterfaceC791210Uu4<T>>> concurrentHashMap = this.LIZJ;
            CopyOnWriteArraySet<InterfaceC791210Uu4<T>> copyOnWriteArraySet = concurrentHashMap.get(str);
            if (copyOnWriteArraySet == null && (copyOnWriteArraySetPutIfAbsent = concurrentHashMap.putIfAbsent(str, (copyOnWriteArraySet = new CopyOnWriteArraySet<>()))) != null) {
                copyOnWriteArraySet = copyOnWriteArraySetPutIfAbsent;
            }
            copyOnWriteArraySet.add(interfaceC791210Uu4);
        }
    }

    public final void LIZLLL(String str, InterfaceC791210Uu4<T> interfaceC791210Uu4) {
        CopyOnWriteArraySet<InterfaceC791210Uu4<T>> copyOnWriteArraySet;
        if (str != null && interfaceC791210Uu4 != null && (copyOnWriteArraySet = this.LIZJ.get(str)) != null) {
            copyOnWriteArraySet.remove(interfaceC791210Uu4);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.PlayerCallback
    public final void LIZ(String sourceId, T t2) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        super.LIZ(sourceId, t2);
        CopyOnWriteArraySet<InterfaceC791210Uu4<T>> copyOnWriteArraySet = this.LIZJ.get(sourceId);
        if (copyOnWriteArraySet != null) {
            Iterator<InterfaceC791210Uu4<T>> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().accept(t2);
            }
        }
    }
}
