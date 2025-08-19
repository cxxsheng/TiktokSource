package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.LiveBroadcastBaseClientCopy;
import com.bytedance.android.live.broadcast.api.BroadcastRoomApi;
import com.bytedance.android.live.broadcast.dialog.PosterGenerateDialog;
import com.bytedance.android.live.broadcast.perftools.BroadcastKevaHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445450nbo implements C07VH, InterfaceC1409230mfO {
    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1409230mfO
    public final InterfaceC18593079w getBroadcastBubbleManager() {
        return C1954007eJ.LIZ;
    }

    @Override // X.C0C79
    public final boolean isOpen() {
        return NewBroadcastSharedConfig.LIZ();
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.i("BroadcastGlobalScope", "GlobalBroadcastShared.onStart");
    }

    @Override // X.InterfaceC1409230mfO
    public final String getLiveCoreVersion() {
        String version = LiveCore.getVersion();
        Intrinsics.checkNotNullExpressionValue(version, "getVersion(...)");
        return version;
    }

    @Override // X.InterfaceC1409230mfO, X.C0C79
    public final void init() {
        ALogger.i("BroadcastGlobalScope", "GlobalBroadcastShared.init");
        C1479980oVV.LIZJ().LIZIZ();
    }

    @Override // X.InterfaceC1409230mfO
    public final boolean hasPoiPermission() {
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        if (!(currentUser instanceof User)) {
            return false;
        }
        User user = (User) currentUser;
        if (user.getPoiInfo() != null && user.getPoiInfo().isPoiPermission() && user.getSecret() != 1) {
            return true;
        }
        if (user.getPoiInfo() == null || !user.getPoiInfo().isFollowPermission() || user.getSecret() == 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1409230mfO
    public final void savePerfKeva(JSONObject jSONObject) {
        BroadcastKevaHelper.LIZLLL("performance_key", jSONObject);
    }

    @Override // X.InterfaceC1409230mfO
    public final Observable<Integer> updateBroadcastRoomHashTag(C1445430nbm params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy lazy = LiveBroadcastBaseClientCopy.LIZ;
        Observable map = ((BroadcastRoomApi) LiveBroadcastBaseClientCopy.LIZ(BroadcastRoomApi.class)).updateRoomHashTag(params.LIZ, params.LIZIZ, params.LIZJ, params.LIZLLL).map(new Function() { // from class: X.06u3
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                C1430760nE7 roomUpdateInfoResultResponse = (C1430760nE7) obj;
                Intrinsics.checkNotNullParameter(roomUpdateInfoResultResponse, "roomUpdateInfoResultResponse");
                return Integer.valueOf(roomUpdateInfoResultResponse.statusCode);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1409230mfO
    public final C1451910nmE LIZ(Fragment mFragment, Room room) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(room, "room");
        return new C1451910nmE(mFragment, room);
    }

    @Override // X.InterfaceC1409230mfO
    public final void openPosterGenerateDialog(Context context, C1410530mhU posterInfo) {
        Intrinsics.checkNotNullParameter(posterInfo, "posterInfo");
        PosterGenerateDialog.Companion.getClass();
        C1445590nc2.LIZ(context, posterInfo);
    }
}
