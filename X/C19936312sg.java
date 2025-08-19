package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19936312sg {
    public final int LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final HashMap<String, Object> LIZLLL;

    public final String toString() {
        return super.toString();
    }

    public final void LIZIZ() {
        String key = this.LIZIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = C199926134f.LIZJ();
        if (kevaLIZJ != null && kevaLIZJ.contains(key)) {
            C199926134f.LJIIIIZZ(this.LIZIZ);
        }
    }

    public final void LIZJ() {
        JSONObject jSONObject;
        if (this.LIZLLL.isEmpty()) {
            return;
        }
        this.LIZJ = true;
        synchronized (this) {
            jSONObject = new JSONObject(this.LIZLLL);
        }
        String str = this.LIZIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C199926134f.LJIILIIL(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final boolean LIZ() {
        String strLJFF = C199926134f.LJFF(this.LIZIZ);
        if (!TextUtils.isEmpty(strLJFF)) {
            try {
                JSONObject jSONObject = new JSONObject(strLJFF);
                synchronized (this) {
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object objOpt = jSONObject.opt(next);
                        if (objOpt != null) {
                            this.LIZLLL.put(next, objOpt);
                        }
                    }
                }
                this.LIZJ = true;
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.fea.pro16.bas1.typ6", "locom14i", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public C19936312sg(int i, String keyPrefix) {
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        this.LIZ = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(keyPrefix);
        sb.append('_');
        sb.append(i);
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZLLL = new HashMap<>(128);
    }
}
