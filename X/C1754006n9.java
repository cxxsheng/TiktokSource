package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06n9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1754006n9 implements InterfaceC1818206xV, C07VH {
    public final InterfaceC1754406nD a;
    public final InterfaceC1731706jY b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1818206xV
    public final void LLLZL(long j) {
        this.a.LLLZL(j);
    }

    @Override // X.InterfaceC1818206xV
    public final void e1(boolean z) {
        this.b.LJJI(z);
    }

    public C1754006n9(InterfaceC1754406nD playFragment, InterfaceC1731706jY injectEventService) {
        Intrinsics.checkNotNullParameter(playFragment, "playFragment");
        Intrinsics.checkNotNullParameter(injectEventService, "injectEventService");
        this.a = playFragment;
        this.b = injectEventService;
    }

    @Override // X.InterfaceC1818206xV
    public final void LIZ(long j, String str, Bundle bundle) {
        this.a.Sg(j, str, bundle, null, false, false);
    }

    @Override // X.InterfaceC1818206xV
    public final void K0(int i, int i2, int i3, String source, Object obj) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.a.K0(i, i2, i3, source, obj);
    }

    @Override // X.InterfaceC1818206xV
    public final void v0(Episode episode, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.a.v0(episode, str, str2, str3, str4, str5, str6, z);
    }
}
