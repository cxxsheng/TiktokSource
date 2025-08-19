package X;

import android.content.Context;
import com.ss.android.ugc.aweme.discover.absettings.DynamicCardMarginRefactorAB;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892160YsV extends C892200YsZ {
    public AbstractC892220Ysb LIZJ = new C892190YsY() { // from class: X.0YsW
        @Override // X.C892190YsY, X.AbstractC892220Ysb
        public final int LIZJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (!SearchIterationCodeSettings.LIZIZ("fix_lynx_card_width_margin")) {
                return C14HI.LIZIZ(context, null, null);
            }
            return -1;
        }

        @Override // X.C892190YsY, X.AbstractC892220Ysb
        public final float LIZIZ(int i, Context context, Integer num) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (((Boolean) DynamicCardMarginRefactorAB.LIZ.getValue()).booleanValue() && num != null) {
                return super.LIZIZ(i - (num.intValue() * 2), context, num);
            }
            return super.LIZIZ(i - (SearchUiQualityUpgradeHelper.LIZ() * 2), context, num);
        }
    };

    @Override // X.C892200YsZ, X.InterfaceC861170Xjc
    public final AbstractC892220Ysb LIZ() {
        return this.LIZJ;
    }

    @Override // X.C892200YsZ
    public final void LJ(AbstractC892220Ysb abstractC892220Ysb) {
        Intrinsics.checkNotNullParameter(abstractC892220Ysb, "<set-?>");
        this.LIZJ = abstractC892220Ysb;
    }
}
