package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.scope.BroadcastInLiveInstanceScope;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0npF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1453780npF extends InterfaceC1453890npQ {
    void LIZIZ(AbstractC783390UhS abstractC783390UhS);

    void LJ(C1453160noF c1453160noF);

    C1453030no2 LJFF();

    void LJI(AbstractC783390UhS abstractC783390UhS);

    FragmentActivity getActivity();

    DataCenter getDataCenter();

    C0QJJ getInitData();

    BroadcastInLiveInstanceScope getScope();

    void setDataCenter(DataCenter dataCenter);

    void start();

    void stop(String str);
}
