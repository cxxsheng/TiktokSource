package X;

import com.bytedance.ies.android.rifle.IRifleAdConfig;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.depend.rifle.RifleAdConfigImpl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0qB4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544190qB4 {
    public static final /* synthetic */ KProperty[] LIZIZ;
    public final C1544220qB7 LIZ = new AbstractC1544210qB6<InterfaceC1541270q6M>() { // from class: X.0qB7
        @Override // X.AbstractC1544210qB6
        public final InterfaceC1541270q6M LIZ() {
            IRifleAdConfig rifleAdConfigImpl;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRifleAdConfig.class, false);
            if (serviceFromMap != null) {
                rifleAdConfigImpl = (IRifleAdConfig) serviceFromMap;
            } else {
                rifleAdConfigImpl = new RifleAdConfigImpl();
            }
            return rifleAdConfigImpl.getSettingDepend();
        }
    };

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1544190qB4.class), "settingDepend", "getSettingDepend()Lcom/bytedance/ies/android/rifle/initializer/depend/global/ISettingDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
    }
}
