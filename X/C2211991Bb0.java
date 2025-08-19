package X;

import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.IActiveControl;
import com.byted.cast.common.api.multiple.IMultipleActiveControl;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;

/* renamed from: X.1Bb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2211991Bb0 implements IMultipleActiveControl {
    public final /* synthetic */ C2212041Bb5 LIZ;

    public C2211991Bb0(C2212041Bb5 c2212041Bb5) {
        this.LIZ = c2212041Bb5;
    }

    @Override // com.byted.cast.common.api.multiple.IMultipleActiveControl
    public final float getPlayerVolume(String str) {
        Iterator it = ((HashMap) this.LIZ.LJIILIIL).keySet().iterator();
        while (it.hasNext()) {
            IMultipleActiveControl iMultipleActiveControl = (IMultipleActiveControl) ((HashMap) this.LIZ.LJIILIIL).get(it.next());
            if (iMultipleActiveControl != null) {
                return iMultipleActiveControl.getPlayerVolume(str);
            }
        }
        return 0.0f;
    }

    @Override // com.byted.cast.common.api.IActiveControl
    public final void pause(String str) {
        this.LIZ.LJIIJJI(str, "ByteCast_Pause", null);
        Iterator it = ((HashMap) this.LIZ.LJIILIIL).keySet().iterator();
        while (it.hasNext()) {
            IActiveControl iActiveControl = (IActiveControl) ((HashMap) this.LIZ.LJIILIIL).get(it.next());
            if (iActiveControl != null) {
                iActiveControl.pause(str);
            }
        }
    }

    @Override // com.byted.cast.common.api.multiple.IMultipleActiveControl
    public final void updateDrama(String str) {
        Iterator it = ((HashMap) this.LIZ.LJIILIIL).keySet().iterator();
        while (it.hasNext()) {
            IMultipleActiveControl iMultipleActiveControl = (IMultipleActiveControl) ((HashMap) this.LIZ.LJIILIIL).get(it.next());
            if (iMultipleActiveControl != null) {
                iMultipleActiveControl.updateDrama(str);
            }
        }
    }

    @Override // com.byted.cast.common.api.IActiveControl
    public final void updateVolume(String str) {
        this.LIZ.LJIIJJI(str, "bytecast_volume", null);
        Iterator it = ((HashMap) this.LIZ.LJIILIIL).keySet().iterator();
        while (it.hasNext()) {
            IActiveControl iActiveControl = (IActiveControl) ((HashMap) this.LIZ.LJIILIIL).get(it.next());
            if (iActiveControl != null) {
                iActiveControl.updateVolume(str);
            }
        }
    }

    @Override // com.byted.cast.common.api.IActiveControl
    public final void start(String str) throws JSONException {
        C2212041Bb5 c2212041Bb5 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clientId:");
        sb.append(str);
        c2212041Bb5.LJIIJJI(str, "ByteCast_Play", StringBuilderCache.release(sb));
        if (this.LIZ.LJJJ != -1) {
            TeaEventTrack.getInstance().trackSinkReceiverPlay(this.LIZ.LJJJ, "success");
            this.LIZ.LJJJ = -1;
        }
        Iterator it = ((HashMap) this.LIZ.LJIILIIL).keySet().iterator();
        while (it.hasNext()) {
            IActiveControl iActiveControl = (IActiveControl) ((HashMap) this.LIZ.LJIILIIL).get(it.next());
            if (iActiveControl != null) {
                iActiveControl.start(str);
            }
        }
    }

    @Override // com.byted.cast.common.api.IActiveControl
    public final void seekComplete(String str, int i) {
        Iterator it = ((HashMap) this.LIZ.LJIILIIL).keySet().iterator();
        while (it.hasNext()) {
            IActiveControl iActiveControl = (IActiveControl) ((HashMap) this.LIZ.LJIILIIL).get(it.next());
            if (iActiveControl != null) {
                iActiveControl.seekComplete(str, i);
            }
        }
    }

    @Override // com.byted.cast.common.api.IActiveControl
    public final void seekStart(String str, int i) {
        this.LIZ.LJIIJJI(str, "bytecast_seek", null);
        Iterator it = ((HashMap) this.LIZ.LJIILIIL).keySet().iterator();
        while (it.hasNext()) {
            IActiveControl iActiveControl = (IActiveControl) ((HashMap) this.LIZ.LJIILIIL).get(it.next());
            if (iActiveControl != null) {
                iActiveControl.seekStart(str, i);
            }
        }
    }

    @Override // com.byted.cast.common.api.multiple.IMultipleActiveControl
    public final void setPlayerVolume(String str, float f) {
        Iterator it = ((HashMap) this.LIZ.LJIILIIL).keySet().iterator();
        while (it.hasNext()) {
            IMultipleActiveControl iMultipleActiveControl = (IMultipleActiveControl) ((HashMap) this.LIZ.LJIILIIL).get(it.next());
            if (iMultipleActiveControl != null) {
                iMultipleActiveControl.setPlayerVolume(str, f);
            }
        }
    }

    @Override // com.byted.cast.common.api.IActiveControl
    public final void stop(String str, boolean z) {
        this.LIZ.LJIIJJI(str, "ByteCast_Stop", null);
        Iterator it = ((HashMap) this.LIZ.LJIILIIL).keySet().iterator();
        while (it.hasNext()) {
            IActiveControl iActiveControl = (IActiveControl) ((HashMap) this.LIZ.LJIILIIL).get(it.next());
            if (iActiveControl != null) {
                iActiveControl.stop(str, z);
            }
        }
        ((HashMap) this.LIZ.LJIILJJIL).remove(str);
    }
}
