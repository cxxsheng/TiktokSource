package X;

import com.bytedance.android.shopping.store.home.entity.ECAbnormalShopBasicInfo;
import com.bytedance.android.shopping.store.home.entity.ECShopBrandHeaderStyleDto;
import com.bytedance.android.shopping.store.home.entity.ECShopBrandModuleInfo;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.Module;
import com.bytedance.android.shopping.store.home.entity.ShopExtraStatus;
import com.bytedance.android.shopping.store.home.entity.ShopExtraStatusType;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NXQ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NXQ {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public ECAbnormalShopBasicInfo LIZ;
    public C600620NaL LIZIZ;
    public C599710NXi LIZJ;
    public C600770Naa LIZLLL;
    public C600060NYr LJ;
    public C0NXC LJFF;
    public C0NX9 LJI;
    public C0NYQ LJII;
    public C600810Nae LJIIIIZZ;
    public C600760NaZ LJIIIZ;
    public ECShopBrandHeaderStyleDto LJIIJ;
    public Module LJIIJJI;
    public Map<String, String> LJIIL;
    public ECShopBrandModuleInfo LJIILIIL;
    public Map<String, String> LJIILJJIL;
    public ECShopHeadInfoBlock LJIILL;
    public C600460Na5 LJIILLIIL;

    public final boolean LIZ() {
        ShopExtraStatus extraStatus;
        ECAbnormalShopBasicInfo eCAbnormalShopBasicInfo = this.LIZ;
        if (eCAbnormalShopBasicInfo == null || (extraStatus = eCAbnormalShopBasicInfo.getExtraStatus()) == null) {
            return false;
        }
        Integer extraStatusType = extraStatus.getExtraStatusType();
        int type = ShopExtraStatusType.NON_OPERATE_STATUS.getType();
        if (extraStatusType == null || extraStatusType.intValue() != type) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ() {
        String str;
        Map<String, String> map = this.LJIILJJIL;
        if (map != null) {
            str = map.get("brand_shop");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION) && !LIZ()) {
            return true;
        }
        return false;
    }
}
