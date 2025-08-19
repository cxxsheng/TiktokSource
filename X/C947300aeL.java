package X;

import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947300aeL {
    public final Function0<LiveEndInfo> LIZ;
    public final C947180ae9 LIZIZ;
    public final InterfaceC947430aeY LIZJ;
    public final Function0<? extends ArrayList<String>> LIZLLL;

    public C947300aeL(Function0<LiveEndInfo> liveEndInfo, C947180ae9 c947180ae9, InterfaceC947430aeY endLiveInfo, Function0<? extends ArrayList<String>> hideViews) {
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        Intrinsics.checkNotNullParameter(endLiveInfo, "endLiveInfo");
        Intrinsics.checkNotNullParameter(hideViews, "hideViews");
        this.LIZ = liveEndInfo;
        this.LIZIZ = c947180ae9;
        this.LIZJ = endLiveInfo;
        this.LIZLLL = hideViews;
    }
}
