package X;

import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.player.task.PlayerTaskQueue;
import com.bytedance.android.format.utils.openingchat.OpeningChatPopupPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278941E1x extends AbstractC2278851E1o {
    public final boolean LIZLLL;
    public final OpeningChatPopupPresenter LJ;

    @Override // X.AbstractC2278851E1o
    public final boolean LIZIZ() {
        return this.LJ.LJ;
    }

    @Override // X.AbstractC2278851E1o
    public final void LJ() {
        this.LJ.LIZJ.LIZIZ();
    }

    @Override // X.AbstractC2278851E1o
    public final void LJI() {
        this.LJ.LIZJ.LIZLLL();
    }

    @Override // X.AbstractC2278851E1o
    public final void LJII() {
        this.LJ.LIZJ.LIZLLL();
    }

    @Override // X.AbstractC2278851E1o
    public final void LJFF() {
        super.LJFF();
        this.LJ.LIZJ.LIZJ();
    }

    @Override // X.AbstractC2278851E1o
    public final void LIZLLL(int i) {
        if (i == 1 && this.LIZLLL) {
            this.LJ.LIZJ.LIZ();
        }
    }

    public C2278941E1x(final C1E23 popupContainer, FormatLivePlayInfo.TextData textData, String id, boolean z) {
        Intrinsics.checkNotNullParameter(popupContainer, "popupContainer");
        Intrinsics.checkNotNullParameter(textData, "textData");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZLLL = z;
        this.LJ = new OpeningChatPopupPresenter(new C1E23() { // from class: X.1E1w
            @Override // X.C1E23
            public final C1E26 LIZ() {
                return popupContainer.LIZ();
            }

            @Override // X.C1E23
            public final C1E26 LIZIZ() {
                return popupContainer.LIZIZ();
            }

            @Override // X.C1E23
            public final void LIZLLL(float f) {
                popupContainer.LIZLLL(f);
            }

            @Override // X.C1E23
            public final C1E26 LJ() {
                return popupContainer.LJ();
            }

            @Override // X.C1E23
            public final void LJFF() {
                popupContainer.LJFF();
            }

            @Override // X.C1E23
            public final void LJI(String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                popupContainer.LJI(content);
            }

            @Override // X.C1E23
            public final void setVisible(boolean z2) {
                popupContainer.setVisible(z2);
            }

            @Override // X.C1E23
            public final void LIZJ() {
                PlayerTaskQueue playerTaskQueue = this.LIZJ;
                if (playerTaskQueue != null) {
                    playerTaskQueue.LIZJ();
                }
            }
        }, textData, id);
    }
}
