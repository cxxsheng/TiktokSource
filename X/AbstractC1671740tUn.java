package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1671740tUn {
    public final Context a;
    public final View b;

    public abstract void LIZ(C556930Lm4 c556930Lm4);

    public abstract int LIZIZ();

    public void LIZJ() {
    }

    public void LJ() {
    }

    public void LJFF() {
    }

    public void LIZLLL() {
        EventBusWrapper.unregister(this);
    }

    public void LJI() {
        EventBusWrapper.register(this);
    }

    public void LJII() {
        EventBusWrapper.unregister(this);
    }

    public AbstractC1671740tUn(View view, VideoViewHolderProducerParams params) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        Context context = view.getContext();
        Intrinsics.checkNotNull(context);
        this.a = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LIZIZ(), (ViewGroup) view, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
