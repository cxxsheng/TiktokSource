package X;

import android.content.Context;
import android.net.Uri;
import android.util.LruCache;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595630NHq {
    public static final LruCache<String, C595590NHm> LIZ = new LruCache<>(5);
    public static final LruCache<String, C595580NHl> LIZIZ = new LruCache<>(5);

    public static boolean LIZIZ() {
        IExternalHybridServiceAdapter iExternaHybridService;
        IExternalHybridServiceAdapter iExternaHybridService2;
        if (ABManager.getInstance().getIntValue(true, "bdx_shopping_anniex_card_init_switch", 31744, 0) == 1) {
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService == null || (iExternaHybridService2 = iAdapterService.getIExternaHybridService()) == null) {
                return false;
            }
            return iExternaHybridService2.initAnnie();
        }
        BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(IWebKitService.class);
        IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService2 == null || (iExternaHybridService = iAdapterService2.getIExternaHybridService()) == null) {
            return false;
        }
        return iExternaHybridService.initAnnieXCardLiveEnv();
    }

    public static boolean LIZ(Context context, Uri uri) {
        IExternalHybridServiceAdapter iExternaHybridService;
        IExternalHybridServiceAdapter iExternaHybridService2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        AnnieBusinessUtil.INSTANCE.initBulletSDK(context, uri, "card");
        AnnieX.INSTANCE.ensureLynxInitialized(context);
        if (ABManager.getInstance().getIntValue(true, "bdx_shopping_anniex_card_init_switch", 31744, 0) == 1) {
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService == null || (iExternaHybridService2 = iAdapterService.getIExternaHybridService()) == null) {
                return false;
            }
            return iExternaHybridService2.initAnnie();
        }
        IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService2 == null || (iExternaHybridService = iAdapterService2.getIExternaHybridService()) == null) {
            return false;
        }
        return iExternaHybridService.initAnnieXCardLiveEnv();
    }
}
