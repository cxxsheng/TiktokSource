package com.bytedance.android.gamecp.business.gamedetail.base.config;

import X.InterfaceC19625111ja;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ImmediatePlayBtnConfig {
    public final Type LIZ;
    public final InterfaceC19625111ja LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type CloudGame;
        public static final Type MiniGame;
        public static final Type MiniPlay;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("CloudGame", 0);
            CloudGame = type;
            Type type2 = new Type("MiniGame", 1);
            MiniGame = type2;
            Type type3 = new Type("MiniPlay", 2);
            MiniPlay = type3;
            Type[] typeArr = {type, type2, type3};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public final int LIZ() {
        return this.LIZIZ.LIZIZ(this.LIZ);
    }

    public ImmediatePlayBtnConfig(Type type, InterfaceC19625111ja btnUIStyle) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(btnUIStyle, "btnUIStyle");
        this.LIZ = type;
        this.LIZIZ = btnUIStyle;
    }
}
