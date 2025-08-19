package com.bytedance.android.gamecp.common.setting;

import X.C919070Zuo;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.lang.reflect.Type;

/* loaded from: classes16.dex */
public class SettingKey<T> {
    public final T debugValue;
    public final T defaultValue;
    public final String description;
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

    public SettingKey(String str, String str2, T t2) {
        this(str, t2.getClass(), str2, t2, t2, false, null);
    }

    public SettingKey(String str, String str2, T t2, T t3) {
        this(str, t2.getClass(), str2, t2, t3, false, null);
    }

    public SettingKey(String str, String str2, T t2, T t3, String... strArr) {
        this(str, t2.getClass(), str2, t2, t3, false, strArr);
    }

    public T getSpValue() {
        Gson gson = C919070Zuo.LIZ;
        if (isBasicType(this.type)) {
            this.value = (T) HostProxy.getHostService().getLiveService().getLiveSettingValue(this.name, this.type, this.defaultValue, this.value, Boolean.valueOf(this.sticky));
        } else {
            T t2 = (T) GsonProtectorUtils.fromJson(C919070Zuo.LIZ, (String) HostProxy.getHostService().getLiveService().getLiveSettingValue(this.name, String.class, "", null, Boolean.valueOf(this.sticky)), this.type);
            if (t2 == null) {
                t2 = this.defaultValue;
            }
            this.value = t2;
        }
        if (this.value == null) {
            this.value = this.defaultValue;
        }
        return this.value;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public T getValue() {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.common.setting.SettingKey.getValue():java.lang.Object");
    }

    private boolean isBasicType(Type type) {
        if (type != Boolean.class && type != Integer.class && type != Short.class && type != Float.class && type != Long.class && type != Double.class && type != String.class) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[LOOP:1: B:64:0x00bb->B:143:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[LOOP:2: B:88:0x0101->B:148:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public T getValue(X.InterfaceC919060Zun r13) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.common.setting.SettingKey.getValue(X.0Zun):java.lang.Object");
    }

    public SettingKey(String str, T t2) {
        this(str, "", t2);
    }

    public SettingKey(String str, Class<T> cls) {
        this(str, (Class) cls, "");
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

    public SettingKey(String str, Class<T> cls, String str2, T t2, T t3) {
        this(str, cls, str2, t2, t3, false, null);
    }

    public SettingKey(String str, String str2, T t2, T t3, boolean z) {
        this(str, t2.getClass(), str2, t2, t3, z, null);
    }

    public SettingKey(String str, Class<T> cls, String str2, T t2, T t3, boolean z) {
        this(str, cls, str2, t2, t3, z, null);
    }

    public SettingKey(String str, String str2, T t2, T t3, boolean z, String... strArr) {
        this(str, t2.getClass(), str2, t2, t3, z, strArr);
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
}
