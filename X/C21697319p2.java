package X;

import android.content.SharedPreferences;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.tt.miniapphost.AppbrandHostConstants;

/* renamed from: X.19p2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21697319p2 {
    public final SharedPreferences LIZ = KevaSpAopHook.getSharedPreferences(TTWebContext.getInstance().LIZ, "AdblockEngine", 0);

    public final String LIZIZ() {
        return this.LIZ.getString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "");
    }

    public final void LIZ() {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        int i = this.LIZ.getInt("segNum", -1);
        if (i > 0) {
            int i2 = 0;
            do {
                editorEdit.remove(LIZJ(i2));
                i2++;
            } while (i2 < i);
        }
        editorEdit.remove("url");
        editorEdit.remove("md5");
        editorEdit.remove(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        editorEdit.remove("decompress_path");
        editorEdit.remove("version");
        editorEdit.remove("abi");
        editorEdit.remove("segNum");
        editorEdit.remove("size");
        editorEdit.remove("finish");
        editorEdit.remove("decompress_fail_count");
        editorEdit.remove("download_handler_type");
        editorEdit.apply();
    }

    public static String LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("segNum_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public final void LJ(int i, boolean z) {
        this.LIZ.edit().putBoolean(LIZJ(i), z).apply();
    }

    public final void LIZLLL(long j, String str, String str2, String str3, String str4, String str5, String str6) {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        editorEdit.putString("use_url", str);
        editorEdit.putString("use_md5", str2);
        editorEdit.putString("use_path", str3);
        editorEdit.putString("use_decompress_path", str4);
        editorEdit.putString("use_version", str5);
        editorEdit.putString("use_abi", str6);
        editorEdit.putLong("use_size", j);
        editorEdit.apply();
    }
}
