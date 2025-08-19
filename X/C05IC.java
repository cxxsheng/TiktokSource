package X;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05IC, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05IC extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Function1<EffectGame, Unit> a;
    public final Function1<EffectGame, Unit> b;
    public final List<EffectGame> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        if (((EffectGame) ((ArrayList) this.c).get(i)).getEffectId() != null) {
            return r0.hashCode();
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C05IC(Function1<? super EffectGame, Unit> onItemClick, Function1<? super EffectGame, Unit> onItemShow) {
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(onItemShow, "onItemShow");
        this.a = onItemClick;
        this.b = onItemShow;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c7d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C058A(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C058A) {
            C058A c058a = (C058A) holder;
            EffectGame effectGame = (EffectGame) ((ArrayList) this.c).get(i);
            c058a.getClass();
            Intrinsics.checkNotNullParameter(effectGame, "effectGame");
            c058a.h = effectGame;
            if (effectGame.isMockData()) {
                TextView textView = c058a.f;
                if (textView != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView);
                }
                RemoteImageView remoteImageView = c058a.e;
                if (remoteImageView != null) {
                    UtilityKotlinExtentionsKt.LJIJI(remoteImageView);
                }
                View view = c058a.g;
                if (view != null) {
                    view.setBackground(ContextCompat.getDrawable(c058a.a.getContext(), R.drawable.im_social_effect_dialog_recent_item_bg_default));
                    return;
                }
                return;
            }
            View view2 = c058a.g;
            if (view2 != null) {
                view2.setBackground(ContextCompat.getDrawable(c058a.a.getContext(), R.drawable.im_social_effect_dialog_recent_item_bg));
            }
            effectGame.setShowPosition(i);
            c058a.c.invoke(effectGame);
            RemoteImageView remoteImageView2 = c058a.e;
            if (remoteImageView2 != null) {
                C1707880uR5.LJFF(remoteImageView2);
            }
            TextView textView2 = c058a.f;
            if (textView2 != null) {
                C1707880uR5.LJFF(textView2);
            }
            TextView textView3 = c058a.f;
            if (textView3 != null) {
                textView3.setText(effectGame.getTitle());
            }
            C555440Ljf c555440Ljf = new C555440Ljf(c058a.e);
            String iconUrl = effectGame.getIconUrl();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = iconUrl;
            int i2 = c058a.d;
            frescoLoadParams.LJFF = i2;
            frescoLoadParams.LJI = i2;
            c555440Ljf.LIZ("cause_EffectRecentHolder");
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
    }
}
