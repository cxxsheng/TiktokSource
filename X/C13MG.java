package X;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.INorPrepareEventTimeListener;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13MG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13MG implements INorPrepareEventTimeListener {
    public final Object LIZ = new Object();
    public final Object LIZIZ = new Object();
    public final LinkedList<Pair<String, JSONObject>> LIZJ = new LinkedList<>();
    public final LinkedList<Pair<String, Map<String, Object>>> LIZLLL = new LinkedList<>();

    @Override // com.ss.android.ugc.aweme.player.sdk.api.INorPrepareEventTimeListener
    public final void LIZ(long j) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            C20059413Tx.LIZJ().onEvent("nor_on_render_start_time", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.ino", "orenstti", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.INorPrepareEventTimeListener
    public final void LIZIZ(long j) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            C20059413Tx.LIZJ().onEvent("nor_on_prepared_time", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.ino", "opre8ti", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final JSONObject LJ(String str) {
        try {
            synchronized (this.LIZ) {
                if (!TextUtils.isEmpty(str) && !this.LIZJ.isEmpty()) {
                    Iterator<Pair<String, JSONObject>> it = this.LIZJ.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        if (TextUtils.equals(str, (CharSequence) it.next().first)) {
                            return (JSONObject) this.LIZJ.get(i).second;
                        }
                        i++;
                    }
                }
                return null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.ino", "getFirstFrameTimePeriod", "java/lang/Exception", ProfileManager.VERSION);
            if (C20059413Tx.LIZIZ() != null && C20059413Tx.LIZIZ().isDebug()) {
                throw new RuntimeException(e);
            }
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.INorPrepareEventTimeListener
    public final void LIZJ(String str, Map map) {
        try {
            synchronized (this.LIZIZ) {
                if (!TextUtils.isEmpty(str) && map != null) {
                    if (this.LIZLLL.size() > 5) {
                        this.LIZLLL.remove(0);
                    }
                    this.LIZLLL.add(new Pair<>(str, map));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.ino", "onVideoAudioNotSyncCallback", "java/lang/Exception", ProfileManager.VERSION);
            if (C20059413Tx.LIZIZ() != null && C20059413Tx.LIZIZ().isDebug()) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.INorPrepareEventTimeListener
    public final void LIZLLL(String str, JSONObject jSONObject) {
        try {
            synchronized (this.LIZ) {
                if (!TextUtils.isEmpty(str) && jSONObject != null) {
                    if (this.LIZJ.size() > 5) {
                        this.LIZJ.remove(0);
                    }
                    this.LIZJ.add(new Pair<>(str, jSONObject));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.ino", "onSplitFirstFrameTimeCallback", "java/lang/Exception", ProfileManager.VERSION);
            if (C20059413Tx.LIZIZ() != null && C20059413Tx.LIZIZ().isDebug()) {
                throw new RuntimeException(e);
            }
        }
    }
}
