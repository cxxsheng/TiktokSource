package X;

import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324641FsJ extends AbstractC2324271Fri<C2324831Fsc> implements InterfaceC1830370xce {
    public final TextView c;
    public final View d;
    public final /* synthetic */ C2324631FsI e;

    @Override // X.AbstractC2324271Fri
    public final View i2() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1830370xce
    public final int LLZ() {
        C2324831Fsc c2324831Fsc = (C2324831Fsc) this.b;
        if (c2324831Fsc != null) {
            return c2324831Fsc.LJI;
        }
        return 0;
    }

    @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    public final void onBind(Object obj) {
        C2324831Fsc data = (C2324831Fsc) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        super.onBind(data);
        C2322421Foj.LIZLLL(this.c, this.e.LIZ, data.LJFF);
    }

    @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw
    public final void h2(Object obj, List payloads) {
        C2324831Fsc data = (C2324831Fsc) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.h2(data, payloads);
        C2322421Foj.LIZLLL(this.c, this.e.LIZ, data.LJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324641FsJ(C2324631FsI c2324631FsI, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = c2324631FsI;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gm_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
