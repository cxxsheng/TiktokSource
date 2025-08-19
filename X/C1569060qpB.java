package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569060qpB extends MannorContextProviderFactory implements InterfaceC1520900pZV {
    public Context LIZIZ;
    public Fragment LIZJ;
    public Aweme LIZLLL;
    public C21615119bm LJ;
    public InterfaceC1564960qiZ LJFF;
    public ILokiBus LJI;
    public InterfaceC21510018zv LJII;

    @Override // X.InterfaceC1520900pZV
    public final void LIZ(InterfaceC21510018zv iLokiComponent) {
        Intrinsics.checkNotNullParameter(iLokiComponent, "iLokiComponent");
        this.LJII = iLokiComponent;
    }
}
