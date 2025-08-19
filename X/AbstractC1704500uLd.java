package X;

import X.C577040MdP;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMCustomerServiceContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1704500uLd<T extends C577040MdP<? extends EnterpriseIMCustomerServiceContent>> extends AbstractC1704730uM0<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1704500uLd(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (C1865790yXm.LJIILJJIL()) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZIZ(R.drawable.im_bg_msg_exp1_card);
                return;
            }
            return;
        }
        ContentViewContainer contentViewContainer2 = this.x;
        if (contentViewContainer2 != null) {
            contentViewContainer2.LIZIZ(MessageCellStyleHelper.LIZ(false).LJIIJ);
        }
    }
}
