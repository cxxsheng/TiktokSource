package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.livesdk.vscore_impl.VSServiceImpl")
/* renamed from: X.078o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC18559078o extends IService {
    IPaidLivePresenter createPaidLivePresenter();

    ViewModel createPaidLiveTicketSaleManager(C07OB c07ob, DataCenter dataCenter);

    InterfaceC919910ZwA createStyleMonitor(DataCenter dataCenter);

    InterfaceC1609006Bp descriptorProvider();

    InterfaceC1128704Mw getMatchTitleImageLoader();

    boolean isNeedSendShow(String str, String str2);

    C07P7 paidLiveUtils();

    C077M toolbarBehaviorProvider();
}
