package X;

import com.ss.android.ugc.aweme.feed.extend.FeedExtendBusinessListSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669230tQk implements InterfaceC1669210tQi {
    public final ConcurrentHashMap<Class<? extends InterfaceC860503Hs>, List<InterfaceC860503Hs>> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Class<? extends InterfaceC861103Hy>, InterfaceC861103Hy> LIZIZ = new ConcurrentHashMap<>();

    @Override // X.InterfaceC1669210tQi
    public final <A extends InterfaceC861103Hy> void LIZ(Class<A> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZIZ.remove(clazz);
    }

    @Override // X.InterfaceC1669210tQi
    public final <A extends InterfaceC861103Hy> A getAbility(Class<A> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (A) this.LIZIZ.get(clazz);
    }

    @Override // X.InterfaceC1669210tQi
    public final <T extends InterfaceC860503Hs> List<T> LIZJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        List<T> list = (List) this.LIZ.get(clazz);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC1669210tQi
    public final <A extends InterfaceC861103Hy> void LJ(Class<A> clazz, A action) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZIZ.put(clazz, action);
    }

    @Override // X.InterfaceC1669210tQi
    public final <T extends InterfaceC860503Hs> void LIZLLL(Class<T> clazz, T listener) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<InterfaceC860503Hs> list = this.LIZ.get(clazz);
        if (list != null) {
            list.remove(listener);
        }
    }

    @Override // X.InterfaceC1669210tQi
    public final <T extends InterfaceC860503Hs> void LIZIZ(Class<T> clazz, T listener) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<InterfaceC860503Hs> arrayList = this.LIZ.get(clazz);
        if (arrayList == null) {
            if (((Boolean) FeedExtendBusinessListSetting.LIZ.getValue()).booleanValue()) {
                arrayList = new CopyOnWriteArrayList<>();
            } else {
                arrayList = new ArrayList<>();
            }
            this.LIZ.put(clazz, arrayList);
        }
        if (!arrayList.contains(listener)) {
            arrayList.add(listener);
        }
    }
}
