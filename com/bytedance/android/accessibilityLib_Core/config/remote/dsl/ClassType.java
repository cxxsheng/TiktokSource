package com.bytedance.android.accessibilityLib_Core.config.remote.dsl;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class ClassType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClassType[] $VALUES;
    public static final ClassType Button;
    public static final ClassType Default;
    public static final ClassType EditText;
    public final Lazy<String> className;
    public final String value;

    public static EnumEntries<ClassType> getEntries() {
        return $ENTRIES;
    }

    public final Lazy<String> getClassName() {
        return this.className;
    }

    public final String getValue() {
        return this.value;
    }

    public static ClassType[] values() {
        return (ClassType[]) $VALUES.clone();
    }

    static {
        ClassType classType = new ClassType("Default", 0, "default", LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(5)));
        Default = classType;
        ClassType classType2 = new ClassType("Button", 1, "button", LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(6)));
        Button = classType2;
        ClassType classType3 = new ClassType("EditText", 2, "edittext", LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(7)));
        EditText = classType3;
        ClassType[] classTypeArr = {classType, classType2, classType3};
        $VALUES = classTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(classTypeArr);
    }

    public static ClassType valueOf(String str) {
        return (ClassType) Enum.valueOf(ClassType.class, str);
    }

    public ClassType(String str, int i, String str2, Lazy lazy) {
        this.value = str2;
        this.className = lazy;
    }
}
