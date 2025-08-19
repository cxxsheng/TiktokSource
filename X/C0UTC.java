package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTC, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTC {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTC)) {
            return false;
        }
        C0UTC c0utc = (C0UTC) obj;
        return Intrinsics.areEqual(this.LIZ, c0utc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0utc.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackFlowConfig(scene=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C0UTC() {
        this(null, PlatformAbility.LIZIZ.getApplication().getResources().getString(R.string.__res_0x7f113b9f));
    }

    public C0UTC(String str, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = str;
        this.LIZIZ = text;
    }
}
