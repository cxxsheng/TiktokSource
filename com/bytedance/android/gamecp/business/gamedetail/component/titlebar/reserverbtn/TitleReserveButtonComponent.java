package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.reserverbtn;

import X.C0QPY;
import X.C19626811jr;
import X.C19638211lh;
import X.C19642611mP;
import X.C19643411mX;
import X.C19649311nU;
import X.C19649911na;
import X.C19664911q0;
import X.C637502Ty;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.TitleRightBtnComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TitleReserveButtonComponent extends TitleRightBtnComponent<C19649311nU> {
    public TitleReserveButtonComponent() {
        super("title_reserve_button");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strLIZIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        boolean z2;
        if (jSONObject != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        } else {
            strLIZIZ = "";
        }
        C19626811jr c19626811jr = null;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            C19642611mP c19642611mP = (C19642611mP) C637502Ty.LJII(C19642611mP.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (c19642611mP != null) {
                InterfaceC19618611iX interfaceC19618611iX = this.LJII;
                if (interfaceC19618611iX instanceof C19626811jr) {
                    c19626811jr = (C19626811jr) interfaceC19618611iX;
                }
                Long lLIZ = c19642611mP.LIZ();
                if (lLIZ != null && lLIZ.longValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return new C19649311nU(strLIZIZ, c19642611mP, c19626811jr, new C0QPY(z2, false));
            }
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19649311nU> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19649311nU>, Unit> function1) {
        C19626811jr c19626811jr;
        AudienceReverseBtnConfig.BtnUIStyle btnUIStyle;
        C19649911na c19649911na;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        if (c19664911q0 == null || (c19649911na = c19664911q0.LIZ) == null || (btnUIStyle = c19649911na.LIZJ) == null) {
            btnUIStyle = new AudienceReverseBtnConfig.BtnUIStyle(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }
        AudienceReverseUnsupportBtnConfig.BtnUIStyle btnUIStyle2 = new AudienceReverseUnsupportBtnConfig.BtnUIStyle(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        boolean z = false;
        z = false;
        if (c19626811jr != null && c19626811jr.LJII()) {
            C19638211lh c19638211lhLIZJ = c19626811jr.LIZJ();
            if (c19638211lhLIZJ != null && c19638211lhLIZJ.LJIIIIZZ()) {
                btnUIStyle = new AudienceReverseBtnConfig.BtnUIStyleV3(null, null, null, null, 15, null);
                btnUIStyle2 = new AudienceReverseUnsupportBtnConfig.BtnUIStyleV3(null, null, null, null, null, 31, null);
            } else {
                final int i = z ? 1 : 0;
                btnUIStyle = new AudienceReverseBtnConfig.BtnUIStyle(i) { // from class: X.121N
                    public final Function1<AudienceReverseBtnConfig.State, Integer> LJIIJJI;
                    public final Function1<AudienceReverseBtnConfig.State, Integer> LJIIL;
                    public final Function1<AudienceReverseBtnConfig.State, Integer> LJIILIIL;
                    public final Function1<AudienceReverseBtnConfig.State, Integer> LJIILJJIL;

                    @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
                    public final Function1<AudienceReverseBtnConfig.State, Integer> LIZ() {
                        return this.LJIIJJI;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
                    public final Function1<AudienceReverseBtnConfig.State, Integer> LIZJ() {
                        return this.LJIIL;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
                    public final Function1<AudienceReverseBtnConfig.State, Integer> LJI() {
                        return this.LJIILIIL;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
                    public final Function1<AudienceReverseBtnConfig.State, Integer> LJII() {
                        return this.LJIILJJIL;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
                        AFLambdaS397S0000000_39 getBackground = AFLambdaS397S0000000_39.get$arr$(42);
                        AFLambdaS397S0000000_39 getColor = AFLambdaS397S0000000_39.get$arr$(43);
                        AFLambdaS397S0000000_39 getTextSizeDp = AFLambdaS397S0000000_39.get$arr$(44);
                        AFLambdaS397S0000000_39 getTextWeight = AFLambdaS397S0000000_39.get$arr$(45);
                        Intrinsics.checkNotNullParameter(getBackground, "getBackground");
                        Intrinsics.checkNotNullParameter(getColor, "getColor");
                        Intrinsics.checkNotNullParameter(getTextSizeDp, "getTextSizeDp");
                        Intrinsics.checkNotNullParameter(getTextWeight, "getTextWeight");
                        this.LJIIJJI = getBackground;
                        this.LJIIL = getColor;
                        this.LJIILIIL = getTextSizeDp;
                        this.LJIILJJIL = getTextWeight;
                    }
                };
                btnUIStyle2 = new AudienceReverseUnsupportBtnConfig.BtnUIStyleV2(null, null, null, null, null, 31, null);
            }
        }
        if (c19626811jr != null && c19626811jr.LJII()) {
            z = true;
        }
        TitleReserveButtonWidget titleReserveButtonWidget = new TitleReserveButtonWidget(btnUIStyle2, btnUIStyle, z, function1);
        titleReserveButtonWidget.l = new ALambdaS923S0100000_39(this, 253);
        return titleReserveButtonWidget;
    }
}
