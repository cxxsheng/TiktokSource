package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.settings.IDataChangedListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HCM, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HCM implements C0HCH {
    public final SharedPreferences LIZ;
    public final Map<IDataChangedListener, SharedPreferences.OnSharedPreferenceChangeListener> LIZIZ = new ConcurrentHashMap();

    @Override // X.C0HCH
    public SharedPreferences.Editor edit() {
        return this.LIZ.edit();
    }

    @Override // X.C0HCH
    public final boolean contains(String str) {
        return this.LIZ.contains(str);
    }

    @Override // X.C0HCH
    public final boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    @Override // X.C0HCH
    public final float getFloat(String str) {
        return getFloat(str, 0.0f);
    }

    @Override // X.C0HCH
    public final int getInt(String str) {
        return getInt(str, 0);
    }

    @Override // X.C0HCH
    public final long getLong(String str) {
        return getLong(str, 0L);
    }

    @Override // X.C0HCH
    public final String getString(String str) {
        return getString(str, null);
    }

    @Override // X.C0HCH
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener;
        if (iDataChangedListener != null && (onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) ((ConcurrentHashMap) this.LIZIZ).remove(iDataChangedListener)) != null) {
            this.LIZ.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        }
    }

    public C0HCM(Context context, String str) {
        this.LIZ = KevaSpAopHook.getSharedPreferences(context, str, 0);
    }

    @Override // X.C0HCH
    public final boolean getBoolean(String str, boolean z) {
        try {
            return this.LIZ.getBoolean(str, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.sto1.SharedPreferenceStorage", "gboo", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }

    @Override // X.C0HCH
    public final float getFloat(String str, float f) {
        try {
            return this.LIZ.getFloat(str, f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.sto1.SharedPreferenceStorage", "gfl", "java/lang/Exception", ProfileManager.VERSION);
            return f;
        }
    }

    @Override // X.C0HCH
    public final int getInt(String str, int i) {
        try {
            return this.LIZ.getInt(str, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.sto1.SharedPreferenceStorage", "gint3", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    @Override // X.C0HCH
    public final long getLong(String str, long j) {
        try {
            return this.LIZ.getLong(str, j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.sto1.SharedPreferenceStorage", "glon", "java/lang/Exception", ProfileManager.VERSION);
            return j;
        }
    }

    @Override // X.C0HCH
    public final String getString(String str, String str2) {
        try {
            return this.LIZ.getString(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.sto1.SharedPreferenceStorage", "gstr", "java/lang/Exception", ProfileManager.VERSION);
            return str2;
        }
    }

    @Override // X.C0HCH
    public final void registerValChanged(Context context, final String str, String str2, final IDataChangedListener iDataChangedListener) {
        if (iDataChangedListener == null) {
            return;
        }
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: X.0HBw
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str3) {
                if (TextUtils.equals(str, str3)) {
                    iDataChangedListener.onChange();
                }
            }
        };
        ((ConcurrentHashMap) this.LIZIZ).put(iDataChangedListener, onSharedPreferenceChangeListener);
        this.LIZ.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
