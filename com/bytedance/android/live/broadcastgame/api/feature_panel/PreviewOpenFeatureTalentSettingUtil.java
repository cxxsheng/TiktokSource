package com.bytedance.android.live.broadcastgame.api.feature_panel;

import O.O;
import X.C1621630sBy;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PreviewOpenFeatureTalentSettingUtil {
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

    public static void LIZ(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            LIZ.LJIIJ(Integer.valueOf(type.getValue()), O.C("miniapp_mount_module_uid_key:", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.api.fea1.pre64", "recmou1mod2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
