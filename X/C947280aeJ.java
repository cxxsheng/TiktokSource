package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.relax.relaxframework.TapEvent;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aeJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947280aeJ {
    public final Function0<LiveEndInfo> LIZ;
    public final C947180ae9 LIZIZ;
    public final InterfaceC947210aeC LIZJ;
    public final InterfaceC947260aeH LIZLLL;
    public final InterfaceC947270aeI LJ;
    public final Function0<? extends ArrayList<String>> LJFF;
    public final Context LJI;
    public Function1<? super TapEvent, Unit> LJII;

    public C947280aeJ(Function0 liveEndInfo, C947180ae9 c947180ae9, InterfaceC947210aeC liveBaseInfo, InterfaceC947260aeH endLiveService, InterfaceC947270aeI liveBaseService, Function0 hideViews, Context context) {
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        Intrinsics.checkNotNullParameter(liveBaseInfo, "liveBaseInfo");
        Intrinsics.checkNotNullParameter(endLiveService, "endLiveService");
        Intrinsics.checkNotNullParameter(liveBaseService, "liveBaseService");
        Intrinsics.checkNotNullParameter(hideViews, "hideViews");
        this.LIZ = liveEndInfo;
        this.LIZIZ = c947180ae9;
        this.LIZJ = liveBaseInfo;
        this.LIZLLL = endLiveService;
        this.LJ = liveBaseService;
        this.LJFF = hideViews;
        this.LJI = context;
        this.LJII = null;
    }
}
