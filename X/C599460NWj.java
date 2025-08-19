package X;

import android.content.Context;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.shopping.store.slicecard.ShopCustomElementManager;
import com.bytedance.android.shopping.store.slicecard.ShopSlcTemplateManager;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NWj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599460NWj {
    public static final C599460NWj LIZ = new C599460NWj();
    public static boolean LIZIZ;

    public final synchronized void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        ECLogService.INSTANCE.tag("ShopSlcPreloadManager").i("initTemplateManager");
        C597930NQm c597930NQm = ShopSlcTemplateManager.LIZ;
        SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "ec_shop", "ecom_shop_slice_template", C599240NVn.LIZIZ(context), AFLambdaS311S0000000_14.get$arr$(434), null, 16, null);
        ShopCustomElementManager.LIZ();
    }
}
