package X;

import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aeW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947410aeW {
    public final Function0<LiveEndInfo> LIZ;
    public final Function0<? extends ArrayList<String>> LIZIZ;

    public C947410aeW(Function0 liveEndInfo, Function0 hideViews) {
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        Intrinsics.checkNotNullParameter(hideViews, "hideViews");
        this.LIZ = liveEndInfo;
        this.LIZIZ = hideViews;
    }
}
