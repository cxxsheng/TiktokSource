package com.bytedance.android.live.core.utils;

import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public abstract class IKevaOrSpHelper {
    public abstract JSONObject LIZ(String str);

    public abstract void LIZIZ(String str, JSONObject jSONObject);

    public abstract void clear();

    public abstract boolean contains(String str);

    public abstract Map<String, ?> getAll();

    public abstract boolean getBoolean(String str, boolean z);

    public abstract float getFloat(String str, float f);

    public abstract int getInt(String str, int i);

    public abstract long getLong(String str, long j);

    public abstract String getString(String str, String str2);

    public abstract Set<String> getStringSet(String str, Set<String> set);

    public abstract void put(String str, Object obj);

    public abstract void remove(String str);
}
