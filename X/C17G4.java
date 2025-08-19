package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.livesdk.revenue.room.RevPadOrientation;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.17G4, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17G4 {
    InterfaceC1162204Zt<Boolean> Fa();

    InterfaceC1162204Zt<Long> G2();

    InterfaceC1162204Zt<? extends Boolean> LJI();

    long LJJIJ();

    InterfaceC1162204Zt<? extends Boolean> LJJJJZI();

    boolean LLFZ();

    InterfaceC671010QDo LLIIZ();

    boolean LLJJIJIIJIL();

    float LLLFF();

    boolean N5();

    boolean NA();

    InterfaceC20946216rB NI();

    boolean Qv();

    IBaseUserBase SS();

    long Si();

    Observable<RevPadOrientation> U9();

    Pair<Integer, Map<String, String>> V80();

    boolean Xe1();

    long ae();

    void bZ0();

    Pair<C1627510sLS, Disposable> cO();

    String eZ();

    void fk1();

    InterfaceC1643940slx getActivityRoomSkinInfo();

    InterfaceC1162204Zt<Long> getCameraId();

    InterfaceC1162204Zt<Integer> getCleanMode();

    long getForbiddenBeforeEnd();

    InterfaceC1162704Zy<IRoom> getInteractionDataPrepared();

    C17NH getLiveMode();

    InterfaceC1702406ep<InterfaceC20946216rB> getLiveStream();

    String getLogPb();

    InterfaceC1162204Zt<IRoom> getRoom();

    List<IToolbarComponentData> getToolbarDataList();

    InterfaceC1162204Zt<IBaseUser> getUser();

    /* renamed from: if, reason: not valid java name */
    Observable<InterfaceC671020QDp> mo24if();

    InterfaceC1702306eo<Boolean> isAnchor();

    InterfaceC1162204Zt<Boolean> isCasting();

    boolean isLiveTypeSandbox();

    boolean isMediaRoom();

    InterfaceC1162704Zy<BackendGeneratedData> j50();

    Pair<Integer, Integer> jt();

    RevPadOrientation k5();

    long la();

    InterfaceC1162204Zt<Boolean> og1();

    Pair<Long, Long> q9();

    IRoomBase sF0();

    String uD0();

    boolean vh1();

    boolean w50();

    boolean x0();

    boolean x2();

    void xq0(Pair<? extends C1627510sLS, ? extends Disposable> pair);

    void yh1(Pair<Integer, ? extends Map<String, String>> pair);
}
