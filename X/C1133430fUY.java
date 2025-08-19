package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fUY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133430fUY extends AbstractC1130440fPj {
    public static final /* synthetic */ int e = 0;
    public C1135110fXG c;
    public float d;

    public final void LLLJL() {
        Boolean boolValueOf;
        InterfaceC1132550fT8 interfaceC1132550fT8 = (InterfaceC1132550fT8) this.b.query(InterfaceC1132550fT8.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryAdjustPendantPosition, right=");
        if (interfaceC1132550fT8 != null) {
            boolValueOf = Boolean.valueOf(interfaceC1132550fT8.getRealStayOnRight());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        if (interfaceC1132550fT8 != null && interfaceC1132550fT8.getRealStayOnRight()) {
            interfaceC1132550fT8.LLLILZLLLI(false);
        }
    }

    @Override // X.AbstractC1130440fPj
    public final View LIZLLL(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Context context = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1135110fXG c1135110fXG = new C1135110fXG(context);
        c1135110fXG.setClipChildren(false);
        c1135110fXG.setClipToPadding(false);
        C1010403qV c1010403qV = new C1010403qV() { // from class: X.0fVV
            @Override // X.C1010403qV, X.InterfaceC1133320fUN
            public final void LIZJ(boolean z) {
                this.LIZ.LLLJL();
            }

            @Override // X.C1010403qV, X.InterfaceC1133320fUN
            public final void LJFF(int i) {
                this.LIZ.LLLJL();
            }
        };
        c1135110fXG.p.add(c1010403qV);
        c1135110fXG.q.add(c1010403qV);
        this.c = c1135110fXG;
        c1135110fXG.setPendantSizeScale(this.d);
        return c1135110fXG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1133430fUY(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        super(pendant, bContext);
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        this.d = 1.0f;
    }
}
