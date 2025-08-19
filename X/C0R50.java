package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0R50, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R50 {
    public int LIZ;
    public Effect LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public C0R53 LJ;
    public final String LJI;
    public final Bundle LJFF = new Bundle();
    public boolean LJII = true;

    public final String toString() {
        return "StopRecordingCommandEvent{}";
    }

    public final String LIZ() {
        StringBuilder sb = new StringBuilder("recordState: ");
        sb.append(this.LIZ);
        sb.append(",reason: ");
        sb.append(this.LJI);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (this.LIZIZ != null) {
            sb.append("currentEffect: ");
            sb.append(this.LIZIZ.getId());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append("isForceOrAutoStop: ");
        sb.append(this.LIZJ);
        sb.append(",notTrigueStopRecordingForUI");
        sb.append(this.LIZLLL);
        sb.append(",needDoNextAction");
        sb.append(this.LJII);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        return sb.toString();
    }

    public C0R50(String str) {
        if (TextUtils.isEmpty(str) && CukaieManifest.LIZJ()) {
            throw new IllegalStateException("stop recording reason shouldn't be empty!!!");
        }
        this.LJI = str;
    }
}
