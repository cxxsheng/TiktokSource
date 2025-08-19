package X;

import Y.ACListenerS50S0100000_13;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareRankingListContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570410MIq extends C570420MIr<C0MKH> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 313));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570410MIq(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) throws Resources.NotFoundException {
        int i2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        ShareRankingListContent shareRankingListContent = (ShareRankingListContent) item.LIZIZ;
        if (shareRankingListContent != null) {
            int type = shareRankingListContent.getType();
            if (type != 2301) {
                switch (type) {
                    case 1801:
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            dmtTextView.setText(R.string.__res_0x7f114a6e);
                        }
                        i2 = R.drawable.im_share_rank_list_word;
                        break;
                    case 1802:
                        DmtTextView dmtTextView2 = this.N4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setText(R.string.__res_0x7f114a6d);
                        }
                        i2 = R.drawable.im_share_rank_list_video;
                        break;
                    case 1803:
                        DmtTextView dmtTextView3 = this.N4;
                        if (dmtTextView3 != null) {
                            dmtTextView3.setText(R.string.__res_0x7f114a6c);
                        }
                        i2 = R.drawable.im_share_rank_list_music;
                        break;
                }
            } else {
                DmtTextView dmtTextView4 = this.N4;
                if (dmtTextView4 != null) {
                    dmtTextView4.setText(R.string.__res_0x7f114a6b);
                }
                i2 = R.drawable.im_share_rank_list_harmony;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
            c555440Ljf.LIZ.LJ = i2;
            c555440Ljf.LIZ("cause_RankListViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            DmtTextView dmtTextView5 = this.P4;
            if (dmtTextView5 != null) {
                dmtTextView5.setVisibility(0);
            }
            DmtTextView dmtTextView6 = this.P4;
            if (dmtTextView6 != null) {
                String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f11470f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{shareRankingListContent.getLastUpdateTime()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                dmtTextView6.setText(str);
            }
            DmtTextView dmtTextView7 = this.Q4;
            if (dmtTextView7 != null) {
                dmtTextView7.setText(R.string.__res_0x7f11470e);
            }
            o4(shareRankingListContent, this.Z, Z2().getConversationId(), false);
        }
    }

    public final void o4(ShareRankingListContent shareRankingListContent, String str, String str2, boolean z) {
        String str3;
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("to_user_id", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("conversation_id", str2);
        map.put("enter_from", "chat");
        if (z) {
            str3 = "click";
        } else {
            str3 = "show";
        }
        map.put("action_type", str3);
        C1866710yZG.LJFF("hot_search_icon", map);
    }
}
