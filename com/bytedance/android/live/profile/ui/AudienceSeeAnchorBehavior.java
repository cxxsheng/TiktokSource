package com.bytedance.android.live.profile.ui;

import X.C1621630sBy;
import X.C946050acK;
import X.C946090acO;
import X.C946100acP;
import X.C951210ake;
import X.C951280akl;
import X.C951340akr;
import X.C953290ao0;
import X.C953680aod;
import X.C953700aof;
import X.C955220ar7;
import X.C955310arG;
import com.bytedance.android.live.base.model.user.DressSuitInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.profile.NewLiveProfileDialogFragment;
import com.bytedance.android.live.profile.standard.honour.ProfileStandardHonourWallComponent;
import com.bytedance.android.live.profile.ui.base.BaseUiBehavior;
import com.bytedance.android.live.profile.ui.component.base.DataAssembler;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AudienceSeeAnchorBehavior extends BaseUiBehavior {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceSeeAnchorBehavior(NewLiveProfileDialogFragment fragment, C955220ar7 type) {
        super(fragment, type);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.android.live.profile.ui.base.BaseUiBehavior
    public final DataAssembler<? extends C946100acP> LJIIIIZZ(C953290ao0 component, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(user, "user");
        String strLIZIZ = C946050acK.LIZIZ(user);
        String str = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        component.LJIIIZ(new C951280akl(2, strLIZIZ));
        String strLIZ = C946050acK.LIZ(user);
        if (strLIZ == null) {
            strLIZ = "";
        }
        component.LJIIJ(new C951280akl(3, strLIZ), AFLambdaS320S0000000_22.get$arr$(408));
        String strLIZ2 = C946050acK.LIZ(user);
        if (strLIZ2 != null) {
            str = strLIZ2;
        }
        component.LJIIJ(new C951280akl(6, str), AFLambdaS320S0000000_22.get$arr$(409));
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a30f);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        component.LJIIJ(new C951280akl(7, strLJJIII), new ALambdaS853S0100000_22(user, 317));
        return component;
    }

    @Override // com.bytedance.android.live.profile.ui.base.BaseUiBehavior
    public final DataAssembler LJ(NewProfileUser user, DataAssembler component) {
        C946090acO c946090acO;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(user, "user");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a308);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        component.LJIIIZ(new C946090acO(0, false, strLJJIII, 0, 0, 0, 56));
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119573);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        component.LJIIJ(new C946090acO(14, false, strLJJIII2, 0, 0, 0, 56), new ALambdaS853S0100000_22(this, 313));
        if (this.LIZJ.ll1()) {
            c946090acO = new C946090acO(1, false, null, 0, 0, 0, 62);
        } else {
            c946090acO = new C946090acO(2, true, null, 0, R.drawable.__res_0x7f086b0c, 0, 22);
        }
        component.LJIIJ(c946090acO, new ALambdaS853S0100000_22(this, 314));
        component.LJIIIZ(new C946090acO(3, true, null, 0, R.drawable.__res_0x7f086b0e, 0, 22));
        component.LJIIL(new C953700aof(this.LIZ, this.LIZJ));
        return component;
    }

    @Override // com.bytedance.android.live.profile.ui.base.BaseUiBehavior
    public final DataAssembler LJFF(NewProfileUser user, ProfileStandardHonourWallComponent component) {
        String name;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(user, "user");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a3ce);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        component.LJIIIZ(new C951210ake(0, strLJJIII, 4));
        component.LJIIJ(new C951340akr(true, true, false, 4), new C955310arG(user));
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a3cc);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        component.LJIIIZ(new C951210ake(2, strLJJIII2, true));
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a3e9);
        Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
        component.LJIIJ(new C951210ake(4, strLJJIII3, true), new ALambdaS853S0100000_22(user, 315));
        DressSuitInfo dressSuitInfo = user.getDressSuitInfo();
        if (dressSuitInfo == null || (name = dressSuitInfo.getName()) == null) {
            name = "装扮";
        }
        component.LJIIJ(new C951210ake(5, name, true), new ALambdaS853S0100000_22(user, 316));
        component.LJIIL(new C953680aod(this.LIZ, this.LIZJ));
        component.LJIIJJI(new ALambdaS906S0100000_22(user, 104));
        return component;
    }
}
