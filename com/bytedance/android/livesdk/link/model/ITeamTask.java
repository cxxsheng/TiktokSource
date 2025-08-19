package com.bytedance.android.livesdk.link.model;

import X.C262360A9v;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ITeamTask extends FlexModel<ITeamTask> {
    public static final C262360A9v Companion = C262360A9v.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBattleId();

    ITeamTaskConfig getTeamTaskConfig();

    Map<String, ITeamTaskInfo> getTeamTaskInfoMap();

    String getTriggerUid();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Period {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Period[] $VALUES;
        public static final Period PeriodNotice;
        public static final Period PeriodTask;
        public static final Period PeriodTips;
        public static final Period PeriodUndefined;

        public static EnumEntries<Period> getEntries() {
            return $ENTRIES;
        }

        public static Period[] values() {
            return (Period[]) $VALUES.clone();
        }

        static {
            Period period = new Period("PeriodUndefined", 0);
            PeriodUndefined = period;
            Period period2 = new Period("PeriodTips", 1);
            PeriodTips = period2;
            Period period3 = new Period("PeriodNotice", 2);
            PeriodNotice = period3;
            Period period4 = new Period("PeriodTask", 3);
            PeriodTask = period4;
            Period[] periodArr = {period, period2, period3, period4};
            $VALUES = periodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(periodArr);
        }

        public static Period valueOf(String str) {
            return (Period) Enum.valueOf(Period.class, str);
        }

        public Period(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Role {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Role[] $VALUES;
        public static final Role RoleAttacker;
        public static final Role RoleDefender;
        public static final Role RoleUndefined;

        public static EnumEntries<Role> getEntries() {
            return $ENTRIES;
        }

        public static Role[] values() {
            return (Role[]) $VALUES.clone();
        }

        static {
            Role role = new Role("RoleUndefined", 0);
            RoleUndefined = role;
            Role role2 = new Role("RoleAttacker", 1);
            RoleAttacker = role2;
            Role role3 = new Role("RoleDefender", 2);
            RoleDefender = role3;
            Role[] roleArr = {role, role2, role3};
            $VALUES = roleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(roleArr);
        }

        public static Role valueOf(String str) {
            return (Role) Enum.valueOf(Role.class, str);
        }

        public Role(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type TypeConfigurableTask;
        public static final Type TypeFansClubUserCount;
        public static final Type TypeInstantKill;
        public static final Type TypeScoreCount;
        public static final Type TypeSpecialGiftCount;
        public static final Type TypeSummitInstantKill;
        public static final Type TypeTaskCard;
        public static final Type TypeUndefined;
        public static final Type TypeUserCount;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("TypeUndefined", 0);
            TypeUndefined = type;
            Type type2 = new Type("TypeUserCount", 1);
            TypeUserCount = type2;
            Type type3 = new Type("TypeScoreCount", 2);
            TypeScoreCount = type3;
            Type type4 = new Type("TypeInstantKill", 3);
            TypeInstantKill = type4;
            Type type5 = new Type("TypeFansClubUserCount", 4);
            TypeFansClubUserCount = type5;
            Type type6 = new Type("TypeSpecialGiftCount", 5);
            TypeSpecialGiftCount = type6;
            Type type7 = new Type("TypeTaskCard", 6);
            TypeTaskCard = type7;
            Type type8 = new Type("TypeSummitInstantKill", 7);
            TypeSummitInstantKill = type8;
            Type type9 = new Type("TypeConfigurableTask", 8);
            TypeConfigurableTask = type9;
            Type[] typeArr = {type, type2, type3, type4, type5, type6, type7, type8, type9};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }
}
