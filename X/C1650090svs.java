package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0svs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650090svs {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1650090svs.class, "stickerDialogContent", "getStickerDialogContent()Lcom/bytedance/android/livesdk/gift/platform/core/ui/configuration/StickerDialogTipContent;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C1650090svs.class, "stickerCloseDialogContent", "getStickerCloseDialogContent()Lcom/bytedance/android/livesdk/gift/platform/core/ui/configuration/StickerDialogTipContent;", 1);
        Reflection.property0(propertyReference0Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("sticker_gift_information_popup_dialog_configuration", new C1650100svt("人脸礼物说明", "人脸礼物是指跟随主播脸部/肢体的礼物，包括：1）墨镜/亲吻等礼物 ；2）装饰礼物；3）大多数互动礼物等。"), TypesJVMKt.getJavaType(Reflection.typeOf(C1650100svt.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("sticker_close_gift_information_popup_dialog_configuration", new C1650100svt("关闭人脸礼物", "关闭后，观众将看不到赠送的人脸礼物特效，是否确认关闭？"), TypesJVMKt.getJavaType(Reflection.typeOf(C1650100svt.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }
}
