package com.bytedance.android.live.core.setting;

import X.C937100aNt;
import X.C937190aO2;
import X.InterfaceC937080aNr;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.concurrent.TimeUnit;

/* loaded from: classes16.dex */
public class SettingKey<T> {
    public final T debugValue;
    public final T defaultValue;
    public final String description;
    public boolean isOnlyRemote;
    public boolean isPreloadCache;
    public final String name;
    public final String[] option;
    public final boolean sticky;
    public final Type type;
    public T value;

    public T getDebugValue() {
        return this.debugValue;
    }

    public T getDefaultValue() {
        return this.defaultValue;
    }

    public String getDescription() {
        return this.description;
    }

    public String getName() {
        return this.name;
    }

    public String[] getOption() {
        return this.option;
    }

    public Type getType() {
        return this.type;
    }

    public boolean isOnlyRemote() {
        return this.isOnlyRemote;
    }

    public boolean isSticky() {
        return this.sticky;
    }

    public SettingKey(String str, String str2, T t2, T t3) {
        this(str, (Class) t2.getClass(), str2, (Object) t2, (Object) t3, false, (String[]) null);
    }

    public SettingKey(String str, String str2, T t2, T t3, boolean z) {
        this(str, t2.getClass(), str2, t2, t3, z, (String[]) null);
    }

    public SettingKey(String str, String str2, T t2, T t3, String... strArr) {
        this(str, (Class) t2.getClass(), str2, (Object) t2, (Object) t3, false, strArr);
    }

    public SettingKey(String str, String str2, T t2, T t3, boolean z, String... strArr) {
        this(str, t2.getClass(), str2, t2, t3, z, strArr);
    }

    public SettingKey(String str, Class<T> cls, String str2, T t2, T t3) {
        this(str, (Class) cls, str2, (Object) t2, (Object) t3, false, (String[]) null);
    }

    public SettingKey(String str, Class<T> cls, String str2, T t2, T t3, boolean z) {
        this(str, cls, str2, t2, t3, z, (String[]) null);
    }

    public T getValue() {
        return getSpValue();
    }

    public T getSpValue() {
        Gson gson = C937190aO2.LIZ;
        T t2 = (T) C937190aO2.LIZ(this.name, this.type, this.defaultValue, this.sticky, this.isOnlyRemote, this.isPreloadCache);
        this.value = t2;
        return t2;
    }

    private T getWarlockSpValue() {
        Gson gson = C937190aO2.LIZ;
        InterfaceC937080aNr interfaceC937080aNr = C937100aNt.LIZ;
        if (interfaceC937080aNr != null) {
            interfaceC937080aNr.LIZ();
        }
        long jNanoTime = System.nanoTime();
        this.value = (T) C937190aO2.LIZ(this.name, this.type, this.defaultValue, this.sticky, this.isOnlyRemote, this.isPreloadCache);
        TimeUnit.MICROSECONDS.convert(System.nanoTime() - jNanoTime, TimeUnit.NANOSECONDS);
        if (!C937100aNt.LIZIZ) {
            return this.value;
        }
        throw null;
    }

    public SettingKey<T> setPreloadCache(boolean z) {
        this.isPreloadCache = z;
        return this;
    }

    public SettingKey(String str, T t2) {
        this(str, t2, "");
    }

    public SettingKey(String str, Class<T> cls) {
        this(str, (Class) cls, "");
    }

    public SettingKey(String str, T t2, String str2) {
        this(str, str2, t2, t2);
    }

    public SettingKey(String str, Class<T> cls, String str2) {
        this(str, cls, str2, (Object) null, (Object) null);
    }

    public SettingKey(String str, Type type, T t2) {
        this.name = str;
        this.defaultValue = t2;
        this.debugValue = t2;
        this.type = type;
    }

    public SettingKey(String str, T t2, String str2, String... strArr) {
        this(str, str2, t2, t2, strArr);
    }

    public SettingKey(String str, Class<T> cls, String str2, boolean z) {
        this.name = str;
        this.description = str2;
        this.isOnlyRemote = z;
        this.type = cls;
    }

    public SettingKey(String str, String str2, T t2, Type type, boolean z, boolean z2) {
        this.name = str;
        this.description = str2;
        this.isOnlyRemote = z;
        this.type = type;
        this.defaultValue = t2;
        this.sticky = z2;
    }

    public SettingKey(String str, Class<T> cls, String str2, T t2, T t3, boolean z, String[] strArr) {
        this.name = str;
        this.description = str2;
        this.defaultValue = t2;
        this.debugValue = t3;
        this.type = cls;
        this.option = strArr;
        this.sticky = z;
    }

    public SettingKey(String str, String str2, T t2, Type type, boolean z, boolean z2, boolean z3) {
        this.name = str;
        this.description = str2;
        this.isOnlyRemote = z;
        this.type = type;
        this.defaultValue = t2;
        this.sticky = z2;
        this.isPreloadCache = z3;
    }
}
