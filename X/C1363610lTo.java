package X;

import Y.ACListenerS66S0100000_29;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363610lTo extends AbstractC1018040cUR<List<? extends Object>> {
    public final ICollectClickListener LIZ;

    public C1363610lTo(ICollectClickListener iCollectClickListener) {
        this.LIZ = iCollectClickListener;
    }

    @Override // X.AbstractC1018040cUR
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1363600lTn c1363600lTn = new C1363600lTn(parent);
        c1363600lTn.b = this.LIZ;
        return c1363600lTn;
    }

    @Override // X.AbstractC1018040cUR
    public final boolean LIZ(int i, Object items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return true;
    }

    @Override // X.AbstractC1018040cUR
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payload) {
        C1363620lTp c1363620lTp;
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (holder instanceof C1363600lTn) {
            C1363600lTn c1363600lTn = (C1363600lTn) holder;
            Object obj2 = items.get(i);
            if (obj2 instanceof C1363620lTp) {
                c1363620lTp = (C1363620lTp) obj2;
            } else {
                c1363620lTp = null;
            }
            c1363600lTn.getClass();
            if (c1363620lTp != null) {
                long j = c1363620lTp.LIZ;
                c1363600lTn.f = j;
                if (j > 0) {
                    c1363600lTn.c.setText(c1363600lTn.itemView.getContext().getString(R.string.__res_0x7f11607e, Long.valueOf(c1363600lTn.f)));
                    c1363600lTn.c.setVisibility(0);
                } else {
                    c1363600lTn.c.setVisibility(8);
                }
                c1363600lTn.c.setTextColor(C1900440zRf.LIZ(c1363620lTp.LIZJ, null));
                c1363600lTn.i2(c1363620lTp.LIZIZ);
                c1363600lTn.e = c1363620lTp;
                ImageView imageView = c1363600lTn.d;
                if (imageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS66S0100000_29(c1363600lTn, 19));
                }
            }
        }
    }
}
