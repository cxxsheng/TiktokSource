package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.room.report.ReportTracer;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07eW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1955307eW {
    public static C1955107eU LIZ(C07RW wrapper) {
        User user;
        Room room;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        ReportTracer.LIZIZ(ReportTracer.EventName.generate_report_params);
        ReportTracer.LIZ(wrapper.LIZLLL, wrapper.LJ, wrapper.LJFF, wrapper.LJI);
        IBaseUser iBaseUser = wrapper.LIZIZ;
        if (!(iBaseUser instanceof User) || (user = (User) iBaseUser) == null) {
            return null;
        }
        IRoom iRoom = wrapper.LIZJ;
        if (!(iRoom instanceof Room) || (room = (Room) iRoom) == null) {
            return null;
        }
        ReportConstant$BusinessSource reportConstant$BusinessSource = wrapper.LIZ;
        String str = wrapper.LIZLLL;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = wrapper.LJ;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = wrapper.LJFF;
        if (str4 != null) {
            str2 = str4;
        }
        return new C1955107eU(reportConstant$BusinessSource, user, room, str, str3, str2, wrapper.LJI, wrapper.LJII, Intrinsics.areEqual(user.getIdString(), room.getOwnerUserIdString()), wrapper.LJIIIIZZ, wrapper.LJIIIZ);
    }
}
