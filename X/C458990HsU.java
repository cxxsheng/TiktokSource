package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.helper.NativeLibHelper;
import com.bytedance.mira.log.MiraLogger;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0HsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458990HsU {
    public static volatile C458990HsU LIZIZ;
    public final SharedPreferences LIZ = KevaSpAopHook.getSharedPreferences(Mira.LIZ, "plugin_meta_data", 0);

    public static C458990HsU LIZJ() {
        if (LIZIZ == null) {
            synchronized (C458990HsU.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C458990HsU();
                }
            }
        }
        return LIZIZ;
    }

    public final boolean LJI() {
        boolean z = !TextUtils.equals(this.LIZ.getString("HOST_ABI", ""), NativeLibHelper.getHostAbi());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MetaManager isHostAbiUpdate HOST_ABI=");
        sb.append(this.LIZ.getString("HOST_ABI", ""));
        sb.append(", ");
        sb.append(NativeLibHelper.getHostAbi());
        sb.append(", result=");
        sb.append(z);
        MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb));
        return z;
    }

    public final String LIZLLL(String str) {
        SharedPreferences sharedPreferences = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MD5_");
        sb.append(str);
        return sharedPreferences.getString(StringBuilderCache.release(sb), "");
    }

    public final void LJIIIIZZ(String str) {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DELETED_");
        sb.append(str);
        editorEdit.putBoolean(StringBuilderCache.release(sb), true);
        editorEdit.apply();
    }

    public final boolean LJFF(String str) {
        if (!C458010Hqu.LIZIZ().LJ(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OFFLINE_");
        sb.append(C458010Hqu.LIZIZ().LIZIZ);
        sb.append("_");
        sb.append(str);
        return this.LIZ.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final int LIZIZ(int i, String str) {
        SharedPreferences sharedPreferences = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HOST_MIN_");
        sb.append(str);
        sb.append("_");
        sb.append(i);
        return sharedPreferences.getInt(StringBuilderCache.release(sb), 0);
    }

    public final boolean LJII(int i, String str) {
        return this.LIZ.getBoolean(String.format("%s-%d", str, Integer.valueOf(i)), false);
    }

    public final void LJIIJ(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Backup_MD5_");
        sb.append(str);
        editorEdit.putString(StringBuilderCache.release(sb), str2);
        editorEdit.apply();
    }

    public final void LJIILIIL(int i, String str) {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DELETE_REASON_");
        sb.append(str);
        editorEdit.putInt(StringBuilderCache.release(sb), i);
        editorEdit.apply();
    }

    public final int LIZ(int i, String str) {
        SharedPreferences sharedPreferences = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HOST_MAX_");
        sb.append(str);
        sb.append("_");
        sb.append(i);
        int i2 = sharedPreferences.getInt(StringBuilderCache.release(sb), UserPublishActiveness.INVALID_VALUE);
        if (i2 == 0) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return i2;
    }

    public final String LJ(int i, String str) {
        SharedPreferences sharedPreferences = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MD5_");
        sb.append(str);
        sb.append("_");
        sb.append(i);
        return sharedPreferences.getString(StringBuilderCache.release(sb), "");
    }

    public final void LJIIIZ(int i, String str, boolean z) {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (z) {
            editorEdit.putBoolean(strRelease, true);
        } else {
            editorEdit.remove(strRelease);
        }
        editorEdit.apply();
    }

    public final void LJIIL(int i, String str, String str2) {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MD5_");
        sb.append(str);
        sb.append("_");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.isEmpty(str2)) {
            editorEdit.putString(strRelease, str2);
        } else {
            editorEdit.remove(strRelease);
        }
        editorEdit.apply();
    }

    public final void LJIIJJI(int i, int i2, int i3, String str) {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HOST_MIN_");
        sb.append(str);
        sb.append("_");
        sb.append(i);
        editorEdit.putInt(StringBuilderCache.release(sb), i2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("HOST_MAX_");
        sb2.append(str);
        sb2.append("_");
        sb2.append(i);
        editorEdit.putInt(StringBuilderCache.release(sb2), i3);
        editorEdit.apply();
    }
}
