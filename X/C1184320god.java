package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.InstantAddressInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.search.mob.BaseInstantAddressMobEvent;
import com.ss.android.ugc.aweme.search.mob.InstantAddressShowMobEvent;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS202S1100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0god, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1184320god extends AbstractC1184280goZ<RecyclerView.ViewHolder> {
    public final Fragment A;
    public InstantAddressInfo B;
    public SmartImageView C;
    public DuxTextView D;
    public DuxTextView E;
    public ConstraintLayout F;
    public ViewGroup.MarginLayoutParams G;

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
        InstantAddressShowMobEvent instantAddressShowMobEvent = new InstantAddressShowMobEvent();
        L2(instantAddressShowMobEvent);
        instantAddressShowMobEvent.post();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1184320god(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(contextRequireContext);
        this.A = fragment;
    }

    public final void L2(BaseInstantAddressMobEvent baseInstantAddressMobEvent) {
        Object showAddress;
        String addressSource;
        String searchKeyword;
        InstantAddressInfo instantAddressInfo = this.B;
        if (instantAddressInfo == null || (showAddress = instantAddressInfo.getShowAddress()) == null) {
            showAddress = "0";
        }
        baseInstantAddressMobEvent.LJJI("show_address", showAddress.toString());
        Intrinsics.checkNotNull(baseInstantAddressMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseInstantAddressMobEvent");
        InstantAddressInfo instantAddressInfo2 = this.B;
        if (instantAddressInfo2 == null || (addressSource = instantAddressInfo2.getAddressSource()) == null) {
            addressSource = "LBS";
        }
        baseInstantAddressMobEvent.LJJI("address_source", addressSource);
        Intrinsics.checkNotNull(baseInstantAddressMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseInstantAddressMobEvent");
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity != null) {
            searchKeyword = searchAggregateCommodity.getSearchKeyword();
        } else {
            searchKeyword = null;
        }
        baseInstantAddressMobEvent.LJJZ(searchKeyword);
        baseInstantAddressMobEvent.LJJIJIIJI(C0YNF.LIZLLL(getContext()));
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String buttonText;
        DuxTextView duxTextView;
        String buttonTextColor;
        String textColor;
        String text;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView, false);
        J2();
        this.C = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.t2x);
        this.D = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._6__res_0x7f0a0588);
        this.E = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bqb);
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lv2);
        this.F = constraintLayout;
        String iconUrl = null;
        if (constraintLayout != null) {
            layoutParams = constraintLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        this.G = marginLayoutParams;
        this.B = searchAggregateCommodity.getInstantLocationCard();
        this.p = searchAggregateCommodity;
        DuxTextView duxTextView2 = this.D;
        if (duxTextView2 != null) {
            duxTextView2.setText("请添加收货地址");
        }
        DuxTextView duxTextView3 = this.E;
        if (duxTextView3 != null) {
            duxTextView3.setText("添加");
        }
        InstantAddressInfo instantAddressInfo = this.B;
        if (instantAddressInfo != null && instantAddressInfo.getText() != null) {
            DuxTextView duxTextView4 = this.D;
            if (duxTextView4 != null) {
                InstantAddressInfo instantAddressInfo2 = this.B;
                if (instantAddressInfo2 != null) {
                    text = instantAddressInfo2.getText();
                } else {
                    text = null;
                }
                duxTextView4.setText(text);
            }
            SmartImageView smartImageView = this.C;
            if (smartImageView != null) {
                InstantAddressInfo instantAddressInfo3 = this.B;
                if (instantAddressInfo3 != null) {
                    iconUrl = instantAddressInfo3.getIconUrl();
                }
                smartImageView.setImageURI(iconUrl);
            }
            InstantAddressInfo instantAddressInfo4 = this.B;
            if (instantAddressInfo4 != null && (textColor = instantAddressInfo4.getTextColor()) != null) {
                GifImageSpanUtilsKt.tryCatch(new ALambdaS202S1100000_26(this, textColor, 0), AFLambdaS353S0000000_1.get$arr$(280));
            }
            InstantAddressInfo instantAddressInfo5 = this.B;
            if (instantAddressInfo5 != null && (buttonTextColor = instantAddressInfo5.getButtonTextColor()) != null) {
                GifImageSpanUtilsKt.tryCatch(new ALambdaS202S1100000_26(this, buttonTextColor, 1), AFLambdaS353S0000000_1.get$arr$(280));
            }
            InstantAddressInfo instantAddressInfo6 = this.B;
            if (instantAddressInfo6 != null && (buttonText = instantAddressInfo6.getButtonText()) != null && (duxTextView = this.E) != null) {
                duxTextView.setText(buttonText);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS50S0100000_13(this, 84));
            return;
        }
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        ViewExtensionsKt.makeGone(itemView2);
    }
}
