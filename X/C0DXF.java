package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.JediViewHolderFactoryManager;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DXF, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DXF<VH extends JediViewHolder> extends C0DXG<VH, JediViewHolderFactoryManager<VH>> {
    public final JediViewHolderFactoryManager<VH> x;

    @Override // com.bytedance.jedi.ext.adapter.multitype.GenericViewHolderFactoryManagerOwner
    public final ViewHolderFactoryManager getManager() {
        return this.x;
    }

    public C0DXF(LifecycleOwner parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        JediViewHolderFactoryManager<VH> jediViewHolderFactoryManager = new JediViewHolderFactoryManager<>(parent);
        LLLLLZL(jediViewHolderFactoryManager);
        this.x = jediViewHolderFactoryManager;
    }
}
