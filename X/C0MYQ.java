package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MYQ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MYQ {
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;

    public C0MYQ(View refContainer) {
        Intrinsics.checkNotNullParameter(refContainer, "refContainer");
        this.LIZ = refContainer;
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(refContainer, R.id.qnc);
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(refContainer, R.id.j1k);
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(refContainer, R.id.o3c);
    }

    public static void LIZLLL(View view, String str) {
        int i;
        if (C558280LoF.LJII(str)) {
            i = R.drawable.im_bg_ref_msg_line_has_wallpaper;
        } else if (C1865790yXm.LJIILJJIL()) {
            i = R.drawable.im_bg_ref_msg_line_night;
        } else {
            i = R.drawable.im_bg_ref_msg_line_opt;
        }
        if (view != null) {
            view.setBackgroundResource(i);
        }
    }

    public final void LIZIZ(String str, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.LIZIZ;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.LIZJ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.LIZLLL;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.LIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.o7u);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View view5 = this.LIZLLL;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.o7v);
        }
        LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, str);
        LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, str);
        if (z) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                return;
            }
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
    }

    public final void LIZ(int i, String str, String realHint, boolean z, boolean z2) {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i2;
        Context context;
        int i3;
        Drawable drawableMutate;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(realHint, "realHint");
        IMLog.i("RefViewManager", "updateHintRef()");
        View view = this.LIZIZ;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.LIZJ;
        int i4 = 0;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.LIZLLL;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.LIZJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.tv_hint);
        } else {
            textView = null;
        }
        View view5 = this.LIZJ;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.kob);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View view6 = this.LIZJ;
        if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.kn8)) != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
            i2 = layoutParams2.width;
        } else {
            i2 = 0;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            i4 = layoutParams.width;
        }
        if (textView != null) {
            textView.setMaxWidth((i - i2) - i4);
            textView.setText(realHint);
        }
        if (realHint.length() <= Constants.LIZLLL) {
            EmojiViewHelper.LJII(textView, "RefViewManager.updateHintRef", "chat_room_msg");
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(z);
        if (z2) {
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LJJIIJZLJL));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(c0mysLIZ.LJJIIZ);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LJ));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null || (context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext()) == null) {
            return;
        }
        if (C1865790yXm.LJIILJJIL()) {
            i3 = R.drawable.im_bg_ref_msg_line_night;
        } else {
            i3 = R.drawable.im_bg_ref_msg_line_opt;
        }
        if (C558280LoF.LJII(str)) {
            Drawable drawable = ContextCompat.getDrawable(context, i3);
            if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
                return;
            }
            C0MYV.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, c0mysLIZ.LJ), drawableMutate);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundDrawable(drawable);
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(i3);
    }

    public static void LIZJ(C0MYQ c0myq, String str, boolean z, C0MZL coverUrlModel, int i, int i2, String str2, C1746200vQt c1746200vQt, int i3) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        SimpleDraweeView simpleDraweeView;
        String string;
        C1746200vQt c1746200vQt2 = c1746200vQt;
        String str3 = str2;
        int i4 = i;
        int i5 = -1;
        if ((i3 & 8) != 0) {
            i4 = -1;
        }
        if ((i3 & 16) == 0) {
            i5 = i2;
        }
        TextView textView = null;
        if ((i3 & 32) != 0) {
            str3 = null;
        }
        if ((i3 & 128) != 0) {
            c1746200vQt2 = null;
        }
        Intrinsics.checkNotNullParameter(coverUrlModel, "coverUrlModel");
        IMLog.i("RefViewManager", "updateMediaRef()");
        View view = c0myq.LIZIZ;
        int i6 = 0;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = c0myq.LIZJ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = c0myq.LIZLLL;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = c0myq.LIZIZ;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.qn__res_0x7f0a6e96);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View view5 = c0myq.LIZIZ;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.qn__res_0x7f0a6e97);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        View view6 = c0myq.LIZIZ;
        if (view6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.nbj);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        View view7 = c0myq.LIZIZ;
        if (view7 != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.b3);
        } else {
            simpleDraweeView = null;
        }
        View view8 = c0myq.LIZIZ;
        if (view8 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._2fd_res_0x7f0ab8e2);
        }
        LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, str);
        LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, str);
        if (z) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        } else {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        }
        if (str3 != null && str3.length() != 0) {
            if (textView != null) {
                textView.setVisibility(0);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060198));
                textView.setText(str3);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            if (simpleDraweeView != null) {
                simpleDraweeView.setVisibility(8);
            }
        } else {
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (simpleDraweeView != null) {
                simpleDraweeView.setVisibility(0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                if (coverUrlModel.LIZJ) {
                    i6 = 8;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(i6);
            }
            if (simpleDraweeView != null) {
                if (c1746200vQt2 != null) {
                    if (!Intrinsics.areEqual(simpleDraweeView.getTag(), c1746200vQt2.LIZ)) {
                        simpleDraweeView.setTag(c1746200vQt2.LIZ);
                        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(simpleDraweeView);
                        frescoLoadParams.setCallerId("cause_RefViewManager1");
                        frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(simpleDraweeView.getContext(), R.color.__res_0x7f060040));
                        frescoLoadParams.setAutoPlayAnimations(true);
                        GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                        if (hierarchy != null) {
                            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                        }
                        if (i4 > 0 && i5 > 0) {
                            ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = i4;
                                layoutParams.height = i5;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
                        }
                        ImFrescoHelper.LJIIIZ(c1746200vQt2, simpleDraweeView, frescoLoadParams, null, null, false);
                    }
                } else if (!Intrinsics.areEqual(simpleDraweeView.getTag(), coverUrlModel.LIZ)) {
                    simpleDraweeView.setTag(coverUrlModel.LIZ);
                    FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(simpleDraweeView);
                    frescoLoadParams2.setUrlModel(coverUrlModel.LIZ);
                    frescoLoadParams2.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                    frescoLoadParams2.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                    frescoLoadParams2.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(simpleDraweeView.getContext(), R.color.__res_0x7f060040));
                    frescoLoadParams2.setAutoPlayAnimations(true);
                    frescoLoadParams2.setCallerId("cause_RefViewManager");
                    GenericDraweeHierarchy hierarchy2 = simpleDraweeView.getHierarchy();
                    if (hierarchy2 != null) {
                        hierarchy2.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                    }
                    if (i4 > 0 && i5 > 0) {
                        ViewGroup.LayoutParams layoutParams2 = simpleDraweeView.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.width = i4;
                            layoutParams2.height = i5;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams2);
                    }
                    ImFrescoHelper.loadFresco(frescoLoadParams2);
                }
            }
        }
        if (coverUrlModel.LIZJ) {
            string = c0myq.LIZ.getContext().getString(R.string.__res_0x7f113aa8);
        } else {
            string = c0myq.LIZ.getContext().getString(R.string.__res_0x7f114305);
        }
        C1435805cv.LIZJ(simpleDraweeView, string);
    }
}
