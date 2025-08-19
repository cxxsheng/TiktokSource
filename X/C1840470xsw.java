package X;

import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor;
import com.ss.android.ugc.aweme.im.sdk.abtest.SelectionPanelMaxSelectCountSettings;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance.RecentShareListEntrance;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840470xsw {
    public static void LIZ(ContactParams.Builder builder, final Context context, boolean z, Function1 function1, Function2 function2, LinkedHashSet linkedHashSet, Function0 oldLogic, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        LinkedHashSet linkedHashSet2 = null;
        if ((i & 4) != 0) {
            function1 = null;
        }
        if ((i & 8) != 0) {
            function2 = null;
        }
        if ((i & 16) == 0) {
            linkedHashSet2 = linkedHashSet;
        }
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oldLogic, "oldLogic");
        if (ABTestSelectPanelUIRefactor.LIZIZ(z)) {
            EnterRelationEntrance[] enterRelationEntranceArr = new EnterRelationEntrance[1];
            C1840800xtT c1840800xtT = new C1840800xtT();
            if (function1 != null) {
                function1.invoke(c1840800xtT);
            }
            if (!z) {
                c1840800xtT.LIZIZ = Integer.valueOf(R.color.__res_0x7f06010b);
            }
            InterfaceC1840970xtk interfaceC1840970xtk = new InterfaceC1840970xtk() { // from class: X.0xsz
                @Override // X.InterfaceC1840970xtk
                public final boolean LIZ(C1034390cuo panelEventBeforeInterceptor) {
                    Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                    if (Intrinsics.areEqual(panelEventBeforeInterceptor.LIZIZ, Boolean.TRUE)) {
                        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                        List<IMContact> list = panelEventBeforeInterceptor.LIZJ;
                        if (list != null) {
                            linkedHashSet3.addAll(list);
                        }
                        if (linkedHashSet3.size() + 1 > SelectionPanelMaxSelectCountSettings.LIZ()) {
                            DuxToast.showText(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, Integer.valueOf(SelectionPanelMaxSelectCountSettings.LIZ())));
                            return true;
                        }
                    }
                    return false;
                }
            };
            C1840770xtQ c1840770xtQ = new C1840770xtQ();
            c1840770xtQ.LIZ = c1840800xtT.LIZ;
            c1840770xtQ.LIZIZ = interfaceC1840970xtk;
            c1840770xtQ.LIZJ = c1840800xtT.LIZIZ;
            enterRelationEntranceArr[0] = new RecentShareListEntrance(c1840770xtQ, linkedHashSet2, null);
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(enterRelationEntranceArr);
            if (function2 != null) {
                function2.invoke(listMutableListOf, Boolean.valueOf(ABTestSelectPanelUIRefactor.LIZJ(z)));
            }
            builder.LIZ(new EntranceParams(listMutableListOf, null, false, 6, null));
            return;
        }
        oldLogic.invoke();
    }
}
