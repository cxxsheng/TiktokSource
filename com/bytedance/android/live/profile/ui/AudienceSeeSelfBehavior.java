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
import X.C954840aqV;
import X.C955220ar7;
import X.C955310arG;
import X.InterfaceC953490aoK;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.user.DressSuitInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.SubscribeInfo;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.NewLiveProfileDialogFragment;
import com.bytedance.android.live.profile.event.SpreadStateType;
import com.bytedance.android.live.profile.standard.honour.ProfileStandardHonourWallComponent;
import com.bytedance.android.live.profile.ui.base.BaseUiBehavior;
import com.bytedance.android.live.profile.ui.component.ProfileTextInfoComponent;
import com.bytedance.android.live.profile.ui.component.base.DataAssembler;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS135S0110000_22;
import kotlin.jvm.internal.ALambdaS63S0010000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AudienceSeeSelfBehavior extends BaseUiBehavior {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceSeeSelfBehavior(NewLiveProfileDialogFragment fragment, C955220ar7 type) {
        super(fragment, type);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.android.live.profile.ui.base.BaseUiBehavior
    public final DataAssembler<? extends C946100acP> LJI(ProfileTextInfoComponent component, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(user, "user");
        super.LJI(component, user);
        if (!(component instanceof DataAssembler)) {
            return null;
        }
        component.LJIIJ(new C951280akl(5), new ALambdaS853S0100000_22(this, 321));
        final Fragment fragment = this.LIZ;
        final C954840aqV c954840aqV = this.LJIIJ;
        component.LJIIL(new InterfaceC953490aoK<C951280akl>(fragment, c954840aqV) { // from class: X.0apq
            public final InterfaceC954850aqW LIZ;

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(c954840aqV, "profileContext");
                this.LIZ = c954840aqV;
            }

            @Override // X.InterfaceC953490aoK
            public final void LIZ(View view, NewProfileUser user2, C951280akl data) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(user2, "user");
                Intrinsics.checkNotNullParameter(data, "data");
                if (this.LIZ.aa0()) {
                    MiddlewareLiveLogger.inst().sendLog("livesdk_my_live_profile_card_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_area", "fans")), IRoom.class, C274780Aj3.class);
                    PropertyOwner<C954440apr> propertyOwner = this.LIZ.getEventHub().LIZ;
                    SpreadStateType spreadStateType = propertyOwner.c.LIZ;
                    SpreadStateType spreadStateType2 = SpreadStateType.Close;
                    if (spreadStateType == spreadStateType2) {
                        propertyOwner.LIZJ(new C954440apr(SpreadStateType.Open));
                    } else {
                        if (spreadStateType != SpreadStateType.Open) {
                            return;
                        }
                        propertyOwner.LIZJ(new C954440apr(spreadStateType2));
                    }
                }
            }
        });
        return component;
    }

    @Override // com.bytedance.android.live.profile.ui.base.BaseUiBehavior
    public final DataAssembler<? extends C946100acP> LJIIIIZZ(C953290ao0 component, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(user, "user");
        String strLIZIZ = C946050acK.LIZIZ(user);
        if (strLIZIZ == null) {
            strLIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11a7a2);
        }
        Intrinsics.checkNotNull(strLIZIZ);
        component.LJIIIZ(new C951280akl(2, strLIZIZ));
        return component;
    }

    @Override // com.bytedance.android.live.profile.ui.base.BaseUiBehavior
    public final DataAssembler LJFF(NewProfileUser user, ProfileStandardHonourWallComponent component) {
        boolean z;
        String name;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(user, "user");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a3ce);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        component.LJIIIZ(new C951210ake(0, strLJJIII, true));
        SubscribeInfo subscribeInfo = user.subscribeInfo;
        if (subscribeInfo != null) {
            z = subscribeInfo.isMember;
        } else {
            z = false;
        }
        component.LJIIJ(new C951340akr(true, false, z, 2), new C955310arG(user));
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a3cc);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        component.LJIIIZ(new C951210ake(2, strLJJIII2, true));
        DressSuitInfo dressSuitInfo = user.getDressSuitInfo();
        if (dressSuitInfo == null || (name = dressSuitInfo.getName()) == null) {
            name = "装扮";
        }
        component.LJIIJ(new C951210ake(5, name, true), new ALambdaS853S0100000_22(user, 320));
        component.LJIIL(new C953680aod(this.LIZ, this.LIZJ));
        component.LJIIJJI(new ALambdaS906S0100000_22(user, 106));
        return component;
    }

    @Override // com.bytedance.android.live.profile.ui.base.BaseUiBehavior
    public final DataAssembler LJ(NewProfileUser user, DataAssembler component) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(user, "user");
        boolean zAa0 = this.LJIIJ.aa0();
        component.LJIIJ(new C946090acO(-1, false, "", 0, 0, 0, 56), new ALambdaS135S0110000_22(user, zAa0, 9));
        component.LJIIJ(new C946090acO(11, false, "", 0, 0, 0, 56), new ALambdaS135S0110000_22(user, zAa0, 10));
        component.LJIIJ(new C946090acO(12, false, " 我的权益", 0, R.drawable.__res_0x7f086aa2, 0, 48), new ALambdaS63S0010000_22(zAa0, 11));
        component.LJIIJ(new C946090acO(13, false, "去开播", UtilityKotlinExtentionsKt.LJIIJ(68), 0, 0, 56), new ALambdaS63S0010000_22(zAa0, 12));
        component.LJIIL(new C953700aof(this.LIZ, this.LIZJ));
        return component;
    }
}
