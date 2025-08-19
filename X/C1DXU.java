package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DXU, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXU extends AbstractC2261431DWo {
    public View LIZJ;
    public DmtTextView LIZLLL;
    public C1693150u3K LJ;

    @Override // X.C1DY5
    public final boolean isVisible() {
        return ViewUtils.LJI(this.LIZJ);
    }

    @Override // X.C1DY5
    public final String LJJLIIIIJ() {
        DmtTextView dmtTextView;
        CharSequence text;
        if (!isVisible() || (dmtTextView = this.LIZLLL) == null || (text = dmtTextView.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    @Override // X.AbstractC2261431DWo, X.C1DY5
    public final void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.LIZ(itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.phs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJ(Aweme aweme, boolean z) {
        String str;
        C1DXT c1dxtLIZ;
        C1DXT c1dxtLIZ2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str2 = null;
        boolean z2 = false;
        if (!z) {
            C2261691DXo.LIZ.getClass();
            String strLIZLLL = C2261691DXo.LIZLLL(aweme);
            if (!TextUtils.isEmpty(strLIZLLL) && EnterpriseServiceImpl.LJJJJLL().LJIJJLI()) {
                z2 = true;
            }
            C1DYI c1dyi = this.LIZIZ;
            if (c1dyi != null && (c1dxtLIZ2 = C1DXD.LIZ(c1dyi)) != null) {
                str2 = c1dxtLIZ2.LJIILL;
            }
            LIZLLL(aweme, strLIZLLL, z2, str2);
        } else {
            C1DYI c1dyi2 = this.LIZIZ;
            if (c1dyi2 != null && (c1dxtLIZ = C1DXD.LIZ(c1dyi2)) != null) {
                str = c1dxtLIZ.LJIILL;
            } else {
                str = null;
            }
            LIZLLL(aweme, null, false, str);
        }
        LIZJ(12, this.LIZLLL);
        return isVisible();
    }

    public final void LIZLLL(Aweme aweme, String str, boolean z, String str2) {
        String str3;
        if (z) {
            if (this.LIZJ == null) {
                C1693150u3K c1693150u3K = this.LJ;
                Intrinsics.checkNotNull(c1693150u3K);
                this.LIZJ = c1693150u3K.LIZ(R.id.phr);
                C1693150u3K c1693150u3K2 = this.LJ;
                Intrinsics.checkNotNull(c1693150u3K2);
                this.LIZLLL = (DmtTextView) c1693150u3K2.LIZ(R.id._19h_res_0x7f0ab754);
            }
            View view = this.LIZJ;
            if (view != null) {
                view.setVisibility(0);
            }
            DmtTextView dmtTextView = this.LIZLLL;
            if (dmtTextView != null) {
                if (!TextUtils.isEmpty(str)) {
                    str3 = str;
                } else {
                    str3 = "";
                }
                dmtTextView.setText(str3);
            }
            EnterpriseServiceImpl.LJJJJLL().LJJIIJ(1, 1);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("page_name", "enter_enterprise_homepage_page");
            eventMapBuilderNewBuilder.appendParam("tab_name", C19292310Sw.LIZIZ(0));
            eventMapBuilderNewBuilder.appendParam("label", str);
            eventMapBuilderNewBuilder.appendParam("label_source", "video_output");
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("extra_ad_type", C1084570eDk.LIZ(aweme));
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) EnterpriseServiceImpl.LJJJJLL().LJJIJ(aweme.getAuthor()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_tab_video_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.lefttop.EnterpriseTagLabel", "com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.lefttop.EnterpriseTagLabel", "enterpriseTagVisibleChange", "(ZLjava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("text", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ads_enterprise_video_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.lefttop.EnterpriseTagLabel", "com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.lefttop.EnterpriseTagLabel", "enterpriseTagVisibleChange", "(ZLjava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
            return;
        }
        ViewUtils.LJIILIIL(this.LIZJ, 8);
    }

    @Override // X.C1DY5
    public final boolean LJJLIIIJILLIZJL(boolean z, boolean z2, Aweme aweme, int i, C1DXQ awemeViewHolder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeViewHolder, "awemeViewHolder");
        boolean z3 = false;
        if (z2 && i == 0 && !z) {
            C2261691DXo.LIZ.getClass();
            String strLIZLLL = C2261691DXo.LIZLLL(aweme);
            if (!TextUtils.isEmpty(strLIZLLL) && EnterpriseServiceImpl.LJJJJLL().LJIJJLI()) {
                z3 = true;
            }
            LIZLLL(aweme, strLIZLLL, z3, awemeViewHolder.p);
        } else {
            LIZLLL(aweme, null, false, awemeViewHolder.p);
        }
        LIZJ(12, this.LIZLLL);
        return isVisible();
    }
}
