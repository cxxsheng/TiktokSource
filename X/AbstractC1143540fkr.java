package X;

import android.widget.FrameLayout;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fkr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1143540fkr {
    public final FrameLayout a;
    public final ArrayList<Disposable> b;
    public final ArrayList<AbstractC1143580fkv<?>> c;

    public AbstractC1143540fkr(FrameLayout rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = new ArrayList<>();
        this.c = new ArrayList<>();
    }

    public final <D, T extends AbstractC1143580fkv<D>> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator<AbstractC1143580fkv<?>> it = this.c.iterator();
        while (it.hasNext()) {
            T t2 = (T) it.next();
            if (Intrinsics.areEqual(t2.getClass(), clazz)) {
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.goldbooster_api.entrance.AbsFrameManager.getFrame");
                return t2;
            }
        }
        return null;
    }
}
