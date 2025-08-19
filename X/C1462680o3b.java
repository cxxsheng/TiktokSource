package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base.OpenFeatureIconCallbackFrom;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462680o3b extends AbstractC1462770o3k<C1462500o3J, C1462630o3W> {
    public final InterfaceC1462830o3q LIZ;
    public final OpenFeatureIconCallbackFrom LIZIZ;
    public final Function1<C1462500o3J, Unit> LIZJ;

    @Override // X.InterfaceC1462950o42
    public final boolean accept(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return true;
    }

    @Override // X.InterfaceC1462790o3m
    public final RecyclerView.ViewHolder LIZ(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fd6, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1462630o3W(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ, this.LIZIZ);
    }

    @Override // X.AbstractC1462770o3k, X.InterfaceC1462790o3m
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object data) {
        AbstractC1462760o3j holder = (AbstractC1462760o3j) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(holder, data);
        Function1<C1462500o3J, Unit> function1 = this.LIZJ;
        if (function1 != null) {
            function1.invoke(data);
        }
    }

    @Override // X.AbstractC1462770o3k
    /* renamed from: LIZJ */
    public final void LIZIZ(AbstractC1462760o3j holder, C1462500o3J data) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(holder, data);
        Function1<C1462500o3J, Unit> function1 = this.LIZJ;
        if (function1 != null) {
            function1.invoke(data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1462680o3b(InterfaceC1462830o3q interfaceC1462830o3q, OpenFeatureIconCallbackFrom callbackFrom, Function1<? super C1462500o3J, Unit> function1) {
        Intrinsics.checkNotNullParameter(callbackFrom, "callbackFrom");
        this.LIZ = interfaceC1462830o3q;
        this.LIZIZ = callbackFrom;
        this.LIZJ = function1;
    }
}
