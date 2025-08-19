package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yTA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1862930yTA extends AbstractC1862910yT8 {
    @Override // X.InterfaceC1863000yTH
    public int LIZLLL() {
        return 31;
    }

    @Override // X.AbstractC1862910yT8
    public String LJII(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        return "8";
    }

    @Override // X.AbstractC1862910yT8
    public int LJIIJJI(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        return 4;
    }

    @Override // X.AbstractC1862910yT8
    public final String LJIIIIZZ(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        String string = hintContext.getContext().getString(R.string.__res_0x7f113f69);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1862910yT8
    public final String LJIIJ(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        String string = hintContext.getContext().getString(R.string.__res_0x7f114490);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1862910yT8
    public final void LJIILLIIL(InterfaceC1862950yTC hintContext) {
        InterfaceC1863060yTN interfaceC1863060yTN;
        C1747200vSV c1747200vSVLIZIZ;
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        if ((hintContext instanceof InterfaceC1863060yTN) && (interfaceC1863060yTN = (InterfaceC1863060yTN) hintContext) != null && (c1747200vSVLIZIZ = interfaceC1863060yTN.LIZIZ()) != null) {
            c1747200vSVLIZIZ.LJIIIIZZ = true;
        }
    }

    @Override // X.AbstractC1862910yT8, X.InterfaceC1863000yTH
    public final boolean LJ(InterfaceC1862950yTC hintContext, C1862060yRl outResult) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        if (!GroupConfigsManager.LJLJI(hintContext.getConversation())) {
            return true;
        }
        return super.LJ(hintContext, outResult);
    }

    @Override // X.AbstractC1862910yT8
    public final String LJIIIZ(InterfaceC1862950yTC hintContext, int i) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        String string = hintContext.getContext().getString(R.string.__res_0x7f113f6a, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1862910yT8
    public boolean LJIILIIL(InterfaceC1862950yTC hintContext, C1862060yRl outResult) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        return LJIILJJIL(hintContext, "a:s_milestone_group_owner_identity_single", C1862780ySv.LIZ(this, hintContext.getConversation()), outResult);
    }

    @Override // X.AbstractC1862910yT8
    public final boolean LJIIL(InterfaceC1862950yTC hintContext, C1862060yRl outResult) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        CharSequence charSequenceLJIILL = LJIILL(hintContext);
        if (!TextUtils.isEmpty(charSequenceLJIILL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(hintContext.getContext().getString(R.string.__res_0x7f114491));
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            outResult.LIZ.append(strRelease);
            outResult.LIZ.append(charSequenceLJIILL);
            outResult.LIZIZ.add(new C1863050yTM(0, strRelease.length(), C1862780ySv.LIZ(this, hintContext.getConversation())));
            LJIILLIIL(hintContext);
            return false;
        }
        return true;
    }
}
