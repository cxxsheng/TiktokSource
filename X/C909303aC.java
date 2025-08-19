package X;

import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.NearbyGeckoPreloadOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.task.TriggerAction;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.03aC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C909303aC {
    public static void LIZ() {
        List<BcmRawChain.Item> list;
        BcmRawChain.Item item;
        String btm;
        try {
            C989950bl8.LIZLLL.getClass();
            if (!C989950bl8.LJ && ((Boolean) NearbyGeckoPreloadOptExperiment.LIZIZ.getValue()).booleanValue()) {
                BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder((PageFinder) null, 20, false);
                if (bcmChainByFinder != null && (list = bcmChainByFinder.getList()) != null && (item = (BcmRawChain.Item) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (btm = item.getBtm()) != null && StringsKt__StringsKt.contains$default((CharSequence) btm, (CharSequence) "a2552", false, 2, (Object) null)) {
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.03aD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C989950bl8.LIZLLL.getClass();
                            C989950bl8.LJIIIZ(TriggerAction.INPAGE);
                        }
                    });
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.com.pre1.NearbyC2GeckoPreloadServiceForSaas$Companion", "dopre", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
