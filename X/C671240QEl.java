package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671240QEl {
    public static final C671240QEl LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C671240QEl.class, "liveLinkRevGameSetting", "getLiveLinkRevGameSetting()Lcom/bytedance/android/live/revlink/impl/settings/LiveLinkRevGameSetting;", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        LIZ = new C671240QEl();
        C0Q60 c0q60 = new C0Q60("live_rev_link_game", new C319330CWy(), TypesJVMKt.getJavaType(Reflection.typeOf(C319330CWy.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
