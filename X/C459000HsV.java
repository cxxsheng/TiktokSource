package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.helper.NativeLibHelper;
import com.bytedance.mira.log.MiraLogger;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0HsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459000HsV {
    public static volatile C459000HsV LIZIZ;
    public final SharedPreferences LIZ = KevaSpAopHook.getSharedPreferences(Mira.LIZ, "plugin_meta_data_kv", 0);

    public static C459000HsV LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C458990HsU.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C459000HsV();
                }
            }
        }
        return LIZIZ;
    }

    public final boolean LIZJ(String str) {
        SharedPreferences sharedPreferences = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UPDATE_VERSION_CODE_");
        sb.append(str);
        if (sharedPreferences.getInt(StringBuilderCache.release(sb), -1) != -1) {
            return true;
        }
        return false;
    }

    public final String LIZ(String str) {
        SharedPreferences sharedPreferences = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KEY_HOST_IDENTITY");
        sb.append(str);
        String string = sharedPreferences.getString(StringBuilderCache.release(sb), "");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getHostIdentity pluginPKg = ");
        sb2.append(str);
        sb2.append(", hostIdentity = ");
        sb2.append(string);
        MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb2));
        return string;
    }

    public final boolean LIZLLL(String str) {
        SharedPreferences sharedPreferences = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HOST_ABI_");
        sb.append(str);
        boolean z = !TextUtils.equals(sharedPreferences.getString(StringBuilderCache.release(sb), ""), NativeLibHelper.getHostAbi());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MetaManager isHostAbiUpdate HOST_ABI=");
        SharedPreferences sharedPreferences2 = this.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("HOST_ABI_");
        sb3.append(str);
        sb2.append(sharedPreferences2.getString(StringBuilderCache.release(sb3), ""));
        sb2.append(", ");
        sb2.append(NativeLibHelper.getHostAbi());
        sb2.append(", result=");
        sb2.append(z);
        MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb2));
        return z;
    }

    public final void LJ(String str) {
        SharedPreferences sharedPreferences = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HOST_ABI_");
        sb.append(str);
        String string = sharedPreferences.getString(StringBuilderCache.release(sb), "");
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("HOST_ABI_");
        sb2.append(str);
        editorEdit.putString(StringBuilderCache.release(sb2), NativeLibHelper.getHostAbi());
        editorEdit.apply();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("MetaManager setHostAbiUpdated HOST_ABI=");
        sb3.append(string);
        sb3.append(" --> ");
        sb3.append(NativeLibHelper.getHostAbi());
        MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb3));
    }

    public final void LJFF(String str, String str2) {
        String strLIZ = LIZ(str);
        if (!TextUtils.equals(strLIZ, str2)) {
            SharedPreferences.Editor editorEdit = this.LIZ.edit();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KEY_HOST_IDENTITY");
            sb.append(str);
            editorEdit.putString(StringBuilderCache.release(sb), str2);
            editorEdit.apply();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setHostIdentity(");
        sb2.append(str);
        sb2.append(") ");
        sb2.append(strLIZ);
        sb2.append(" --> ");
        sb2.append(str2);
        MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb2));
    }
}
