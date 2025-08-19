package com.bytedance.android.livesdk.config;

import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class SCHEMA_ENTRY extends SSettingKey<Map<String, ? extends String>> {
    public static final SCHEMA_ENTRY INSTANCE = new SCHEMA_ENTRY();

    public SCHEMA_ENTRY() {
        super("schema_entry", new TypeToken<Map<String, ? extends String>>() { // from class: X.01kh
        }.getType(), new LinkedHashMap());
    }
}
