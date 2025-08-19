package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947290aeK {
    public final Function0<? extends User> LIZ;
    public final Function0<? extends ArrayList<String>> LIZIZ;
    public final Function0<LiveEndInfo> LIZJ;
    public final InterfaceC947210aeC LIZLLL;
    public final InterfaceC947430aeY LJ;
    public final C947180ae9 LJFF;
    public final InterfaceC947270aeI LJI;
    public final InterfaceC947260aeH LJII;
    public final Context LJIIIIZZ;

    public C947290aeK(Function0<? extends User> owner, Function0<? extends ArrayList<String>> hideViews, Function0<LiveEndInfo> liveEndInfo, InterfaceC947210aeC liveBaseInfo, InterfaceC947430aeY endLiveInfo, C947180ae9 c947180ae9, InterfaceC947270aeI liveBaseService, InterfaceC947260aeH endLiveService, Context context) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(hideViews, "hideViews");
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        Intrinsics.checkNotNullParameter(liveBaseInfo, "liveBaseInfo");
        Intrinsics.checkNotNullParameter(endLiveInfo, "endLiveInfo");
        Intrinsics.checkNotNullParameter(liveBaseService, "liveBaseService");
        Intrinsics.checkNotNullParameter(endLiveService, "endLiveService");
        this.LIZ = owner;
        this.LIZIZ = hideViews;
        this.LIZJ = liveEndInfo;
        this.LIZLLL = liveBaseInfo;
        this.LJ = endLiveInfo;
        this.LJFF = c947180ae9;
        this.LJI = liveBaseService;
        this.LJII = endLiveService;
        this.LJIIIIZZ = context;
    }
}
