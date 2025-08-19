package X;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.room.apm.ILiveRoomAPMTraceMonitor;
import com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor;
import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.enterroom.IUpdateLastEnterRoomTimeTask;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.room.utils.RoomEnterInfoExtKt;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSession;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.room.EnterRoomInfo;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.room.core.IRoomLogService;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZVj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC904960ZVj implements IRoomSession {
    public final Context LIZ;
    public Bundle LIZIZ;
    public final IRoomLogService LIZJ;
    public LiveRoomState LIZLLL;
    public final LiveZygoteEventHub LJ;
    public RoomEnterInfo LJFF;
    public DataCenter LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final boolean LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public String LJIILJJIL;
    public boolean LJIILL;
    public LiveMode LJIILLIIL;
    public IEnterRoomController LJIIZILJ;
    public IEnterRoomController LJIJ;
    public AbstractC919550Zva LJIJI;
    public AbstractC919550Zva LJIJJ;
    public boolean LJIJJLI;
    public String LJIL;
    public String LJJ;
    public BaseRoomFetcher LJJI;
    public BaseRoomFetcher LJJIFFI;
    public BaseRoomFetcher LJJII;
    public BaseRoomFetcher LJJIII;
    public BaseRoomFetcher LJJIIJ;
    public C078C LJJIIJZLJL;
    public C1118904Jc LJJIIZ;
    public String LJJIIZI;
    public boolean LJJIJ;
    public IAutoPageChangeManager LJJIJIIJI;
    public final String LJJIJIIJIL;
    public Dialog LJJIJIL;
    public Function0<? extends Fragment> LJJIJL;
    public final MutableLiveData<Room> LJJIJLIJ;
    public String LJJIL;
    public IRoomEnterExtensionMonitor LJJIZ;
    public ILiveRoomAPMTraceMonitor LJJJ;
    public boolean LJJJI;
    public IEnterRoomController.EnterListener LJJJIL;
    public boolean LJJJJ;
    public LiveRequest LJJJJI;
    public int LJJJJIZL;
    public int LJJJJJ;
    public boolean LJJJJJL;
    public String LJJJJL;
    public JSONObject LJJJJLI;
    public boolean LJJJJLL;
    public StreamUrl LJJJJZ;
    public boolean LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public boolean LJJL;
    public boolean LJJLI;
    public boolean LJJLIIIIJ;
    public boolean LJJLIIIJ;
    public boolean LJJLIIIJILLIZJL;
    public boolean LJJLIIIJJI;
    public boolean LJJLIIIJJIZ;
    public boolean LJJLIIIJL;
    public boolean LJJLIIIJLJLI;
    public boolean LJJLIIIJLLLLLLLZ;
    public final boolean LJJLIIJ;
    public boolean LJJLIL;
    public String LJJLJ;
    public boolean LJJLJLI;
    public boolean LJJLL;
    public Room LJJZ;

    public abstract boolean LIZ();

    public abstract LifecycleOwner LJ();

    public abstract String LJFF();

    public abstract Room LJI();

    public abstract int LJII();

    public abstract void LJIIIIZZ();

    public abstract void LJIIIZ(RoomError roomError);

    public void LJIIJ(BackendGeneratedData result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    public void LJIIL() {
        this.LJJLIIIJLLLLLLLZ = false;
    }

    public abstract void LJIILJJIL(Room room);

    public abstract void LJIILL(EndReason endReason);

    public abstract void LJIILLIIL(int i);

    public void LJIIZILJ(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public void LJIJ(Function0<? extends IUpdateLastEnterRoomTimeTask> task) {
        Intrinsics.checkNotNullParameter(task, "task");
    }

    public void LJIJI() {
    }

    public LiveRoomState LIZIZ() {
        return this.LIZLLL;
    }

    public boolean LIZLLL() {
        return this.LJJLIIIJLLLLLLLZ;
    }

    public final EnterRoomInfo LIZJ() {
        EnterRoomInfo enterRoomInfo = new EnterRoomInfo();
        String strMakeEnterRoomSource = RoomEnterInfoExtKt.makeEnterRoomSource(this.LJFF);
        Intrinsics.checkNotNullParameter(strMakeEnterRoomSource, "<set-?>");
        enterRoomInfo.LIZ = strMakeEnterRoomSource;
        String enterType = this.LJFF.getEnterType();
        Intrinsics.checkNotNullExpressionValue(enterType, "<get-enterType>(...)");
        enterRoomInfo.LIZIZ = enterType;
        String linkerMap = this.LJFF.getLinkerMap();
        String str = "";
        if (linkerMap == null) {
            linkerMap = "";
        }
        enterRoomInfo.LIZJ = linkerMap;
        String enterMerge = this.LJFF.getEnterMerge();
        if (enterMerge == null) {
            enterMerge = "";
        }
        enterRoomInfo.LIZLLL = enterMerge;
        String enterMethod = this.LJFF.getEnterMethod();
        if (enterMethod == null) {
            enterMethod = "";
        }
        enterRoomInfo.LJ = enterMethod;
        String enterType2 = this.LJFF.getEnterType();
        if (enterType2 != null) {
            str = enterType2;
        }
        enterRoomInfo.LJFF = str;
        enterRoomInfo.LJI = this.LJFF.getUiLayout();
        return enterRoomInfo;
    }

    public void LJIIJJI(LiveRoomState liveRoomState) {
        Intrinsics.checkNotNullParameter(liveRoomState, "<set-?>");
        this.LIZLLL = liveRoomState;
    }

    public final void LJIILIIL(Room room) {
        boolean zBooleanValue;
        Boolean boolIsCustomizeAudioRoom;
        this.LJJZ = room;
        if (room != null) {
            LiveMode streamType = room.getStreamType();
            Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
            this.LJIILLIIL = streamType;
            IRoomBasisData basisRoomData = room.getBasisRoomData();
            if (basisRoomData != null && (boolIsCustomizeAudioRoom = basisRoomData.isCustomizeAudioRoom()) != null) {
                zBooleanValue = boolIsCustomizeAudioRoom.booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.LJIILL = zBooleanValue;
        }
    }

    public AbstractC904960ZVj(Context context, Bundle extra, C1135004Ph roomLog) {
        String pullStreamData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(roomLog, "roomLog");
        this.LIZ = context;
        this.LIZIZ = extra;
        this.LIZJ = roomLog;
        this.LIZLLL = LiveRoomState.IDLE;
        this.LJ = new LiveZygoteEventHub();
        this.LJFF = new RoomEnterInfo(this.LIZIZ);
        Bundle bundle = this.LIZIZ;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        this.LJIIJJI = bundle.getBoolean("paid_share_stream_url_invalid", false);
        this.LJIILJJIL = "0";
        this.LJIILLIIL = LiveMode.VIDEO;
        this.LJIL = "";
        this.LJJ = "";
        this.LJJIIZI = "";
        this.LJJIJIIJIL = "";
        this.LJJIJL = AFLambdaS320S0000000_22.get$arr$(578);
        this.LJJIJLIJ = new MutableLiveData<>();
        this.LJJJJL = LiveBundleOptUtils.getStringBinderData(this.LIZIZ, "live.intent.extra.PULL_SHARE_URL");
        this.LJJJLIIL = this.LIZIZ.getString("live.intent.extra.PULL_STREAM_URL");
        this.LJJJLL = "";
        this.LJJJLZIJ = (this.LJFF.getVsLogExtra().LIZ > 0 || (pullStreamData = RoomBundleUtilsKt.getPullStreamData(this.LIZIZ)) == null) ? "" : pullStreamData;
        this.LJJJZ = "origin";
        this.LJJLIIIJLLLLLLLZ = this.LIZIZ.getBoolean("enter_preview_smooth", false);
        this.LJJLIIJ = this.LIZIZ.getBoolean("live_req_force_smooth_leave", false);
        this.LJJLJ = "";
    }
}
