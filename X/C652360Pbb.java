package X;

import com.bytedance.android.live.ktv.common.music.control.BaseMusicControlNode;
import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.model.ModeType;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pbb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C652360Pbb extends BaseMusicControlNode {
    public final boolean LJFF;
    public final IMusicControlNode.OperationType LJI;
    public final InterfaceC1591810rPs LJII;
    public boolean LJIIIIZZ;

    public void LJ(MusicPanel musicPanel) {
        throw null;
    }

    public void LJII(MusicPanel musicPanel) {
        throw null;
    }

    public void LJIIIIZZ() {
        throw null;
    }

    @Override // com.bytedance.android.live.ktv.common.music.control.IMusicControlNode
    public final IMusicControlNode.OperationType getType() {
        return this.LJI;
    }

    @Override // com.bytedance.android.live.ktv.common.music.control.BaseMusicControlNode
    public final void LIZLLL() {
        super.LIZLLL();
        LJIIIIZZ();
    }

    @Override // com.bytedance.android.live.ktv.common.music.control.BaseMusicControlNode
    public final void LIZJ() {
        if (this.LJFF) {
            LJ(this.LIZ);
        } else {
            LJII(this.LIZ);
        }
    }

    public final void LJFF(MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC652430Pbi interfaceC652430Pbi = this.LJ;
        if (interfaceC652430Pbi != null) {
            interfaceC652430Pbi.LIZJ(new C652410Pbg(this.LJI, panel), this);
        }
        LJIIIIZZ();
    }

    public final void LJI(MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC652430Pbi interfaceC652430Pbi = this.LJ;
        if (interfaceC652430Pbi != null) {
            interfaceC652430Pbi.LIZ(new C652410Pbg(this.LJI, panel), this);
        }
        LJIIIIZZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C652360Pbb(MusicPanel musicPanel, boolean z, ModeType modeType) {
        super(musicPanel, modeType);
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(modeType, "modeType");
        this.LJFF = z;
        this.LJI = IMusicControlNode.OperationType.CUT_MUSIC;
        this.LJII = C313670CBe.LJ();
    }
}
