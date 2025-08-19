package X;

import android.view.View;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameLiveView;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameRoleView;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameStickerView;

/* renamed from: X.1HP6, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HP6 implements C1HPF {
    public final /* synthetic */ T01GameStickerView LIZ;

    @Override // X.C1HPF
    public final T01GameRoleView LIZ() {
        return this.LIZ.getSecondRoleView();
    }

    @Override // X.C1HPF
    public final T01GameLiveView LIZIZ() {
        return this.LIZ.getSecondLiveView();
    }

    @Override // X.C1HPF
    public final T01GameLiveView LIZJ() {
        return this.LIZ.getFirstLiveView();
    }

    @Override // X.C1HPF
    public final T01GameRoleView LIZLLL() {
        return this.LIZ.getFirstRoleView();
    }

    @Override // X.C1HPF
    public final View o1() {
        return this.LIZ.getContainerView();
    }

    @Override // X.C1HPF
    public final float getHeight() {
        int iLIZJ;
        if (this.LIZ.getHeight() != 0) {
            iLIZJ = this.LIZ.getHeight();
        } else if (this.LIZ.getMeasuredHeight() != 0) {
            iLIZJ = this.LIZ.getMeasuredHeight();
        } else {
            iLIZJ = C1621630sBy.LIZJ(28.0f);
        }
        return iLIZJ;
    }

    public C1HP6(T01GameStickerView t01GameStickerView) {
        this.LIZ = t01GameStickerView;
    }
}
