package com.bytedance.android.gamecp.business.gamedetail.component.basicinfo;

import X.C19619511ig;
import X.C19626811jr;
import X.C19664911q0;
import X.C19682511sq;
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
public final class GameBasicInfoComponentV4 extends GameDetailComponent<C19682511sq> {
    public GameBasicInfoComponentV4() {
        super("game_info_v4");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0060 A[PHI: r11
      0x0060: PHI (r11v5 java.lang.String) = (r11v0 java.lang.String), (r11v6 java.lang.String) binds: [B:34:0x005e, B:32:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011f A[PHI: r4
      0x011f: PHI (r4v3 com.bytedance.android.gamecp.host_api.model.ImageModel) = 
      (r4v2 com.bytedance.android.gamecp.host_api.model.ImageModel)
      (r4v6 com.bytedance.android.gamecp.host_api.model.ImageModel)
     binds: [B:83:0x011c, B:75:0x0100] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012a A[PHI: r19
      0x012a: PHI (r19v1 java.lang.String) = (r19v0 java.lang.String), (r19v3 java.lang.String) binds: [B:90:0x0127, B:62:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0132 A[PHI: r11 r12
      0x0132: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v5 java.lang.String) binds: [B:34:0x005e, B:41:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v5 java.lang.String) binds: [B:34:0x005e, B:41:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0137 A[PHI: r11 r12 r13
      0x0137: PHI (r11v2 java.lang.String) = (r11v1 java.lang.String), (r11v4 java.lang.String) binds: [B:96:0x0133, B:44:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x0137: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v4 java.lang.String) binds: [B:96:0x0133, B:44:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x0137: PHI (r13v1 com.bytedance.android.gamecp.host_api.model.GameImageBundler) = 
      (r13v0 com.bytedance.android.gamecp.host_api.model.GameImageBundler)
      (r13v3 com.bytedance.android.gamecp.host_api.model.GameImageBundler)
     binds: [B:96:0x0133, B:44:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r25, int r26, org.json.JSONObject r27) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.GameBasicInfoComponentV4.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19682511sq> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19682511sq>, Unit> function1) {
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
        AudienceGameDetailInfoWidgetV4 audienceGameDetailInfoWidgetV4 = new AudienceGameDetailInfoWidgetV4(c19619511ig, c19626811jr, c19685411tJ);
        audienceGameDetailInfoWidgetV4.Eh(AFLambdaS397S0000000_39.get$arr$(100));
        return audienceGameDetailInfoWidgetV4;
    }
}
