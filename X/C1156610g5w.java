package X;

import com.bytedance.ug.sdk.luckydog.api.eventsample.LuckyEventSampleManager;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0g5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156610g5w {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1156610g5w.class), "instance", "getInstance()Lcom/bytedance/ug/sdk/luckydog/api/eventsample/LuckyEventSampleManager;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
    }

    public static LuckyEventSampleManager LIZ() {
        Lazy lazy = LuckyEventSampleManager.LJFF;
        KProperty[] kPropertyArr = LIZ;
        return (LuckyEventSampleManager) lazy.getValue();
    }
}
