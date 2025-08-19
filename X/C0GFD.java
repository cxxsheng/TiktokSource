package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GFD {

    @SerializedName(Scene.SCENE_SERVICE)
    public final C0GPW LIZ;

    @SerializedName("tos_upload_time_out")
    public final long LIZIZ;

    @SerializedName("aigc_sync_time_out")
    public final long LIZJ;

    @SerializedName("task_id")
    public final String LIZLLL;

    @SerializedName("server_task_id")
    public String LJ;

    @SerializedName("monitor_json")
    public final String LJFF;

    @SerializedName("mob_map")
    public Map<String, Object> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GFD)) {
            return false;
        }
        C0GFD c0gfd = (C0GFD) obj;
        return Intrinsics.areEqual(this.LIZ, c0gfd.LIZ) && this.LIZIZ == c0gfd.LIZIZ && this.LIZJ == c0gfd.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0gfd.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gfd.LJ) && Intrinsics.areEqual(this.LJFF, c0gfd.LJFF) && Intrinsics.areEqual(this.LJI, c0gfd.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int iHashCode2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        Map<String, Object> map = this.LJI;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcCommonConfig(scene=");
        sb.append(this.LIZ);
        sb.append(", tosUploadTimeOut=");
        sb.append(this.LIZIZ);
        sb.append(", aigcSyncTimeOut=");
        sb.append(this.LIZJ);
        sb.append(", taskId=");
        sb.append(this.LIZLLL);
        sb.append(", serverTaskId=");
        sb.append(this.LJ);
        sb.append(", monitorJson=");
        sb.append(this.LJFF);
        sb.append(", mobMap=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final C0GPW LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final long LJI() {
        return this.LIZIZ;
    }

    public C0GFD() {
        this(C0GFE.LIZIZ, 30000L, 60000L, "", null, "", null);
    }

    public final void LJII(Map<String, Object> map) {
        this.LJI = map;
    }

    public final void LJIIIIZZ(String str) {
        this.LJ = str;
    }

    public C0GFD(C0GPW scene, long j, long j2, String taskId, String str, String monitorJson, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(monitorJson, "monitorJson");
        this.LIZ = scene;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = taskId;
        this.LJ = str;
        this.LJFF = monitorJson;
        this.LJI = map;
    }
}
