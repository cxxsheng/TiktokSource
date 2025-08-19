package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14L0, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14L0 {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZIZ(context, i, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View LIZIZ(Context context, int i, ViewGroup viewGroup) throws Throwable {
        InterfaceC1017790cU2 inflater;
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof C0QLV) {
            inflater = ((C0QLV) context).getInflater();
        } else {
            inflater = null;
        }
        X2CBaseInflate x2CBaseInflate = (X2CBaseInflate) Lego.INSTANCE.getComponent(new X2CItemFeed());
        if (inflater != null && inflater.hasView(i)) {
            view = inflater.LIZ(i);
        } else if (x2CBaseInflate == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        } else if (x2CBaseInflate.hasView(i)) {
            view = x2CBaseInflate.getView(context, i);
        } else {
            view = x2CBaseInflate.getView(context, i);
        }
        Intrinsics.checkNotNull(view);
        return view;
    }
}
