package X;

import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0CCD, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CCD {
    public String LIZIZ;
    public InterfaceC641520OzD LIZJ;
    public Config.MixStreamType LIZ = Config.MixStreamType.NONE;
    public final C641190Oyg LIZLLL = new C641190Oyg();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraStreamMixerConfig={mixStreamType=");
        sb.append(this.LIZ);
        sb.append(",mixStreamUrl=");
        sb.append(this.LIZ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
