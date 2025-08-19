package X;

import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.jedi.arch.JediArchPlugins;
import java.util.concurrent.Executor;

/* renamed from: X.0Chl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324940Chl<T> {
    public final DiffUtil.ItemCallback<T> LIZ;
    public final Executor LIZIZ;

    public C324940Chl() {
        throw null;
    }

    public C324940Chl(DiffUtil.ItemCallback itemCallback) {
        this.LIZ = itemCallback;
        this.LIZIZ = JediArchPlugins.INSTANCE.getStoreExecutorFactory().invoke();
    }
}
