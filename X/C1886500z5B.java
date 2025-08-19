package X;

import com.bytedance.android.ec.core.imagex.opt.ECImageMultiSizeReuseOpt;
import com.bytedance.android.ec.core.imagex.opt.ImageXModifyConfig;
import com.bytedance.android.ec.core.imagex.tmplConv.TmplConvConfig;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0z5B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886500z5B {
    public static final /* synthetic */ KProperty<Object>[] LIZ;

    public final TmplConvConfig LIZIZ() {
        return (TmplConvConfig) TmplConvConfig.LJIIL.getValue(this, LIZ[0]);
    }

    public static boolean LIZ() {
        if (!TmplConvConfig.LJIIZILJ.getValue().booleanValue() && !TmplConvConfig.LJIJ.getValue().booleanValue()) {
            ECImageMultiSizeReuseOpt.LIZ.getClass();
            if (!ECImageMultiSizeReuseOpt.LIZLLL()) {
                ImageXModifyConfig.LJIIIIZZ.getClass();
                if (!ImageXModifyConfig.LJIIIZ.getValue().booleanValue()) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1886500z5B.class, "tmplConfig", "getTmplConfig()Lcom/bytedance/android/ec/core/imagex/tmplConv/TmplConvConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1886500z5B.class, "formatConfig", "getFormatConfig()Lcom/bytedance/android/ec/core/imagex/tmplConv/TmplConvConfig;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1886500z5B.class, "globalMather", "getGlobalMather()Lcom/bytedance/android/ec/core/imagex/tmplConv/GlobalMather;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1886500z5B.class, "editUrlGlobalMather", "getEditUrlGlobalMather()Lcom/bytedance/android/ec/core/imagex/tmplConv/GlobalMather;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1886500z5B.class, "bigImageCacheOptMather", "getBigImageCacheOptMather()Lcom/bytedance/android/ec/core/imagex/tmplConv/GlobalMather;", 0);
        Reflection.property1(propertyReference1Impl5);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }
}
