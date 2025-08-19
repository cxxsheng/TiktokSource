package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputOptAB;
import com.ss.android.ugc.aweme.comment.experiment.CommentDetailFeedBottomPublishUiFixSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentInputJumpBlinkOptimizeExp;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager;
import com.ss.android.ugc.aweme.comment.ui.StyleOptCommentEditManagerViewBinding;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054910dRu extends NormalCommentEditManager {
    public ViewGroup LJIILIIL;
    public ViewGroup LJIILJJIL;
    public ViewGroup LJIILL;
    public final List<C784570UjM> LJIILLIIL;
    public boolean LJIIZILJ;

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void l3(boolean z) {
        this.LJIIZILJ = z;
        LJ(z);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void p3(PublishMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1054910dRu(C1052650dOG dependency) {
        super(dependency);
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        this.LJIILLIIL = new CopyOnWriteArrayList();
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager
    public final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        new StyleOptCommentEditManagerViewBinding(this, view);
    }

    public final void LJ(boolean z) {
        if (z) {
            ViewGroup viewGroup = this.LJIILIIL;
            if (viewGroup != null) {
                ViewExtensionFunctionsKt.setMargin(viewGroup, C1501905na.LIZ(8.0f), -1, C1501905na.LIZ(10.0f), -1);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.LJIILIIL;
        if (viewGroup2 == null) {
            return;
        }
        ViewExtensionFunctionsKt.setMargin(viewGroup2, C1501905na.LIZ(12.0f), -1, C1501905na.LIZ(12.0f), -1);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void m3(Comment comment) {
        String awemeId;
        String text;
        Iterator it = ((CopyOnWriteArrayList) this.LJIILLIIL).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            if (comment != null) {
                awemeId = comment.getAwemeId();
            } else {
                awemeId = null;
            }
            if (Intrinsics.areEqual((Object) null, awemeId)) {
                if (comment != null) {
                    text = comment.getText();
                } else {
                    text = null;
                }
                if (Intrinsics.areEqual((Object) null, text)) {
                    ((CopyOnWriteArrayList) this.LJIILLIIL).remove(next);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void n3(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Iterator it = ((CopyOnWriteArrayList) this.LJIILLIIL).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            Context context = null;
            if (Intrinsics.areEqual((Object) null, comment.getAwemeId()) && Intrinsics.areEqual((Object) null, comment.getText())) {
                ((CopyOnWriteArrayList) this.LJIILLIIL).remove(next);
                InterfaceC1060950dbe interfaceC1060950dbeLIZ = C1055930dTY.LIZ();
                InterfaceC1049520dJD interfaceC1049520dJD = this.LJIIJJI;
                if (interfaceC1049520dJD != null) {
                    context = interfaceC1049520dJD.getContext();
                }
                interfaceC1060950dbeLIZ.LIZIZ(context, comment);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void k3(InputContent inputContent, View view) {
        if (this.LJIIZILJ) {
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        super.k3(inputContent, view);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (((Boolean) BravoCommentDetailFeedInputOptAB.LIZJ.getValue()).booleanValue()) {
            ViewGroup viewGroup = this.LJIILIIL;
            if (viewGroup != null) {
                viewGroup.setBackground(ContextCompat.getDrawable(UGFileUtilsKt.getContext(), R.drawable.__res_0x7f08081c));
            }
            ViewGroup viewGroup2 = this.LJIILIIL;
            if (viewGroup2 != null) {
                C1044620dBJ.LJJJLL(viewGroup2, C1501905na.LIZ(40.0f));
            }
            LJ(this.LJIIZILJ);
            ViewGroup viewGroup3 = this.LJIILJJIL;
            if (viewGroup3 != null) {
                C1044620dBJ.LJJJLL(viewGroup3, C1501905na.LIZ(24.0f));
            }
            ViewGroup viewGroup4 = this.LJIILJJIL;
            if (viewGroup4 != null) {
                ViewExtensionFunctionsKt.setMargin(viewGroup4, -1, -1, -1, C1501905na.LIZ(8.0f));
            }
            if (((Boolean) CommentInputJumpBlinkOptimizeExp.LIZ.getValue()).booleanValue() && ((Boolean) CommentDetailFeedBottomPublishUiFixSettings.LIZ.getValue()).booleanValue()) {
                ViewGroup viewGroup5 = this.LJIILL;
                if (viewGroup5 != null) {
                    int i = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    Context context = viewGroup5.getContext();
                    c14he.getClass();
                    ViewExtensionFunctionsKt.setMargin(viewGroup5, -1, -1, -1, C1501905na.LIZ(C14HE.LJIIJ(context) - 48.0f) / 2);
                    return;
                }
                return;
            }
            ViewGroup viewGroup6 = this.LJIILL;
            if (viewGroup6 == null) {
                return;
            }
            ViewExtensionFunctionsKt.setMargin(viewGroup6, -1, -1, -1, C1501905na.LIZ(6.0f));
        }
    }
}
