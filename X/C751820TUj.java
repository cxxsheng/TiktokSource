package X;

import Y.ACListenerS543S0100000_16;
import Y.ACListenerS545S0100000_18;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.property.SimplePublisherBottomLeftBtn;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSlideSlipEffectShootWayBlockList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751820TUj {
    public static final boolean LIZ() {
        if (C3070010v.LIZ() && !C704590Rde.LIZLLL() && !C503140JhV.LIZ()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C701330RWe.LJJIJLIJ(model.getEditReportModel().getShootWay()) && !model.isAvatarStory() && CreativeLoginDSLKt.LJFF() && !VideoPublishEditModelExt.LJJIJIL(model) && !LIZ()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(VideoPublishEditModel model) {
        CommentVideoModel commentVideoModel;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.isImageEditMode() || ((model.isCanvasPhoto() && (commentVideoModel = model.commentVideoModel) != null && commentVideoModel.getType() == 5) || ((VideoPublishEditModelExt.LJJLIIIIJ(model) && (SimplePublisherBottomLeftBtn.LIZ() || (C679530QeK.LIZ() && !EditPageSlideSlipEffectShootWayBlockList.LIZ(model.getEditReportModel().getShootWay())))) || model.isAIGCCreation()))) {
            return false;
        }
        return true;
    }

    public static final void LIZLLL(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1DRD c1drd = new C1DRD();
        String string = context.getString(R.string.__res_0x7f11773e);
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZ = string;
        c2260271DSc.LJIJJLI = new DialogInterface.OnCancelListener() { // from class: X.0TUk
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
            }
        };
        c1drd.LIZ(context.getString(R.string.__res_0x7f11745a), new ACListenerS545S0100000_18(24));
        c1drd.LIZIZ(context.getString(R.string.__res_0x7f11745c), new ACListenerS543S0100000_16(context, 21));
        c1drd.LIZ.LJIJJ = new DialogInterface.OnDismissListener() { // from class: X.0TUl
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
            }
        };
        CreativeStyleDialogFactory.LIZ(context, 1215, c1drd).show();
    }
}
