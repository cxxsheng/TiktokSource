package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.scx.core.SCXMgr;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaData;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12QU, reason: invalid class name */
/* loaded from: classes35.dex */
public abstract class C12QU {
    public WorldActivity LIZ;
    public final WorldMetaData LIZIZ;

    public abstract boolean LIZ();

    public abstract void LIZIZ();

    public long LIZJ() {
        return 0L;
    }

    public abstract AbstractC19797012Qz LIZLLL(String str, String str2);

    public abstract ISCXGameProxy LJ();

    public abstract String LJFF();

    public void LJI(int i, int i2) {
    }

    public void onEngineEvent(C12QG event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void LJIIIIZZ() {
        ISCXGameProxy iSCXGameProxyLJ = LJ();
        if (iSCXGameProxyLJ != null) {
            iSCXGameProxyLJ.LJIIZILJ();
            SCXMgr.LIZ.LIZJ(iSCXGameProxyLJ);
        }
        this.LIZ = null;
    }

    public void LJII(JSONObject jSONObject) {
        C12R8.LJFF = true;
        WorldTechMonitor.monitorWorldPlayStart();
    }

    public final void LJIIIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        WorldActivity worldActivity = this.LIZ;
        if (worldActivity != null) {
            View view = worldActivity.e;
            TextView textView = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("debugInfoContainer");
                view = null;
            }
            if (view.getVisibility() != 0) {
                view.setVisibility(0);
            }
            TextView textView2 = worldActivity.f;
            if (textView2 != null) {
                textView = textView2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("fpsTextView");
            }
            textView.setText(text);
        }
    }

    public C12QU(WorldActivity worldActivity, WorldMetaData metadata) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.LIZ = worldActivity;
        this.LIZIZ = metadata;
    }

    public final void LJIIJ(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        WorldActivity worldActivity = this.LIZ;
        if (worldActivity != null) {
            WorldActivity.n4(worldActivity, msg, z, null, 4);
        }
    }
}
