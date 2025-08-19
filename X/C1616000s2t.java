package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0s2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1616000s2t {
    public static final C1616000s2t LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    public final C17GQ LIZ() {
        return (C17GQ) LIZJ.getValue(this, LIZIZ[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1616000s2t.class, "liveInterCommentConfig", "getLiveInterCommentConfig()Lcom/bytedance/android/live/revlink/impl/config/RevLiveInterComDialogConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        LIZ = new C1616000s2t();
        C0Q60 c0q60 = new C0Q60("live_intercom_comment_config", new C17GQ(), TypesJVMKt.getJavaType(Reflection.typeOf(C17GQ.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
