package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.absettings.QualityDescriptionHighlightColor;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView;
import com.ss.android.ugc.aweme.helper.DrawableCacheHelper;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0XpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C864710XpK {
    public static final int LJFF;
    public static final int LJII;
    public static final int LJIIJJI;
    public static final int LJIIL;
    public static final int LJIILIIL;
    public static final int LJIILJJIL;
    public static final int LJIILL;
    public static final int LJIILLIIL;
    public static final int LJIIZILJ;
    public static final int LJIJ;
    public static final int LJIJI;
    public final View LIZ;
    public View LIZIZ;
    public View LIZJ;
    public List<Comment> LIZLLL;
    public final DrawableCacheHelper LJ;
    public static final int LJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIIIIZZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public final void LJ() {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.jca);
        ViewGroup viewGroup2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.zy6);
        } else {
            viewGroup = null;
        }
        LJIIIIZZ(viewGroup);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.jcb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.zy6);
        }
        LJIIIIZZ(viewGroup2);
    }

    public void LJII() {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        View view = this.LIZIZ;
        int i = LJFF;
        C864730XpM.LJIIJ(i, view);
        C864730XpM.LJIIJ(i, this.LIZJ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._4cs_res_0x7f0ac519);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        LIZJ((MusicTimeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.ruu));
        LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.oe4));
        LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.eyw));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.b4p);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.addRule(9, -1);
                layoutParams2.addRule(8, R.id.oe4);
                layoutParams2.addRule(2, R.id.rd1);
            }
            int i2 = LJIJ;
            C864730XpM.LJIIIIZZ(i2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            C864730XpM.LJII(i2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.u69);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
            if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.addRule(8, R.id.b_5_res_0x7f0a1318);
                layoutParams.addRule(2, R.id.rd1);
                layoutParams.addRule(1, R.id.b4p);
            }
            C864730XpM.LJIIIIZZ(LJIJI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            C864730XpM.LJII(LJIIZILJ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
    }

    static {
        float f = 10;
        LJFF = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = 6;
        LJII = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f3 = 8;
        LJIIJJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f4 = 14;
        LJIILIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f5 = 20;
        LJIILJJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIILL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIILLIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIIZILJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LJIJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void LJFF(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        this.LJ.LIZ(R.drawable.__res_0x7f082ad5, R.color.TextPrimary, imageView);
    }

    public C864710XpK(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LJ = new DrawableCacheHelper();
        LJIIJ(null);
        LJIIIZ(null);
    }

    public static void LJIIIIZZ(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i).setBackground(null);
        }
    }

    public static void LIZJ(MusicTimeView musicTimeView) {
        RelativeLayout.LayoutParams layoutParams;
        if (musicTimeView != null) {
            ViewGroup.LayoutParams layoutParams2 = musicTimeView.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.addRule(0, R.id.oe4);
            }
            musicTimeView.setBackgroundResource(R.drawable.__res_0x7f083061);
            C864730XpM.LJIIIZ(LJII, musicTimeView);
            C864730XpM.LJIIIIZZ(0, musicTimeView);
        }
    }

    public final void LIZLLL(View view) {
        if (view == null) {
            return;
        }
        C864730XpM.LJ(-2, -2, view);
        LJIIL(R.drawable.__res_0x7f082de5, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.naa));
        LJIIL(R.drawable.__res_0x7f082ba7, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kf__res_0x7f0a4712));
        LJIIL(R.drawable.__res_0x7f082e2c, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_play));
    }

    public final void LJIIJ(View view) {
        if (this.LIZIZ == null) {
            if (view == null) {
                view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.oju);
            }
            this.LIZIZ = view;
        }
        View view2 = this.LIZIZ;
        if (view2 == null) {
            return;
        }
        C864730XpM.LJFF(-2, view2);
        int i = SearchUiQualityUpgradeHelper.LIZ;
        SearchUiQualityUpgradeHelper.LJFF(this.LIZIZ);
    }

    public final void LJIILIIL(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C864730XpM.LJFF(i, this.LIZIZ);
        View view = this.LIZIZ;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w3w);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        C864730XpM.LJFF(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        C864730XpM.LJFF(i, this.LIZJ);
        View view2 = this.LIZJ;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p23)) != null) {
            C864730XpM.LJFF(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
    }

    public final void LIZ(MentionTextView mentionTextView) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String strLIZIZ;
        if (mentionTextView == null) {
            return;
        }
        try {
            if (C0Z8X.LIZ(this.LIZ.getContext())) {
                strLIZIZ = ((C883030Ydm) QualityDescriptionHighlightColor.LIZIZ.getValue()).LIZ();
            } else {
                strLIZIZ = ((C883030Ydm) QualityDescriptionHighlightColor.LIZIZ.getValue()).LIZIZ();
            }
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.uiu1.bas223", "adjspasty", "java/lang/Exception", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f0601f2);
        }
        mentionTextView.setSpanColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        mentionTextView.setSpanStyle(0);
    }

    public final void LIZIZ(View view) {
        if (view == null) {
            return;
        }
        view.setPaddingRelative(view.getPaddingStart(), LJIILIIL, view.getPaddingEnd(), view.getPaddingBottom());
        C864730XpM.LJIIIIZZ(0, view);
        C864730XpM.LJIIIZ(0, view);
        C864730XpM.LIZLLL(LJIILJJIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5_));
        LJIIJJI(R.id.oa8, R.id.f55, view);
        LJIIJJI(R.id.oac, R.id.mr4, view);
        LJIIJJI(R.id.oab, R.id.d5n, view);
        LJIIJJI(R.id.ock, R.id.jyl, view);
        LJIIJJI(R.id.ohf, R.id.x37, view);
        this.LJ.LIZ(R.drawable.__res_0x7f082dc5, R.color.TextPrimary, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mr4));
        LJFF((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x37));
    }

    public final void LJIIIZ(View view) {
        int iHashCode;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZJ = view;
        if (view == null) {
            return;
        }
        C864730XpM.LJFF(-2, view);
        View view2 = this.LIZJ;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p23)) != null) {
            C864730XpM.LJFF(-2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[initLayoutAlbum] this:");
        sb.append(hashCode());
        sb.append(" layoutAlbum:");
        View view3 = this.LIZJ;
        if (view3 != null) {
            iHashCode = view3.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(' ');
        StringBuilderCache.release(sb);
        int i = SearchUiQualityUpgradeHelper.LIZ;
        SearchUiQualityUpgradeHelper.LJFF(this.LIZJ);
    }

    public final void LJIIL(int i, ImageView imageView) {
        if (imageView == null) {
            return;
        }
        int i2 = LJIILL;
        C864730XpM.LJ(i2, i2, imageView);
        int i3 = LJIILLIIL;
        C864730XpM.LJI(imageView, 0, i3, i3);
        imageView.setBackgroundResource(R.drawable.__res_0x7f083061);
        imageView.setPadding(0, 0, 0, 0);
        this.LJ.LIZ(i, R.color.ConstTextInverse, imageView);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C865800Xr5 r4, com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            java.util.Map<java.lang.String, java.lang.Integer> r0 = X.C371501Pq.LIZ
            r1 = 0
            if (r5 == 0) goto L72
            com.ss.android.ugc.aweme.feed.model.Video r0 = r5.getVideo()
            if (r0 == 0) goto L72
            java.util.List r0 = r0.getVideoTags()
            if (r0 == 0) goto L72
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.discover.model.VideoTag r0 = (com.ss.android.ugc.aweme.discover.model.VideoTag) r0
            if (r0 == 0) goto L72
            int r0 = r0.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L21:
            r3 = 1
            if (r0 == 0) goto L66
            r0.intValue()
            java.util.Map<java.lang.String, java.lang.Integer> r2 = X.C371501Pq.LIZIZ
            java.lang.String r0 = r0.toString()
            java.lang.Object r0 = r2.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L66
            int r0 = r0.intValue()
            if (r0 != r3) goto L66
            if (r4 == 0) goto L65
        L3d:
            r0 = 4
            float r2 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r2, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            float r2 = (float) r0
            android.view.ViewGroup r0 = r4.LJFF
            if (r0 == 0) goto L58
            android.graphics.drawable.Drawable r1 = r0.getBackground()
        L58:
            boolean r0 = r1 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto L63
            android.graphics.drawable.GradientDrawable r1 = (android.graphics.drawable.GradientDrawable) r1
            if (r1 == 0) goto L63
            r1.setCornerRadius(r2)
        L63:
            r4.LJIIIZ = r2
        L65:
            return
        L66:
            if (r4 == 0) goto L65
            android.widget.ImageView r2 = r4.LJI
            if (r2 == 0) goto L3d
            r0 = 8
            r2.setVisibility(r0)
            goto L3d
        L72:
            r0 = r1
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C864710XpK.LJI(X.0Xr5, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LJIIJJI(int i, int i2, View view) {
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        if (linearLayout != null) {
            linearLayout.setGravity(17);
            int i3 = SearchUiQualityUpgradeHelper.LIZ;
            C864730XpM.LJFF(SearchUiQualityUpgradeHelper.LIZIZ(C14HI.LIZIZ(this.LIZ.getContext(), null, null)) / 4, linearLayout);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i2);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            int i4 = LJIILJJIL;
            C864730XpM.LJ(i4, i4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }
}
