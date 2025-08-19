package X;

import com.bytedance.oscar.common.view.ui.case_.OscarCaseListActivity;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0WTH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WTH {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C0WTH.class), "fileMgr", "getFileMgr$common_debug()Lcom/bytedance/oscar/filecache/service/ICacheDir;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
    }

    public static InterfaceC857810XeC LIZ() {
        Lazy lazy = OscarCaseListActivity.b;
        KProperty[] kPropertyArr = LIZ;
        return (InterfaceC857810XeC) lazy.getValue();
    }
}
