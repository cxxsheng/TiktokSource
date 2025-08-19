package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("similar_commodity_config")
/* renamed from: X.0VuZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817000VuZ {

    @Group(isDefault = true)
    public static final C817010Vua LIZ;
    public static final C817010Vua LIZIZ;

    static {
        C817010Vua c817010Vua = new C817010Vua("https://p3-ecom-search.byteimg.com/tos-cn-i-nwfy1fis1k/a322dbdf1c477211cc4df7345eeb4349.png~tplv-nwfy1fis1k-png.png", "aweme://lynxview/?channel=fe_lynx_ecom_search&bundle=sv_fs_features%2Ftemplate.js&dynamic=1&hide_nav_bar=1");
        LIZ = c817010Vua;
        LIZIZ = (C817010Vua) SettingsManager.getInstance().getValueSafely("similar_commodity_config", C817010Vua.class, c817010Vua);
    }
}
