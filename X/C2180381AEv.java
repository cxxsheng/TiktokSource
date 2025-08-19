package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2180381AEv<Item> implements C1AF0<Item>, InterfaceC2180421AEz<Item> {
    public final InterfaceC2180411AEy<Item> LIZ;
    public final Object LIZIZ;

    @Override // X.InterfaceC2180421AEz
    public final Item LIZIZ(Function1<? super Item, Boolean> predict) {
        Intrinsics.checkNotNullParameter(predict, "predict");
        return this.LIZ.LIZIZ(predict);
    }

    @Override // X.InterfaceC2180421AEz
    public final int LJIIIZ(Aweme aweme) {
        return this.LIZ.LJIIIZ(aweme);
    }

    @Override // X.InterfaceC2180421AEz
    public final List<Item> get() {
        return this.LIZ.get();
    }

    @Override // X.InterfaceC2180421AEz
    public final int size() {
        return this.LIZ.size();
    }

    @Override // X.C1AF0
    public final C1AF4<Item> beginTransaction() {
        return this.LIZ.LJFF(new C1AFH(this.LIZIZ, null, null));
    }

    public C2180381AEv(InterfaceC2180411AEy cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        this.LIZ = cache;
        this.LIZIZ = null;
    }
}
