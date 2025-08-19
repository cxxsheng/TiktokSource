package X;

import com.bytedance.creativex.mediaimport.repository.internal.cache.DefaultMaterialItemDisposableIterator;
import com.bytedance.creativex.mediaimport.repository.internal.cache.MaterialItemCache$asCacheIterator$1;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0M7H, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7H {
    public static final C0M7H LIZ = new C0M7H();
    public static final List<InterfaceC568000M9j> LIZIZ = new ArrayList();

    public final DefaultMaterialItemDisposableIterator LIZ() {
        if (((ArrayList) LIZIZ).isEmpty()) {
            return null;
        }
        return new DefaultMaterialItemDisposableIterator(new MaterialItemCache$asCacheIterator$1(this));
    }
}
