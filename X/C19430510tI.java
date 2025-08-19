package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.profile.ThanksDiggDialogTrigger;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;

@PopViewBusiness(business = "消息页")
@PopViewOwner(owner = "linghongji")
@PopViewDescription(description = "消息页感谢点赞弹窗-进个人页出")
/* renamed from: X.10tI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19430510tI implements InterfaceC19821612aB {
    public static final C19430510tI LIZ = new C19430510tI();

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "ThanksDiggDialogRegistry";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return LivePhotoEditExperiments.DEFAULT;
    }

    @Override // X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return C11ED.LIZJ;
    }

    @Override // X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return ThanksDiggDialogTrigger.LIZ;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new AbstractC19823812aX<DuxAlertDialog>() { // from class: X.10tO
            @Override // X.InterfaceC1022400cbT
            public final boolean canShowBySync(C112J context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return true;
            }

            @Override // com.bytedance.ies.popviewmanager.IPopViewTask
            public final Object LIZLLL(C112J context) {
                Intrinsics.checkNotNullParameter(context, "context");
                FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                if (fragmentActivityLIZJ != null) {
                    C205139158s.LIZIZ.LJIILJJIL(fragmentActivityLIZJ);
                    return null;
                }
                return null;
            }
        };
    }
}
