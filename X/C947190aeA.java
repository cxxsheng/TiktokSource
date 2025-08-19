package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.end.salamander.host.RTSLiveEndLiveService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947190aeA {
    public final InterfaceC947210aeC LIZ;
    public final InterfaceC947430aeY LIZIZ;
    public final InterfaceC947270aeI LIZJ;
    public final InterfaceC947260aeH LIZLLL;
    public final String LJ;
    public final Context LJFF;

    public C947190aeA(C947110ae2 liveBaseInfo, C946810adY endLiveInfo, C946950adm liveBaseService, RTSLiveEndLiveService endLiveService, Context context) {
        Intrinsics.checkNotNullParameter(liveBaseInfo, "liveBaseInfo");
        Intrinsics.checkNotNullParameter(endLiveInfo, "endLiveInfo");
        Intrinsics.checkNotNullParameter(liveBaseService, "liveBaseService");
        Intrinsics.checkNotNullParameter(endLiveService, "endLiveService");
        this.LIZ = liveBaseInfo;
        this.LIZIZ = endLiveInfo;
        this.LIZJ = liveBaseService;
        this.LIZLLL = endLiveService;
        this.LJ = "";
        this.LJFF = context;
    }
}
