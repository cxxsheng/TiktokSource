package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19s5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21716219s5 {
    public final int LJ;
    public final String LJI;
    public final ReentrantReadWriteLock LIZ = new ReentrantReadWriteLock();
    public JSONObject LIZIZ = null;
    public Context LIZJ = null;
    public int LIZLLL = 0;
    public SharedPreferences LJFF = null;

    public final void LJFF() {
        SharedPreferences sharedPreferences;
        this.LIZ.writeLock().lock();
        if (this.LIZIZ != null) {
            this.LIZIZ = new JSONObject();
        }
        if ((this.LJ & 2) > 0 && (sharedPreferences = this.LJFF) != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.apply();
        }
        this.LIZ.writeLock().unlock();
    }

    public final JSONObject LIZIZ() {
        JSONObject jSONObject;
        LJI(this.LIZJ);
        this.LIZ.readLock().lock();
        try {
            try {
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.vodsetting.Storage", "gjob", "org/json/JSONException", ProfileManager.VERSION);
                e.toString();
            }
            if (this.LIZIZ != null) {
                jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZIZ));
            } else {
                jSONObject = null;
            }
            return jSONObject;
        } finally {
            this.LIZ.readLock().unlock();
        }
    }

    public final long LIZJ(String str) {
        long jOptLong;
        SharedPreferences sharedPreferences;
        int length;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        LJI(this.LIZJ);
        if ((this.LJ & 1) > 0) {
            this.LIZ.readLock().lock();
            JSONObject jSONObject = this.LIZIZ;
            if (jSONObject != null && !jSONObject.isNull(str)) {
                jOptLong = this.LIZIZ.optLong(str);
                length = this.LIZIZ.length();
            } else {
                length = 0;
                jOptLong = 0;
            }
            this.LIZ.readLock().unlock();
            if (length != 0 || jOptLong != 0) {
                return jOptLong;
            }
        } else {
            jOptLong = 0;
        }
        if ((this.LJ & 2) > 0 && (sharedPreferences = this.LJFF) != null) {
            long j = sharedPreferences.getLong(str, 0L);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get long from SP, key = ");
            sb.append(str);
            sb.append(", retValue = ");
            sb.append(j);
            StringBuilderCache.release(sb);
            return j;
        }
        return jOptLong;
    }

    public final synchronized boolean LJI(Context context) {
        if (this.LIZLLL == 2) {
            return true;
        }
        this.LIZJ = context;
        if (context == null) {
            return false;
        }
        this.LIZLLL = 1;
        if ((this.LJ & 2) > 0) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "com.bd.vod.ST.settings." + this.LJI, 0);
            this.LJFF = sharedPreferences;
            if ((this.LJ & 1) > 0 && sharedPreferences != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJI);
                sb.append("_whole");
                String string = sharedPreferences.getString(StringBuilderCache.release(sb), "");
                if (!TextUtils.isEmpty(string)) {
                    this.LIZ.writeLock().lock();
                    try {
                        try {
                            this.LIZIZ = new JSONObject(string);
                            this.LIZ.writeLock().unlock();
                        } finally {
                            this.LIZ.writeLock().unlock();
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.vodsetting.Storage", "tryToLoadLocal", "org/json/JSONException", ProfileManager.VERSION);
                        e.toString();
                        this.LIZLLL = 0;
                        return false;
                    }
                }
            } else {
                this.LIZ.writeLock().lock();
                if (this.LIZIZ == null) {
                    this.LIZIZ = new JSONObject();
                }
            }
        } else {
            this.LIZ.writeLock().lock();
            if (this.LIZIZ == null) {
                this.LIZIZ = new JSONObject();
            }
            this.LIZ.writeLock().unlock();
        }
        this.LIZLLL = 2;
        return true;
    }

    public C21716219s5(String str, int i) {
        this.LJI = str;
        this.LJ = i;
    }

    public final int LIZ(String str, int i) {
        int iOptInt;
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        LJI(this.LIZJ);
        int length = 0;
        if ((this.LJ & 1) > 0) {
            this.LIZ.readLock().lock();
            JSONObject jSONObject = this.LIZIZ;
            if (jSONObject != null && !jSONObject.isNull(str)) {
                iOptInt = this.LIZIZ.optInt(str);
                length = this.LIZIZ.length();
            } else {
                iOptInt = i;
            }
            this.LIZ.readLock().unlock();
            if (length != 0) {
                return iOptInt;
            }
        } else {
            iOptInt = i;
        }
        if ((this.LJ & 2) > 0 && iOptInt == i && (sharedPreferences = this.LJFF) != null) {
            int i2 = sharedPreferences.getInt(str, i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get int from SP, key = ");
            sb.append(str);
            sb.append(", retValue = ");
            sb.append(i2);
            StringBuilderCache.release(sb);
            return i2;
        }
        return iOptInt;
    }

    public final void LIZLLL(String str, int i) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LJI(this.LIZJ);
        if ((this.LJ & 1) > 0) {
            this.LIZ.writeLock().lock();
            try {
                try {
                    JSONObject jSONObject = this.LIZIZ;
                    if (jSONObject != null) {
                        jSONObject.put(str, i);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.vodsetting.Storage", "putInt", "org/json/JSONException", ProfileManager.VERSION);
                    e.toString();
                }
            } finally {
                this.LIZ.writeLock().unlock();
            }
        }
        if ((this.LJ & 2) > 0 && (sharedPreferences = this.LJFF) != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt(str, i);
            editorEdit.apply();
        }
    }

    public final void LJ(String str, long j) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LJI(this.LIZJ);
        if ((this.LJ & 1) > 0) {
            this.LIZ.writeLock().lock();
            try {
                try {
                    JSONObject jSONObject = this.LIZIZ;
                    if (jSONObject != null) {
                        jSONObject.put(str, j);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.vodsetting.Storage", "putLong", "org/json/JSONException", ProfileManager.VERSION);
                    e.toString();
                }
            } finally {
                this.LIZ.writeLock().unlock();
            }
        }
        if ((this.LJ & 2) > 0 && (sharedPreferences = this.LJFF) != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putLong(str, j);
            editorEdit.apply();
        }
    }
}
