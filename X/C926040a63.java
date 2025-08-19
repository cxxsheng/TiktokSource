package X;

import Y.AActionS585S0100000_22;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewWidgetPreloadExp;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a63, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926040a63 extends C1627510sLS implements InterfaceC925780a5d {
    public static final /* synthetic */ int d = 0;
    public final CompositeDisposable b;
    public final ConcurrentHashMap<Class<? extends VHWidget>, C926050a64> c;

    public C926040a63() throws Throwable {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        Disposable disposableSubscribe = Yk1().subscribe(new AActionS585S0100000_22(this, 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe);
        this.c = new ConcurrentHashMap<>();
    }

    @Override // X.InterfaceC925780a5d
    public final VHWidget D41(Class<? extends VHWidget> clazz) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        VHWidget vHWidgetNewInstance = clazz.newInstance();
        Intrinsics.checkNotNullExpressionValue(vHWidgetNewInstance, "newInstance(...)");
        return vHWidgetNewInstance;
    }

    @Override // X.InterfaceC925780a5d
    public final VHWidget P71(Class<? extends VHWidget> clazz) {
        VHWidget next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!LivePreviewWidgetPreloadExp.LIZ().LJII()) {
            C926030a62.LIZIZ("getWidgetFromCache not hit exp");
            return null;
        }
        C926050a64 c926050a64Zk1 = Zk1(clazz, null);
        if (c926050a64Zk1 != null && (!c926050a64Zk1.LIZ.isEmpty())) {
            Iterator<VHWidget> it = c926050a64Zk1.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.l) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            VHWidget vHWidget = next;
            if (vHWidget != null) {
                c926050a64Zk1.LIZ.remove(vHWidget);
                return vHWidget;
            }
        }
        return null;
    }

    public final C926050a64 Zk1(Class<? extends VHWidget> clazz, C926050a64 c926050a64) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (c926050a64 != null) {
            ConcurrentHashMap<Class<? extends VHWidget>, C926050a64> concurrentHashMap = this.c;
            C926050a64 c926050a642 = concurrentHashMap.get(clazz);
            if (c926050a642 == null) {
                C926050a64 c926050a64PutIfAbsent = concurrentHashMap.putIfAbsent(clazz, c926050a64);
                if (c926050a64PutIfAbsent != null) {
                    c926050a64 = c926050a64PutIfAbsent;
                }
                c926050a642 = c926050a64;
            }
            if (!(c926050a642 instanceof C926050a64)) {
                return null;
            }
            return c926050a642;
        }
        C926050a64 c926050a643 = this.c.get(clazz);
        if (!(c926050a643 instanceof C926050a64)) {
            return null;
        }
        return c926050a643;
    }
}
