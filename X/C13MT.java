package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.lang.ref.WeakReference;

/* renamed from: X.13MT, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13MT {
    public String LIZ;
    public WeakReference<SimVideoUrlModel> LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public volatile float LJ = 100000.0f;
    public C13MT LJFF;
    public C13MT LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioParam{sourceId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", modelRef=");
        sb.append(this.LIZIZ);
        sb.append(", originTargetLoudness=");
        sb.append(this.LJ);
        sb.append(", prev=");
        sb.append(this.LJFF);
        sb.append(", next=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
