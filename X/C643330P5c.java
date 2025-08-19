package X;

import com.bytedance.android.livelinksdk.model.Config;

/* renamed from: X.0P5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643330P5c implements C0P7B {
    public static final C643330P5c b = new C643330P5c(Config.InteractMode.MULTI_ANCHOR);
    public static final C643330P5c c = new C643330P5c(Config.InteractMode.PK);
    public static final C643330P5c d = new C643330P5c(Config.InteractMode.GAME_AUDIO);
    public static final C643330P5c e = new C643330P5c(Config.InteractMode.NORMAL);
    public final Config.InteractMode a;

    @Override // X.C0P7B, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public Config.InteractMode LIZ() {
        return this.a;
    }

    public C643330P5c(Config.InteractMode interactMode) {
        this.a = interactMode;
    }
}
