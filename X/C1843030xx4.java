package X;

import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xx4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843030xx4 extends SearchShareMemberListViewHolder {
    public final String q;
    public final Function3<Integer, Integer, View, Unit> r;
    public final C1842590xwM s;

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder
    public final SearchShareListViewModel l2() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder
    public final void m2(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isStickTop()) {
            View view = this.itemView;
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060040));
        } else {
            this.itemView.setBackground(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder
    public final void j2(IMContact item, List sharedList) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(sharedList, "sharedList");
        Intrinsics.checkNotNullParameter(item, "item");
        C1748520vUd.LIZLLL(item);
        C397360FbH.LIZJ(item, "SearchShareMemberListViewHolder-bind");
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            dmtTextView.setEnabled(true);
        }
        DmtTextView dmtTextView2 = this.h;
        if (dmtTextView2 != null) {
            String str = this.q;
            if (str != null && str.length() != 0) {
                string = this.q;
            } else {
                string = this.itemView.getResources().getString(R.string.__res_0x7f11433b);
            }
            dmtTextView2.setText(string);
        }
        DmtTextView dmtTextView3 = this.h;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), R.color.ConstTextInverse));
        }
        DmtTextView dmtTextView4 = this.h;
        if (dmtTextView4 != null) {
            dmtTextView4.setBackgroundResource(R.drawable.im_search_share_btn_bg);
        }
        DmtTextView dmtTextView5 = this.h;
        if (dmtTextView5 != null) {
            String string2 = this.q;
            if (string2 == null) {
                string2 = this.itemView.getResources().getString(R.string.__res_0x7f11433b);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            dmtTextView5.setContentDescription(string2);
        }
        DmtTextView dmtTextView6 = this.h;
        if (dmtTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView6, new ACListenerS40S0100000_2(this, 2902));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1843030xx4(LifecycleOwner owner, ViewGroup parent, String str, Function3<? super Integer, ? super Integer, ? super View, Unit> function3) {
        C1842590xwM c1842590xwM;
        super(owner, parent, false, R.layout.__res_0x7f0d1a23);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.q = str;
        this.r = function3;
        try {
            c1842590xwM = (C1842590xwM) C396400FZj.LIZ(C1842590xwM.class, owner);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sea7.huo.huo2", "<i", "java/lang/Exception", ProfileManager.VERSION);
            c1842590xwM = null;
        }
        this.s = c1842590xwM;
    }
}
