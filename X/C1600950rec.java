package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0rec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600950rec {
    public static final String LIZ;
    public static final C1601200rf1 LIZIZ;
    public static final C1601190rf0 LIZJ;

    static {
        String value = new SettingKey<String>() { // from class: X.0Unk
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value;
        C1601200rf1 value2 = new SettingKey<C1601200rf1>() { // from class: X.0rf2
            {
                new C1601200rf1();
                new C1601200rf1();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LIZIZ = value2;
        C1601190rf0 value3 = new SettingKey<C1601190rf0>() { // from class: X.0rf3
            {
                new C1601190rf0();
                new C1601190rf0();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        LIZJ = value3;
    }

    @JvmStatic
    public static final boolean LIZ(IRoom iRoom, boolean z) {
        IRoomAuthStatus roomAuthStatus;
        String str;
        if (z || iRoom == null || (roomAuthStatus = iRoom.getRoomAuthStatus()) == null || !roomAuthStatus.isLandscapeDynamicSpeedStrategyEnable() || (str = LIZ) == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        return true;
    }
}
