package X;

import android.content.SharedPreferences;
import android.util.ArrayMap;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0J4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class SharedPreferencesEditorC490290J4m implements SharedPreferences.Editor {
    public volatile C284570Ayq LIZ;
    public final Set<String> LIZIZ = new HashSet();
    public volatile JSONObject LIZJ;
    public final /* synthetic */ SharedPreferencesC490280J4l LIZLLL;

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        ((HashSet) this.LIZIZ).clear();
        this.LIZ = new C284570Ayq();
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        this.LIZLLL.b = LIZ();
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0J4p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.a.commit();
            }
        }));
    }

    public final JSONObject LIZ() {
        if (this.LIZJ != null && ((HashSet) this.LIZIZ).isEmpty()) {
            return this.LIZJ;
        }
        JSONObject jSONObjectLIZ = this.LIZ.LIZ();
        Iterator it = ((HashSet) this.LIZIZ).iterator();
        while (it.hasNext()) {
            jSONObjectLIZ.remove((String) it.next());
        }
        ((HashSet) this.LIZIZ).clear();
        this.LIZJ = jSONObjectLIZ;
        return jSONObjectLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    @Override // android.content.SharedPreferences.Editor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean commit() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.SharedPreferencesEditorC490290J4m.commit():boolean");
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        ((HashSet) this.LIZIZ).add(str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        LIZIZ(str2, str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z) {
        LIZIZ(Boolean.valueOf(z), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f) {
        LIZIZ(Float.valueOf(f), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i) {
        LIZIZ(Integer.valueOf(i), str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j) {
        LIZIZ(Long.valueOf(j), str);
        return this;
    }

    public final void LIZIZ(Object obj, String str) {
        ((ArrayMap) this.LIZ.LIZIZ).put(str, obj);
        this.LIZJ = null;
    }

    public SharedPreferencesEditorC490290J4m(SharedPreferencesC490280J4l sharedPreferencesC490280J4l, JSONObject jSONObject) {
        this.LIZLLL = sharedPreferencesC490280J4l;
        this.LIZ = new C284570Ayq(jSONObject);
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        JSONArray jSONArray = new JSONArray();
        if (set != null) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
        }
        LIZIZ(jSONArray, str);
        return this;
    }
}
