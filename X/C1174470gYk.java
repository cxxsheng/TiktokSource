package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.experiment.ECSearchAmbientOptAB;
import com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.search.common.ambient.helper.ECBgScrollHelper;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0gYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174470gYk extends AnonymousClass0869<Integer> {
    public final /* synthetic */ ECBgScrollHelper LJFF;

    public final String toString() {
        return "VisiblePropertyHolder";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1174470gYk(ECBgScrollHelper eCBgScrollHelper) {
        super(4, 0);
        this.LJFF = eCBgScrollHelper;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Integer] */
    public final void LIZ(int i, Object obj) {
        boolean z;
        boolean z2;
        FragmentActivity fragmentActivity;
        View editBgView;
        DmtEditText editView;
        ImageView scanIconView;
        ImageView searchIconView;
        View editBgView2;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig;
        SearchBackgroundConfig regressionConfig;
        InterfaceC1181990gks interfaceC1181990gks;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig2;
        InterfaceC1174560gYt interfaceC1174560gYt;
        SearchBackgroundConfig regressionConfig2;
        int iIntValue = ((Number) obj).intValue();
        this.LIZLLL = Integer.valueOf(iIntValue);
        this.LJ = i;
        this.LJFF.i = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visibleHolder property changed: lastSource = ");
        sb.append(this.LJ);
        sb.append(", visible = ");
        if (iIntValue == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        Logger.d("ECAmbientOpt", StringBuilderCache.release(sb));
        Context context = null;
        searchHeaderBackgroundConfig = null;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig3 = null;
        searchHeaderBackgroundConfig = null;
        SearchHeaderBackgroundConfig searchHeaderBackgroundConfig4 = null;
        if (iIntValue == 0 && (interfaceC1181990gks = this.LJFF.f12042m) != null && interfaceC1181990gks.LJIILL()) {
            SearchBackgroundConfig searchBackgroundConfig = this.LJFF.f;
            if (searchBackgroundConfig != null) {
                searchHeaderBackgroundConfig2 = searchBackgroundConfig.getSearchHeaderBackgroundConfig();
            } else {
                searchHeaderBackgroundConfig2 = null;
            }
            InterfaceC1174560gYt interfaceC1174560gYt2 = this.LJFF.d;
            if (interfaceC1174560gYt2 != null && interfaceC1174560gYt2.oF() && (interfaceC1174560gYt = this.LJFF.d) != null && interfaceC1174560gYt.zC0() && this.LJFF.el1()) {
                SearchBackgroundConfig searchBackgroundConfig2 = this.LJFF.f;
                if (searchBackgroundConfig2 != null && (regressionConfig2 = searchBackgroundConfig2.getRegressionConfig()) != null) {
                    searchHeaderBackgroundConfig3 = regressionConfig2.getSearchHeaderBackgroundConfig();
                }
                searchHeaderBackgroundConfig2 = searchHeaderBackgroundConfig3;
            }
            this.LJFF.hl1(searchHeaderBackgroundConfig2);
        } else if (this.LJFF.el1() && this.LJ != 1) {
            ECBgScrollHelper eCBgScrollHelper = this.LJFF;
            SearchBackgroundConfig searchBackgroundConfig3 = eCBgScrollHelper.f;
            if (searchBackgroundConfig3 != null && (regressionConfig = searchBackgroundConfig3.getRegressionConfig()) != null) {
                searchHeaderBackgroundConfig4 = regressionConfig.getSearchHeaderBackgroundConfig();
            }
            eCBgScrollHelper.hl1(searchHeaderBackgroundConfig4);
        } else {
            C1174520gYp c1174520gYpCl1 = this.LJFF.cl1();
            int i2 = this.LJ;
            this.LJFF.el1();
            c1174520gYpCl1.getClass();
            ECSearchAmbientOptAB eCSearchAmbientOptAB = ECSearchAmbientOptAB.LIZ;
            eCSearchAmbientOptAB.getClass();
            if (i2 != 12) {
                FrameLayout frameLayout = c1174520gYpCl1.LIZ;
                if (frameLayout != null) {
                    frameLayout.setVisibility(4);
                }
                FrameLayout frameLayout2 = c1174520gYpCl1.LIZIZ;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(4);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("outAmbient needRevert = ");
            SearchBackgroundConfig searchBackgroundConfig4 = this.LJFF.f;
            if (searchBackgroundConfig4 != null && (searchHeaderBackgroundConfig = searchBackgroundConfig4.getSearchHeaderBackgroundConfig()) != null && searchHeaderBackgroundConfig.getHeaderContentType() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb2.append(z2);
            Logger.d("ECAmbientOpt", StringBuilderCache.release(sb2));
            C1174520gYp c1174520gYpCl12 = this.LJFF.cl1();
            int i3 = this.LJ;
            ECBgScrollHelper eCBgScrollHelper2 = this.LJFF;
            String str = eCBgScrollHelper2.b;
            String str2 = eCBgScrollHelper2.c;
            C1174620gYz c1174620gYz = c1174520gYpCl12.LJII;
            if (c1174620gYz != null) {
                context = c1174620gYz.getContext();
            }
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && i3 != 12) {
                CapsuleTextAmbientHelper capsuleTextAmbientHelper = c1174520gYpCl12.LJIILL;
                if (capsuleTextAmbientHelper != null) {
                    capsuleTextAmbientHelper.LIZ();
                }
                if (SearchNewDesignEraAB.INSTANCE.enable()) {
                    C1174620gYz c1174620gYz2 = c1174520gYpCl12.LJII;
                    if (c1174620gYz2 != null && (editBgView2 = c1174620gYz2.getEditBgView()) != null) {
                        editBgView2.getBackground();
                    }
                    ECSearchAmbientOptAB.LIZIZ(str);
                } else {
                    C1174620gYz c1174620gYz3 = c1174520gYpCl12.LJII;
                    if (c1174620gYz3 != null && (editBgView = c1174620gYz3.getEditBgView()) != null) {
                        editBgView.setBackground(eCSearchAmbientOptAB.getNormalSearchBoxBg(str, str2));
                    }
                }
                C1174620gYz c1174620gYz4 = c1174520gYpCl12.LJII;
                if (c1174620gYz4 != null && (searchIconView = c1174620gYz4.getSearchIconView()) != null) {
                    searchIconView.setImageResource(R.drawable.__res_0x7f085655);
                }
                C1174620gYz c1174620gYz5 = c1174520gYpCl12.LJII;
                if (c1174620gYz5 != null && (scanIconView = c1174620gYz5.getScanIconView()) != null) {
                    scanIconView.setImageResource(R.drawable.__res_0x7f0855c4);
                }
                C1174620gYz c1174620gYz6 = c1174520gYpCl12.LJII;
                if (c1174620gYz6 != null && (editView = c1174620gYz6.getEditView()) != null) {
                    editView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f0601ae));
                }
                ((C1168990gPu) ViewModelProviders.of(fragmentActivity).get(C1168990gPu.class)).Yk1(c1174520gYpCl12.LJII, fragmentActivity, c1174520gYpCl12.LJIIJJI);
                ColorStateList colorStateList = c1174520gYpCl12.LJIIL;
                if (colorStateList != null) {
                    c1174520gYpCl12.LIZ(colorStateList);
                }
                DmtTabLayout dmtTabLayout = c1174520gYpCl12.LIZLLL;
                if (dmtTabLayout != null) {
                    dmtTabLayout.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f0618a1));
                }
            }
        }
        String strDl1 = this.LJFF.dl1();
        if (strDl1 != null) {
            ECBgScrollHelper eCBgScrollHelper3 = this.LJFF;
            if (!SetsKt__SetsKt.setOf((Object[]) new Integer[]{10, 11, 12}).contains(Integer.valueOf(i))) {
                eCBgScrollHelper3.j.put(strDl1, Integer.valueOf(iIntValue));
            }
        }
    }
}
