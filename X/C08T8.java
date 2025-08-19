package X;

import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.xemoji.model.AiEmoji;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08T8, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08T8 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C08T5 a;
    public final List<AiEmoji> b = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C08T8(C08T5 c08t5) {
        this.a = c08t5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C08T7.e;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C08T5 c08t5 = this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0212, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C08T7(c08t5, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < getItemCount()) {
            AiEmoji emoji = (AiEmoji) ((ArrayList) this.b).get(i);
            if (holder instanceof C08T7) {
                C08T7 c08t7 = (C08T7) holder;
                c08t7.getClass();
                Intrinsics.checkNotNullParameter(emoji, "emoji");
                if (emoji.LJII) {
                    ImageView editView = c08t7.b;
                    Intrinsics.checkNotNullExpressionValue(editView, "editView");
                    UtilityKotlinExtentionsKt.setVisibilityGone(editView);
                    View selectView = c08t7.c;
                    Intrinsics.checkNotNullExpressionValue(selectView, "selectView");
                    UtilityKotlinExtentionsKt.setVisibilityGone(selectView);
                    c08t7.d.setBackground(ContextCompat.getDrawable(c08t7.itemView.getContext(), R.drawable.__res_0x7f080376));
                    return;
                }
                ImageView editView2 = c08t7.b;
                Intrinsics.checkNotNullExpressionValue(editView2, "editView");
                UtilityKotlinExtentionsKt.setVisibilityVisible(editView2);
                View selectView2 = c08t7.c;
                Intrinsics.checkNotNullExpressionValue(selectView2, "selectView");
                UtilityKotlinExtentionsKt.setVisibilityVisible(selectView2);
                c08t7.c.setSelected(emoji.LJ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(emoji.LIZIZ(null));
                String strRelease = StringBuilderCache.release(sb);
                if (!Intrinsics.areEqual(strRelease, c08t7.d.getTag())) {
                    ImFrescoUtils.INSTANCE.bindImage(c08t7.d, strRelease, "AiEmojiPreviewListAdapter");
                    c08t7.d.setTag(strRelease);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08t7.b, new ACListenerS18S0200000_4(c08t7, emoji, BuildConfig.VERSION_CODE));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08t7.d, new ACListenerS18S0200000_4(c08t7, emoji, 122));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08t7.c, new ACListenerS18S0200000_4(c08t7, emoji, 123));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        AiEmoji aiEmoji;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        if (!(holder instanceof C08T7)) {
            return;
        }
        boolean z = false;
        Object obj = payloads.get(0);
        if ((obj instanceof AiEmoji) && (aiEmoji = (AiEmoji) obj) != null) {
            z = aiEmoji.LJ;
        }
        ((C08T7) holder).c.setSelected(z);
    }
}
