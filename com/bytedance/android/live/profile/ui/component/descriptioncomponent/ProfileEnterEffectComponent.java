package com.bytedance.android.live.profile.ui.component.descriptioncomponent;

import X.AbstractC954790aqQ;
import X.C954840aqV;
import X.C955080aqt;
import X.InterfaceC954800aqR;
import X.InterfaceC954850aqW;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.graphics.PointF;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileEnterEffectComponent extends AbstractC954790aqQ {
    public final InterfaceC954850aqW LIZIZ;
    public Disposable LIZJ;
    public HSImageView LIZLLL;

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.EnterEffect.INSTANCE;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LIZJ() {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public ProfileEnterEffectComponent(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = this.LIZIZ.ao0().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 112), 30));
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        C955080aqt c955080aqt = (C955080aqt) interfaceC954800aqR;
        Context context = c955080aqt.getContext();
        if (context != null) {
            HSImageView hSImageView = new HSImageView(context);
            c955080aqt.addView(hSImageView);
            this.LIZLLL = hSImageView;
            GenericDraweeHierarchy hierarchy = hSImageView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FOCUS_CROP);
                hierarchy.setActualImageFocusPoint(new PointF(0.5f, 0.0f));
            }
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileEnterEffectComponent update");
        if (ProfileContextKt.LJFF(this.LIZIZ)) {
            Disposable disposable = this.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZJ = ProfileContextKt.LJII(this.LIZIZ, EnterExitStateType.ENTER_START, new ALambdaS906S0100000_22(this, 113));
        }
    }
}
