package X;

import com.bytedance.ilasdk.jni.DeviceInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1867630yak {
    public static final DeviceInfo LIZ(C1867640yal c1867640yal) {
        Intrinsics.checkNotNullParameter(c1867640yal, "<this>");
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setMemory_(c1867640yal.LIZLLL());
        deviceInfo.setTemp_(c1867640yal.LJFF());
        deviceInfo.setBattery_(c1867640yal.LIZ());
        deviceInfo.setCpu_usage_(c1867640yal.LIZJ());
        deviceInfo.setCpu_process_usage_(c1867640yal.LIZIZ());
        deviceInfo.setMemory_usage_(c1867640yal.LJ());
        return deviceInfo;
    }
}
