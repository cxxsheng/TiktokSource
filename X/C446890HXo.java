package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.push.settings.Migration;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0HXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446890HXo implements Migration {
    public SharedPreferences LIZ;

    public final SharedPreferences LIZ() {
        Context context;
        if (this.LIZ == null && (context = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZ) != null) {
            this.LIZ = KevaSpAopHook.getSharedPreferences(context, "push_multi_process_config", 4);
        }
        return this.LIZ;
    }

    @Override // com.bytedance.push.settings.Migration
    public final int getInt(String str) {
        SharedPreferences sharedPreferencesLIZ = LIZ();
        if (sharedPreferencesLIZ == null) {
            return 0;
        }
        return sharedPreferencesLIZ.getInt(str, 0);
    }

    @Override // com.bytedance.push.settings.Migration
    public final long getLong(String str) {
        SharedPreferences sharedPreferencesLIZ = LIZ();
        if (sharedPreferencesLIZ == null) {
            return 0L;
        }
        return sharedPreferencesLIZ.getLong(str, 0L);
    }

    @Override // com.bytedance.push.settings.Migration
    public final String getString(String str) {
        SharedPreferences sharedPreferencesLIZ = LIZ();
        if (sharedPreferencesLIZ == null) {
            return "";
        }
        return sharedPreferencesLIZ.getString(str, "");
    }

    @Override // com.bytedance.push.settings.Migration
    public final boolean contains(String str) {
        SharedPreferences sharedPreferencesLIZ = LIZ();
        if (sharedPreferencesLIZ != null) {
            boolean zContains = sharedPreferencesLIZ.contains(str);
            if (!zContains && TextUtils.equals(str, "alliance_sdk_enable_wakeup")) {
                return sharedPreferencesLIZ.contains("enable_alliance_wakeup");
            }
            return zContains;
        }
        return false;
    }

    @Override // com.bytedance.push.settings.Migration
    public final boolean getBoolean(String str) {
        SharedPreferences sharedPreferencesLIZ = LIZ();
        if (sharedPreferencesLIZ == null) {
            return false;
        }
        boolean z = sharedPreferencesLIZ.getBoolean(str, false);
        if (!z && TextUtils.equals(str, "alliance_sdk_enable_wakeup")) {
            return sharedPreferencesLIZ.getBoolean("enable_alliance_wakeup", false);
        }
        return z;
    }
}
