package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.1BOY, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BOY extends C2208251BOa {

    @SerializedName("sub_channels")
    public List<C1BOZ> LIZJ;

    public final List<C1BOZ> LIZJ() {
        return this.LIZJ;
    }

    public C1BOY() {
        this(null, null, null);
    }

    @Override // X.C2208251BOa
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomEditHomeTabData(tabId=");
        sb.append(LIZ());
        sb.append(", isShow=");
        sb.append(LIZIZ());
        sb.append(", subChannels=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(List<C1BOZ> list) {
        this.LIZJ = list;
    }

    public C1BOY(String str, Boolean bool, List<C1BOZ> list) {
        super(str, bool);
        this.LIZJ = list;
    }
}
