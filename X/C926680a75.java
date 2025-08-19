package X;

import Y.ACListenerS29S1100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiOpCardStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a75, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926680a75 extends AbstractC926700a77 {
    public final InterfaceC1477705jg i;
    public final ViewGroup j;
    public final SmartImageView k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f2720m;

    @Override // X.AbstractC926700a77
    public final void z2() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h, R.color.__res_0x7f060095);
        this.l.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        this.f2720m.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    @Override // X.AbstractC926700a77
    public final void x2(Aweme aweme, int i) {
        PoiOpCardStruct poiOpCardStruct;
        List<String> urlList;
        super.x2(aweme, i);
        int iLIZ = C930110aCc.LIZ(this.h);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, new LinearLayout.LayoutParams(iLIZ, iLIZ));
        if (aweme != null && (poiOpCardStruct = aweme.getPoiOpCardStruct()) != null) {
            UrlModel cover = poiOpCardStruct.getCover();
            if (cover != null && (urlList = cover.getUrlList()) != null && !urlList.isEmpty() && cover != null) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C928120a9P.LIZ(context, this.k, cover, aweme, true, iLIZ, iLIZ);
                return;
            }
            this.k.setImageResource(R.color.__res_0x7f060056);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C926680a75(View itemView, String str, InterfaceC1477705jg interfaceC1477705jg) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.i = interfaceC1477705jg;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vd7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fcv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.k = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ehv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.l = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f2720m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.b = smartImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS29S1100000_2(this, str, 33));
    }
}
