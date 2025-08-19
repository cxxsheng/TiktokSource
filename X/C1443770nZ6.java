package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nZ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443770nZ6 {

    @SerializedName("sub_tab")
    public int LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public int LIZIZ;

    @SerializedName("ui_layout")
    public int LIZJ;

    @SerializedName("auto_open")
    public int LIZLLL = 1;

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{LinkMicInitInfo--subTabId:");
        sb.append(this.LIZ);
        sb.append(",videoScene:");
        sb.append(this.LIZIZ);
        sb.append(",videoUiLayout:");
        sb.append(this.LIZJ);
        sb.append(",videoUiLayout:");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(int i) {
        this.LIZ = i;
    }

    public final void LJ(int i) {
        this.LIZLLL = i;
    }

    public final void LJFF(int i) {
        this.LIZIZ = i;
    }

    public final void LJI(int i) {
        this.LIZJ = i;
    }
}
