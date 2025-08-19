package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheData;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfFmpOptV3;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;

/* renamed from: X.0bWB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC980680bWB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NearbyHalfDialogManager a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ NearbyHalfScreenStruct d;

    public RunnableC980680bWB(NearbyHalfDialogManager nearbyHalfDialogManager, String str, String str2, NearbyHalfScreenStruct nearbyHalfScreenStruct) {
        this.a = nearbyHalfDialogManager;
        this.b = str;
        this.c = str2;
        this.d = nearbyHalfScreenStruct;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        NearbyDiamondVM nearbyDiamondVM;
        MutableLiveData<Object> mutableLiveData;
        MutableLiveData<Object> mutableLiveData2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C972830bJW<DiamondPropsCacheManager> c972830bJW = DiamondPropsCacheManager.LJFF;
        DiamondPropsCacheManager diamondPropsCacheManagerLIZ = C980630bW6.LIZ(this.a.c);
        if (diamondPropsCacheManagerLIZ != null) {
            String str = this.b;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = this.c;
            if (str3 != null) {
                str2 = str3;
            }
            Pair<DiamondPropsCacheData, Boolean> pairLIZLLL = diamondPropsCacheManagerLIZ.LIZLLL(str, str2, this.a.a.isFull());
            if (pairLIZLLL != null) {
                NearbyHalfScreenStruct nearbyHalfScreenStruct = this.d;
                NearbyHalfDialogManager nearbyHalfDialogManager = this.a;
                String str4 = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getTriggerTask: ");
                if (pairLIZLLL.getFirst() != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append("  ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                StringBuilderCache.release(sb);
                nearbyHalfScreenStruct.setPreParse(pairLIZLLL.getSecond().booleanValue());
                if (pairLIZLLL.getFirst() != null) {
                    if (nearbyHalfScreenStruct.getDataFrom() == 0 || nearbyHalfScreenStruct.getDataFrom() == 1) {
                        nearbyHalfScreenStruct.setDataFrom(4);
                    }
                    NearbyDiamondVM nearbyDiamondVM2 = nearbyHalfDialogManager.i;
                    if (nearbyDiamondVM2 != null && (mutableLiveData2 = nearbyDiamondVM2.y) != null) {
                        C635702Tg.LIZ(mutableLiveData2, pairLIZLLL.getFirst());
                        return;
                    }
                    return;
                }
                if (!((Boolean) NearbyHalfFmpOptV3.LIZ.getValue()).booleanValue() || str4 == null || (nearbyDiamondVM = nearbyHalfDialogManager.i) == null || (mutableLiveData = nearbyDiamondVM.y) == null) {
                    return;
                }
                C635702Tg.LIZ(mutableLiveData, str4);
            }
        }
    }
}
