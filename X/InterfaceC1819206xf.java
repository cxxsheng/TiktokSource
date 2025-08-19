package X;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayPresenter;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.widget.replay.PaidReplayPlayerTipServiceWidget;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.replay.PaidReplayCallback;
import com.bytedance.android.livesdkapi.replay.paid.ReplayUpdatePaidData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.videoshop.context.VideoContext;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.06xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1819206xf {
    IPaidScope LIZ(long j, int i, FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, DataCenter dataCenter, VideoContext videoContext, Function0 function0, ReplayPaidInfo replayPaidInfo, Function0 function02, PaidSceneViewEntry paidSceneViewEntry);

    void LIZIZ(InterfaceC1530005s7 interfaceC1530005s7, PaidSceneViewEntry paidSceneViewEntry);

    void LIZJ(DataCenter dataCenter, Function0 function0);

    void LIZLLL(long j, int i, PaidSceneViewEntry paidSceneViewEntry);

    PaidSceneEnum LJFF(Episode episode);

    String LJII(DataCenter dataCenter);

    MutableLiveData<ReplayUpdatePaidData> LJIIIIZZ(DataCenter dataCenter);

    boolean LJIIIZ(DataCenter dataCenter, PaidSceneEnum paidSceneEnum, List<? extends PaidSceneEnum> list);

    C1876307Gk LJIIJ();

    Map<String, String> LJIIJJI(DataCenter dataCenter, PaidSceneEnum paidSceneEnum);

    void LJIILIIL(IPaidScope iPaidScope, PaidSceneViewEntry paidSceneViewEntry, boolean z);

    PaidReplayPlayerTipServiceWidget LJIILJJIL();

    boolean LJIILL(long j, int i, PaidSceneViewEntry paidSceneViewEntry);

    void LJIILLIIL(DataCenter dataCenter, LifecycleOwner lifecycleOwner, PaidReplayCallback paidReplayCallback);

    C07PJ LJIIZILJ(ViewGroup viewGroup, Episode episode);

    boolean LJIJ(DataCenter dataCenter, PaidInteractEntry paidInteractEntry);

    boolean LJIJI(DataCenter dataCenter);

    void LJIJJ(InterfaceC1530005s7 interfaceC1530005s7, Function0<Unit> function0);

    void LJIL(long j, String str, boolean z, RoomError roomError, EndReason endReason);

    Map<String, String> LJJ(DataCenter dataCenter, Episode episode);

    void LJJI(InterfaceC1530005s7 interfaceC1530005s7, ViewGroup viewGroup, PaidReplayPresenter paidReplayPresenter, Map map);

    void LJJIFFI(DataCenter dataCenter, PaidSceneEnum paidSceneEnum, Map map, Episode episode);

    boolean LJJII(DataCenter dataCenter, Boolean bool);

    boolean LJJIIJ(DataCenter dataCenter, PaidSceneEnum paidSceneEnum);

    void LJJIIJZLJL(long j, EnterExtra enterExtra);
}
