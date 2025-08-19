package X;

import com.bytedance.android.shopping.store.home.entity.Blcok;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.Module;
import java.util.List;

/* renamed from: X.0NNU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NNU {
    public static final boolean LIZ(ECShopHeadInfoBlock eCShopHeadInfoBlock) {
        Blcok block;
        List<Module> moduleList;
        if (eCShopHeadInfoBlock == null || eCShopHeadInfoBlock.getBlock() == null || (block = eCShopHeadInfoBlock.getBlock()) == null || (moduleList = block.getModuleList()) == null || moduleList.isEmpty()) {
            return false;
        }
        return true;
    }
}
