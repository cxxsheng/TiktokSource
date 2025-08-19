package X;

import Y.AObjectS157S0100000_19;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBoxCursorExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBoxCursorScopeExp;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163220gGb implements InterfaceC1162390gFG {
    public static final /* synthetic */ int LIZLLL = 0;
    public final SearchComponentContext LIZ;
    public final InterfaceC1163310gGk LIZIZ;
    public final boolean LIZJ;

    @Override // X.InterfaceC1162390gFG
    public final void onPause() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onResume() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onStart() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onStop() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void unBind() {
    }

    public final View LIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = this.LIZ.LIZ.getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            return viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus();
        }
        return null;
    }

    public final void LIZIZ() {
        if (((Boolean) SearchInputBoxCursorExperiment.LIZ.getValue()).booleanValue() || !this.LIZJ) {
            View viewLIZ = LIZ();
            if (viewLIZ instanceof EditText) {
                ((TextView) viewLIZ).setCursorVisible(false);
            }
        }
        if (this.LIZ.LIZJ().Fl1()) {
            View viewLIZ2 = LIZ();
            if (viewLIZ2 instanceof SearchEditText) {
                ((SearchEditText) viewLIZ2).setCursorVisible(false);
            }
        }
    }

    public final void LIZJ() {
        View viewLIZ = LIZ();
        if (viewLIZ instanceof EditText) {
            if (viewLIZ instanceof SearchEditText) {
                if (!this.LIZ.LIZJ().Fl1()) {
                    ((SearchEditText) viewLIZ).setCursorVisible(true);
                    return;
                }
                return;
            }
            ((TextView) viewLIZ).setCursorVisible(true);
        }
    }

    @Override // X.InterfaceC1162390gFG
    public final void onBind() {
        this.LIZIZ.N41(this.LIZ.LIZ, new AObjectS157S0100000_19(this, 80));
        this.LIZIZ.Jm(this.LIZ.LIZ, new AObjectS157S0100000_19(this, 81));
    }

    public C1163220gGb(SearchComponentContext context, InterfaceC1163310gGk component) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = context;
        this.LIZIZ = component;
        List<String> list = SearchInputBoxCursorScopeExp.LIZ;
        SearchEnterParam searchEnterParam = context.LIZIZ().a;
        if ((searchEnterParam != null && searchEnterParam.getSearchStyle() != null && CollectionsKt___CollectionsKt.contains((List) SearchInputBoxCursorScopeExp.LIZIZ.getValue(), searchEnterParam.getSearchStyle())) || (((List) SearchInputBoxCursorScopeExp.LIZIZ.getValue()).contains(LiveAudienceAvatarConfig.DEFAULT) && C1168140gOX.LJIIJJI(searchEnterParam))) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
    }
}
