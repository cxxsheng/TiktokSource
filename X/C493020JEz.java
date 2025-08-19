package X;

import Y.ARunnableS36S0201000_11;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.minigame.merge.appbase.media.chooser.data.BdpMediaHandleCallback;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.0JEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C493020JEz implements BdpMediaHandleCallback {
    public final /* synthetic */ C0JF0 LIZ;

    public C493020JEz(C0JF0 c0jf0) {
        this.LIZ = c0jf0;
    }

    @Override // com.bytedance.minigame.merge.appbase.media.chooser.data.BdpMediaHandleCallback
    public final void onSuccess(JSONArray jSONArray) throws JSONException {
        if (jSONArray != null && jSONArray.length() > 0) {
            BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS36S0201000_11(this, jSONArray, this.LIZ.d.LIZIZ, 1));
        } else {
            C493010JEy c493010JEy = this.LIZ.d;
            c493010JEy.LIZJ.LIZIZ(false, "chooseMedia:fail cancel", c493010JEy.LIZIZ, 10502, null);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.media.chooser.data.BdpMediaHandleCallback
    public final void onFail(int i, String str) throws JSONException {
        C493010JEy c493010JEy = this.LIZ.d;
        c493010JEy.LIZJ.LIZIZ(false, "chooseMedia:internal error", c493010JEy.LIZIZ, 10401, null);
    }
}
