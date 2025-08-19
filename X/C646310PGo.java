package X;

import com.bytedance.android.live.browser.jsbridge.newmethods.LoadingType;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646310PGo extends C0Q0B<C646320PGp, Object> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        int i;
        ?? Mo306getAssetsManager;
        ?? EmptyList;
        C646320PGp params = (C646320PGp) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).initGiftResourceManager(C1621630sBy.LJI());
            Integer numLIZIZ = params.LIZIZ();
            int type = LoadingType.PLAY_LOADING.getType();
            if (numLIZIZ != null && numLIZIZ.intValue() == type) {
                i = 1007;
            } else {
                i = 1008;
            }
            IGiftService iGiftService = (IGiftService) ServiceManager.getService(IGiftService.class);
            if (iGiftService != null && (Mo306getAssetsManager = iGiftService.mo306getAssetsManager()) != 0) {
                boolean zBooleanValue = ((Boolean) C1646440spz.LJJZZI.getValue(null, C1646440spz.LIZ[72])).booleanValue();
                List<Integer> listLIZ = params.LIZ();
                if (listLIZ != null) {
                    EmptyList = new ArrayList();
                    Iterator<Integer> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        EmptyList.add(Long.valueOf(it.next().intValue()));
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Mo306getAssetsManager.wa1(i, "DownloadGiftAssetMethod", EmptyList, zBooleanValue);
            }
            finishWithSuccess();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.dow62", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            finishWithFailure(e);
        }
    }
}
