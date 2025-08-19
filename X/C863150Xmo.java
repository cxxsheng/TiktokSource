package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xmo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863150Xmo extends AbstractC863090Xmi {
    public final C863970Xo8 a;
    public final C864010XoC b;
    public final InterfaceC863020Xmb c;
    public final InterfaceC863030Xmc d;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C863150Xmo(C863970Xo8 avatarStyle, C864010XoC avatarData) {
        Intrinsics.checkNotNullParameter(avatarStyle, "avatarStyle");
        Intrinsics.checkNotNullParameter(avatarData, "avatarData");
        this.a = avatarStyle;
        this.b = avatarData;
        this.c = null;
        this.d = null;
    }
}
