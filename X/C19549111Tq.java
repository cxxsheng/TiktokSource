package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19549111Tq {
    public long LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZIZ;

    @SerializedName("scene_id")
    public final String LIZJ;

    @SerializedName("action")
    public final String LIZLLL;

    @SerializedName("rule_id")
    public final String LJ;

    @SerializedName("switch_on")
    public boolean LJFF;

    @SerializedName("close_duration")
    public int LJI;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String str = this.LIZIZ;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZJ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.LIZLLL;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.LJ;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        }
        return i3 + iHashCode4;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServerSwitchData(timestamp=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", sceneId=");
        sb.append(this.LIZJ);
        sb.append(", action=");
        sb.append(this.LIZLLL);
        sb.append(", ruleId=");
        sb.append(this.LJ);
        sb.append(", switchOn=");
        sb.append(this.LJFF);
        sb.append(", closeDuration=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C19549111Tq.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.common.impl.usertracker.ecmarketing.model.ServerSwitchData");
        C19549111Tq c19549111Tq = (C19549111Tq) obj;
        if (Intrinsics.areEqual(this.LIZIZ, c19549111Tq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19549111Tq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19549111Tq.LIZLLL) && Intrinsics.areEqual(this.LJ, c19549111Tq.LJ)) {
            return true;
        }
        return false;
    }
}
