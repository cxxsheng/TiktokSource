package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16JL, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16JL implements InterfaceC1071440dsZ {
    public final Context LIZ;
    public final View LIZIZ;
    public final ConstraintLayout LIZJ;
    public final FeedAnchorLayout LIZLLL;
    public Aweme LJ;
    public String LJFF;
    public int LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public JSONObject LJIIJ;

    @Override // X.InterfaceC1071440dsZ
    public final ConstraintLayout getRootView() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1071440dsZ
    public final void LIZLLL() {
        this.LJIIIIZZ = "graphic_minidetail";
        this.LIZLLL.setPreviousFromPage("graphic_minidetail");
    }

    @Override // X.InterfaceC1071440dsZ
    public final void LIZ(JSONObject jSONObject) {
        this.LJIIJ = jSONObject;
    }

    @Override // X.InterfaceC1071440dsZ
    public final void LIZIZ(String str) {
        this.LJIIIZ = str;
    }

    @Override // X.InterfaceC1071440dsZ
    public final void LJFF(int i) {
        this.LIZLLL.setPoiMaxWidth(i);
    }

    @Override // X.InterfaceC1071440dsZ
    public final void LJ(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL.setExtraClickListener(listener);
    }

    public C16JL(ViewGroup tagContainer) {
        Intrinsics.checkNotNullParameter(tagContainer, "tagContainer");
        Context context = tagContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZ = context;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d213f, tagContainer);
        this.LIZIZ = viewInflate;
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.root);
        this.LIZJ = constraintLayout;
        this.LIZLLL = (FeedAnchorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4cd_res_0x7f0ac509);
        this.LJFF = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null) {
            float systemFontScale = iLargeFontModeServiceLIZ.getSystemFontScale();
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.height = (int) iLargeFontModeServiceLIZ.getSpecialDipSize(marginLayoutParams.height / systemFontScale);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, marginLayoutParams);
        }
        if (context instanceof FragmentActivity) {
            new ALambdaS946S0100000_9(this, 9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    @Override // X.InterfaceC1071440dsZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r11, com.ss.android.ugc.aweme.feed.model.Aweme r12, java.lang.String r13, java.lang.String r14, boolean r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16JL.LIZJ(int, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, boolean):void");
    }
}
