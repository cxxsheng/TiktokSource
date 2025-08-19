package X;

import Y.ACListenerS34S0200000_21;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.AladdinInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.Display;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877380YNh extends AbstractC875700YGv implements InterfaceC872890Y6a {
    public static final /* synthetic */ int B = 0;
    public final C877400YNj A;
    public final View x;
    public final SmartImageView y;
    public final DuxTextView z;

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJJII(param);
        C877400YNj c877400YNj = this.A;
        c877400YNj.getClass();
        c877400YNj.d = param;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    public C877380YNh(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.function_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.liz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.y = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.z = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hro), "findViewById(...)");
        this.A = new C877400YNj(itemView);
        C0YN2.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 8, true, true, true, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS34S0200000_21(this, itemView, 23));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // X.AbstractC875700YGv
    public final void J2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        UrlModel linkIcon;
        Display display;
        Display display2;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.A.LIZ(i, searchAggregateCommodity, LJJJIL());
        C877400YNj c877400YNj = this.A;
        c877400YNj.getClass();
        String linkDesc = null;
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(null);
        c877400YNj.LIZJ(searchResultShowMobEvent, c877400YNj.LJJJIL());
        searchResultShowMobEvent.post();
        AladdinInfo aladdinInfo = searchAggregateCommodity.getAladdinInfo();
        if (aladdinInfo != null && (display2 = aladdinInfo.getDisplay()) != null) {
            linkIcon = display2.getLinkIcon();
        } else {
            linkIcon = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(linkIcon));
        lightenImageRequestBuilderLoad.callerId(C877380YNh.class.getName());
        lightenImageRequestBuilderLoad.into(this.y);
        lightenImageRequestBuilderLoad.display();
        DuxTextView duxTextView = this.z;
        AladdinInfo aladdinInfo2 = searchAggregateCommodity.getAladdinInfo();
        if (aladdinInfo2 != null && (display = aladdinInfo2.getDisplay()) != null) {
            linkDesc = display.getLinkDesc();
        }
        duxTextView.setText(linkDesc);
    }
}
