package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatInfo;
import com.bytedance.android.livesdk.model.ExpressionSection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581450r9A implements InterfaceC1584040rDL {
    public final FixedChatInfo LIZ;
    public final C1578560r4V LIZIZ = new ExpressionSection() { // from class: X.0r4V
        public final boolean LIZJ = true;

        @Override // com.bytedance.android.livesdk.model.ExpressionSection
        public final int LIZIZ() {
            return 0;
        }

        @Override // com.bytedance.android.livesdk.model.ExpressionSection
        public final /* bridge */ /* synthetic */ CharSequence LIZJ() {
            return "表情";
        }

        @Override // com.bytedance.android.livesdk.model.ExpressionSection
        public final boolean LIZ() {
            return this.LIZJ;
        }

        @Override // com.bytedance.android.livesdk.model.ExpressionSection
        public final void LJ(ExpressionSection.EnterType type) {
            Intrinsics.checkNotNullParameter(type, "type");
        }
    };

    @Override // X.InterfaceC1584040rDL
    public final void getPageCount() {
    }

    @Override // X.InterfaceC1584040rDL
    public final String getPageName() {
        return "unknown";
    }

    @Override // X.InterfaceC1584040rDL
    public final ExpressionSection LIZIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0r4V] */
    public C1581450r9A(FixedChatInfo fixedChatInfo) {
        this.LIZ = fixedChatInfo;
    }

    @Override // X.InterfaceC1584040rDL
    public final View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1581560r9L c1581560r9L = new C1581560r9L(context);
        c1581560r9L.setOgcFixedChatInfo(this.LIZ);
        return c1581560r9L;
    }

    @Override // X.InterfaceC1584040rDL
    public final InterfaceC1584060rDN LIZJ(Context context, View pageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageView, "pageView");
        return new C1581470r9C(pageView, true);
    }
}
