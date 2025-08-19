package X;

import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U8N, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U8N implements C0U6X {
    public final /* synthetic */ InfiniSlideLogicComponent<C0UA5> LIZ;

    public C0U8N(InfiniSlideLogicComponent<C0UA5> infiniSlideLogicComponent) {
        this.LIZ = infiniSlideLogicComponent;
    }

    @Override // X.C0U6X
    public final void LIZ(GenericTemplate genericTemplate) {
        this.LIZ.YD0(genericTemplate);
    }

    public final void LIZIZ(String currentEffectUUIDInNle) {
        Intrinsics.checkNotNullParameter(currentEffectUUIDInNle, "currentEffectUUIDInNle");
        this.LIZ.a1(currentEffectUUIDInNle);
    }
}
