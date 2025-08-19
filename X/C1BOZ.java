package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.1BOZ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BOZ extends C2208251BOa {

    @SerializedName("sub_channels")
    public List<? extends C2208251BOa> LIZJ;

    public C1BOZ() {
        this(null, null, null);
    }

    @Override // X.C2208251BOa
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopEditHomeTabData(tabId=");
        sb.append(LIZ());
        sb.append(", isShow=");
        sb.append(LIZIZ());
        sb.append(", subChannels=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(List<? extends C2208251BOa> list) {
        this.LIZJ = list;
    }

    public C1BOZ(String str, Boolean bool, List<? extends C2208251BOa> list) {
        super(str, bool);
        this.LIZJ = list;
    }
}
