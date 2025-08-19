package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.model.ExpressionSection;
import com.bytedance.android.livesdk.widget.ui.subscribe.SubscribeExpressionSection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r48, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578330r48 implements InterfaceC1584040rDL {
    public final boolean LIZ;
    public final String LIZIZ;
    public final SubscribeExpressionSection LIZJ;

    @Override // X.InterfaceC1584040rDL
    public final void getPageCount() {
    }

    @Override // X.InterfaceC1584040rDL
    public final String getPageName() {
        return "unknown";
    }

    @Override // X.InterfaceC1584040rDL
    public final ExpressionSection LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1584040rDL
    public final View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1581550r9K(context, this.LIZIZ);
    }

    @Override // X.InterfaceC1584040rDL
    public final InterfaceC1584060rDN LIZJ(Context context, final View pageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageView, "pageView");
        final boolean z = this.LIZ;
        return new InterfaceC1584060rDN(pageView, z) { // from class: X.0r9D
            public final View LIZ;
            public final boolean LIZIZ;

            @Override // X.InterfaceC1584060rDN
            public final void LIZ() {
            }

            @Override // X.InterfaceC1584060rDN
            public final View getRootView() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1584060rDN
            public final void unbind() {
                View view = this.LIZ;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.livesdk.widget.ui.subscribe.SubscribeSelectPanel");
                C1581550r9K c1581550r9K = (C1581550r9K) view;
                c1581550r9K.h.dispose();
                c1581550r9K.g = null;
            }

            @Override // X.InterfaceC1584060rDN
            public final void LIZIZ(C297770Bf2 expressionContext) {
                Intrinsics.checkNotNullParameter(expressionContext, "expressionContext");
                View view = this.LIZ;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.livesdk.widget.ui.subscribe.SubscribeSelectPanel");
                C1581550r9K c1581550r9K = (C1581550r9K) view;
                InterfaceC1581650r9U value = expressionContext.Zk1().getValue();
                if (value != null) {
                    c1581550r9K.setOnSubscribeEmojiSendListener(value);
                }
                c1581550r9K.LIZIZ(this.LIZIZ);
            }

            {
                Intrinsics.checkNotNullParameter(pageView, "rootView");
                this.LIZ = pageView;
                this.LIZIZ = z;
            }
        };
    }

    public C1578330r48(boolean z, String str) {
        boolean z2;
        this.LIZ = z;
        this.LIZIZ = str;
        SubscribeExpressionSection subscribeExpressionSection = new SubscribeExpressionSection(str);
        if (InterfaceC1584170rDY.LJIL.LIZ().intValue() < 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        subscribeExpressionSection.LJFF(z2);
        this.LIZJ = subscribeExpressionSection;
    }
}
