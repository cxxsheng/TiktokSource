package X;

import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightContainerSyncData;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0rQR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592160rQR extends C1580640r7r {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final C1597380rYr c = new C1597380rYr(Zk1(HighlightContainerSyncData.class, "HighlightContainerSyncData"));

    public final WRDSSettingItem<HighlightContainerSyncData> al1() {
        return (WRDSSettingItem) this.c.LIZ(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1592160rQR.class, "highlightContainerInfo", "getHighlightContainerInfo()Lcom/bytedance/android/livesdk/interactivity/service/wrds/WRDSSettingItem;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }
}
