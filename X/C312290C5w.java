package X;

import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0C5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C312290C5w {
    public final int LIZ;
    public final int LIZIZ;
    public List<Integer> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public ClientUIInfo LJFF;

    public ClientUIInfo LIZ() {
        return this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchSceneEvent(scene=");
        sb.append(this.LIZ);
        sb.append(", uiLayout=");
        sb.append(this.LIZIZ);
        sb.append(", playModes=");
        sb.append(this.LIZJ);
        sb.append(", isFromBroadcast=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public void LIZIZ(ClientUIInfo clientUIInfo) {
        this.LJFF = clientUIInfo;
    }

    public C312290C5w(int i, int i2, List<Integer> list, boolean z, boolean z2, ClientUIInfo clientUIInfo) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = clientUIInfo;
    }

    public /* synthetic */ C312290C5w(int i, int i2, List list, boolean z, boolean z2, ClientUIInfo clientUIInfo, int i3) {
        this(i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? null : clientUIInfo);
    }
}
