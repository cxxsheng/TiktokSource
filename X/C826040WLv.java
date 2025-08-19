package X;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.bdturing.livedetect.TuringLiveDetectActivity;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0WLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826040WLv implements C0WMB {
    public final /* synthetic */ TuringLiveDetectActivity LIZ;

    public C826040WLv(TuringLiveDetectActivity turingLiveDetectActivity) {
        this.LIZ = turingLiveDetectActivity;
    }

    public final void LIZ(JSONObject jSONObject) {
        boolean zOptBoolean = jSONObject.optBoolean("success");
        TextView textView = this.LIZ.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PTY运行正常:");
        sb.append(zOptBoolean);
        textView.setText(StringBuilderCache.release(sb));
        StringBuilder sb2 = new StringBuilder("totalTime:");
        long jOptLong = jSONObject.optLong("convert_camera_data_time_use");
        long jOptLong2 = jSONObject.optLong("pty_time_use");
        int iOptInt = jSONObject.optInt("status", -1);
        String string = "";
        String strOptString = jSONObject.optString("debugInfo", "");
        sb2.append(jOptLong + jOptLong2);
        sb2.append("\ncameraTime:");
        sb2.append(jOptLong);
        sb2.append("\nptyTime:");
        sb2.append(jOptLong2);
        sb2.append("\n---------\nstatus:");
        sb2.append(iOptInt);
        sb2.append("\ndebug:");
        sb2.append(strOptString);
        sb2.append("\n");
        this.LIZ.f7452m.setText(sb2.toString());
        if (zOptBoolean) {
            this.LIZ.i.setText("");
            return;
        }
        if (jSONObject.opt("ptyError") != null) {
            string = jSONObject.opt("ptyError").toString();
        }
        if (!TextUtils.isEmpty(string) && !string.contains("Continuous 3 exceptions")) {
            TextView textView2 = this.LIZ.i;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PTYError:\n");
            sb3.append(string);
            textView2.setText(StringBuilderCache.release(sb3));
        }
    }
}
