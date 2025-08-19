package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import com.ss.android.ugc.aweme.text.NativeTextMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C686110Qow extends BaseShootModeComponent<InterfaceC686020Qon> implements InterfaceC686020Qon {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer c;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> d;
    public final C680150QfK e;
    public final C680150QfK f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> s0() {
        return this.d;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C686110Qow.class, "textApi", "getTextApi()Lcom/ss/android/ugc/gamora/recorder/text/RecordTextInputApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C686110Qow.class, "bottomApi", "getBottomApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C686110Qow.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC687500QrB
    public final void q0(C687530QrE switchEvent) {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        ((InterfaceC687770Qrc) this.e.getValue(this, g[0])).LJJLIIIIJ(false);
    }

    @Override // X.InterfaceC687500QrB
    public final void LLLZIIL(C687530QrE switchEvent) {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = g;
        ((InterfaceC687770Qrc) c680150QfK.getValue(this, kPropertyArr[0])).LJJLIIIIJ(true);
        NativeTextMobHelper.LJFF((ShortVideoContext) this.f.getValue(this, kPropertyArr[2]));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C686110Qow(ObjectContainer diContainer, AbstractC2274651Dts parentScene, CameraShootMode shootMode, Function2 registerShootMode) {
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = registerShootMode;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, InterfaceC686120Qox.class);
        this.e = c680150QfKLIZ;
        C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        ((InterfaceC686120Qox) c680150QfKLIZ.getValue(this, g[0])).Jn0(parentScene, R.id.von);
    }
}
