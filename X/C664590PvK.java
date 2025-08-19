package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongMicSeatView;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664590PvK {
    public RequestSongMicSeatView LIZ;

    public final void LIZ(Context context, MicSeatScene scene, int i, boolean z, PositionNameTv positionNameTv, InterfaceC664060PuT interfaceC664060PuT) throws Throwable {
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        RequestSongMicSeatView requestSongMicSeatView = new RequestSongMicSeatView(context, null, true, 6);
        this.LIZ = requestSongMicSeatView;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        RequestSongMicSeatView.LJ(requestSongMicSeatView, context, scene, positionNameTv, null, z, true, true, z2, false, interfaceC664060PuT, 264);
    }
}
