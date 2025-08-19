package com.bytedance.android.gamecp.business.gamedetail.component.basicinfo;

import X.C19619511ig;
import X.C19626811jr;
import X.C19664911q0;
import X.C19684511tA;
import X.C19685411tJ;
import X.InterfaceC19618611iX;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;

/* loaded from: classes35.dex */
public final class GameBasicInfoComponentV3 extends GameDetailComponent<C19684511tA> {
    public GameBasicInfoComponentV3() {
        super("game_info_v3");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0060 A[PHI: r11
      0x0060: PHI (r11v5 java.lang.String) = (r11v0 java.lang.String), (r11v6 java.lang.String) binds: [B:34:0x005e, B:32:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f1 A[PHI: r11 r12
      0x00f1: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v5 java.lang.String) binds: [B:34:0x005e, B:41:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x00f1: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v5 java.lang.String) binds: [B:34:0x005e, B:41:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f5 A[PHI: r11 r12 r13
      0x00f5: PHI (r11v2 java.lang.String) = (r11v1 java.lang.String), (r11v4 java.lang.String) binds: [B:72:0x00f2, B:44:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v4 java.lang.String) binds: [B:72:0x00f2, B:44:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r13v1 com.bytedance.android.gamecp.host_api.model.GameImageBundler) = 
      (r13v0 com.bytedance.android.gamecp.host_api.model.GameImageBundler)
      (r13v3 com.bytedance.android.gamecp.host_api.model.GameImageBundler)
     binds: [B:72:0x00f2, B:44:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r23, int r24, org.json.JSONObject r25) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.GameBasicInfoComponentV3.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19684511tA> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19684511tA>, Unit> function1) {
        C19626811jr c19626811jr;
        C19685411tJ c19685411tJ;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        C19619511ig c19619511ig = null;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        InterfaceC19618611iX interfaceC19618611iX2 = this.LJI;
        if (interfaceC19618611iX2 instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX2;
        }
        if (c19664911q0 == null || (c19685411tJ = c19664911q0.LIZJ) == null) {
            c19685411tJ = new C19685411tJ(0, false, false, 0);
        }
        AudienceGameDetailInfoWidgetV3 audienceGameDetailInfoWidgetV3 = new AudienceGameDetailInfoWidgetV3(c19619511ig, c19626811jr, c19685411tJ, c19664911q0);
        audienceGameDetailInfoWidgetV3.Eh(AFLambdaS397S0000000_39.get$arr$(99));
        return audienceGameDetailInfoWidgetV3;
    }
}
