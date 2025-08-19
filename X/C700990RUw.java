package X;

import X.C701010RUy;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.CKBeautyContextImpl;
import com.ss.android.ugc.aweme.CKBeautyEffectManager;
import com.ss.android.ugc.aweme.DefaultBeautyDataApiImpl;
import com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0RUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700990RUw implements C0RFH {
    public final CKBeautyContextImpl LIZ;
    public final C0RF7 LIZIZ;
    public final C698310RKo LIZJ;

    @Override // X.C0RFH
    public final CKBeautyContextImpl LIZ() {
        return this.LIZ;
    }

    @Override // X.C0RFH
    public final C0RF7 LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0RFH
    public final C698310RKo LIZJ() {
        return this.LIZJ;
    }

    public C700990RUw(CKBeautyContextImpl beautyContext, DefaultBeautyDataApiImpl beautyDataApi, CKBeautyBusinessManagerImpl business, InterfaceC1373870lkM ckBeautyEffectOperation, CKBeautyEffectManager effectManager) {
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        Intrinsics.checkNotNullParameter(beautyDataApi, "beautyDataApi");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(ckBeautyEffectOperation, "ckBeautyEffectOperation");
        Intrinsics.checkNotNullParameter(effectManager, "effectManager");
        this.LIZ = beautyContext;
        this.LIZIZ = beautyDataApi;
        this.LIZJ = new C698310RKo(beautyContext, business);
        ckBeautyEffectOperation.LIZ();
        effectManager.LIZ.LJ(new ALambdaS900S0100000_16(effectManager, 36));
        effectManager.LIZ.LJIIJ().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.CKBeautyEffectManager$registerObserve$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C701010RUy) obj).LIZIZ;
            }
        }).observe(effectManager.LIZIZ, Lifecycle.State.STARTED, new ALambdaS900S0100000_16(effectManager, 37));
    }
}
