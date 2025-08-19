package X;

import android.content.Intent;
import com.bytedance.common.push.BaseJson;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0He1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC450020He1 extends BaseJson {
    public C450090He8 a;
    public String b;

    public abstract String LJJ();

    public void LJJIII() {
        C0HZA.LIZIZ("AbsSignalReporterAdapter", "[onReceiveSignal]unregister");
    }

    public void LJJI(Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onReceiveSignal]intent:");
        sb.append(intent);
        C0HZA.LIZIZ("AbsSignalReporterAdapter", StringBuilderCache.release(sb));
    }

    public void LJJII(String str, C450090He8 c450090He8) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[startSignalReport]signalName:");
        sb.append(LJJ());
        sb.append(" triggerScene:");
        sb.append(str);
        sb.append(" signalReportConfig:");
        sb.append(c450090He8);
        C0HZA.LIZIZ("AbsSignalReporterAdapter", StringBuilderCache.release(sb));
        this.a = c450090He8;
        this.b = str;
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "signal_name", LJJ());
        C0HZ3.LJIJJLI.LJIIIIZZ().monitorEvent("push_monitor_signal_trigger", jSONObject, null, null);
    }
}
