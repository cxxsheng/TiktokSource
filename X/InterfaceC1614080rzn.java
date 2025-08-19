package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;

/* renamed from: X.0rzn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1614080rzn extends InterfaceC1458510nws {
    int Cp();

    InterfaceC1162204Zt<? extends C17XG> Jj();

    void KR(Context context, DataCenter dataCenter, ViewGroup viewGroup, View view, ViewGroup viewGroup2, ViewGroup viewGroup3, ViewGroup viewGroup4);

    View R();

    InterfaceC957220auL SD(FansClubEntranceParams fansClubEntranceParams);

    ViewGroup Sv();

    void VR();

    C17X2 Vw0(IBaseUser iBaseUser);

    void Zl0(Context context, DataCenter dataCenter, ViewGroup viewGroup, boolean z, boolean z2);

    ViewGroup bI0();

    ViewGroup cb0();

    InterfaceC1162204Zt<C21085117Wk> getParticipateIncentive();

    InterfaceC1162204Zt<? extends C17X2> getProfile();

    InterfaceC1162204Zt<? extends Integer> getScene();

    boolean isMember();

    Observable<AbstractC1635750sYk> km0();

    void ww0();
}
