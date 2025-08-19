package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955080aqt implements InterfaceC954800aqR {
    public final View LIZ;
    public final ViewGroup LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;

    @Override // X.InterfaceC954800aqR
    public final Context getContext() {
        return this.LIZIZ.getContext();
    }

    @Override // X.InterfaceC954800aqR
    public final void removeAllViews() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZIZ);
    }

    @Override // X.InterfaceC954800aqR
    public final void LIZ(int i) {
        LayoutParamExtensionsKt.LJIIJ(this.LIZIZ, i);
    }

    @Override // X.InterfaceC954800aqR
    public final <T extends View> T findViewById(int i) {
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, i);
    }

    @Override // X.InterfaceC954800aqR
    public final void removeView(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZIZ, view);
    }

    @Override // X.InterfaceC954800aqR
    public final boolean LIZLLL(int i) {
        View view = this.LIZLLL;
        if (view == null) {
            return false;
        }
        LayoutParamExtensionsKt.LJIIJ(view, i);
        return true;
    }

    public final void LJ(ConstraintLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZIZ.addView(view);
    }

    @Override // X.InterfaceC954800aqR
    public final void addView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZIZ.addView(view, -1, -1);
    }

    public final void LJFF(HSImageView view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        this.LIZIZ.addView(view, layoutParams);
    }

    @Override // X.InterfaceC954800aqR
    public final View LIZIZ(int i, boolean z) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, this.LIZIZ, z);
    }

    @Override // X.InterfaceC954800aqR
    public final View LIZJ(ProfilePreInflateViewInfo viewInfo, boolean z) {
        Intrinsics.checkNotNullParameter(viewInfo, "viewInfo");
        Context context = getContext();
        if (context == null) {
            return null;
        }
        Lazy lazy = ProfilePreInflateUtil.LIZ;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        return ProfilePreInflateUtil.LIZJ(viewInfo, context, layoutInflaterFrom, this.LIZIZ, z);
    }

    public C955080aqt(View view, ViewGroup container, C955070aqs c955070aqs) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = view;
        this.LIZIZ = container;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null) {
            if (c955070aqs != null) {
                i = c955070aqs.LIZJ;
            } else {
                i = -1;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, c955070aqs != null ? c955070aqs.LIZIZ : -1);
        }
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
