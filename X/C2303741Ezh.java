package X;

import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1Ezh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303741Ezh {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C2303741Ezh.class), "pageInfoFactory", "getPageInfoFactory()Lcom/bytedance/android/btm/impl/page/model/PageInfoFactory;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
    }

    public static C1F0P LIZ() {
        return (C1F0P) PageInfoStack.pageInfoFactory$delegate.getValue(PageInfoStack.Companion, LIZ[0]);
    }
}
