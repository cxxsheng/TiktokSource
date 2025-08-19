package X;

import com.bytedance.android.livelinksdk.model.Config;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P64, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P64 implements C0P7D {
    public static final C0P64 b = new C0P64(Config.Type.AUDIO);
    public static final C0P64 c = new C0P64(Config.Type.VIDEO);
    public final Config.Type a;

    @Override // X.C0P7D, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public Config.Type LIZ() {
        return this.a;
    }

    public C0P64(Config.Type real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }
}
