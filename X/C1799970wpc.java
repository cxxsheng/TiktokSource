package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* renamed from: X.0wpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1799970wpc implements InterfaceC1800150wpu {
    public final /* synthetic */ C1799960wpb LIZ;

    public C1799970wpc(C1799960wpb c1799960wpb) {
        this.LIZ = c1799960wpb;
    }

    public final void LIZ(Exception exc) {
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RequestCallback onFailed:");
            sb.append(exc.getMessage());
            RecorderLog.LIZ("SettingsManager", StringBuilderCache.release(sb));
        }
        this.LIZ.LIZLLL = null;
    }

    public final void LIZIZ(JSONObject jSONObject) {
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RequestCallback onSuccess:");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            RecorderLog.LIZ("SettingsManager", StringBuilderCache.release(sb));
        }
        C1799960wpb c1799960wpb = this.LIZ;
        c1799960wpb.LIZLLL = null;
        SharedPreferences.Editor editorEdit = c1799960wpb.LIZ.edit();
        editorEdit.putString("settings", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        editorEdit.apply();
        this.LIZ.LJ.LIZ(jSONObject);
        Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1800110wpq) it.next()).onSettingsUpdate();
        }
    }
}
