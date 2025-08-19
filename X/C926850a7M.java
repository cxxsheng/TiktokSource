package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a7M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926850a7M extends C1627510sLS {
    public static final /* synthetic */ int k = 0;
    public final CompositeDisposable b;
    public Bundle c;
    public List<? extends C2284211EMe> d;
    public String e;
    public String f;
    public int g;
    public long h;
    public C0BFT i;
    public InterfaceC926900a7R j;

    public static float Zk1() {
        int iLIZJ;
        if (C14HE.LJIIJJI() == 0) {
            iLIZJ = C1621630sBy.LIZJ(60.0f) + ScreenUtils.getStatusBarHeight();
        } else {
            iLIZJ = C1621630sBy.LIZJ(60.0f);
        }
        return iLIZJ;
    }

    public C926850a7M() throws Throwable {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        Disposable disposableSubscribe = Yk1().subscribe(new Action() { // from class: X.0a7L
            @Override // io.reactivex.functions.Action
            public final void run() {
                C0BFT c0bft = this.a.i;
                if (c0bft != null) {
                    Iterator it = ((LinkedHashMap) c0bft.LIZ).values().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC926770a7E) it.next()).onDestroy();
                    }
                    ((LinkedHashMap) c0bft.LIZ).clear();
                }
                this.a.b.dispose();
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe);
        this.g = -1;
    }
}
