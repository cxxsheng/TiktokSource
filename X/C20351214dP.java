package X;

import com.bytedance.android.livesdk.gift.platform.business.giftwall.GiftWallPreRequestManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.14dP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20351214dP {
    public static final /* synthetic */ KProperty<Object>[] LIZ;

    public final boolean LIZ() {
        return GiftWallPreRequestManager.f6516m.getValue(this, LIZ[0]).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20351214dP.class, "ENABLE_GIFT_WALL_PRE_REQUEST", "getENABLE_GIFT_WALL_PRE_REQUEST()Z", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20351214dP.class, "GIFT_WALL_IMAGE_OPT_CONFIG", "getGIFT_WALL_IMAGE_OPT_CONFIG()Lcom/bytedance/android/livesdk/gift/platform/business/giftwall/GiftWallPreRequestManager$Companion$GiftWallImageOpt;", 0);
        Reflection.property1(propertyReference1Impl2);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }
}
