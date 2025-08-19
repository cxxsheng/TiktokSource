package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S03, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S03 implements InterfaceC680210QfQ {
    public static final C0S04 e;
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public InterfaceC741680SwN c;
    public InfiniAudioEffectData d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC741680SwN LIZIZ() {
        InterfaceC741680SwN interfaceC741680SwN = this.c;
        if (interfaceC741680SwN != null) {
            return interfaceC741680SwN;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workingPack");
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0S04] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0S03.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
        e = new Object() { // from class: X.0S04
        };
    }

    public final void LIZJ() {
        InterfaceC741680SwN interfaceC741680SwNR5 = ((InfiniWindowsPreviewApi) this.b.getValue(this, f[0])).r5();
        Intrinsics.checkNotNullParameter(interfaceC741680SwNR5, "<set-?>");
        this.c = interfaceC741680SwNR5;
        this.d = LIZIZ().getData().getAudioEffectData();
    }

    public C0S03(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    public final void LIZ(InfiniAudioEffectData infiniAudioEffectData) {
        Intrinsics.checkNotNullParameter(infiniAudioEffectData, "infiniAudioEffectData");
        this.d = infiniAudioEffectData;
        LIZIZ().getData().setAudioEffectData(infiniAudioEffectData);
    }
}
