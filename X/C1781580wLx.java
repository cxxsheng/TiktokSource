package X;

import android.content.Intent;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;

/* renamed from: X.0wLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781580wLx implements BdpActivityResultRequest.Callback {
    public final /* synthetic */ C1781560wLv LIZ;

    public C1781580wLx(C1781560wLv c1781560wLv) {
        this.LIZ = c1781560wLv;
    }

    @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == Integer.MIN_VALUE) {
            C1781560wLv c1781560wLv = this.LIZ;
            c1781560wLv.LIZJ = true;
            BdpActivityResultRequest bdpActivityResultRequest = new BdpActivityResultRequest(c1781560wLv.LIZLLL);
            this.LIZ.getClass();
            bdpActivityResultRequest.startForResult(new Intent("android.media.action.VIDEO_CAPTURE"), i, new BdpActivityResultRequest.Callback() { // from class: X.0wLy
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public final void onActivityResult(int i3, int i4, Intent intent2) {
                    this.LIZ.LIZ.LIZLLL(i4, intent2);
                }
            });
            return;
        }
        this.LIZ.LIZLLL(i2, intent);
    }
}
