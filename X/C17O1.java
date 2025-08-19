package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.revenue.room.RevLiveMode;
import com.bytedance.android.livesdk.revenue.room.RevRoomPermission;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.17O1, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17O1 extends InterfaceC926170a6G {
    InterfaceC21063117Ny Co0();

    String JL0(DataCenter dataCenter);

    void KO0();

    Bundle Q91(IRoom iRoom);

    boolean Qy(FragmentActivity fragmentActivity);

    <T> void Rq(long j, Class<T> cls, Function0<Unit> function0, Function2<? super Long, ? super String, Unit> function2, Function3<? super T, ? super BackendGeneratedData, ? super BackendItem, Unit> function3, Function3<? super List<? extends T>, ? super BackendGeneratedData, ? super BackendItem, Unit> function32, CompositeDisposable compositeDisposable);

    boolean S10();

    void Sb(FragmentActivity fragmentActivity, String str);

    @Deprecated(message = "迁移后的代码请使用宿主服务的IRevRoomService.roomContext或平台层基建的IRoomDataService，这两个都是房间级的，不需要find")
    C17G4 Sn0();

    boolean Ze0();

    String ab();

    C1485740oen eA();

    int getLocationPermissionParam();

    IRoom getRoom();

    String getVrMachineLogStr(DataCenter dataCenter);

    InterfaceC1790606t3 hF(DataCenter dataCenter);

    C17NH iQ(RevLiveMode revLiveMode);

    boolean isLocalTest();

    boolean kT();

    File pM0(Context context);

    boolean vS0(RevRoomPermission revRoomPermission);

    long vz0();

    InterfaceC1485770oeq zK();
}
