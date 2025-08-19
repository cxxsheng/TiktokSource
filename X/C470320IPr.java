package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.source.Source;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0IPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470320IPr implements InterfaceC470380IPx {
    public static final List<String> LIZ = Collections.unmodifiableList(Arrays.asList("h264", "bytevc1", "bytevc2"));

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
        return Source.Type.VID_PLAY_AUTH_TOKEN_SOURCE;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VidPlayAuthTokenSource{vid='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", playAuthToken='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", encodeType='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", supportedEncodeTypes=");
        sb.append((Object) null);
        sb.append(", resolution=");
        sb.append((Object) null);
        sb.append(", codecStrategy=");
        sb.append(0);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
