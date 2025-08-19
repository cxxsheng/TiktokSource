package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.menu.PopoverMenuLinearLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lYQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366470lYQ {
    public final Context LIZ;
    public final ArrayList<C1366480lYR> LIZIZ;

    public final C05KX LIZ() {
        PopoverMenuLinearLayout popoverMenuLinearLayout;
        C05KX c05kx = new C05KX(this.LIZ);
        c05kx.b = this.LIZIZ;
        c05kx.setOrientation(1);
        Iterator<C1366480lYR> it = c05kx.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            C1366480lYR next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1366480lYR c1366480lYR = next;
            if (c1366480lYR.LIZ == -1) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c05kx.getContext()), R.layout.__res_0x7f0d1bd2, c05kx, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.dux.popover.menu.PopoverMenuLinearLayout");
                popoverMenuLinearLayout = (PopoverMenuLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c05kx.getContext()), R.layout.__res_0x7f0d1bd1, c05kx, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type com.bytedance.dux.popover.menu.PopoverMenuLinearLayout");
                popoverMenuLinearLayout = (PopoverMenuLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
            }
            if (c1366480lYR.LJI > 0) {
                ViewGroup.LayoutParams layoutParams = popoverMenuLinearLayout.getLayoutParams();
                layoutParams.width = c1366480lYR.LJI;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(popoverMenuLinearLayout, layoutParams);
            }
            popoverMenuLinearLayout.setId(c1366480lYR.LJFF);
            SceneContextHookUtil.setViewInvokePoint(popoverMenuLinearLayout, "com.ss.android.ugc.aweme.message2.bubble.IMPopoverMenuLayout.addPopoverItems()");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(popoverMenuLinearLayout, new ACListenerS16S0200000_2(c1366480lYR, c05kx, 785));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.jqf);
            AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.nc5);
            AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id._2y8_res_0x7f0abc03);
            if (i == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.vag).setVisibility(4);
                popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.FIRST);
            } else if (i == c05kx.b.size() - 1) {
                popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.LAST);
            }
            int i3 = c1366480lYR.LIZ;
            if (i3 > 0) {
                if (appCompatImageView != null) {
                    appCompatImageView.setVisibility(0);
                    appCompatImageView.setImageResource(c1366480lYR.LIZ);
                }
            } else if (i3 == 0 && appCompatImageView != null) {
                appCompatImageView.setVisibility(4);
            }
            CharSequence charSequence = c1366480lYR.LIZIZ;
            if (charSequence != null && appCompatTextView != null) {
                appCompatTextView.setText(charSequence);
            }
            if (c1366480lYR.LIZJ && appCompatTextView != null) {
                appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c05kx.getContext(), R.color.__res_0x7f0601e7));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) appCompatTextView.getText());
            sb.append(", ");
            sb.append(C0FEA.LIZ(R.string.__res_0x7f113a90));
            C1435805cv.LIZIZ(popoverMenuLinearLayout, StringBuilderCache.release(sb));
            c05kx.addView(popoverMenuLinearLayout);
            i = i2;
        }
        return c05kx;
    }

    public C1366470lYQ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new ArrayList<>();
    }
}
