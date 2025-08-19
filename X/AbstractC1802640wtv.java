package X;

import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.PlatformHandlerThread;
import com.minigame.merge.miniapp.storage.kv.SetValueResult;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Set;

/* renamed from: X.0wtv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1802640wtv {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final SharedPreferences LIZLLL() {
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(this.LIZ);
        return C0JRY.LIZIZ(hostApplication, StringBuilderCache.release(sb));
    }

    public final long LIZJ() {
        String string;
        Set<String> setKeySet = LIZLLL().getAll().keySet();
        String[] strArr = new String[setKeySet.size()];
        setKeySet.toArray(strArr);
        long length = 0;
        for (int i = 0; i < setKeySet.size(); i++) {
            String str = strArr[i];
            if (str == null) {
                PlatformHandlerThread.getBackgroundHandler().post(new RunnableC1802610wts());
                AppBrandLogger.eWithThrowable("AbsKVStorage", "Key is null", new Exception("Null Key"));
            } else if ((i != 0 || !str.startsWith("__") || !str.endsWith("__")) && !str.endsWith("__type__") && (string = LIZLLL().getString(str, null)) != null) {
                length += string.length();
            }
        }
        return length;
    }

    public String LJ(String str) {
        return LIZLLL().getString(str, null);
    }

    public String LIZIZ(String str) {
        SharedPreferences sharedPreferencesLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("__type__");
        return sharedPreferencesLIZLLL.getString(StringBuilderCache.release(sb), null);
    }

    public final boolean LIZ(String str) {
        SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(HostAppInfoUtil.getHostApplication(), str);
        if (sharedPreferencesLIZIZ != null) {
            sharedPreferencesLIZIZ.edit().clear().commit();
        }
        return LIZLLL().edit().clear().commit();
    }

    public final boolean LJFF(String str) {
        SharedPreferences.Editor editorRemove = LIZLLL().edit().remove(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("__type__");
        return editorRemove.remove(StringBuilderCache.release(sb)).commit();
    }

    public final SetValueResult LJI(String str, String str2, String str3) {
        SharedPreferences sharedPreferencesLIZLLL = LIZLLL();
        long length = str2.getBytes().length;
        if (length > this.LIZLLL) {
            return SetValueResult.ITEM_LIMIT;
        }
        if (length + LIZJ() > this.LIZJ) {
            return SetValueResult.TOTAL_LIMIT;
        }
        SharedPreferences.Editor editorPutString = sharedPreferencesLIZLLL.edit().putString(str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("__type__");
        if (editorPutString.putString(StringBuilderCache.release(sb), str3).commit()) {
            return SetValueResult.OK;
        }
        return SetValueResult.FAIL;
    }

    public AbstractC1802640wtv(String str, String str2, long j, long j2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
