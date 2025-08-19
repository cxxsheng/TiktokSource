package X;

import com.ss.bytertc.engine.type.MessageConfig;

/* renamed from: X.0P6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643570P6a implements C0P7G {
    public static final C643570P6a b = new C643570P6a(MessageConfig.RELIABLE_ORDERED);
    public final MessageConfig a;

    @Override // X.C0P7G, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public MessageConfig LIZ() {
        return this.a;
    }

    public C643570P6a(MessageConfig messageConfig) {
        this.a = messageConfig;
    }
}
