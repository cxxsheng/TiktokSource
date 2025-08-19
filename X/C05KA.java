package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ui.FrescoCustomCacheUtilKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05KA, reason: invalid class name */
/* loaded from: classes23.dex */
public class C05KA extends C0XF0<C292520BRv, C05KB> {
    public C05KA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d2a, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C05KB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(C05KB p0, C292520BRv p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        HSImageView hSImageView = p0.a;
        if (hSImageView != null) {
            FrescoCustomCacheUtilKt.showImage(hSImageView, p1.LIZIZ, 0, null);
        }
        TextView textView = p0.b;
        if (textView != null) {
            textView.setText(p1.LIZ);
        }
        if (p1.LIZJ) {
            View view = p0.c;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
                return;
            }
            return;
        }
        View view2 = p0.c;
        if (view2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view2);
    }
}
