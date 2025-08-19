package X;

import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582730Mma implements InterfaceC583320MnX {
    public final /* synthetic */ ECMallFragment LIZ;

    public final void LIZ() {
        Object obj;
        ECMallFeed.ReportAbility reportAbility;
        Map<String, Object> queryMap;
        Object obj2;
        Map<String, Object> queryMap2;
        ECMallFragment eCMallFragment = this.LIZ;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("eventName", "login_button_click");
        Pair[] pairArr2 = new Pair[3];
        IECNativeHomeHost iECNativeHomeHost = this.LIZ.V0;
        Object obj3 = "";
        if (iECNativeHomeHost == null || (queryMap2 = iECNativeHomeHost.getQueryMap()) == null || (obj = queryMap2.get("enter_from")) == null) {
            obj = "";
        }
        pairArr2[0] = TuplesKt.to("previous_page", obj);
        IECNativeHomeHost iECNativeHomeHost2 = this.LIZ.V0;
        if (iECNativeHomeHost2 != null && (queryMap = iECNativeHomeHost2.getQueryMap()) != null && (obj2 = queryMap.get("page_name")) != null) {
            obj3 = obj2;
        }
        pairArr2[1] = TuplesKt.to("page_name", obj3);
        pairArr2[2] = TuplesKt.to("button_type", "loginguide_button");
        pairArr[1] = TuplesKt.to("params", MapsKt__MapsKt.mapOf(pairArr2));
        Map<String, ? extends Object> map = MapsKt__MapsKt.mapOf(pairArr);
        ECMallFeed eCMallFeed = eCMallFragment.e;
        if (eCMallFeed != null && (reportAbility = eCMallFeed.LJJLIIIJILLIZJL) != null) {
            Intrinsics.checkNotNullParameter(map, "map");
            reportAbility.LJFF(map, null, null, false);
        }
    }

    public C582730Mma(ECMallFragment eCMallFragment) {
        this.LIZ = eCMallFragment;
    }
}
