package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.source.Source;

/* renamed from: X.0IPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470330IPs implements InterfaceC470380IPx {
    @Override // com.ss.ttvideoengine.source.Source
    public final boolean LIZ() {
        return false;
    }

    @Override // com.ss.ttvideoengine.source.Source
    public final void LIZIZ() {
    }

    @Override // com.ss.ttvideoengine.source.Source
    public final void vid() {
    }

    @Override // com.ss.ttvideoengine.source.Source
    public final Source.Type type() {
        return Source.Type.DIRECT_URL_SOURCE;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DirectUrlSource{vid='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", urlItems=");
        sb.append((Object) null);
        sb.append(", codecStrategy=");
        sb.append(0);
        sb.append(", smartUrlEnabled=");
        sb.append(false);
        sb.append(", smartUrlVersion=");
        sb.append(0);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
