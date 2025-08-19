package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.revenue.room.RevPadOrientation;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import java.util.List;

/* renamed from: X.0sjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1642330sjM extends InterfaceC1458510nws, InterfaceC1147730frc, InterfaceC1636450sZs {
    long G2();

    boolean LJI();

    long LJJIJ();

    boolean LJJJJZI();

    InterfaceC671010QDo LLIIZ();

    boolean N5();

    boolean Nu0();

    @Override // X.InterfaceC1636450sZs
    Observable<IBaseUser> Oh();

    String Ph0();

    Observable<Boolean> Pq0();

    long Si();

    long ae();

    InterfaceC1643940slx getActivityRoomSkinInfo();

    DataCenter getDataCenter();

    long getForbiddenBeforeEnd();

    C17NH getLiveMode();

    String getLogPb();

    IRoom getRoom();

    List<IToolbarComponentData> getToolbarDataList();

    IBaseUser getUser();

    /* renamed from: if, reason: not valid java name */
    Observable<InterfaceC671020QDp> mo20if();

    @Override // X.InterfaceC1636450sZs
    boolean isAnchor();

    boolean isGameRoom();

    boolean isLiveTypeSandbox();

    RevPadOrientation k5();

    long la();

    boolean ys();
}
