package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608530rqq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String spm, String info) {
        Intrinsics.checkNotNullParameter(spm, "spm");
        Intrinsics.checkNotNullParameter(info, "info");
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ(spm);
        spmLIZ.addArg("info", info);
        C928320a9j.LIZ(spmLIZ, "DiggWidget");
    }

    public static void LIZ(Room room, String triggerReason, boolean z, boolean z2, boolean z3) {
        Boolean boolValueOf;
        RoomAuthStatus roomAuthStatus;
        Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(triggerReason);
        sb.append(", Anchor:");
        sb.append(z);
        sb.append(", Portrait:");
        sb.append(z2);
        sb.append(", isLogin:");
        sb.append(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin());
        sb.append(", RoomEnable:");
        if (room != null && (roomAuthStatus = room.getRoomAuthStatus()) != null) {
            boolValueOf = Boolean.valueOf(roomAuthStatus.enableDigg);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", DiggHide:");
        sb.append(z3);
        LIZIZ("a100.a100.a175", StringBuilderCache.release(sb));
    }
}
