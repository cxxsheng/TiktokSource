package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.JediViewHolderFactoryManager;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DW3, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DW3<VH extends JediViewHolder> extends C0DW0<VH, JediViewHolderFactoryManager<VH>> {
    public final JediViewHolderFactoryManager<VH> u;

    @Override // com.bytedance.jedi.ext.adapter.multitype.GenericViewHolderFactoryManagerOwner
    public final ViewHolderFactoryManager getManager() {
        return this.u;
    }

    public C0DW3(LifecycleOwner parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        JediViewHolderFactoryManager<VH> jediViewHolderFactoryManager = new JediViewHolderFactoryManager<>(parent);
        LLLLLL(jediViewHolderFactoryManager);
        this.u = jediViewHolderFactoryManager;
    }
}
