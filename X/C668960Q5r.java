package X;

import android.view.ViewGroup;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668960Q5r implements InterfaceC654510Pf4 {
    public final IKtvComponentFeedView LIZ;

    @Override // X.InterfaceC654510Pf4
    public final void LJIIJJI() {
        this.LIZ.LJIIJJI();
    }

    @Override // X.InterfaceC654510Pf4
    public final HashMap<String, Object> getKtvEnterRoomExtraParam() {
        return this.LIZ.getKtvEnterRoomExtraParam();
    }

    @Override // X.InterfaceC654510Pf4
    public final Object getKtvSeiModelObject() {
        return this.LIZ.getKtvSeiModelObject();
    }

    @Override // X.InterfaceC654510Pf4
    public final void reset() {
        this.LIZ.reset();
    }

    @Override // X.InterfaceC654510Pf4
    public final void LJIILJJIL(String str) {
        this.LIZ.LJIILJJIL(str);
    }

    public C668960Q5r(IKtvComponentFeedView original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }

    @Override // X.InterfaceC654510Pf4
    public final void LIZ(C0CKK videoSei) {
        Intrinsics.checkNotNullParameter(videoSei, "videoSei");
        this.LIZ.onKtvVideoStateChange((VideoStateSeiData) videoSei);
    }

    @Override // X.InterfaceC654510Pf4
    public final void LJJII(ViewGroup.LayoutParams layoutParam) {
        Intrinsics.checkNotNullParameter(layoutParam, "layoutParam");
        this.LIZ.LJJII(layoutParam);
    }

    @Override // X.InterfaceC654510Pf4
    public final void setLivePlayerView(Object obj) {
        IRenderView iRenderView;
        IKtvComponentFeedView iKtvComponentFeedView = this.LIZ;
        if (obj instanceof IRenderView) {
            iRenderView = (IRenderView) obj;
        } else {
            iRenderView = null;
        }
        iKtvComponentFeedView.setLivePlayerView(iRenderView);
    }

    @Override // X.InterfaceC654510Pf4
    public final void updateRoom(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ.updateRoom(room);
    }

    @Override // X.InterfaceC654510Pf4
    public final void LJJLJ(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParam) {
        Intrinsics.checkNotNullParameter(layoutParam, "layoutParam");
        this.LIZ.LJJLJ(viewGroup, layoutParam);
    }
}
