package X;

import com.bytedance.android.live.core.setting.v2.helper.SettingBooleanTypeAdapter;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* renamed from: X.0Da9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345700Da9 {
    public static final Gson LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        gsonBuilder.registerTypeAdapter(Boolean.class, new SettingBooleanTypeAdapter());
        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new SettingBooleanTypeAdapter());
        LIZ = gsonBuilder.create();
    }
}
