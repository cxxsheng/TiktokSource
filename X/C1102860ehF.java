package X;

import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.coin.incentive.x.UGColdStartApiManager;
import com.ss.android.ugc.campaign.coin.manager.Server;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ehF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102860ehF {
    public final void LIZ(String str, Function1 onSuccess, Function1 onFailed, final boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && !interfaceC1106530enA.isLogin()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            CampaignLogger.INSTANCE.w("ShareTaskConnector", "getShareTask: not login");
            return;
        }
        try {
        } catch (Exception e) {
            e = e;
        }
        try {
            ALambdaS248S0300000_25 aLambdaS248S0300000_25 = new ALambdaS248S0300000_25(this, (C1102860ehF) onSuccess, (Function1<? super CoinReplaceTaskData, Unit>) onFailed, (Function1<? super Exception, Unit>) 19);
            if (z) {
                UGColdStartApiManager uGColdStartApiManager = UGColdStartApiManager.LIZ;
                ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(aLambdaS248S0300000_25, (Function1<? super RemoteViews, Unit>) 265);
                uGColdStartApiManager.getClass();
                UGColdStartApiManager.LIZ(aLambdaS909S0100000_25);
                return;
            }
            String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.campaign.coin.task.share.ShareTaskConnector$getShareTask$requestTag$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return !z ? 1 : 0;
                }
            }).second;
            Server.CoinApi coinApi = Server.LIZ;
            Intrinsics.checkNotNull(str2);
            aLambdaS248S0300000_25.invoke(coinApi.getShareTask(str2, null, str, null, 0, 0, null, null, null, null).get());
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.sha.sha49", "gshta", "java/lang/Exception", ProfileManager.VERSION);
            onFailed.invoke(e);
            CampaignLogger.INSTANCE.e("ShareTaskConnector", "getShareTask: throw = " + e);
        }
    }
}
