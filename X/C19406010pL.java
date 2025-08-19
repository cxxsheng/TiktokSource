package X;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import java.util.regex.Matcher;

/* renamed from: X.10pL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19406010pL extends BaseAdapter<IMUser> {
    public static final /* synthetic */ int x = 0;

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((AbstractC19405910pK) viewHolder).i2((IMUser) this.mItems.get(i), null);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("previous_page", null);
        c0vss.LIZ.putString("enter_from", null);
        return LLLLZIL(null, viewGroup, c0vss.LIZ);
    }

    public static C19405810pJ LLLLZIL(LifecycleOwner lifecycleOwner, ViewGroup viewGroup, Bundle bundle) {
        View viewLJFF = C19391710n2.LIZIZ.LJFF(viewGroup);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJFF, R.id.iv_avatar);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJFF, R.id._4l4_res_0x7f0ac68f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams() != null && bundle != null && bundle.getInt("avatar_size", 0) > 0) {
            int i = bundle.getInt("avatar_size", 0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = i;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = i;
            float f = 20;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().width = (int) FunctoolsKt.LIZJ(f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().height = (int) FunctoolsKt.LIZJ(f);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            float f2 = -1;
            layoutParams.bottomMargin = (int) FunctoolsKt.LIZJ(f2);
            layoutParams.rightMargin = (int) FunctoolsKt.LIZJ(f2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent() instanceof View) && ((View) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent()).getLayoutParams() != null && bundle != null && bundle.getInt("avatar_parent_size", 0) > 0) {
            int i2 = bundle.getInt("avatar_parent_size", 0);
            ((View) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent()).getLayoutParams().width = i2;
            ((View) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent()).getLayoutParams().height = i2;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJFF, R.id.n3t);
        if (imageView != null) {
            imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewLJFF.getContext(), R.color.TextPrimary));
        }
        return new C19405810pJ(viewLJFF, bundle, lifecycleOwner);
    }

    public static void LLLLZLL(int i, TextView textView, String str, String str2) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060180);
        if (str2.contains(".")) {
            str2 = str2.replace(".", "\\.");
        }
        SpannableString spannableString = new SpannableString(str);
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2).matcher(spannableString);
            if (matcher.find()) {
                int iStart = matcher.start();
                int iEnd = matcher.end();
                if (iStart >= i) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), iStart, iEnd, 33);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.fri12", "ghigligkwo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        textView.setText(spannableString);
    }
}
