package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarEditBegForStayWorker;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorExtKt;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385940m3p {
    public static final C1385760m3X LIZ(InterfaceC2397861In7 dialogAbility, View anchorView) {
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        String strLIZ = C014P.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "text(...)");
        C0S0Y c0s0y = new C0S0Y(strLIZ, Integer.valueOf(R.drawable.__res_0x7f082595), true, null, new ALambdaS913S0100000_29(dialogAbility, 810), 8);
        FamiliarEditBegForStayWorker.j.getClass();
        return new C1385760m3X(ExitActionDescriptorType.ShowExitDialog, "TakePhotoExitActionDescriptorProducer", null, ExitActionDescriptorExtKt.LIZ(anchorView, CollectionsKt__CollectionsKt.listOf((Object[]) new C0S0Y[]{c0s0y, new C0S0Y(FamiliarEditBegForStayWorker.r, Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, new ALambdaS913S0100000_29(dialogAbility, 811), 12)})), 4);
    }
}
