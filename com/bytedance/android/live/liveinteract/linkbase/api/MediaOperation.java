package com.bytedance.android.live.liveinteract.linkbase.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes52.dex */
public final class MediaOperation {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Action {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Action[] $VALUES;
        public static final Action CLOSE;
        public static final Action OPEN;
        public final int value;

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }

        static {
            Action action = new Action("CLOSE", 0, 0);
            CLOSE = action;
            Action action2 = new Action("OPEN", 1, 1);
            OPEN = action2;
            Action[] actionArr = {action, action2};
            $VALUES = actionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public Action(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type CAMERA;
        public static final Type MIC;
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
            Type type = new Type("CAMERA", 0, 0);
            CAMERA = type;
            Type type2 = new Type("MIC", 1, 1);
            MIC = type2;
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
}
