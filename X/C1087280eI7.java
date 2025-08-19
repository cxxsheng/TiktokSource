package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eI7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087280eI7 extends AbstractC1089880eMJ {
    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082d2f);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.MAKE_GROUP_PUBLIC.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141c7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        String str;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        if (c1089860eMH != null) {
            str = c1089860eMH.LJIIL;
        } else {
            str = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && IMProxy.get().getShareService().LJZI(conversationLJII)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            C1087320eIB c1087320eIBLJJIZ = IMProxy.get().getGroupService().LJJIZ();
            if (c1087320eIBLJJIZ != null) {
                c1087320eIBLJJIZ.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("MakeGroupPublicFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }
}
