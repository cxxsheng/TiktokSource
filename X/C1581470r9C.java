package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581470r9C implements InterfaceC1584060rDN {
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
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.livesdk.widget.ui.ogc.OGCFixedSelectPanel");
        C1581560r9L c1581560r9L = (C1581560r9L) view;
        c1581560r9L.e.dispose();
        c1581560r9L.d = null;
    }

    @Override // X.InterfaceC1584060rDN
    public final void LIZIZ(C297770Bf2 expressionContext) {
        Intrinsics.checkNotNullParameter(expressionContext, "expressionContext");
        View view = this.LIZ;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.livesdk.widget.ui.ogc.OGCFixedSelectPanel");
        C1581560r9L c1581560r9L = (C1581560r9L) view;
        InterfaceC1581650r9U value = expressionContext.Zk1().getValue();
        if (value != null) {
            c1581560r9L.setOnSubscribeEmojiSendListener(value);
        }
        c1581560r9L.LIZ(this.LIZIZ);
    }

    public C1581470r9C(View rootView, boolean z) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        this.LIZIZ = z;
    }
}
