package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.list.entity.ECLynxCardPage;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NBV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NBV extends ECLynxCardHolder {
    public final ECWindowViewModel R;
    public boolean S;
    public Function3<? super Long, ? super Long, ? super Map<String, String>, Unit> T;

    public C0NBV() {
        throw null;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onPreCreateView(boolean z) {
        this.S = z;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        Integer itemType;
        long jLongValue;
        String str;
        Long drawEndSSR;
        Long drawEnd;
        ECWindowViewModel eCWindowViewModel = this.R;
        JSONObject resourceInfo = null;
        if (eCLynxCardPerfSession != null) {
            itemType = eCLynxCardPerfSession.getItemType();
        } else {
            itemType = null;
        }
        C595220NGb.LIZ(eCWindowViewModel, eCLynxCardPerfSession, String.valueOf(itemType), this.S);
        Function3<? super Long, ? super Long, ? super Map<String, String>, Unit> function3 = this.T;
        if (function3 != null) {
            long jLongValue2 = 0;
            if (eCLynxCardPerfSession != null && (drawEnd = eCLynxCardPerfSession.getDrawEnd()) != null) {
                jLongValue = drawEnd.longValue();
            } else {
                jLongValue = 0;
            }
            Long lValueOf = Long.valueOf(jLongValue);
            if (eCLynxCardPerfSession != null && (drawEndSSR = eCLynxCardPerfSession.getDrawEndSSR()) != null) {
                jLongValue2 = drawEndSSR.longValue();
            }
            Long lValueOf2 = Long.valueOf(jLongValue2);
            Pair[] pairArr = new Pair[3];
            if (eCLynxCardPerfSession != null) {
                resourceInfo = eCLynxCardPerfSession.getResourceInfo();
            }
            pairArr[0] = TuplesKt.to("resource_perf", ECHybridGsonUtilKt.toJSONString(resourceInfo));
            if (!this.S) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            pairArr[1] = TuplesKt.to("is_preload", str);
            pairArr[2] = TuplesKt.to("is_end_with_update", "0");
            function3.invoke(lValueOf, lValueOf2, MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        String url;
        Integer itemType;
        long jLongValue;
        String str;
        Long drawEndSSR;
        Long drawEnd;
        ECWindowViewModel eCWindowViewModel = this.R;
        JSONObject resourceInfo = null;
        if (eCLynxCardPerfSession != null) {
            url = eCLynxCardPerfSession.getUrl();
            itemType = eCLynxCardPerfSession.getItemType();
        } else {
            url = null;
            itemType = null;
        }
        C595220NGb.LIZIZ(eCWindowViewModel, eCLynxCardPerfSession, url, String.valueOf(itemType), this.S);
        Function3<? super Long, ? super Long, ? super Map<String, String>, Unit> function3 = this.T;
        if (function3 != null) {
            long jLongValue2 = 0;
            if (eCLynxCardPerfSession != null && (drawEnd = eCLynxCardPerfSession.getDrawEnd()) != null) {
                jLongValue = drawEnd.longValue();
            } else {
                jLongValue = 0;
            }
            Long lValueOf = Long.valueOf(jLongValue);
            if (eCLynxCardPerfSession != null && (drawEndSSR = eCLynxCardPerfSession.getDrawEndSSR()) != null) {
                jLongValue2 = drawEndSSR.longValue();
            }
            Long lValueOf2 = Long.valueOf(jLongValue2);
            Pair[] pairArr = new Pair[3];
            if (eCLynxCardPerfSession != null) {
                resourceInfo = eCLynxCardPerfSession.getResourceInfo();
            }
            pairArr[0] = TuplesKt.to("resource_perf", ECHybridGsonUtilKt.toJSONString(resourceInfo));
            if (this.S) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[1] = TuplesKt.to("is_preload", str);
            pairArr[2] = TuplesKt.to("is_end_with_update", ProfileManager.VERSION);
            function3.invoke(lValueOf, lValueOf2, MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0NBV(ECWindowViewModel windowViewModel, C346320Db9 viewGroup, String sceneID, Lifecycle lifecycle) {
        ECLynxCardPage.Default pageType = ECLynxCardPage.Default.INSTANCE;
        Map lynxConsumerMonitor = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(windowViewModel, "windowViewModel");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lynxConsumerMonitor, "lynxConsumerMonitor");
        super(viewGroup, sceneID, pageType, null, lifecycle, null, lynxConsumerMonitor, null, null, true);
        this.R = windowViewModel;
    }
}
