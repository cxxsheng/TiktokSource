package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.JediViewHolderFactoryManager;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DW2, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DW2<VH extends JediViewHolder> extends AbstractC344560DVz<VH, JediViewHolderFactoryManager<VH>> {
    public final JediViewHolderFactoryManager<VH> r;

    @Override // com.bytedance.jedi.ext.adapter.multitype.GenericViewHolderFactoryManagerOwner
    public final ViewHolderFactoryManager getManager() {
        return this.r;
    }

    public C0DW2(LifecycleOwner parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        JediViewHolderFactoryManager<VH> jediViewHolderFactoryManager = new JediViewHolderFactoryManager<>(parent);
        LLLLJI(jediViewHolderFactoryManager);
        this.r = jediViewHolderFactoryManager;
    }
}
