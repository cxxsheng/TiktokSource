package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854570XXo {

    @SerializedName("guide_icon_url")
    public final C854590XXq LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C854570XXo)) {
            return false;
        }
        C854570XXo c854570XXo = (C854570XXo) obj;
        return Intrinsics.areEqual(this.LIZ, c854570XXo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c854570XXo.LIZIZ);
    }

    public final int hashCode() {
        C854590XXq c854590XXq = this.LIZ;
        int iHashCode = (c854590XXq == null ? 0 : c854590XXq.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final C854590XXq LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C854570XXo() {
        this(null, "");
    }

    public final boolean LIZJ() {
        C854590XXq c854590XXq;
        if (!TextUtils.isEmpty(this.LIZIZ) && (c854590XXq = this.LIZ) != null && c854590XXq.LIZJ()) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideItemData(guideIconUrl=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C854570XXo(C854590XXq c854590XXq, String str) {
        this.LIZ = c854590XXq;
        this.LIZIZ = str;
    }
}
