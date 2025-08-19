package X;

import com.bytedance.android.livesdk.gift.model.CardLockInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0szL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652240szL {
    public static final /* synthetic */ KProperty<Object>[] LIZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1652240szL.class, "localIconBitmap", "getLocalIconBitmap(Lcom/bytedance/android/livesdk/gift/model/DIYGiftCardInfo;)Ljava/lang/String;", 1);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1652240szL.class, "giftToolbarFrame", "getGiftToolbarFrame(Lcom/bytedance/android/livesdk/gift/model/DIYGiftCardInfo;)Lcom/bytedance/android/livesdk/gift/model/CaptureAssemblyGiftFrame;", 1);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1652240szL.class, "giftCellFrame", "getGiftCellFrame(Lcom/bytedance/android/livesdk/gift/model/DIYGiftCardInfo;)Lcom/bytedance/android/livesdk/gift/model/CaptureAssemblyGiftFrame;", 1);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1652240szL.class, "isRecommend", "isRecommend(Lcom/bytedance/android/livesdk/gift/model/DIYGiftCardInfo;)Ljava/lang/Boolean;", 1);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1652240szL.class, "isNewCard", "isNewCard(Lcom/bytedance/android/livesdk/gift/model/DIYGiftCardInfo;)Ljava/lang/Boolean;", 1);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1652240szL.class, "isLocal", "isLocal(Lcom/bytedance/android/livesdk/gift/model/DIYGiftCardInfo;)Ljava/lang/Boolean;", 1);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        KProperty<Object>[] kPropertyArr = {mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6};
        LIZ = kPropertyArr;
        new C17UM(new C17P3(kPropertyArr[0].getName()));
        new C17UM(new C17P3(kPropertyArr[1].getName()));
        new C17UM(new C17P3(kPropertyArr[2].getName()));
        new C17UM(new C17P3(kPropertyArr[3].getName()));
        new C17UM(new C17P3(kPropertyArr[4].getName()));
        new C17UM(new C17P3(kPropertyArr[5].getName()));
    }

    public static final boolean LIZ(DIYGiftCardInfo dIYGiftCardInfo) {
        CardLockInfo lockInfo;
        Intrinsics.checkNotNullParameter(dIYGiftCardInfo, "<this>");
        if (dIYGiftCardInfo.getLockInfo() == null || ((lockInfo = dIYGiftCardInfo.getLockInfo()) != null && lockInfo.getLockStatus() == CardLockInfo.Companion.LockStatus.UNLOCKED.getV())) {
            return true;
        }
        return false;
    }
}
