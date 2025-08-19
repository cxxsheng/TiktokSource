package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.model.data.onestop.ComponentType;
import kotlin.jvm.internal.Intrinsics;

@ComponentType(type = "1406")
/* renamed from: X.18wE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21487118wE implements InterfaceC891803Tt {

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final C21486418w7 a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C21487118wE) && Intrinsics.areEqual(this.a, ((C21487118wE) obj).a);
    }

    public final int hashCode() {
        C21486418w7 c21486418w7 = this.a;
        if (c21486418w7 == null) {
            return 0;
        }
        return c21486418w7.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoComponentModel(video=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C21486418w7 LIZ() {
        return this.a;
    }

    public C21487118wE() {
        this(null);
    }

    public C21487118wE(C21486418w7 c21486418w7) {
        this.a = c21486418w7;
    }
}
