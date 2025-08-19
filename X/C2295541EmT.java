package X;

import Y.ACallableS140S0200000_49;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.ss.ugc.android.cachalot.api.TaskInfo;
import com.ss.ugc.android.cachalot.core.async.IPreloadResultListener;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1EmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2295541EmT implements IPreloadResultListener {
    public final String LIZ;
    public C1EKV LIZIZ;

    public void LIZ(JSONObject jsonObject, TaskInfo taskInfo, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    public C2295541EmT(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = null;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IPreloadResultListener
    public final void onCacheRecycled(TaskInfo taskInfo) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        Task.callInBackground(new ACallableS140S0200000_49(this, taskInfo, 3));
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x01be: INVOKE 
      (r15v0 ?? I:X.1EmT)
      (r2v0 ?? I:org.json.JSONObject)
      (r4 I:com.ss.ugc.android.cachalot.api.TaskInfo)
      (r10 I:androidx.recyclerview.widget.RecyclerView$ViewHolder)
     VIRTUAL call: X.1EmT.LIZ(org.json.JSONObject, com.ss.ugc.android.cachalot.api.TaskInfo, androidx.recyclerview.widget.RecyclerView$ViewHolder):void A[MD:(org.json.JSONObject, com.ss.ugc.android.cachalot.api.TaskInfo, androidx.recyclerview.widget.RecyclerView$ViewHolder):void (m)] (LINE:84410814), block:B:120:0x01be */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0227 A[PHI: r0
      0x0227: PHI (r0v5 long) = (r0v4 long), (r0v8 long) binds: [B:151:0x0224, B:143:0x0207] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0107 A[PHI: r0
      0x0107: PHI (r0v63 long) = (r0v62 long), (r0v66 long) binds: [B:65:0x0104, B:56:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.ugc.android.cachalot.core.async.IPreloadResultListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBind(boolean r16, com.ss.ugc.android.cachalot.api.TaskInfo r17, java.lang.Integer r18, androidx.recyclerview.widget.RecyclerView.ViewHolder r19, int r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2295541EmT.onBind(boolean, com.ss.ugc.android.cachalot.api.TaskInfo, java.lang.Integer, androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
