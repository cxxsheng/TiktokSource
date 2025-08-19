package X;

import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.0C5M, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C5M {
    public final int LIZ;
    public final List<Integer> LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public ClientUIInfo LJ;

    public C0C5M(int i, List<Integer> list, int i2) {
        this(i, list, i2, (ClientUIInfo) null, 24);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchSceneWithPlayModeEvent(scene=");
        sb.append(this.LIZ);
        sb.append(", playMode=");
        sb.append(this.LIZIZ);
        sb.append(", uiLayout=");
        sb.append(this.LIZJ);
        sb.append(", isFromBroadcast=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0C5M(int i, List list, int i2, ClientUIInfo clientUIInfo, int i3) {
        this(i, (List<Integer>) list, (i3 & 4) != 0 ? 0 : i2, false, (i3 & 16) != 0 ? null : clientUIInfo);
    }

    public C0C5M(int i, List<Integer> list, int i2, boolean z, ClientUIInfo clientUIInfo) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = clientUIInfo;
    }
}
