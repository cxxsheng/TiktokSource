package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.cache.ListCache;
import com.bytedance.ies.fluent2.net.FluentNetManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AEw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180391AEw<Item, Response, RequestParam> implements C1AF1<Item>, InterfaceC2180401AEx<Item, Response, RequestParam>, C1AEZ<Item> {
    public static final /* synthetic */ int LJI = 0;
    public final C1AF1<Item> LIZ;
    public final InterfaceC2180401AEx<Item, Response, RequestParam> LIZIZ;
    public final ListCache<Item> LIZJ;
    public final WeakReference<LifecycleOwner> LIZLLL;
    public final WeakReference<Context> LJ;
    public final Lazy LJFF;

    @Override // X.InterfaceC2180401AEx
    public final void LIZ(boolean z, boolean z2) {
        this.LIZIZ.LIZ(z, z2);
    }

    @Override // X.InterfaceC2180421AEz
    public final Item LIZIZ(Function1<? super Item, Boolean> predict) {
        Intrinsics.checkNotNullParameter(predict, "predict");
        return this.LIZ.LIZIZ(predict);
    }

    @Override // X.InterfaceC2180401AEx
    public final C1AFJ<C1ADX> LIZJ() {
        return this.LIZIZ.LIZJ();
    }

    @Override // X.InterfaceC2180401AEx
    public final void LJ(int i) {
        this.LIZIZ.LJ(i);
    }

    @Override // X.InterfaceC2180401AEx
    public final C1AFJ<C1ADX> LJI() {
        return this.LIZIZ.LJI();
    }

    @Override // X.InterfaceC2180401AEx
    public final C1AFJ<C1ADX> LJIIIIZZ() {
        return this.LIZIZ.LJIIIIZZ();
    }

    @Override // X.InterfaceC2180421AEz
    public final int LJIIIZ(Aweme aweme) {
        return this.LIZ.LJIIIZ(aweme);
    }

    @Override // X.InterfaceC2180401AEx
    public final Response LJIILJJIL() {
        return this.LIZIZ.LJIILJJIL();
    }

    @Override // X.InterfaceC2180401AEx
    public final Response LJIILL() {
        return this.LIZIZ.LJIILL();
    }

    @Override // X.C1AF0
    public final C1AF4<Item> beginTransaction() {
        return this.LIZ.beginTransaction();
    }

    @Override // X.InterfaceC2180421AEz
    public final List<Item> get() {
        return this.LIZ.get();
    }

    @Override // X.InterfaceC2180401AEx
    public final C1AFJ<C1ADO<RequestParam>> getStatus() {
        return this.LIZIZ.getStatus();
    }

    @Override // X.InterfaceC2180401AEx
    public final void retry() {
        this.LIZIZ.retry();
    }

    @Override // X.InterfaceC2180421AEz
    public final int size() {
        return this.LIZ.size();
    }

    @Override // X.C1AEZ
    public final C1AFJ<Unit> LJIIJ() {
        return ((C1AEZ) this.LJFF.getValue()).LJIIJ();
    }

    public C2180391AEw(C1AEE listManager, FluentNetManager netManager, ListCache uiListCache, ListCache listCache, LogConfig logConfig, WeakReference lifecycleOwner, WeakReference context) {
        Intrinsics.checkNotNullParameter(listManager, "listManager");
        Intrinsics.checkNotNullParameter(netManager, "netManager");
        Intrinsics.checkNotNullParameter(uiListCache, "uiListCache");
        Intrinsics.checkNotNullParameter(listCache, "listCache");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = listManager;
        this.LIZIZ = netManager;
        this.LIZJ = uiListCache;
        this.LIZLLL = lifecycleOwner;
        this.LJ = context;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, (C2180391AEw<Object, Object, Object>) 23));
    }
}
