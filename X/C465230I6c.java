package X;

import com.bytedance.badger.BadgerCore;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0I6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465230I6c {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C465230I6c.class), "instance", "getInstance()Lcom/bytedance/badger/BadgerCore;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
    }

    public static BadgerCore LIZ() {
        Lazy lazy = BadgerCore.instance$delegate;
        KProperty[] kPropertyArr = LIZ;
        return (BadgerCore) lazy.getValue();
    }
}
