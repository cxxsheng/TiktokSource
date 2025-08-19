package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.downloadbtn;

import X.C19619111ic;
import X.C19623911jO;
import X.C19624111jQ;
import X.C19626811jr;
import X.C19630511kS;
import X.C19630611kT;
import X.C19643411mX;
import X.C19664911q0;
import X.C637502Ty;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.TitleRightBtnComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TitleDownloadBtnComponent extends TitleRightBtnComponent<C19630511kS> {
    public TitleDownloadBtnComponent() {
        super("title_download_button");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        final String strLIZIZ;
        final C19630611kT c19630611kT;
        final C19619111ic c19619111ic;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        if (jSONObject != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        } else {
            strLIZIZ = "";
        }
        final C19626811jr c19626811jr = null;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            c19630611kT = (C19630611kT) C637502Ty.LJII(C19630611kT.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            }
            c19619111ic = (C19619111ic) C637502Ty.LJII(C19619111ic.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        } else {
            c19630611kT = null;
            c19619111ic = null;
        }
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        }
        return new C19624111jQ(strLIZIZ, c19619111ic, c19630611kT, c19626811jr) { // from class: X.11kS
            public final String LJI;
            public final C19619111ic LJII;
            public final C19630611kT LJIIIIZZ;
            public final C19626811jr LJIIIZ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C19630511kS)) {
                    return false;
                }
                C19630511kS c19630511kS = (C19630511kS) obj;
                return Intrinsics.areEqual(this.LJI, c19630511kS.LJI) && Intrinsics.areEqual(this.LJII, c19630511kS.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19630511kS.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19630511kS.LJIIIZ);
            }

            public final int hashCode() {
                int iHashCode = this.LJI.hashCode() * 31;
                C19619111ic c19619111ic2 = this.LJII;
                int iHashCode2 = (iHashCode + (c19619111ic2 == null ? 0 : c19619111ic2.hashCode())) * 31;
                C19630611kT c19630611kT2 = this.LJIIIIZZ;
                int iHashCode3 = (iHashCode2 + (c19630611kT2 == null ? 0 : c19630611kT2.hashCode())) * 31;
                C19626811jr c19626811jr2 = this.LJIIIZ;
                return iHashCode3 + (c19626811jr2 != null ? c19626811jr2.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TitleDownloadButtonItemProps(buttonID=");
                sb.append(this.LJI);
                sb.append(", buttonData=");
                sb.append(this.LJII);
                sb.append(", buttonStyle=");
                sb.append(this.LJIIIIZZ);
                sb.append(", buttonCommonData=");
                sb.append(this.LJIIIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(strLIZIZ, c19619111ic, c19630611kT, c19626811jr, 25);
                Intrinsics.checkNotNullParameter(strLIZIZ, "buttonID");
                this.LJI = strLIZIZ;
                this.LJII = c19619111ic;
                this.LJIIIIZZ = c19630611kT;
                this.LJIIIZ = c19626811jr;
            }
        };
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19630511kS> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19630511kS>, Unit> function1) {
        C19626811jr c19626811jr;
        C19623911jO c19623911jO;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        boolean z = false;
        if (c19664911q0 == null || (c19623911jO = c19664911q0.LJII) == null) {
            c19623911jO = new C19623911jO(0);
        }
        if (c19626811jr != null && c19626811jr.LJII()) {
            z = true;
        }
        return new TitleDownloadBtnWidget(c19623911jO, c19626811jr, z, new ALambdaS923S0100000_39(this, ReportExperiment.MASK_REPORT));
    }
}
