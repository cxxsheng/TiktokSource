package X;

import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl$realShowVideoPendant$1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1130970fQa implements InterfaceC1140870fgY {
    public final /* synthetic */ Function0<String> LIZ;
    public final /* synthetic */ PendantConfigImpl LIZIZ;
    public final /* synthetic */ ViewGroup LIZJ;
    public final /* synthetic */ IGoldBoosterService LIZLLL;

    public C1130970fQa(ViewGroup viewGroup, IGoldBoosterService iGoldBoosterService, PendantConfigImpl pendantConfigImpl, Function0 function0) {
        this.LIZ = function0;
        this.LIZIZ = pendantConfigImpl;
        this.LIZJ = viewGroup;
        this.LIZLLL = iGoldBoosterService;
    }

    @Override // X.InterfaceC1140870fgY
    public final void onWindowFocusChanged(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger pendant focus on main thread: ");
        sb.append(this.LIZ.invoke());
        ALog.i("PendantConfigImpl", StringBuilderCache.release(sb));
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("trigger pendant focus true on main thread: ");
            sb2.append(this.LIZ.invoke());
            ALog.i("PendantConfigImpl", StringBuilderCache.release(sb2));
            PendantConfigImpl pendantConfigImpl = this.LIZIZ;
            pendantConfigImpl.LIZJ = null;
            ViewGroup viewGroup = this.LIZJ;
            Function0<String> function0 = this.LIZ;
            IGoldBoosterService iGoldBoosterService = this.LIZLLL;
            Intrinsics.checkNotNull(iGoldBoosterService);
            C1179530ggu.LIZ.post(new PendantConfigImpl$realShowVideoPendant$1(viewGroup, iGoldBoosterService, pendantConfigImpl, function0));
        }
    }
}
