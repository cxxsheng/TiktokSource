package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aeT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947380aeT {
    public final InterfaceC947210aeC LIZ;
    public final Function0<LiveEndInfo> LIZIZ;
    public final Function0<? extends User> LIZJ;
    public final C947180ae9 LIZLLL;
    public final InterfaceC947260aeH LJ;
    public final Room LJFF;
    public final InterfaceC947270aeI LJI;
    public final Context LJII;

    public C947380aeT(InterfaceC947210aeC liveBaseInfo, Function0<LiveEndInfo> liveEndInfo, Function0<? extends User> owner, C947180ae9 c947180ae9, InterfaceC947260aeH interfaceC947260aeH, Room room, InterfaceC947270aeI interfaceC947270aeI, Context context) {
        Intrinsics.checkNotNullParameter(liveBaseInfo, "liveBaseInfo");
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = liveBaseInfo;
        this.LIZIZ = liveEndInfo;
        this.LIZJ = owner;
        this.LIZLLL = c947180ae9;
        this.LJ = interfaceC947260aeH;
        this.LJFF = room;
        this.LJI = interfaceC947270aeI;
        this.LJII = context;
    }
}
