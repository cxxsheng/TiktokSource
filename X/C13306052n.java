package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.052n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13306052n extends RecyclerView.Adapter<C1275604sB> {
    public final Context a;
    public final ArrayList<C0A9T> b;
    public Function2<? super Integer, ? super C0A9T, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C13306052n(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
        this.b = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d1449, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C1275604sB c1275604sB = new C1275604sB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1275604sB.itemView, new ACListenerS16S0200000_2(this, c1275604sB, 41));
        return c1275604sB;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1275604sB holder = (C1275604sB) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i == this.b.size() - 1) {
            marginLayoutParams.bottomMargin = UtilityKotlinExtentionsKt.LIZJ(8);
        } else {
            marginLayoutParams.bottomMargin = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, marginLayoutParams);
        C0A9T c0a9t = this.b.get(i);
        Intrinsics.checkNotNullExpressionValue(c0a9t, "get(...)");
        C0A9T c0a9t2 = c0a9t;
        if (!TextUtils.isEmpty(c0a9t2.c)) {
            if (!TextUtils.isEmpty(c0a9t2.e)) {
                TextView textView = holder.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c0a9t2.e);
                sb.append('/');
                sb.append(c0a9t2.c);
                textView.setText(StringBuilderCache.release(sb));
            } else {
                holder.a.setText(String.valueOf(c0a9t2.c));
            }
        }
        if (c0a9t2.h) {
            UtilityKotlinExtentionsKt.LJIIJ(holder.b);
        } else {
            UtilityKotlinExtentionsKt.LJIIIIZZ(holder.b);
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GamecpTracker.LJIIZILJ(itemView, "role_choose", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.052o
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 4;
            }
        }, true, 32);
    }
}
