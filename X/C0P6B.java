package X;

import com.bytedance.android.livelinksdk.model.Config;

/* renamed from: X.0P6B, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P6B implements C0P7C {
    public static final C0P6B b = new C0P6B(Config.MixStreamType.CLIENT_MIX);
    public static final C0P6B c = new C0P6B(Config.MixStreamType.SERVER_MIX);
    public static final C0P6B d = new C0P6B(Config.MixStreamType.RTC_CLIENT_MIX);
    public final Config.MixStreamType a;

    @Override // X.C0P7C, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public Config.MixStreamType LIZ() {
        return this.a;
    }

    public C0P6B(Config.MixStreamType mixStreamType) {
        this.a = mixStreamType;
    }
}
