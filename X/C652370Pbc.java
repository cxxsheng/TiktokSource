package X;

import com.bytedance.android.live.ktv.common.music.control.BaseMusicControlNode;
import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ModeType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pbc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C652370Pbc extends BaseMusicControlNode {
    public final boolean LJFF;
    public final IMusicControlNode.OperationType LJI;
    public final IRoom LJII;

    public void LJ() {
        throw null;
    }

    @Override // com.bytedance.android.live.ktv.common.music.control.BaseMusicControlNode
    public final void LIZJ() {
        LJ();
    }

    @Override // com.bytedance.android.live.ktv.common.music.control.IMusicControlNode
    public final IMusicControlNode.OperationType getType() {
        return this.LJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C652370Pbc(MusicPanel musicPanel, boolean z, ModeType modeType) {
        IRoom value;
        super(musicPanel, modeType);
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(modeType, "modeType");
        this.LJFF = z;
        this.LJI = IMusicControlNode.OperationType.PAUSE_MUSIC;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.LJII = value;
    }
}
