package X;

import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.btm.BtmPointConst;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.model.AggregatedTerm;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.model.AnchorTab;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.CmtDialogFragment;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.viewmodel.CmtDialogViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0csy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033250csy implements InterfaceC2236608in, InterfaceC1033280ct1 {
    public final /* synthetic */ CmtDialogFragment LIZ;

    public final void LIZJ() {
        Map<String, String> map;
        CmtDialogViewModel viewModel = this.LIZ.getViewModel();
        C1033760ctn c1033760ctn = this.LIZ.data;
        if (c1033760ctn != null) {
            map = c1033760ctn.LJII;
        } else {
            map = null;
        }
        viewModel.Zk1(this.LIZ.getView(), "mark_anchor_comment_aggregated_term_area_show", BtmPointConst.CMT_AGGREGATED_TERM_AREA.getBtm(), map);
    }

    public C1033250csy(CmtDialogFragment cmtDialogFragment) {
        this.LIZ = cmtDialogFragment;
    }

    @Override // X.InterfaceC2236608in
    public final void LIZIZ(AnchorTab tab) {
        long jLongValue;
        String string;
        Map<String, String> map;
        Context context;
        Intrinsics.checkNotNullParameter(tab, "tab");
        long j = this.LIZ.getViewModel().d;
        Long type = tab.getType();
        if (type != null && j == type.longValue()) {
            return;
        }
        this.LIZ.getViewModel().f = true;
        CmtDialogViewModel viewModel = this.LIZ.getViewModel();
        Long type2 = tab.getType();
        if (type2 != null) {
            jLongValue = type2.longValue();
        } else {
            jLongValue = 0;
        }
        viewModel.d = jLongValue;
        InterfaceC1056080dTn interfaceC1056080dTn = this.LIZ.commentList;
        if (interfaceC1056080dTn != null) {
            interfaceC1056080dTn.QM();
        }
        String toast = tab.getToast();
        if (toast != null && toast.length() != 0 && toast != null && (context = this.LIZ.getContext()) != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, toast, null, null, 0, false, new DuxToastCenterLocation(0, 0), false, 172, null);
        }
        CmtDialogViewModel viewModel2 = this.LIZ.getViewModel();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1033760ctn c1033760ctn = this.LIZ.data;
        if (c1033760ctn != null && (map = c1033760ctn.LJII) != null) {
            linkedHashMap.putAll(map);
        }
        Long type3 = tab.getType();
        if (type3 == null || (string = type3.toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("tab_type", string);
        String text = tab.getText();
        if (text == null) {
            text = "";
        }
        linkedHashMap.put("tab_name", text);
        viewModel2.Zk1(this.LIZ.getView(), "mark_anchor_comment_detail_tab_click", BtmPointConst.CMT_TOP_TAB.getBtm(), linkedHashMap);
    }

    @Override // X.InterfaceC1033280ct1
    public final void LIZ(AggregatedTerm aggregatedTerm, boolean z, int i) {
        Long id;
        String string;
        String str;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(aggregatedTerm, "aggregatedTerm");
        this.LIZ.getViewModel().f = true;
        CmtDialogViewModel viewModel = this.LIZ.getViewModel();
        if (z) {
            id = aggregatedTerm.getId();
        } else {
            id = null;
        }
        viewModel.b = id;
        CmtDialogViewModel viewModel2 = this.LIZ.getViewModel();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1033760ctn c1033760ctn = this.LIZ.data;
        if (c1033760ctn != null && (map = c1033760ctn.LJII) != null) {
            linkedHashMap.putAll(map);
        }
        Long id2 = aggregatedTerm.getId();
        String str2 = "";
        if (id2 == null || (string = id2.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("aggregated_term_id", string);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("aggregated_term_select", str);
        String text = aggregatedTerm.getText();
        if (text != null) {
            str2 = text;
        }
        linkedHashMap.put("aggregated_term_text", str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(BtmPointConst.CMT_AGGREGATED_TERM.getBtm());
        sb.append("_i");
        sb.append(i);
        viewModel2.Zk1(this.LIZ.getView(), "mark_anchor_comment_aggregated_term_click", StringBuilderCache.release(sb), linkedHashMap);
        View view = this.LIZ.getView();
        if (view != null) {
            final CmtDialogFragment cmtDialogFragment = this.LIZ;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0csz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1056080dTn interfaceC1056080dTn = cmtDialogFragment.commentList;
                    if (interfaceC1056080dTn != null) {
                        interfaceC1056080dTn.QM();
                    }
                }
            });
        }
    }
}
