package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0IAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC466450IAu implements Cloneable {
    public final boolean a;
    public final C466440IAt b;
    public final boolean c;
    public final boolean d;
    public final C466480IAx e = new AbstractC442510HGs<SharedPreferences>() { // from class: X.0IAx
        @Override // X.AbstractC442510HGs
        public final SharedPreferences LIZ(Object[] objArr) {
            String strLIZIZ = C466460IAv.LIZIZ(this.LIZJ, "ug_install_settings_pref");
            if (TextUtils.equals(strLIZIZ, "ug_install_settings_pref")) {
                return C466460IAv.LIZ.LIZIZ(objArr[0]);
            }
            return KevaSpAopHook.getSharedPreferences((Context) objArr[0], strLIZIZ, 0);
        }
    };
    public final C466470IAw f = new C466470IAw(this);

    public final Object clone() {
        return super.clone();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsEnv{isChildMode=");
        sb.append(this.a);
        sb.append(", config=");
        sb.append(this.b);
        sb.append(", isI18n=");
        sb.append(this.c);
        sb.append(", isBoe=");
        sb.append(this.d);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC466450IAu)) {
            return false;
        }
        AbstractC466450IAu abstractC466450IAu = (AbstractC466450IAu) obj;
        if (this.b.equals(abstractC466450IAu.b) && this.d == abstractC466450IAu.d && this.c == abstractC466450IAu.c && this.a == abstractC466450IAu.a) {
            return true;
        }
        return false;
    }

    public final SharedPreferences LIZ(C466050I9g c466050I9g) {
        Object objLIZ;
        if (c466050I9g.LJJJI) {
            return LIZIZ(c466050I9g.LIZJ);
        }
        Context context = c466050I9g.LIZJ;
        String strValueOf = String.valueOf(c466050I9g.LIZ);
        C466470IAw c466470IAw = this.f;
        Object[] objArr = {context};
        Object obj = null;
        if (c466470IAw.LIZ == null) {
            objLIZ = null;
        } else {
            objLIZ = c466470IAw.LIZ.get(strValueOf);
        }
        if (objLIZ == null) {
            synchronized (c466470IAw) {
                if (c466470IAw.LIZ != null) {
                    obj = c466470IAw.LIZ.get(strValueOf);
                }
                if (obj != null) {
                    objLIZ = obj;
                } else {
                    objLIZ = c466470IAw.LIZ(strValueOf, objArr);
                    if (objLIZ != null) {
                        if (c466470IAw.LIZ == null) {
                            c466470IAw.LIZ = new ConcurrentHashMap<>(4);
                        }
                        c466470IAw.LIZ.put(strValueOf, objLIZ);
                    }
                }
            }
        }
        return (SharedPreferences) objLIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0IAx] */
    public AbstractC466450IAu(C466440IAt c466440IAt, boolean z, boolean z2, boolean z3) {
        this.b = c466440IAt;
        this.c = z;
        this.d = z2;
        this.a = z3;
    }
}
