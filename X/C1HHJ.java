package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.KtExtensionsKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.BtnPropertyStruct;
import com.ss.ugc.aweme.GuideBtnStruct;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HHJ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HHJ extends C1HHK {
    public final Context LJ;
    public final C1HHO LJFF;
    public C1HHM LJI;
    public final C1080740e7Z LJII;
    public final View LJIIIIZZ;
    public final DmtTextView LJIIIZ;
    public final ImageView LJIIJ;
    public final C1HHN LJIIJJI;

    public final void LJ() {
        float fIntValue;
        int width;
        float fIntValue2;
        Integer numValueOf;
        View view;
        Integer numValueOf2;
        Context context = this.LJ;
        C1HHN c1hhn = this.LJIIJJI;
        if (c1hhn != null && (numValueOf2 = Integer.valueOf(c1hhn.LJIJ())) != null && numValueOf2.intValue() != 0) {
            fIntValue = numValueOf2.intValue();
        } else {
            fIntValue = 260.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(context, fIntValue);
        Object parent = this.LJIIIIZZ.getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            width = view.getWidth();
        } else {
            width = iDip2Px;
        }
        if (width != 0) {
            iDip2Px = Math.min(width, iDip2Px);
        }
        Context context2 = this.LJ;
        C1HHN c1hhn2 = this.LJIIJJI;
        if (c1hhn2 != null && (numValueOf = Integer.valueOf(c1hhn2.LJIIIIZZ())) != null && numValueOf.intValue() != 0) {
            fIntValue2 = numValueOf.intValue();
        } else {
            fIntValue2 = 34.0f;
        }
        int iDip2Px2 = (int) UIUtils.dip2Px(context2, fIntValue2);
        ViewGroup.LayoutParams layoutParams = this.LJIIIIZZ.getLayoutParams();
        layoutParams.width = iDip2Px;
        layoutParams.height = iDip2Px2;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZLLL(X.C1080140e6b r9) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HHJ.LIZLLL(X.0e6b):android.view.View");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HHJ(Context ctx, C1080030e6Q actionHandler, C1HHM config, C1080740e7Z param) {
        String aid;
        String aid2;
        Integer numValueOf;
        GuideBtnStruct guideBtnStruct;
        List<BtnPropertyStruct> list;
        BtnPropertyStruct btnPropertyStruct;
        super(actionHandler, config, param);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(param, "param");
        this.LJ = ctx;
        this.LJFF = actionHandler;
        this.LJI = config;
        this.LJII = param;
        Aweme aweme = param.LIZ.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        String strLIZ = KtExtensionsKt.LIZ(aid);
        if (strLIZ != null) {
            Map<String, Integer> map = C1HHM.LJIILL;
            if (aweme != null && (guideBtnStruct = aweme.guideBtn) != null && (list = guideBtnStruct.buttons) != null && (btnPropertyStruct = list.get(0)) != null) {
                numValueOf = Integer.valueOf(btnPropertyStruct.status);
            } else {
                numValueOf = null;
            }
            C20224513y4.LIZJ(map, strLIZ, Integer.valueOf(C0G0D.LJI(numValueOf)));
        }
        C1HHM c1hhm = this.LJI;
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        this.LIZLLL = C1HHL.LIZ(c1hhm, aid2);
        View viewInflate = View.inflate(ctx, R.layout.__res_0x7f0d1051, null);
        this.LJIIIIZZ = viewInflate;
        this.LJIIIZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bqb);
        this.LJIIJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
        this.LJIIJJI = this.LJI.LJII(LIZ());
    }
}
