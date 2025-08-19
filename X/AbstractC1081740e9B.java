package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.utils.SocialStatus;
import com.ss.android.ugc.aweme.im.sdk.share.panel.utils.SocialStatusNew;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e9B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1081740e9B extends RecyclerView.ViewHolder {
    public final SharePanelModel a;
    public final QContext b;
    public final C970203k1 c;
    public SocialStatus d;
    public final SocialStatusNew e;
    public RecyclerView f;
    public InterfaceC1082820eAv g;

    public void h2(AbstractC1069140dor qModule) {
        IMContact iMContact;
        Intrinsics.checkNotNullParameter(qModule, "qModule");
        ImSharePanelPopoverHelper imSharePanelPopoverHelper = ImSharePanelPopoverHelper.LIZ;
        if (qModule instanceof SocialFriendItemModel) {
            iMContact = ((SocialFriendItemModel) qModule).v;
        } else {
            iMContact = null;
        }
        imSharePanelPopoverHelper.LIZ(0, new C1081910e9S(iMContact, this.c, new C1081920e9T(new ALambdaS855S0100000_24(this, 619), 1), "IMViewOptAdapter"), new ALambdaS544S0200000_19(this, qModule, 73), new ALambdaS908S0100000_24(this, 520), new ALambdaS961S0100000_24(this, 60));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1081740e9B(View itemView, SharePanelModel mRootModel, QContext qContext, C970203k1 c970203k1) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mRootModel, "mRootModel");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.a = mRootModel;
        this.b = qContext;
        this.c = c970203k1;
        this.d = SocialStatus.INIT;
        this.e = SocialStatusNew.SEND_STATE;
    }
}
