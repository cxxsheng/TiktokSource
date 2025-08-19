package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.interactivity.common.business.quickcomment.QuickCommentView;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581820r9l implements InterfaceC1582650rB6<AbstractC1581920r9v, Object> {
    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return InputSectionType.QUICK_COMMENT;
    }

    @Override // X.InterfaceC1582650rB6
    public final View LJII(final AbstractC1582200rAN panelBridge) {
        C1575360qzL c1575360qzL;
        LinkedList<IQuickCommentShowWord> linkedList;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        if (fragmentActivityLJJIJIIJIL == null) {
            return null;
        }
        View viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d4266, (ViewGroup) null);
        QuickCommentView quickCommentView = (QuickCommentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4p9_res_0x7f0ac735);
        quickCommentView.setListener(new InterfaceC1576870r1m() { // from class: X.0r9k
            @Override // X.InterfaceC1576870r1m
            public final void LIZ(QuickCommentView view) {
                Intrinsics.checkNotNullParameter(view, "view");
                panelBridge.LJJIII();
            }

            @Override // X.InterfaceC1576870r1m
            public final void LIZIZ(IQuickCommentShowWord content) {
                InterfaceC1575530qzc interfaceC1575530qzcZh;
                Intrinsics.checkNotNullParameter(content, "content");
                TokenCert tokenCert = C1583280rC7.LIZ;
                if (!C1583280rC7.LIZIZ(panelBridge.LJJIJIIJIL())) {
                    return;
                }
                InterfaceC1575990r0M interfaceC1575990r0MLJJJ = panelBridge.LJJJ();
                if (interfaceC1575990r0MLJJJ != null && (interfaceC1575530qzcZh = ((C1575350qzK) interfaceC1575990r0MLJJJ).LIZ.zh()) != null) {
                    interfaceC1575530qzcZh.E00(content);
                }
                panelBridge.LJJIII();
            }
        });
        C1575450qzU c1575450qzULJJJI = panelBridge.LJJJI();
        if (c1575450qzULJJJI != null && (c1575360qzL = c1575450qzULJJJI.LJI) != null && (linkedList = c1575360qzL.LJIILIIL) != null && !linkedList.isEmpty()) {
            quickCommentView.setQuickComment(linkedList);
        }
        return viewInflate;
    }
}
