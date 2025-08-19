package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.shopping.feed.cardlist.contentcard.container.ContentCardInflowFragment;
import com.bytedance.android.shopping.feed.cardlist.contentcard.model.ContentCardInflowInitParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DMG, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DMG implements InterfaceC8312036l {
    public final FragmentManager LIZ;
    public final WeakReference<Fragment> LIZIZ;
    public final C0DMH LIZJ;

    @Override // X.InterfaceC8312036l
    public final void destroy() {
        ECLiveHybridUtil.unregisterJsEventSubscriber("ug_card_inflow_data_ready", this.LIZJ);
    }

    @Override // X.InterfaceC8312036l
    public final void start() {
        ECLiveHybridUtil.LJII("ug_card_inflow_data_ready", this.LIZJ);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0DMH] */
    public C0DMG(Fragment previousFragment, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(previousFragment, "previousFragment");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.LIZ = fragmentManager;
        this.LIZIZ = new WeakReference<>(previousFragment);
        this.LIZJ = new IECJsEventSubscriber() { // from class: X.0DMH
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ContentCardInflow");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive js event: ");
                sb.append(params);
                eCLoggerTag.i(StringBuilderCache.release(sb));
                this.LIZ.getClass();
                try {
                    ContentCardInflowInitParams contentCardInflowInitParams = (ContentCardInflowInitParams) GsonUtil.LIZ().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), ContentCardInflowInitParams.class);
                    if (contentCardInflowInitParams != null) {
                        ContentCardInflowFragment contentCardInflowFragment = new ContentCardInflowFragment();
                        C0DMG c0dmg = this.LIZ;
                        contentCardInflowFragment.setInitParams$ec_biz_inner_flow_impl_release(contentCardInflowInitParams);
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        String strLIZLLL = contentCardInflowInitParams.LIZLLL();
                        if (strLIZLLL == null) {
                            strLIZLLL = "";
                        }
                        PageFinder pageFinderVia = PageFinder.via(c0dmg.LIZIZ.get());
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        contentCardInflowFragment.setSourceBtmToken$ec_biz_inner_flow_impl_release(btmSDK.createJumpSourceBtmToken(strLIZLLL, pageFinderVia, null));
                        C0DMG c0dmg2 = this.LIZ;
                        FragmentManager fragmentManager2 = c0dmg2.LIZ;
                        c0dmg2.getClass();
                        try {
                            if (fragmentManager2 == null) {
                                ECLogService.INSTANCE.tag("ContentCardInflow").i("fragmentManager is null");
                                return;
                            }
                            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager2.beginTransaction();
                            fragmentTransactionBeginTransaction.remove(contentCardInflowFragment);
                            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                            FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager2.beginTransaction();
                            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "beginTransaction(...)");
                            fragmentTransactionBeginTransaction2.commit();
                            contentCardInflowFragment.show(fragmentManager2, contentCardInflowFragment.getClass().getName());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.cardlist.contentcard.con.ContentCardInflowCreator", "sfr", "java/lang/Exception", ProfileManager.VERSION);
                            ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ContentCardInflow");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("showFragment error: ");
                            sb2.append(e.getMessage());
                            ILogger.DefaultImpls.e$default(eCLoggerTag2, StringBuilderCache.release(sb2), null, 2, null);
                            EnsureManager.ensureNotReachHere();
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.sh.f.cardlist.contentcard.con.ContentCardInflowCreator", "parseInitParams", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere();
                    ECLogService.ECLogger eCLoggerTag3 = ECLogService.INSTANCE.tag("ContentCardInflow");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("parseInitParams error: ");
                    sb3.append(e2.getMessage());
                    ILogger.DefaultImpls.e$default(eCLoggerTag3, StringBuilderCache.release(sb3), null, 2, null);
                }
            }
        };
    }
}
