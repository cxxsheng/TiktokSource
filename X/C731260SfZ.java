package X;

import com.bytedance.objectcontainer.ObjectContainer;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SfZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731260SfZ implements C1FGI, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680160QfL b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C731260SfZ.class, "voiceCloneApi", "getVoiceCloneApi()Lcom/ss/android/ugc/aweme/tools/infini/voiceclone/InfiniVoiceCloneApi;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    public C731260SfZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC731270Sfa.class);
    }

    @Override // X.C1FGI
    public final void d5(boolean z) {
        InterfaceC731270Sfa interfaceC731270Sfa = (InterfaceC731270Sfa) this.b.getValue(this, c[0]);
        if (interfaceC731270Sfa != null) {
            interfaceC731270Sfa.d5(z);
        }
    }

    @Override // X.C1FGI
    public final void w8(int i) {
        InterfaceC731270Sfa interfaceC731270Sfa = (InterfaceC731270Sfa) this.b.getValue(this, c[0]);
        if (interfaceC731270Sfa != null) {
            interfaceC731270Sfa.w8(i);
        }
    }

    @Override // X.C1FGI
    public final void U3(String speakerId, List<String> effectIds, Function0<Unit> onSuccess, Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(speakerId, "speakerId");
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        InterfaceC731270Sfa interfaceC731270Sfa = (InterfaceC731270Sfa) this.b.getValue(this, c[0]);
        if (interfaceC731270Sfa != null) {
            interfaceC731270Sfa.U3(speakerId, effectIds, onSuccess, onFail);
        }
    }
}
