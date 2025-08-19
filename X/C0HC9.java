package X;

import O.O;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.token.AuthTokenMultiProcessSharedProvider;
import com.ss.android.token.TTTokenMonitor;
import java.util.Map;

/* renamed from: X.0HC9, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HC9 {
    public final Context LIZ;
    public final ContentValues LIZIZ = new ContentValues();

    public final synchronized void LIZ() {
        try {
            SharedPreferences.Editor editorEdit = AuthTokenMultiProcessSharedProvider.getSharedPreferences(this.LIZ).edit();
            for (Map.Entry<String, Object> entry : this.LIZIZ.valueSet()) {
                Object value = entry.getValue();
                String key = entry.getKey();
                new StringBuilder();
                C0VYC.LIZ("AuthTokenMultiProcessShared", O.C("MultiProcessShareProvider apply key = ", key, " value = ", C0VZ8.LJIIIZ(value)));
                if (value == null) {
                    editorEdit.remove(key);
                } else if (value instanceof String) {
                    editorEdit.putString(key, (String) value);
                } else if (value instanceof Boolean) {
                    editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                } else if (value instanceof Long) {
                    editorEdit.putLong(key, ((Long) value).longValue());
                } else if (value instanceof Integer) {
                    editorEdit.putInt(key, ((Integer) value).intValue());
                } else if (value instanceof Float) {
                    editorEdit.putFloat(key, ((Float) value).floatValue());
                }
            }
            editorEdit.commit();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(this.LIZ.getContentResolver(), AuthTokenMultiProcessSharedProvider.getContentUri(this.LIZ, "key", "type"), this.LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider$Editor", "app1", "java/lang/Throwable", ProfileManager.VERSION);
            new StringBuilder();
            C0VYC.LIZ("AuthTokenMultiProcessShared", O.C("MultiProcessShareProvider apply error = ", Log.getStackTraceString(th)));
            TTTokenMonitor.LIZLLL(th);
        }
    }

    public C0HC9(Context context) {
        this.LIZ = context.getApplicationContext();
    }

    public final void LIZIZ(String str, String str2) {
        this.LIZIZ.put(str, str2);
    }
}
