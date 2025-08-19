package com.bytedance.android.live.profile.profilecontext;

import X.AbstractC21097717aW;
import X.C0UXU;
import X.C1635900sYz;
import X.C21097817aX;
import X.C955810as4;
import X.InterfaceC21062317Nq;
import X.InterfaceC953550aoQ;
import X.InterfaceC956700atV;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.bytedance.android.live.profile.model.LifecycleStateType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes16.dex */
public final class ProfileContextUseCase {
    public final InterfaceC956700atV LIZ;
    public final Map<String, C21097817aX> LIZIZ;
    public final PropertyOwner<C955810as4> LIZJ;
    public final PropertyOwner<C0UXU> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public final C21097817aX LIZ() {
        ProfileCustomSkin profileCustomSkin;
        String str;
        InterfaceC953550aoQ interfaceC953550aoQJo;
        ProfileSkin profileSkin = this.LIZ.I().mProfileSkin;
        AbstractC21097717aW abstractC21097717aWLIZ = null;
        if (profileSkin == null || (profileCustomSkin = profileSkin.skin) == null || (str = profileCustomSkin.dressId) == null) {
            return null;
        }
        if (((LinkedHashMap) this.LIZIZ).get(str) == null) {
            Map<String, C21097817aX> map = this.LIZIZ;
            InterfaceC21062317Nq interfaceC21062317NqLIZIZ = C1635900sYz.LIZIZ();
            if (interfaceC21062317NqLIZIZ != null && (interfaceC953550aoQJo = interfaceC21062317NqLIZIZ.jo()) != null) {
                abstractC21097717aWLIZ = interfaceC953550aoQJo.LIZ(str, Reflection.getOrCreateKotlinClass(C21097817aX.class));
            }
            map.put(str, abstractC21097717aWLIZ);
        }
        return (C21097817aX) ((LinkedHashMap) this.LIZIZ).get(str);
    }

    public ProfileContextUseCase(InterfaceC956700atV profileViewModel) {
        Intrinsics.checkNotNullParameter(profileViewModel, "profileViewModel");
        this.LIZ = profileViewModel;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new PropertyOwner<>(new C955810as4(EnterExitStateType.INIT), AFLambdaS435S0000000_22.get$arr$(52));
        this.LIZLLL = new PropertyOwner<>(new C0UXU(LifecycleStateType.INIT), AFLambdaS435S0000000_22.get$arr$(53));
    }
}
