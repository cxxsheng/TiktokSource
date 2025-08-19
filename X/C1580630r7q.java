package X;

import com.bytedance.android.livesdk.interactivity.api.comment.data.IntercomChangeSyncData;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0r7q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580630r7q extends C1580640r7r {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C1597380rYr c = new C1597380rYr(Zk1(IntercomChangeSyncData.class, "IntercomChangeSyncData"));
    public boolean d;

    public final WRDSSettingItem<IntercomChangeSyncData> al1() {
        return (WRDSSettingItem) this.c.LIZ(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1580630r7q.class, "intercomStatus", "getIntercomStatus()Lcom/bytedance/android/livesdk/interactivity/service/wrds/WRDSSettingItem;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }
}
