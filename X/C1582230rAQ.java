package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.interactivity.comment.mention.MentionSectionController;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rAQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582230rAQ implements InterfaceC1582650rB6<MentionSectionController, InterfaceC1582340rAb> {
    public static final C1582310rAY LIZLLL = new InterfaceC1582340rAb() { // from class: X.0rAY
        @Override // X.InterfaceC1582340rAb
        public final void LJIIIIZZ(C1582960rBb listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
        }

        @Override // X.InterfaceC1582340rAb
        public final int LJJ() {
            return 0;
        }
    };
    public MentionSectionController LIZIZ;
    public final InputSectionType LIZ = InputSectionType.MENTION;
    public final C1582250rAS LIZJ = new InterfaceC1582340rAb() { // from class: X.0rAS
        @Override // X.InterfaceC1582340rAb
        public final int LJJ() {
            MentionSectionController mentionSectionController = this.LIZ.LIZIZ;
            if (mentionSectionController != null) {
                return (int) mentionSectionController.g;
            }
            return 0;
        }

        @Override // X.InterfaceC1582340rAb
        public final void LJIIIIZZ(C1582960rBb listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            MentionSectionController mentionSectionController = this.LIZ.LIZIZ;
            if (mentionSectionController != null) {
                ((ArrayList) mentionSectionController.k).add(listener);
            }
        }
    };

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
        MentionSectionController mentionSectionController = this.LIZIZ;
        if (mentionSectionController != null) {
            mentionSectionController.g = 0.0f;
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
        MentionSectionController mentionSectionController = this.LIZIZ;
        if (mentionSectionController != null) {
            mentionSectionController.LJIIIZ();
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
        MentionSectionController mentionSectionController = this.LIZIZ;
        if (mentionSectionController != null) {
            mentionSectionController.s.clear();
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final View LJII(AbstractC1582200rAN panelBridge) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        if (fragmentActivityLJJIJIIJIL == null || (viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d4263, (ViewGroup) null)) == null) {
            return null;
        }
        MentionSectionController mentionSectionController = new MentionSectionController(viewInflate, panelBridge);
        mentionSectionController.LJIIIIZZ();
        this.LIZIZ = mentionSectionController;
        return viewInflate;
    }
}
