package com.bytedance.android.live.profile.standard.honour.items.dressup;

import X.C0W7A;
import X.C953930ap2;
import X.InterfaceC954850aqW;
import android.view.View;
import com.bytedance.android.live.base.model.user.DressSuitInfo;
import com.bytedance.android.live.base.model.user.HonorWallElement;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileText;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DressUpBusinessAreaViewHolder extends C953930ap2 implements C0W7A {
    public boolean c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 302));

    @Override // X.C0W7A
    public final void setDressIconAlpha(float f) {
        View view;
        if (!this.c && (view = (View) this.d.getValue()) != null) {
            view.setAlpha(f);
        }
    }

    @Override // X.C0W7A
    public final void setDressIconScale(float f) {
        if (this.c) {
            return;
        }
        View view = (View) this.d.getValue();
        if (view != null) {
            view.setScaleX(f);
        }
        View view2 = (View) this.d.getValue();
        if (view2 != null) {
            view2.setScaleY(f);
        }
    }

    @Override // X.C953930ap2, X.InterfaceC953990ap8
    public final void LJIIJJI(ProfileText profileText, HonorWallElement elementInfo, NewProfileUser profileUser, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        Intrinsics.checkNotNullParameter(profileUser, "profileUser");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        super.LJIIJJI(profileText, elementInfo, profileUser, profileContext);
        DressSuitInfo dressSuitInfo = profileUser.getDressSuitInfo();
        if (dressSuitInfo != null && dressSuitInfo.getScene() == 1) {
            this.c = true;
        }
    }
}
