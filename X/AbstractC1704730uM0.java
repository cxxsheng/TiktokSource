package X;

import X.C577040MdP;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import com.ss.android.ugc.aweme.enterprise.messagecard.service.EnterpriseMessageCardServiceImpl;
import com.ss.android.ugc.aweme.enterprise.messagecard.service.IEnterpriseMessageCardService;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uM0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1704730uM0<T extends C577040MdP<? extends EnterpriseIMBaseContent>> extends BasicViewHolder<T> {
    public final RecyclerView M4;
    public AbstractC1707290uQ8 N4;

    public abstract EnterpriseMessageCardType q4();

    public void r4() {
    }

    public Bundle p4() {
        return new Bundle();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        IEnterpriseMessageCardService iEnterpriseMessageCardServiceLIZIZ;
        super.s3();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hr2);
        if (viewGroup != null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEnterpriseMessageCardService.class, false);
            if (serviceFromMap != null) {
                iEnterpriseMessageCardServiceLIZIZ = (IEnterpriseMessageCardService) serviceFromMap;
            } else {
                iEnterpriseMessageCardServiceLIZIZ = EnterpriseMessageCardServiceImpl.LIZIZ();
            }
            EnterpriseMessageCardType enterpriseMessageCardTypeQ4 = q4();
            Context contextLJIIIIZZ = ZoomUtils.LJIIIIZZ(viewGroup.getContext());
            Intrinsics.checkNotNull(contextLJIIIIZZ);
            AbstractC1707290uQ8 abstractC1707290uQ8LIZ = iEnterpriseMessageCardServiceLIZIZ.LIZ(enterpriseMessageCardTypeQ4, contextLJIIIIZZ);
            this.N4 = abstractC1707290uQ8LIZ;
            viewGroup.addView(abstractC1707290uQ8LIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1704730uM0(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /* renamed from: o4 */
    public void r2(final T item, final int i, List<Object> payloads) {
        AbstractC575740MbJ abstractC575740MbJFromIMContent;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        Bundle bundleP4 = p4();
        AbstractC1707290uQ8 abstractC1707290uQ8 = this.N4;
        if (abstractC1707290uQ8 != null) {
            Message message = item.LIZ;
            EnterpriseIMBaseContent enterpriseIMBaseContent = (EnterpriseIMBaseContent) item.LIZIZ;
            if (enterpriseIMBaseContent != null) {
                abstractC575740MbJFromIMContent = enterpriseIMBaseContent.fromIMContent();
            } else {
                abstractC575740MbJFromIMContent = null;
            }
            abstractC1707290uQ8.E1(message, i, abstractC575740MbJFromIMContent, bundleP4, new InterfaceC1028630clW() { // from class: X.0uMX
                @Override // X.InterfaceC1028630clW
                public final void LIZIZ() {
                    LinearLayoutManager linearLayoutManager;
                    RecyclerView recyclerView = this.M4;
                    RecyclerView.LayoutManager layoutManager = null;
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    }
                    if (!(layoutManager instanceof ChatLinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null || i <= linearLayoutManager.findLastCompletelyVisibleItemPosition()) {
                        return;
                    }
                    linearLayoutManager.scrollToPositionWithOffset(i, this.M4.getMeasuredHeight() - this.itemView.getMeasuredHeight());
                }

                @Override // X.InterfaceC1028630clW
                public final void LIZ(HashMap<String, String> extraParams) {
                    Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                    C571090MLg.LJI(item.LIZ, "enterprise_click_company_message", extraParams, null, 8);
                }
            });
        }
        r4();
    }
}
