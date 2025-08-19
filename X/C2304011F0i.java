package X;

import android.app.Dialog;
import android.os.Bundle;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.dialog.BtmDialogUtils;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareBtmMobSafeSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304011F0i {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Dialog dialog, String btm, int i, SharePackage sharePackage, String str) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(btm, "btm");
        if (!ImShareBtmMobSafeSetting.LIZ()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryAddBtmParamsToSharePackage dismiss ");
                    sb.append(str);
                    sb.append(" dialog");
                    sb.append(dialog);
                    IMLog.i(StringBuilderCache.release(sb));
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmPageLifecycle.DefaultImpls.onPageHide$default(btmSDK.getPageLifecycle(), dialog, Boolean.FALSE, null, 4, null);
                    btmSDK.getPageLifecycle().onPageDestroy(dialog);
                    btmSDK.getPageLifecycle().setNativeState(dialog, BtmPageLifecycle.State.DESTROYED);
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryAddBtmParamsToSharePackage show ");
            sb2.append(str);
            sb2.append(" dialog");
            sb2.append(dialog);
            IMLog.i(StringBuilderCache.release(sb2));
            BtmDialogUtils.INSTANCE.show(dialog);
            BtmSDK btmSDK2 = BtmSDK.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(btm);
            sb3.append(".c0.d0");
            String strRelease = StringBuilderCache.release(sb3);
            PageFinder pageFinderVia = PageFinder.via(dialog);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK2.createReportParams(strRelease, pageFinderVia);
            if (mapCreateReportParams != null) {
                for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("tryAddBtmParamsToSharePackage btmParams ");
                    sb4.append(entry.getKey());
                    sb4.append(" dialog$");
                    sb4.append(entry.getValue());
                    IMLog.LIZ(StringBuilderCache.release(sb4));
                }
            }
            if (sharePackage == null) {
                return;
            }
            try {
                Bundle extras = sharePackage.getExtras();
                Object obj = mapCreateReportParams.get("btm");
                String str4 = null;
                if (obj instanceof String) {
                    str2 = (String) obj;
                } else {
                    str2 = null;
                }
                extras.putString("btm", str2);
                Bundle extras2 = sharePackage.getExtras();
                Object obj2 = mapCreateReportParams.get("btm_pre");
                if (obj2 instanceof String) {
                    str3 = (String) obj2;
                } else {
                    str3 = null;
                }
                extras2.putString("btm_pre", str3);
                Bundle extras3 = sharePackage.getExtras();
                Object obj3 = mapCreateReportParams.get("btm_ppre");
                if (obj3 instanceof String) {
                    str4 = (String) obj3;
                }
                extras3.putString("btm_ppre", str4);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.h.ims44", "trabtmptshpac", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                return;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("tryAddBtmParamsToSharePackage register ");
        sb5.append(str);
        sb5.append(" dialog");
        sb5.append(dialog);
        IMLog.i(StringBuilderCache.release(sb5));
        BtmDialogUtils.INSTANCE.registerPage(dialog, btm);
    }
}
