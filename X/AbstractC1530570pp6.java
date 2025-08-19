package X;

import com.bytedance.forest.model.Response;
import java.io.Closeable;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1530570pp6 implements Closeable {
    public C1530850ppY context;
    public final HashSet<Function0<Unit>> fulfillListeners = new HashSet<>();

    public abstract boolean isCacheClear$forest_release();

    public abstract boolean isCacheProvided$forest_release();

    public abstract boolean isCacheReady$forest_release();

    public abstract byte[] provideBytes();

    public abstract InputStream provideInputStream(Response response);

    public abstract int size();

    public abstract boolean supportReuse();

    public abstract void tryLoadToMemory$forest_release(Response response);

    public C1530850ppY getContext$forest_release() {
        C1530850ppY c1530850ppY = this.context;
        if (c1530850ppY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return c1530850ppY;
    }

    public final void onFulFilled() {
        synchronized (this.fulfillListeners) {
            Iterator<Function0<Unit>> it = this.fulfillListeners.iterator();
            while (it.hasNext()) {
                it.next().invoke();
            }
            this.fulfillListeners.clear();
        }
    }

    public void setContext$forest_release(C1530850ppY c1530850ppY) {
        this.context = c1530850ppY;
    }

    public void fulfillListener$forest_release(Function0<Unit> function0) {
        synchronized (this.fulfillListeners) {
            if (isCacheReady$forest_release()) {
                function0.invoke();
            } else {
                this.fulfillListeners.add(function0);
            }
        }
    }
}
