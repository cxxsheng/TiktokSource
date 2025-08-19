package com.bytedance.android.ec.host.api.sp;

import java.util.List;

/* loaded from: classes53.dex */
public interface IECSPService {
    void erase(String str);

    boolean getBoolean(String str, boolean z);

    int getInt(String str, int i);

    long getLong(String str, long j);

    String getString(String str, String str2);

    List<String> getStringList(String str, List<String> list);

    void putString(String str, String str2);

    void setBoolean(String str, boolean z);

    void setInt(String str, int i);

    void setLong(String str, long j);

    void setStringList(String str, List<String> list);
}
