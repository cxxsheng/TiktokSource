package X;

import cn.everphoto.core.cvinfo.logic.EffectPlatformModelConfig;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wD7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776100wD7 implements InterfaceC1876760ypT {
    public final InterfaceC1876500yp3 LIZ;
    public final ArrayList<String> LIZIZ;
    public final EffectPlatformModelConfig LIZJ;

    @Override // X.InterfaceC1876850ypc
    public final void LIZ() {
        this.LIZJ.LIZ();
    }

    @Override // X.InterfaceC1876760ypT
    public final InterfaceC1876710ypO LIZIZ() {
        this.LIZJ.LIZIZ();
        return new C1876380yor(this);
    }

    public C1776100wD7(InterfaceC1875480ynP epDependEffectPlatform, InterfaceC1876500yp3 epDependExperimentConfig) {
        Intrinsics.checkNotNullParameter(epDependEffectPlatform, "epDependEffectPlatform");
        Intrinsics.checkNotNullParameter(epDependExperimentConfig, "epDependExperimentConfig");
        this.LIZ = epDependExperimentConfig;
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("tt_face", "tt_face_extra", "tt_face_attribute_age", "tt_face_attribute_exp", "tt_face_attribute_extra", "tt_c1_small", "tt_c1_det", "tt_videoCls", "tt_after_effect");
        this.LIZIZ = arrayListArrayListOf;
        this.LIZJ = new EffectPlatformModelConfig(arrayListArrayListOf, epDependEffectPlatform);
    }
}
