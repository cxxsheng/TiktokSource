package X;

import Y.ACListenerS16S0200000_2;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.danmaku.blocking.ShieldPosition;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05K5, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05K5 extends SimpleItemViewBinder<C05C4, C05K7> {
    public static final /* synthetic */ int LIZJ = 0;
    public final boolean LIZIZ;

    public C05K5(boolean z) {
        super(C05C4.class);
        this.LIZIZ = z;
    }

    @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
    public final RecyclerView.ViewHolder createViewHolder(ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.LIZIZ) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1153, parent, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1154, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C05K7(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areItemsTheSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem, newItem);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        C05C4 oldItem = (C05C4) obj;
        C05C4 newItem = (C05C4) obj2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (Intrinsics.areEqual(oldItem.LIZ, newItem.LIZ) && oldItem.LIZIZ == newItem.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
    public final void bindViewHolder(C05C4 c05c4, RecyclerView.ViewHolder viewHolder) {
        C05C4 model = c05c4;
        C05K7 viewHolder2 = (C05K7) viewHolder;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.x7f);
        int i = C05K6.LIZ[model.LIZIZ.ordinal()];
        int i2 = 4;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f081eeb);
                        C1214150hak.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    if (!model.LIZJ) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f081eea);
                    }
                    C1214150hak.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                if (!model.LIZJ) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext().getResources(), R.color.white));
                }
                C1214150hak.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f081eec);
            C1214150hak.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (model.LIZLLL) {
            viewHolder2.a.setAlpha(1.0f);
        } else {
            viewHolder2.a.setAlpha(0.34f);
        }
        if (!model.LIZJ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.divider);
            ShieldPosition shieldPosition = model.LIZIZ;
            if (shieldPosition != ShieldPosition.SOLO && shieldPosition != ShieldPosition.BOTTOM) {
                i2 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i2);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.x7h);
        textView.setText(EmojiViewHelper.convertToEmojiSpan(textView.getContext(), model.LIZ, textView.getLineHeight()));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.x7h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, model, 509));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.in6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, model, 508));
    }
}
