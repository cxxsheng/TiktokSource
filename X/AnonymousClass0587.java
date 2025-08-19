package X;

import Y.ACListenerS29S1100000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0587, reason: invalid class name */
/* loaded from: classes23.dex */
public final class AnonymousClass0587 extends RecyclerViewWithFooterAdapter {
    public static final int c;
    public List<String> a = new ArrayList();
    public Function2<? super Integer, ? super String, Unit> b;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.a.size();
    }

    static {
        int customWordsMaxCount;
        IExternalMiscService miscService = IMProxy.get().getMiscService();
        if (miscService != null) {
            customWordsMaxCount = miscService.getCustomWordsMaxCount();
        } else {
            customWordsMaxCount = 5;
        }
        c = customWordsMaxCount;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) throws Throwable {
        Context context;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d32f2, viewGroup, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(this, 4650));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0588
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        if (viewGroup != null && viewGroup.getContext() != null) {
            int i2 = AnonymousClass0586.e;
            Function2<? super Integer, ? super String, Unit> function2 = this.b;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d32f1, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new AnonymousClass0586(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function2);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (i >= 0 && i < getBasicItemCount() && (viewHolder instanceof AnonymousClass0586)) {
            AnonymousClass0586 anonymousClass0586 = (AnonymousClass0586) viewHolder;
            String str = this.a.get(i);
            if (str == null) {
                anonymousClass0586.getClass();
                return;
            }
            DmtTextView dmtTextView = anonymousClass0586.b;
            if (dmtTextView != null) {
                dmtTextView.setText(str);
            }
            AppCompatImageView appCompatImageView = anonymousClass0586.c;
            if (appCompatImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS29S1100000_2(anonymousClass0586, str, 51));
            }
            if (i == c - 1) {
                View view = anonymousClass0586.d;
                if (view == null) {
                    return;
                }
                view.setVisibility(8);
                return;
            }
            View view2 = anonymousClass0586.d;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(0);
        }
    }
}
