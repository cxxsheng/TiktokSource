package X;

import Y.AConsumerS115S0100000_28;
import Y.AConsumerS2S0112000_28;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343630kxa extends AbstractC1343660kxd {
    @Override // X.AbstractC1343660kxd
    public final Consumer<C1343670kxe> LIZJ() {
        return new AConsumerS2S0112000_28(this, 0);
    }

    @Override // X.AbstractC1343660kxd
    public final Consumer<C1343680kxf> LIZLLL() {
        return new AConsumerS115S0100000_28(this, 68);
    }

    @Override // X.AbstractC1343660kxd
    public final void LIZIZ(Map<String, String> map, InterfaceC1343690kxg interfaceC1343690kxg, boolean z) {
        C1343650kxc c1343650kxc = this.LJIIIIZZ;
        if (c1343650kxc != null) {
            c1343650kxc.LIZLLL(interfaceC1343690kxg);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1343630kxa(Context context, String str, MusicModel musicModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        super(applicationContext, str, musicModel, new C1DRP(false, true, true, "prop_detail_page"), false);
    }
}
