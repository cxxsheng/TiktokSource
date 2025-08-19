package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.model.ExpressionSection;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rCr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583740rCr implements InterfaceC1584040rDL {
    public final boolean LIZ;
    public final C1583960rDD LIZIZ;

    @Override // X.InterfaceC1584040rDL
    public final void getPageCount() {
    }

    @Override // X.InterfaceC1584040rDL
    public final String getPageName() {
        return "system";
    }

    @Override // X.InterfaceC1584040rDL
    public final ExpressionSection LIZIZ() {
        final C1583960rDD c1583960rDD = this.LIZIZ;
        return new ExpressionSection(c1583960rDD) { // from class: X.0rCt
            public final int LIZJ;

            @Override // com.bytedance.android.livesdk.model.ExpressionSection
            public final /* bridge */ /* synthetic */ CharSequence LIZJ() {
                return "小表情";
            }

            @Override // com.bytedance.android.livesdk.model.ExpressionSection
            public final int LIZIZ() {
                return this.LIZJ;
            }

            {
                Intrinsics.checkNotNullParameter(c1583960rDD, "param");
                int i = c1583960rDD.LJ;
                this.LIZJ = i == 0 ? R.drawable.__res_0x7f086954 : i;
            }
        };
    }

    @Override // X.InterfaceC1584040rDL
    public final View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1583640rCh(context, this.LIZIZ);
    }

    public C1583740rCr(boolean z, C1583960rDD param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = z;
        this.LIZIZ = param;
    }

    @Override // X.InterfaceC1584040rDL
    public final InterfaceC1584060rDN LIZJ(Context context, final View pageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageView, "pageView");
        final boolean z = this.LIZ;
        return new InterfaceC1584060rDN(pageView, z) { // from class: X.0rCl
            public final View LIZ;
            public final boolean LIZIZ;

            @Override // X.InterfaceC1584060rDN
            public final void LIZ() {
            }

            @Override // X.InterfaceC1584060rDN
            public final void unbind() {
            }

            @Override // X.InterfaceC1584060rDN
            public final View getRootView() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1584060rDN
            public final void LIZIZ(C297770Bf2 expressionContext) {
                C1583640rCh c1583640rCh;
                Intrinsics.checkNotNullParameter(expressionContext, "expressionContext");
                View view = this.LIZ;
                if ((view instanceof C1583640rCh) && (c1583640rCh = (C1583640rCh) view) != null) {
                    InterfaceC1581650r9U value = expressionContext.Zk1().getValue();
                    if (value != null) {
                        c1583640rCh.setOnEmojiSelectListener(value);
                    }
                    c1583640rCh.E1(this.LIZIZ);
                    boolean zBooleanValue = ((Boolean) ((InterfaceC1162304Zu) expressionContext.c.LIZ(expressionContext, C297770Bf2.d[1])).getValue()).booleanValue();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1583640rCh, R.id.list);
                    if (zBooleanValue) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, (int) UIUtils.dip2Px(c1583640rCh.getContext(), 120.0f));
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, (int) UIUtils.dip2Px(c1583640rCh.getContext(), 52.0f));
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(pageView, "rootView");
                this.LIZ = pageView;
                this.LIZIZ = z;
                pageView.getContext();
            }
        };
    }
}
