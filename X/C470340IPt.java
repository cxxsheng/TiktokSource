package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.source.Source;

/* renamed from: X.0IPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470340IPt implements InterfaceC470380IPx {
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
        return Source.Type.VIDEO_MODEL_SOURCE;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoModelSource{vid='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", videoModel=");
        sb.append((Object) null);
        sb.append(", resolution=");
        sb.append((Object) null);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
