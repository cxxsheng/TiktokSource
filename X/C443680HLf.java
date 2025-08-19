package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.LogUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0HLf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443680HLf extends AbstractC443690HLg {
    public final SharedPreferences LIZIZ;
    public final SharedPreferences LIZJ;

    @Override // X.AbstractC443690HLg
    public final String LIZJ(String str) {
        String string = LJ(str).getString(str, null);
        Logger.debug();
        return string;
    }

    public final SharedPreferences LJ(String str) {
        if ("device_id".equals(str)) {
            return this.LIZJ;
        }
        return this.LIZIZ;
    }

    public C443680HLf(Context context) {
        if (context != null) {
            this.LIZIZ = KevaSpAopHook.getSharedPreferences(context, C0I8S.LIZIZ(), 0);
            this.LIZJ = C0I8S.LIZ(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    @Override // X.AbstractC443690HLg
    public final void LIZ(String str) {
        Logger.debug();
        if (!TextUtils.isEmpty(str)) {
            SharedPreferences.Editor editorEdit = LJ("device_id").edit();
            editorEdit.putString("device_id", str);
            editorEdit.apply();
        }
    }

    @Override // X.AbstractC443690HLg
    public final void LIZIZ(String str) {
        SharedPreferences sharedPreferencesLJ = LJ(str);
        if (sharedPreferencesLJ != null && sharedPreferencesLJ.contains(str)) {
            LJ(str).edit().remove(str).commit();
        }
        String str2 = LogUtils.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePreferenceCacheHandler#clear key=");
        sb.append(str);
        sb.append(" getCachedString(key)=");
        sb.append(LIZJ(str));
        LogUtils.d(str2, StringBuilderCache.release(sb));
        super.LIZIZ(str);
    }
}
