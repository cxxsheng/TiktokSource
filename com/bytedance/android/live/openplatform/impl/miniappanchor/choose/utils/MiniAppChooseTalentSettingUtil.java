package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.utils;

import X.C1621630sBy;
import X.InterfaceC1485280oe3;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_MINIAPP_TALENT_MOUNT_MODULE_SHOW;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MiniAppChooseTalentSettingUtil {
    public static final SharedPrefHelper LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type MINIAPP;
        public static final Type TALENT;
        public final int value;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("MINIAPP", 0, 0);
            MINIAPP = type;
            Type type2 = new Type("TALENT", 1, 1);
            TALENT = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, int i2) {
            this.value = i2;
        }
    }

    static {
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
        Intrinsics.checkNotNullExpressionValue(sharedPrefHelperLIZIZ, "from(...)");
        LIZ = sharedPrefHelperLIZIZ;
    }

    public static boolean LIZIZ() {
        Boolean value = LIVE_MINIAPP_TALENT_MOUNT_MODULE_SHOW.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public static int LIZ() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("miniapp_mount_module_uid_key:");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        sb.append(currentUserIdStr);
        return LIZ.LJFF(StringBuilderCache.release(sb), Type.MINIAPP.getValue());
    }
}
