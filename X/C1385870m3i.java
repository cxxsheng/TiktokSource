package X;

import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.view.DuxPopoverPrompt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385870m3i extends DuxPopoverPrompt {
    public final Activity LJIILJJIL;
    public C0W7L LJIILL;
    public final C1385880m3j LJIILLIIL;
    public final C1386130m48 LJIIZILJ;

    @Override // com.ss.android.ugc.aweme.view.DuxPopoverPrompt
    public final InterfaceC1386040m3z LJIIIIZZ() {
        C0W7L c0w7l = this.LJIILL;
        if (c0w7l != null) {
            Activity activity = this.LJIILJJIL;
            C1386130m48 c1386130m48 = this.LJIIZILJ;
            c1386130m48.LIZLLL(c0w7l);
            return CreativeStylePopoverFactory.LIZ(activity, 1116, c1386130m48);
        }
        "CreativePopoverPrompt creativePopover is Null".toString();
        throw new IllegalArgumentException("CreativePopoverPrompt creativePopover is Null");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1385870m3i(Activity activity, View anchor) {
        super(activity, new C0S0W(CollectionsKt__CollectionsKt.emptyList(), null), anchor, false, 0, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.LJIILJJIL = activity;
        this.LJIILLIIL = new C1385880m3j(0);
        C1386130m48 c1386130m48 = new C1386130m48();
        c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f061bd5));
        C1386110m46 c1386110m46 = c1386130m48.LIZ;
        c1386110m46.LIZLLL = false;
        c1386110m46.LIZIZ = -1L;
        c1386110m46.LJIJI = true;
        this.LJIIZILJ = c1386130m48;
    }
}
