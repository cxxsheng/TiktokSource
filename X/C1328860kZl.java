package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceCollapsingTextView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.SimpleAdInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0kZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328860kZl {
    public final Context LIZ;
    public final Activity LIZIZ;
    public final CommerceChallengeTask LIZJ;
    public final Challenge LIZLLL;
    public View LJ;
    public LinearLayout LJFF;
    public DmtTextView LJI;
    public ImageView LJII;
    public ViewGroup LJIIIIZZ;
    public List<? extends Aweme> LJIIIZ;
    public final C1328730kZY LJIIJ;
    public final C05SC LJIIJJI;
    public DmtTextView LJIIL;
    public ViewGroup LJIILIIL;
    public DmtTextView LJIILJJIL;
    public DmtTextView LJIILL;
    public C0BO4 LJIILLIIL;
    public View LJIIZILJ;
    public RecyclerView LJIJ;
    public RecyclerView LJIJI;
    public C1040203vJ LJIJJ;
    public LinearLayout LJIJJLI;
    public ViewGroup LJIL;
    public LinearLayout LJJ;
    public RelativeLayout LJJI;
    public CommerceCollapsingTextView LJJIFFI;
    public DmtTextView LJJII;
    public DmtTextView LJJIII;
    public DmtTextView LJJIIJ;
    public DmtTextView LJJIIJZLJL;
    public DmtTextView LJJIIZ;
    public ImageView LJJIIZI;
    public ImageView LJJIJ;
    public ViewGroup LJJIJIIJI;
    public RecyclerView LJJIJIIJIL;
    public C1373305Iy LJJIJIL;
    public CircleImageView LJJIJL;
    public DmtTextView LJJIJLIJ;
    public DmtTextView LJJIL;
    public DmtTextView LJJIZ;
    public View LJJJ;
    public DmtTextView LJJJI;
    public DmtTextView LJJJIL;
    public View LJJJJ;
    public DmtTextView LJJJJI;
    public DmtTextView LJJJJIZL;
    public DmtTextView LJJJJJ;
    public View LJJJJJL;
    public ViewStub LJJJJL;
    public String LJJJJLI;
    public List<? extends Aweme> LJJJJLL;
    public SimpleAdInfo LJJJJZ;
    public Long LJJJJZI;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x049f  */
    /* JADX WARN: Type inference failed for: r0v54, types: [X.0BO4, android.os.CountDownTimer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(androidx.lifecycle.Lifecycle r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2805
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1328860kZl.LJIIIIZZ(androidx.lifecycle.Lifecycle):void");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.04BO] */
    public static C04BO LIZJ() {
        final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
        final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EBA825");
        return new ReplacementSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2) { // from class: X.04BO
            public final int a;
            public final int b;

            {
                this.a = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                this.b = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
            }

            @Override // android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(paint.measureText(charSequence, i, i2));
                Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                if (fontMetricsInt != null) {
                    fontMetricsInt.top = fontMetricsInt2.top;
                    fontMetricsInt.ascent = fontMetricsInt2.ascent;
                    fontMetricsInt.descent = fontMetricsInt2.descent;
                    fontMetricsInt.bottom = fontMetricsInt2.descent;
                }
                return iRoundToInt;
            }

            @Override // android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(paint, "paint");
                if (charSequence == null) {
                    return;
                }
                float fMeasureText = paint.measureText(charSequence, 0, i);
                paint.setShader(new LinearGradient(fMeasureText, 0.0f, fMeasureText + paint.measureText(charSequence, i, i2), 0.0f, this.a, this.b, Shader.TileMode.CLAMP));
                canvas.drawText(charSequence, i, i2, f, i4, paint);
            }
        };
    }

    public final boolean LJ() {
        Boolean boolIsLightText;
        Challenge challenge = this.LIZLLL;
        if (challenge != null && (boolIsLightText = challenge.isLightText()) != null) {
            return boolIsLightText.booleanValue();
        }
        return false;
    }

    public final boolean LJI() {
        Challenge challenge = this.LIZLLL;
        if (challenge != null) {
            return Intrinsics.areEqual(challenge.useUpdateVersion(), Boolean.TRUE);
        }
        return false;
    }

    public static SpannableStringBuilder LIZLLL(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(UnitUtils.dp2px(16.0d)), 0, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(LIZJ(), 0, spannableStringBuilder.length(), 17);
        return spannableStringBuilder;
    }

    public final void LIZ(DmtTextView dmtTextView) {
        int i;
        if (dmtTextView != null && dmtTextView.getVisibility() == 0) {
            if (LJ()) {
                i = R.drawable.__res_0x7f08117d;
            } else {
                i = R.drawable.__res_0x7f08117c;
            }
            Drawable drawable = ContextCompat.getDrawable(this.LIZ, i);
            if (drawable != null) {
                drawable.setBounds(0, 2, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            } else {
                drawable = null;
            }
            dmtTextView.setCompoundDrawables(drawable, null, null, null);
        }
    }

    public final void LJFF(DmtTextView dmtTextView, String str) {
        String str2;
        String str3;
        if (dmtTextView == null) {
            return;
        }
        dmtTextView.setText(str);
        TextPaint paint = dmtTextView.getPaint();
        float fMeasureText = paint.measureText(str);
        float fAscent = paint.ascent();
        float fDescent = paint.descent();
        if (LJ()) {
            str2 = "#FF9113";
        } else {
            str2 = "#FF9211";
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
        if (LJ()) {
            str3 = "#FFFFFF";
        } else {
            str3 = "#FF5C00";
        }
        dmtTextView.getPaint().setShader(new LinearGradient(fMeasureText, fAscent, 0.0f, fDescent, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3), Shader.TileMode.CLAMP));
    }

    public final void LJII(View view, Lifecycle lifecycle, InterfaceC2050207tp interfaceC2050207tp) {
        String cid;
        C21426618mT.LIZ("商业化挑战页", "绑定数据-全民任务");
        this.LJ = view;
        if (view != null) {
            this.LJFF = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ptn);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z1j);
            this.LJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2rv_res_0x7f0abadb);
            this.LJII = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_x_res_0x7f0a594d);
            this.LJIIIIZZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iwh);
            this.LJIIL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1vz_res_0x7f0ab536);
            this.LJIILIIL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.peo);
            this.LJIILJJIL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1vq_res_0x7f0ab52d);
            this.LJIILL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1vp_res_0x7f0ab52c);
            this.LJIJ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.woy);
            this.LJIJI = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.woz);
            this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yty);
            this.LJIJJLI = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dah);
            this.LJIL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dai);
            this.LJJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.daf);
            this.LJJI = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dag);
            CommerceCollapsingTextView commerceCollapsingTextView = (CommerceCollapsingTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1v0_res_0x7f0ab537);
            this.LJJIFFI = commerceCollapsingTextView;
            if (commerceCollapsingTextView != null) {
                commerceCollapsingTextView.setOnExpandCallback(interfaceC2050207tp);
            }
            this.LJJII = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1v1_res_0x7f0ab538);
            this.LJJIII = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1v6_res_0x7f0ab53d);
            this.LJJIIJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1v4_res_0x7f0ab53b);
            this.LJJIIJZLJL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1v5_res_0x7f0ab53c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1v2_res_0x7f0ab539);
            this.LJJIIZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2vq_res_0x7f0abb77);
            this.LJJIIZI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mne);
            this.LJJIJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mpl);
            this.LJJIJIIJI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hzr);
            this.LJJIJIIJIL = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hzt);
            this.LJJIJL = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uai);
            this.LJJIJLIJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._206_res_0x7f0abc52);
            this.LJJIL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._208_res_0x7f0abc54);
            this.LJJIZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hzy);
            this.LJJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a19e1);
            this.LJJJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a19e3);
            this.LJJJIL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a19e2);
            this.LJJJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_9_res_0x7f0a19df);
            this.LJJJJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_8_res_0x7f0a19de);
            this.LJJJJIZL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a19e0);
            this.LJJJJJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.orj);
            this.LJJJJJL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z1k);
            this.LJJJJL = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.efk);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("task_id", this.LIZJ.getId());
            Challenge challenge = this.LIZLLL;
            if (challenge != null) {
                cid = challenge.getCid();
            } else {
                cid = null;
            }
            eventMapBuilderNewBuilder.appendParam("tag_id", cid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_task_cell", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceNationalTaskContainerDelegate", "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceNationalTaskContainerDelegate", "initTaskViews", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/commerce_challenge_impl/view/CommerceCollapsingTextView$OnExpandCallback;)V", "0");
        }
        LJIIIIZZ(lifecycle);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0kZY] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.05SC] */
    public C1328860kZl(Context mContext, Activity activity, CommerceChallengeTask task, Challenge challenge) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ = mContext;
        this.LIZIZ = activity;
        this.LIZJ = task;
        this.LIZLLL = challenge;
        this.LJIIJ = new InterfaceC1366005Gd() { // from class: X.0kZY
            @Override // X.InterfaceC1366005Gd
            public final void LIZ(int i, Aweme aweme) {
                String cid;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                InterfaceC1323240kQh interfaceC1323240kQhLIZ = C1257830ijC.LIZ.LIZ();
                C1328860kZl c1328860kZl = this.LIZ;
                interfaceC1323240kQhLIZ.LJIILL(c1328860kZl.LIZIZ, c1328860kZl.LJIIIZ, aweme);
                C1328860kZl c1328860kZl2 = this.LIZ;
                c1328860kZl2.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Challenge challenge2 = c1328860kZl2.LIZLLL;
                if (challenge2 != null) {
                    cid = challenge2.getCid();
                } else {
                    cid = null;
                }
                eventMapBuilderNewBuilder.appendParam("challenge_id", cid);
                eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                eventMapBuilderNewBuilder.appendParam("order", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_challenge_video_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceNationalTaskContainerDelegate", "com.ss.android.ugc.aweme.commerce_challenge_impl.delegate.CommerceNationalTaskContainerDelegate", "sendClickVideoCardEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
            }
        };
        this.LJIIJJI = new RecyclerView.ItemDecoration() { // from class: X.05SC
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    outRect.left = UnitUtils.dp2px(14.0d);
                }
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount() - 1;
                } else {
                    itemCount = -1;
                }
                if (childAdapterPosition == itemCount) {
                    outRect.left = UnitUtils.dp2px(14.0d);
                } else {
                    outRect.right = UnitUtils.dp2px(6.0d);
                }
            }
        };
    }

    public final void LIZIZ(View view, String str, int i, int i2) {
        String str2;
        String str3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i2);
        textView.setText(str);
        if (LJI()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (LJ()) {
                str2 = "#0FFFFFFF";
            } else {
                str2 = "#0D161823";
            }
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(this.LIZ, 2.0f));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
            if (LJ()) {
                str3 = "#80FFFFFF";
            } else {
                str3 = "#99161823";
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3));
        }
    }
}
