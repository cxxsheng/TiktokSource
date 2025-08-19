package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload;

import X.C19615011hx;
import X.C19624511jU;
import X.C19626811jr;
import X.C19627511jy;
import X.C19664911q0;
import X.C19681511sg;
import X.InterfaceC19618611iX;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.business.GamePlatformV2Type;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NewBetaDownloadComponent extends GameDetailComponent<C19624511jU> {
    public boolean LJIIJ;

    public NewBetaDownloadComponent() {
        super("beta_download_button_v4");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C19624511jU> pureWidget, JSONObject jSONObject) {
        if (pureWidget != null) {
            if (this.LJIIJ) {
                pureWidget.a1(new NewBetaDownloadPcEffect(pureWidget.obtainStore()), AFLambdaS397S0000000_39.get$arr$(187));
            } else {
                pureWidget.a1(new C19627511jy(pureWidget.obtainStore()), AFLambdaS397S0000000_39.get$arr$(187));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r41, int r42, org.json.JSONObject r43) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19624511jU> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19624511jU>, Unit> function1) {
        C19626811jr c19626811jr;
        C19681511sg c19681511sgLJ;
        Long lLJII;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        Integer numValueOf = null;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        C19615011hx c19615011hx = GamePlatformV2Type.Companion;
        if (c19626811jr != null && (c19681511sgLJ = c19626811jr.LJ()) != null && (lLJII = c19681511sgLJ.LJII()) != null) {
            numValueOf = Integer.valueOf((int) lLJII.longValue());
        }
        c19615011hx.getClass();
        boolean zLIZ = C19615011hx.LIZ(numValueOf);
        this.LJIIJ = zLIZ;
        if (zLIZ) {
            return new NewBetaDownloadPCWidget(c19626811jr, new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 103));
        }
        return new NewBetaDownloadWidget(c19626811jr, new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 104));
    }
}
