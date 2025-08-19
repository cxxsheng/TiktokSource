package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cre, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2247791Cre extends AbstractC2247781Crd {
    @Override // X.AbstractC1722650uou
    public int LIZIZ() {
        return R.layout.__res_0x7f0d1b60;
    }

    public void LJIILJJIL(HashMap<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
    }

    public void LJIILL(HashMap<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
    }

    @Override // X.AbstractC2247781Crd
    public void LJIIIZ() {
        LJIIJ();
        LJIILLIIL();
    }

    @Override // X.AbstractC2247781Crd
    public void LJII() {
        RemoteImageView remoteImageView;
        View view = this.LIZJ;
        DmtTextView dmtTextView = null;
        if (view != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0nv_res_0x7f0aad93);
        } else {
            remoteImageView = null;
        }
        this.LJFF = remoteImageView;
        View view2 = this.LIZJ;
        if (view2 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0nx_res_0x7f0aad95);
        }
        this.LJ = dmtTextView;
    }

    @Override // X.AbstractC2247781Crd
    public final void LJIIIIZZ() {
        String str;
        super.LJIIIIZZ();
        int i = this.LJII;
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "window";
            }
        } else {
            str = "shop";
        }
        HashMap<String, String> map = new HashMap<>();
        if (this.LIZ.isGroupChat()) {
            map.put("entrance_location", "fansgroup_icon");
        } else if (this.LIZ.isSingleChat()) {
            map.put("entrance_location", "private_chat");
            map.put("entrance_type", "top_icon");
        }
        LJIILL(map);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("author_id", C0FQE.LIZ());
        c1849320y7D.LJJIFFI("store_type", str);
        c1849320y7D.LJJIFFI("EVENT_ORIGIN_FEATURE", "TEMAI");
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) map);
        C1866710yZG.LJFF("click_store_entrance", c1849320y7D.builder());
    }

    public final void LJIILLIIL() {
        String str;
        int i = this.LJII;
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "window";
            }
        } else {
            str = "shop";
        }
        HashMap<String, String> map = new HashMap<>();
        if (this.LIZ.isGroupChat()) {
            map.put("entrance_location", "fansgroup_icon");
        } else if (this.LIZ.isSingleChat()) {
            map.put("entrance_location", "private_chat");
        }
        LJIILJJIL(map);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("author_id", C0FQE.LIZ());
        c1849320y7D.LJJIFFI("store_type", str);
        c1849320y7D.LJJIFFI("EVENT_ORIGIN_FEATURE", "TEMAI");
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) map);
        C1866710yZG.LJFF("show_store_entrance", c1849320y7D.builder());
    }

    @Override // X.AbstractC2247781Crd
    public final View LJ(DynamicAreaUI titleBar) {
        Intrinsics.checkNotNullParameter(titleBar, "titleBar");
        return titleBar.addCustomView(LIZIZ(), -2, 24, 0, 0);
    }

    @Override // X.AbstractC2247781Crd
    public void LJIIJJI(DynamicAreaInfoResponse dynamicInfo) {
        Intrinsics.checkNotNullParameter(dynamicInfo, "dynamicInfo");
        StringBuilder sb = new StringBuilder();
        sb.append(dynamicInfo.getSchema());
        if (this.LIZ.isGroupChat()) {
            sb.append("&entrance_location=fansgroup_icon");
        } else if (this.LIZ.isSingleChat()) {
            sb.append("&entrance_location=private_chat&enter_from=top_icon");
        }
        C1726060uuP.LIZIZ(sb.toString(), "fans_group_dynamic_area");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2247791Cre(Conversation conversation, SessionInfo sessionInfo) {
        super(conversation, sessionInfo);
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
    }
}
