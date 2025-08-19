package X;

import com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalSyncData;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0rTV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594060rTV extends C1580640r7r {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final C1597380rYr c = new C1597380rYr(Zk1(GeneralCarnivalSyncData.class, "GeneralCarnivalSyncData"));

    public final WRDSSettingItem<GeneralCarnivalSyncData> al1() {
        return (WRDSSettingItem) this.c.LIZ(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1594060rTV.class, "carnivalMessage", "getCarnivalMessage()Lcom/bytedance/android/livesdk/interactivity/service/wrds/WRDSSettingItem;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }
}
