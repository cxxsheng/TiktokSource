package X;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Set;

/* renamed from: X.0HBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C441100HBh {
    public final Context LIZ;
    public final ContentValues LIZIZ = new ContentValues();
    public final SharedPreferences LIZJ;

    public final synchronized void LIZ() {
        if (PushMultiProcessSharedProvider.allowStartOthersProcess(this.LIZ)) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(this.LIZ.getContentResolver(), PushMultiProcessSharedProvider.getContentUri(this.LIZ, "key", "type"), this.LIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.pus9.set.PushMultiProcessSharedProvider$Editor", "app1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            SharedPreferences.Editor editorEdit = this.LIZJ.edit();
            Set<String> setKeySet = this.LIZIZ.keySet();
            if (setKeySet != null) {
                Object[] array = setKeySet.toArray();
                if (array == null) {
                    return;
                }
                for (Object obj : array) {
                    String str = (String) obj;
                    Object obj2 = this.LIZIZ.get(str);
                    if (obj2 instanceof String) {
                        editorEdit.putString(str, (String) obj2);
                    } else if (obj2 instanceof Long) {
                        editorEdit.putLong(str, ((Long) obj2).longValue());
                    } else if (obj2 instanceof Boolean) {
                        editorEdit.putBoolean(str, ((Boolean) obj2).booleanValue());
                    } else if (obj2 instanceof Integer) {
                        editorEdit.putInt(str, ((Integer) obj2).intValue());
                    } else if (obj2 instanceof Float) {
                        editorEdit.putFloat(str, ((Float) obj2).floatValue());
                    }
                }
                editorEdit.apply();
            }
        }
    }

    public final void LIZLLL(String str) {
        this.LIZIZ.putNull(str);
    }

    public C441100HBh(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.LIZ = applicationContext;
        this.LIZJ = KevaSpAopHook.getSharedPreferences(applicationContext.getApplicationContext(), "push_multi_process_config", 4);
    }

    public final void LIZIZ(String str, boolean z) {
        this.LIZIZ.put(str, Boolean.valueOf(z));
    }

    public final void LIZJ(long j, String str) {
        this.LIZIZ.put(str, Long.valueOf(j));
    }
}
