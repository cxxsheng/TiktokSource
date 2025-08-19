package X;

import android.content.Context;
import com.bytedance.android.live.ktv.common.music.control.BaseMusicControlNode;
import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ModeType;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PbZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C652340PbZ extends BaseMusicControlNode {
    public final IMusicControlNode.OperationType LJFF;
    public Context LJI;
    public String LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public final IRoom LJIIJ;

    public void LJFF(MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
    }

    public void LJIIIIZZ(MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
    }

    public void LJIIIZ(int i, MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
    }

    @Override // com.bytedance.android.live.ktv.common.music.control.IMusicControlNode
    public final IMusicControlNode.OperationType getType() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.live.ktv.common.music.control.BaseMusicControlNode
    public final void LIZJ() {
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.LJIIIZ) {
            LJFF(this.LIZ);
            return;
        }
        MusicPanel panel = this.LIZ;
        Intrinsics.checkNotNullParameter(panel, "panel");
        LJIIIIZZ(panel);
    }

    @Override // com.bytedance.android.live.ktv.common.music.control.BaseMusicControlNode, com.bytedance.android.live.ktv.common.music.control.IMusicControlNode
    public final void LIZIZ(InterfaceC652430Pbi callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C649390PSk.LJI(this.LIZ, "node_process");
        super.LIZIZ(callback);
    }

    public final void LJI(MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        panel.setState(1);
        LJIIIZ(2, panel);
        InterfaceC652430Pbi interfaceC652430Pbi = this.LJ;
        if (interfaceC652430Pbi != null) {
            IMusicControlNode.OperationType operationType = this.LJFF;
            if (this.LJII == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
            }
            interfaceC652430Pbi.LIZJ(new C652410Pbg(operationType, panel), this);
        }
    }

    public final void LJII(MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        panel.setState(4);
        panel.setLastStateModifyTime(System.currentTimeMillis());
        LJIIIZ(0, panel);
        InterfaceC652430Pbi interfaceC652430Pbi = this.LJ;
        if (interfaceC652430Pbi != null) {
            IMusicControlNode.OperationType operationType = this.LJFF;
            if (this.LJII == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
            }
            interfaceC652430Pbi.LIZ(new C652410Pbg(operationType, panel), this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C652340PbZ(MusicPanel musicPanel, ModeType modeType) {
        IRoom value;
        super(musicPanel, modeType);
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(modeType, "modeType");
        this.LJFF = IMusicControlNode.OperationType.ADD_MUSIC;
        this.LJIIIZ = true;
        InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.LJIIJ = value;
    }

    public static void LJ(C652340PbZ c652340PbZ, Context context, String enterFrom, String str, boolean z, int i) {
        if ((i & 1) != 0) {
            context = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            z = true;
        }
        c652340PbZ.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        c652340PbZ.LJI = context;
        c652340PbZ.LJII = enterFrom;
        c652340PbZ.LJIIIIZZ = str;
        c652340PbZ.LJIIIZ = z;
    }
}
