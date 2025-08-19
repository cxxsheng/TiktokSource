package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QIZ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QIZ {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0QIZ.class, "aioLinkWorkerThreadWhiteList", "getAioLinkWorkerThreadWhiteList()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("aiolink_worker_thread_white_list", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"core.service.NativeHostService", "webcast.revenue.biz.foundation.SettingService", "webcast.revenue.biz.foundation.StorageService", "webcast.revenue.biz.foundation.NetworkService", "webcast.revenue.biz.user.UserService", "webcast.revenue.biz.room.RoomService"}), TypesJVMKt.getJavaType(Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(String.class)))), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
