package X;

import Y.AConsumerS117S0100000_30;
import Y.AConsumerS47S0400000_30;
import android.app.Activity;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.wallet.platform.api.IWalletApi;
import io.reactivex.Observable;
import io.reactivex.subjects.SingleSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0msd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417440msd {
    public static SingleSubject LIZ(Activity activity, String str, List list) {
        List arrayList = list;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (arrayList.isEmpty()) {
            arrayList.add("bindPhone");
            arrayList.add("verify");
            arrayList.add("faceRecognize");
        }
        SingleSubject singleSubject = new SingleSubject();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("tag", str);
        Observable<C941030aUE<C1418590muU>> withdrawQualificationStatus = ((IWalletApi) ((InterfaceC1430390nDW) C1486680ogJ.LIZ(InterfaceC1430390nDW.class)).getService(IWalletApi.class)).getWithdrawQualificationStatus(map2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        withdrawQualificationStatus.compose(new C945080aal()).subscribe(new AConsumerS47S0400000_30(singleSubject, arrayList, map, activity, 0), new AConsumerS117S0100000_30(singleSubject, 2));
        return singleSubject;
    }
}
