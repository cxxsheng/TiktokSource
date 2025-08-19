package X;

import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1E3Z, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E3Z extends C1E3V<InterfaceC2279231E3a> {
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final C1E40 LJIIJ;
    public volatile String LJIIJJI;
    public volatile boolean LJIIL;

    @Override // X.C1E3V
    public final boolean LIZ() {
        if (this.LJIIL && LIZLLL()) {
            return true;
        }
        return false;
    }

    public final File LJIIJ() {
        File fileLIZJ;
        String str = this.LJIIJJI;
        if (str == null || (fileLIZJ = C1E3V.LIZJ(this.LJIIJ.LIZJ)) == null) {
            return null;
        }
        File file = new File(fileLIZJ, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAudioFile. name=");
        sb.append(file.getName());
        sb.append(" exists=");
        sb.append(file.exists());
        C1950207dh.LIZJ(StringBuilderCache.release(sb));
        return file;
    }

    public static Pair LJIIIZ(byte[] bArr) {
        String string;
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject(new String(bArr, Charsets.UTF_8));
            String strOptString = jSONObject2.optString("reqid");
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("result");
            if (jSONArrayOptJSONArray == null || (jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, 0)) == null || (string = JSONObjectProtectorUtils.getString(jSONObject, "text")) == null) {
                string = "";
            }
            return TuplesKt.to(strOptString, string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.asr.eng.asr2", "gasrres", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere("AnchorAsr get asr result failed", null, e);
            return null;
        }
    }

    @Override // X.C1E3V
    public final void LJI(int i, byte[] data) {
        InterfaceC2279231E3a interfaceC2279231E3a;
        Pair pairLJIIIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJI(i, data);
        if (i != 1001) {
            if (i != 1201) {
                if (i == 1204 && (pairLJIIIZ = LJIIIZ(data)) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onComplete result ");
                    sb.append((String) pairLJIIIZ.getFirst());
                    LJ(StringBuilderCache.release(sb));
                    this.LIZIZ.set(4);
                    InterfaceC2279231E3a interfaceC2279231E3a2 = (InterfaceC2279231E3a) this.LJFF;
                    if (interfaceC2279231E3a2 != null) {
                        interfaceC2279231E3a2.LIZIZ((String) pairLJIIIZ.getFirst(), (String) pairLJIIIZ.getSecond());
                        return;
                    }
                    return;
                }
                return;
            }
            Pair pairLJIIIZ2 = LJIIIZ(data);
            if (pairLJIIIZ2 == null || (interfaceC2279231E3a = (InterfaceC2279231E3a) this.LJFF) == null) {
                return;
            }
            interfaceC2279231E3a.LIZ((String) pairLJIIIZ2.getFirst(), (String) pairLJIIIZ2.getSecond());
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("recorder_");
        sb2.append(this.LIZJ);
        sb2.append(".aac");
        this.LJIIJJI = StringBuilderCache.release(sb2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1E3Z(String appId, String appToken, String cluster, C1E40 config) {
        super("AsrEngine");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appToken, "appToken");
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJII = appId;
        this.LJIIIIZZ = appToken;
        this.LJIIIZ = cluster;
        this.LJIIJ = config;
    }
}
