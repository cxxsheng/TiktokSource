package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0odB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484740odB {
    public int LIZ;
    public String LIZIZ = "";
    public List<? extends IImageModel> LIZJ = new ArrayList();
    public List<? extends IImageModel> LIZLLL = new ArrayList();
    public InterfaceC1618870s7W LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveQrCodeConfig{panelType=");
        sb.append(this.LIZ);
        sb.append(", desc='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", prePoster=");
        sb.append(this.LIZJ);
        sb.append(", savePoster=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
