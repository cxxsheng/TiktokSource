package com.bytedance.android.gamecp.business.gamedetail.component.topheadcol;

import X.C19619511ig;
import X.C19626811jr;
import X.C19643411mX;
import X.C19660911pM;
import X.C19664911q0;
import X.C969550bEE;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TopHeadColComponent extends GameDetailComponent<C969550bEE> {
    public final C19660911pM LJIIJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopHeadColComponent(C19660911pM componentFactory) {
        super("col_v4");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        this.LJIIJ = componentFactory;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        C19626811jr c19626811jr;
        C19619511ig c19619511ig;
        String strLIZJ;
        float f;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        DetailPageViewItemProps detailPageViewItemPropsLJFF = null;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        InterfaceC19618611iX interfaceC19618611iX2 = this.LJI;
        if (interfaceC19618611iX2 instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX2;
        } else {
            c19619511ig = null;
        }
        if (jSONObject != null) {
            strLIZJ = C19643411mX.LIZJ(jSONObject);
        } else {
            strLIZJ = "";
        }
        if (jSONObject != null) {
            try {
                jSONObject.put("class", "col");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.top30.top31", "gpro7", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        detailPageViewItemPropsLJFF = this.LJIIJ.LJFF("col", jSONObject, c19619511ig, c19626811jr, z, i);
        Result.m1866constructorimpl(Unit.INSTANCE);
        if (c19619511ig != null && c19619511ig.LIZJ()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        return new C969550bEE(strLIZJ, detailPageViewItemPropsLJFF, Float.valueOf(f));
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C969550bEE> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C969550bEE>, Unit> function1) {
        C19626811jr c19626811jr;
        C19619511ig c19619511ig;
        DetailPageViewItemProps detailPageViewItemProps;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        PureWidget<DetailPageViewItemProps> pureWidgetLIZ = null;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        InterfaceC19618611iX interfaceC19618611iX2 = this.LJI;
        if (interfaceC19618611iX2 instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX2;
        } else {
            c19619511ig = null;
        }
        C969550bEE c969550bEE = (C969550bEE) this.LJ;
        if (c969550bEE != null && (detailPageViewItemProps = c969550bEE.LIZIZ) != null) {
            pureWidgetLIZ = this.LJIIJ.LIZ(detailPageViewItemProps.getType());
        }
        TopHeadColWidget topHeadColWidget = new TopHeadColWidget(c19619511ig, c19626811jr, pureWidgetLIZ);
        topHeadColWidget.Eh(AFLambdaS397S0000000_39.get$arr$(131));
        return topHeadColWidget;
    }
}
