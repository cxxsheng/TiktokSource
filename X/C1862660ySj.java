package X;

import android.text.SpannableStringBuilder;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ySj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862660ySj implements InterfaceC1863000yTH {
    @Override // X.InterfaceC1863000yTH
    public final int LIZLLL() {
        return 33;
    }

    @Override // X.InterfaceC1863000yTH
    public final List<Integer> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(10);
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZIZ(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
    }

    @Override // X.InterfaceC1863000yTH
    public final boolean LJ(InterfaceC1862950yTC hintContext, C1862060yRl outResult) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIIIIZZ) {
            return true;
        }
        Conversation conversation = hintContext.getConversation();
        if (!C1731340v2v.LIZJ(conversation)) {
            return true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113ce0));
        outResult.LIZIZ.add(new C1863050yTM(0, spannableStringBuilder.length(), C1862780ySv.LIZ(this, conversation)));
        outResult.LIZ.append((CharSequence) spannableStringBuilder);
        return false;
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZJ(InterfaceC1862950yTC interfaceC1862950yTC, InterfaceC1863000yTH interfaceC1863000yTH, C1862060yRl c1862060yRl) {
        C1862780ySv.LIZIZ(interfaceC1862950yTC, c1862060yRl, interfaceC1863000yTH);
    }
}
