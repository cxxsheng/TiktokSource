package X;

import com.bytedance.android.live.profit.privilege.model.danmu.DanmakuTabList;
import com.bytedance.android.live.profit.privilege.model.danmu.PrivilegeBarrageResponse;
import com.bytedance.android.live.profit.privilege.model.danmu.SendPrivilegeBarrageArgs;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTouchData;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionData;
import io.reactivex.Single;

/* renamed from: X.0sYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1635730sYi extends InterfaceC1458510nws {
    InterfaceC1162204Zt<Boolean> CZ0();

    InterfaceC1162204Zt<? extends TouchPositionData> GO0();

    void Rk1(long j, String str, String str2, String str3);

    InterfaceC1162204Zt<Long> WL0();

    void Wa1(Long l);

    void Z3();

    void io();

    InterfaceC1162204Zt<? extends DanmakuTabList> iu();

    InterfaceC1162204Zt<? extends GiftPanelTouchData> kL0();

    void lU();

    void nx();

    Single<PrivilegeBarrageResponse> rs(SendPrivilegeBarrageArgs sendPrivilegeBarrageArgs);

    InterfaceC1162204Zt<? extends PayGrade> x10();

    void ya0();
}
