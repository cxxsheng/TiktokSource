package X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.OneShotPreDrawListener;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.1DXL, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXL extends AbstractC19264310Ic {
    public View LJII;
    public TextView LJIIIIZZ;
    public Drawable LJIIIZ;
    public Drawable LJIIJ;
    public Drawable LJIIJJI;
    public Drawable LJIIL;
    public Drawable LJIILIIL;
    public int LJIILJJIL;
    public String LJIILL;

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        C19264210Ib c19264210Ib = (C19264210Ib) this.LIZLLL;
        if (c19264210Ib != null) {
            LJIILL(c19264210Ib);
        }
    }

    public final CharSequence LJJ(long j) {
        final String strLIZ = C1HGI.LIZ(j);
        if (LargeFontModeService.LIZ().inFeatureListExperimentGroups() || C10HS.LIZ()) {
            Intrinsics.checkNotNull(strLIZ);
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "w", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(strLIZ);
                strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
            }
        }
        Intrinsics.checkNotNull(strLIZ);
        final TextView textView = this.LJIIIIZZ;
        if (textView != null) {
            OneShotPreDrawListener.add(textView, new Runnable() { // from class: X.04B9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view = textView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView2 = (TextView) view;
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    textView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
                    if (this.LJIILJJIL + textView2.getPaint().measureText(strLIZ) > textView2.getWidth()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) ".", false, 2, (Object) null)) {
                            C1DXL c1dxl = this;
                            String strLJJIFFI = c1dxl.LJJIFFI(c1dxl.LJJIFFI(StringsKt__StringsKt.trim((CharSequence) strLIZ).toString(), (char) 19975), (char) 20159);
                            if (this.LJIILJJIL + textView2.getPaint().measureText(strLJJIFFI) > textView2.getWidth()) {
                                textView2.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                return;
                            } else {
                                textView2.setText(strLJJIFFI);
                                return;
                            }
                        }
                        textView2.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
            });
        }
        return strLIZ;
    }

    @Override // X.AbstractC1040350d4Q
    /* renamed from: LJJI, reason: merged with bridge method [inline-methods] */
    public final void LJIILL(C19264210Ib state) {
        boolean z;
        PostLayoutType postLayoutType;
        Drawable drawable;
        C1DXT c1dxtLIZ;
        long diggCount;
        boolean zLJI;
        boolean z2;
        TextView textView;
        PostLayoutType postLayoutType2;
        Drawable[] compoundDrawables;
        Drawable drawable2;
        TextView textView2;
        boolean z3;
        Drawable[] compoundDrawables2;
        Drawable drawable3;
        TextView textView3;
        C1DXT c1dxtLIZ2;
        TextView textView4;
        int i;
        int i2;
        AwemeStatus.ReviewResult reviewResult;
        long playCount;
        PostLayoutType postLayoutType3;
        Drawable drawable4;
        Drawable drawable5;
        Integer numValueOf;
        C1DXT c1dxtLIZ3;
        Intrinsics.checkNotNullParameter(state, "state");
        Aweme aweme = state.LIZ;
        if (aweme == null) {
            return;
        }
        C1DXD.LIZ(this);
        C1DXT c1dxtLIZ4 = C1DXD.LIZ(this);
        if (c1dxtLIZ4 != null && c1dxtLIZ4.LJIIIZ && (c1dxtLIZ3 = C1DXD.LIZ(this)) != null && c1dxtLIZ3.LJIIIIZZ == 0) {
            z = true;
        } else {
            z = false;
        }
        PostLayoutType postLayoutType4 = null;
        if (z) {
            Context contextLJIIIZ = LJIIIZ();
            C1DXT c1dxtLIZ5 = C1DXD.LIZ(this);
            if (c1dxtLIZ5 != null) {
                i = c1dxtLIZ5.LJIIIIZZ;
            } else {
                i = 0;
            }
            zLJI = C1DXD.LJI(i, contextLJIIIZ, aweme, false);
            TextView textView5 = this.LJIIIIZZ;
            Intrinsics.checkNotNull(textView5);
            textView5.setVisibility(0);
            AwemeStatus status = aweme.getStatus();
            VideoControl videoControl = aweme.getVideoControl();
            Context contextLJIIIZ2 = LJIIIZ();
            C1DXT c1dxtLIZ6 = C1DXD.LIZ(this);
            if (c1dxtLIZ6 != null) {
                i2 = c1dxtLIZ6.LJIIIIZZ;
            } else {
                i2 = 0;
            }
            String strLIZJ = C1DXD.LIZJ(i2, contextLJIIIZ2, aweme, false);
            if (status != null) {
                reviewResult = status.getReviewResult();
            } else {
                reviewResult = null;
            }
            if (!TextUtils.isEmpty(strLIZJ)) {
                TextView textView6 = this.LJIIIIZZ;
                if (reviewResult != null && (numValueOf = Integer.valueOf(reviewResult.getReviewStatus())) != null && numValueOf.intValue() == 4) {
                    if (this.LJIIIZ == null) {
                        this.LJIIIZ = ContextCompat.getDrawable(LJIIIZ(), R.drawable.__res_0x7f0850cf);
                    }
                    drawable5 = this.LJIIIZ;
                } else {
                    if (this.LJIILIIL == null) {
                        this.LJIILIIL = ContextCompat.getDrawable(LJIIIZ(), R.drawable.__res_0x7f085065);
                    }
                    drawable5 = this.LJIILIIL;
                }
                LJJII(drawable5, textView6);
                TextView textView7 = this.LJIIIIZZ;
                if (textView7 != null) {
                    textView7.setText(strLIZJ);
                    textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView7.getContext().getResources(), R.color.ConstTextInverse));
                    textView7.setTypeface(Typeface.DEFAULT);
                    textView7.setContentDescription(strLIZJ);
                }
            } else if (videoControl != null && videoControl.timerStatus == 0) {
                if (this.LJIIIZ == null) {
                    this.LJIIIZ = ContextCompat.getDrawable(LJIIIZ(), R.drawable.__res_0x7f0850cf);
                }
                LJJII(this.LJIIIZ, this.LJIIIIZZ);
                TextView textView8 = this.LJIIIIZZ;
                if (textView8 != null) {
                    textView8.setText(R.string.__res_0x7f110acb);
                    textView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView8.getContext().getResources(), R.color.ConstTextInverse));
                    textView8.setTypeface(Typeface.DEFAULT);
                    textView8.setContentDescription(textView8.getContext().getString(R.string.__res_0x7f110acb));
                }
            }
            AwemeStatistics statistics = aweme.getStatistics();
            if (!zLJI) {
                if (statistics != null) {
                    playCount = statistics.getPlayCount();
                } else {
                    playCount = 0;
                }
                CharSequence charSequenceLJJ = LJJ(playCount);
                Intrinsics.checkNotNull(charSequenceLJJ, "null cannot be cast to non-null type kotlin.String");
                C1DXT c1dxtLIZ7 = C1DXD.LIZ(this);
                if (c1dxtLIZ7 != null) {
                    postLayoutType3 = c1dxtLIZ7.LJIIJ;
                } else {
                    postLayoutType3 = null;
                }
                if (postLayoutType3 == PostLayoutType.single) {
                    drawable4 = PostTabHolderHelper.LJFF(false);
                    if (drawable4 != null) {
                        drawable4.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060198));
                    }
                } else if (postLayoutType3 == PostLayoutType.waterfall) {
                    drawable4 = PostTabHolderHelper.LJFF(true);
                } else {
                    drawable4 = this.LJIIJ;
                    if (drawable4 == null) {
                        drawable4 = ContextCompat.getDrawable(LJIIIZ(), R.drawable.__res_0x7f0850bc);
                    }
                }
                this.LJIIJ = drawable4;
                LJJII(drawable4, this.LJIIIIZZ);
                TextView textView9 = this.LJIIIIZZ;
                if (textView9 != null) {
                    textView9.setText(charSequenceLJJ);
                    textView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView9.getContext().getResources(), R.color.ConstTextInverse));
                    textView9.setContentDescription(textView9.getContext().getString(R.string.__res_0x7f116e5e, charSequenceLJJ));
                }
                this.LJIILL = LJIIIZ().getString(R.string.__res_0x7f116e5e, charSequenceLJJ);
            }
            TextView textView10 = this.LJIIIIZZ;
            if (textView10 != null) {
                textView10.setVisibility(0);
            }
        } else {
            AwemeStatistics statistics2 = aweme.getStatistics();
            TextView textView11 = this.LJIIIIZZ;
            if (textView11 != null) {
                textView11.setVisibility(0);
            }
            if (aweme.isAwemeFromXiGua() && !ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJL()) {
                if (this.LJIIJJI == null) {
                    this.LJIIJJI = ContextCompat.getDrawable(LJIIIZ(), R.drawable.__res_0x7f0850c2);
                }
                String string = LJIIIZ().getString(R.string.__res_0x7f116e60);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                TextView textView12 = this.LJIIIIZZ;
                if (textView12 != null) {
                    textView12.setText(string);
                }
                TextView textView13 = this.LJIIIIZZ;
                if (textView13 != null) {
                    textView13.setContentDescription(string);
                }
                this.LJIILL = string;
                LJJII(this.LJIIJJI, this.LJIIIIZZ);
            } else {
                C1DXT c1dxtLIZ8 = C1DXD.LIZ(this);
                if (c1dxtLIZ8 != null) {
                    postLayoutType = c1dxtLIZ8.LJIIJ;
                } else {
                    postLayoutType = null;
                }
                if (postLayoutType == PostLayoutType.single) {
                    drawable = PostTabHolderHelper.LIZLLL(aweme, false);
                    if (aweme.getUserDigg() != 1 && drawable != null) {
                        drawable.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060198));
                    }
                } else if (postLayoutType == PostLayoutType.waterfall && (c1dxtLIZ = C1DXD.LIZ(this)) != null && c1dxtLIZ.LJIIIIZZ == 0) {
                    drawable = PostTabHolderHelper.LIZLLL(aweme, true);
                } else {
                    drawable = this.LJIIL;
                    if (drawable == null) {
                        drawable = ContextCompat.getDrawable(LJIIIZ(), R.drawable.__res_0x7f0850bb);
                    }
                }
                this.LJIIL = drawable;
                LJJII(drawable, this.LJIIIIZZ);
                if (statistics2 != null) {
                    diggCount = statistics2.getDiggCount();
                } else {
                    diggCount = 0;
                }
                CharSequence charSequenceLJJ2 = LJJ(diggCount);
                Intrinsics.checkNotNull(charSequenceLJJ2, "null cannot be cast to non-null type kotlin.String");
                TextView textView14 = this.LJIIIIZZ;
                if (textView14 != null) {
                    textView14.setText(charSequenceLJJ2);
                }
                TextView textView15 = this.LJIIIIZZ;
                if (textView15 != null) {
                    textView15.setContentDescription(LJIIIZ().getString(R.string.__res_0x7f116e5c, charSequenceLJJ2));
                }
                this.LJIILL = LJIIIZ().getString(R.string.__res_0x7f116e5c, charSequenceLJJ2);
            }
            zLJI = true;
        }
        C1DXT c1dxtLIZ9 = C1DXD.LIZ(this);
        if (c1dxtLIZ9 != null && c1dxtLIZ9.LJJIIJ(aweme)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            boolean zLIZ = PrivacyPermissionService.LIZIZ.LIZ(aweme);
            if (C815490Vs8.LIZIZ() && zLIZ && (textView4 = this.LJIIIIZZ) != null) {
                textView4.setVisibility(8);
            }
        }
        C2261691DXo c2261691DXo = C2261691DXo.LIZ;
        Context contextLJIIIZ3 = LJIIIZ();
        c2261691DXo.getClass();
        if (((!TextUtils.isEmpty(C2261691DXo.LJIIIZ(contextLJIIIZ3, aweme))) || C2026907q4.LIZIZ(aweme) || C21629519e6.LJJJJIZL(aweme)) && (textView = this.LJIIIIZZ) != null) {
            textView.setVisibility(4);
        }
        C1DXT c1dxtLIZ10 = C1DXD.LIZ(this);
        if (c1dxtLIZ10 != null) {
            postLayoutType2 = c1dxtLIZ10.LJIIJ;
        } else {
            postLayoutType2 = null;
        }
        if (postLayoutType2 == PostLayoutType.waterfall) {
            if (zLJI && (c1dxtLIZ2 = C1DXD.LIZ(this)) != null && c1dxtLIZ2.LJIIIZ) {
                z3 = true;
            } else {
                z3 = false;
            }
            TextView textView16 = this.LJIIIIZZ;
            if (textView16 != null && textView16.getVisibility() == 0 && (textView3 = this.LJIIIIZZ) != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LJIIIZ().getResources(), R.color.ConstTextInverse));
            }
            TextView textView17 = this.LJIIIIZZ;
            if (textView17 != null && (compoundDrawables2 = textView17.getCompoundDrawables()) != null && (drawable3 = compoundDrawables2[0]) != null && drawable3 != this.LJIIL && drawable3 != this.LJIIJ && !z3) {
                drawable3.setColorFilter(new PorterDuffColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.TextSecondary), PorterDuff.Mode.SRC_ATOP));
            }
        }
        C1DXT c1dxtLIZ11 = C1DXD.LIZ(this);
        if (c1dxtLIZ11 != null) {
            postLayoutType4 = c1dxtLIZ11.LJIIJ;
        }
        if (postLayoutType4 == PostLayoutType.single) {
            TextView textView18 = this.LJIIIIZZ;
            if (textView18 != null && textView18.getVisibility() == 0 && (textView2 = this.LJIIIIZZ) != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(LJIIIZ().getResources(), R.color.__res_0x7f060198));
            }
            TextView textView19 = this.LJIIIIZZ;
            if (textView19 != null && (compoundDrawables = textView19.getCompoundDrawables()) != null && (drawable2 = compoundDrawables[0]) != null && drawable2 != this.LJIIL && drawable2 != this.LJIIJ) {
                drawable2.setColorFilter(new PorterDuffColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060198), PorterDuff.Mode.SRC_ATOP));
            }
        }
        View view = this.LJII;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        TextPaint paint;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._36r_res_0x7f0ac385);
        this.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2wp_res_0x7f0abb9e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dmm);
        TextView textView = this.LJIIIIZZ;
        if (textView != null && (paint = textView.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
    }

    public final String LJJIFFI(String str, char c) {
        if (StringsKt___StringsKt.last(str) != c) {
            return str;
        }
        try {
            StringBuilder sb = new StringBuilder();
            String strSubstring = str.substring(0, StringsKt__StringsKt.getLastIndex(str));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(MathKt__MathJVMKt.roundToInt(Float.parseFloat(strSubstring)));
            sb.append(c);
            str = sb.toString();
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab2.vh.com7.jin1.jxw", "rou5int3chi2", "java/lang/Throwable", ProfileManager.VERSION);
            return str;
        }
    }

    public final void LJJII(Drawable drawable, TextView textView) {
        ProfileLargeFontModeUtil.LIZ.getClass();
        this.LJIILJJIL = ProfileLargeFontModeUtil.LJIIZILJ(16);
        if (drawable != null) {
            drawable.setBounds(0, 0, ProfileLargeFontModeUtil.LJIIZILJ(16), ProfileLargeFontModeUtil.LJIIZILJ(16));
        }
        if (textView != null) {
            textView.setCompoundDrawables(drawable, null, null, null);
        }
    }
}
