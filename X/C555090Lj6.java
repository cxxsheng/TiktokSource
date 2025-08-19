package X;

import Y.ACListenerS14S0300000_13;
import Y.AObjectS70S0200000_13;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.RVMixCoverOpt;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Lj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555090Lj6 extends AbstractC556640Llb<AbstractC549350LZq> {
    public final FragmentActivity y;
    public final C549390LZu z;

    public C555090Lj6(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.y = fragmentActivity;
        this.z = (C549390LZu) ViewModelProviders.of(fragmentActivity).get(C549390LZu.class);
    }

    @Override // X.AbstractC556640Llb
    public final RecyclerView.ViewHolder LLLLZLL(int i, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final C549360LZr c549360LZr = new C549360LZr(parent);
        c549360LZr.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(c549360LZr, this) { // from class: X.0LZs
            public final AObjectS70S0200000_13 a;
            public final /* synthetic */ C555090Lj6 b;

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) throws JSONException {
                Intrinsics.checkNotNullParameter(v, "v");
                AObjectS70S0200000_13 aObjectS70S0200000_13 = this.a;
                this.b.z.getClass();
                aObjectS70S0200000_13.onChanged(null);
                C555090Lj6 c555090Lj6 = this.b;
                c555090Lj6.z.c.observe(c555090Lj6.y, this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.b.z.c.removeObserver(this.a);
            }

            {
                this.b = this;
                this.a = new AObjectS70S0200000_13(c549360LZr, this, 9);
            }
        });
        return c549360LZr;
    }

    @Override // X.AbstractC556640Llb
    public final void LLLLZIL(int i, RecyclerView.ViewHolder viewHolder) throws Resources.NotFoundException {
        Aweme aweme;
        String aid;
        CharSequence desc;
        long duration;
        long diggCount;
        long j;
        MixStatisStruct mixStatisStruct;
        ConstraintLayout.LayoutParams layoutParams;
        LinearLayout linearLayout;
        ConstraintLayout.LayoutParams layoutParams2;
        AbstractC549350LZq abstractC549350LZq = (AbstractC549350LZq) viewHolder;
        if (abstractC549350LZq instanceof C549360LZr) {
            List<T> list = this.mItems;
            UrlModel cover = null;
            if (list != 0 && i >= 0 && i < list.size()) {
                aweme = (Aweme) this.mItems.get(i);
                if (aweme != null) {
                    C092D.LIZIZ(this.y).getClass();
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aweme.getAid());
                    sb.append((Object) null);
                    iRequestIdServiceLJ.LIZJ(0, StringBuilderCache.release(sb), aweme.getRequestId());
                }
            } else {
                aweme = null;
            }
            C549360LZr c549360LZr = (C549360LZr) abstractC549350LZq;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c549360LZr.itemView, new ACListenerS14S0300000_13(this, abstractC549350LZq, aweme, 19));
            c549360LZr.j = aweme;
            if (aweme != null) {
                if (((Boolean) RVMixCoverOpt.LIZ.getValue()).booleanValue()) {
                    ViewGroup.LayoutParams layoutParams3 = c549360LZr.a.getLayoutParams();
                    if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                        layoutParams2.dimensionRatio = "3:4";
                        ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) UtilityKotlinExtentionsKt.getDp(84);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c549360LZr.a, layoutParams2);
                    }
                    View view = c549360LZr.f;
                    if ((view instanceof LinearLayout) && (linearLayout = (LinearLayout) view) != null) {
                        linearLayout.setOrientation(1);
                    }
                    ViewGroup.LayoutParams layoutParams4 = c549360LZr.e.getLayoutParams();
                    if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                        layoutParams.horizontalBias = 0.0f;
                        layoutParams.setMarginStart((int) UtilityKotlinExtentionsKt.getDp(18));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c549360LZr.e, layoutParams);
                    }
                }
                RemoteImageView remoteImageView = c549360LZr.a;
                Video video = aweme.getVideo();
                if (video != null) {
                    cover = video.getCover();
                }
                FrescoHelper.LJIIJJI(cover, remoteImageView);
                DuxTextView duxTextView = c549360LZr.c;
                if (!C1699130uCy.LJI(aweme) && !C1699130uCy.LJIILLIIL(aweme) && !C1699130uCy.LJIJI(aweme)) {
                    SpannableString spannableString = new SpannableString(" | ");
                    final float fDp2px = UnitUtils.dp2px(13.0d);
                    final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c549360LZr.itemView.getContext().getResources(), R.color.__res_0x7f0600f3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ReplacementSpan(fDp2px, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor) { // from class: X.04BQ
                        public final float a;
                        public final Integer b;

                        {
                            this.a = fDp2px;
                            this.b = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                        }

                        @Override // android.text.style.ReplacementSpan
                        public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
                            CharSequence charSequenceSubSequence = charSequence.subSequence(i2, i3);
                            TextPaint textPaint = new TextPaint(paint);
                            textPaint.setTextSize(this.a);
                            Integer num = this.b;
                            if (num != null) {
                                textPaint.setColor(num.intValue());
                            }
                            return (int) textPaint.measureText(charSequenceSubSequence.toString());
                        }

                        @Override // android.text.style.ReplacementSpan
                        public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
                            CharSequence charSequenceSubSequence = charSequence.subSequence(i2, i3);
                            TextPaint textPaint = new TextPaint(paint);
                            textPaint.setTextSize(this.a);
                            Integer num = this.b;
                            if (num != null) {
                                textPaint.setColor(num.intValue());
                            }
                            Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
                            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                            canvas.drawText(charSequenceSubSequence.toString(), f, (i5 - (((((fontMetricsInt.descent + i5) + i5) + fontMetricsInt.ascent) / 2.0f) - ((((fontMetricsInt2.top + i5) + i5) + fontMetricsInt2.bottom) / 2.0f))) - 0, textPaint);
                        }
                    }, 0, spannableString.length(), 17);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((char) 31532);
                    MixStruct mixInfo = aweme.getMixInfo();
                    if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
                        j = mixStatisStruct.currentEpisode;
                    } else {
                        j = 1;
                    }
                    sb2.append(j);
                    sb2.append((char) 38598);
                    desc = spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2)).append((CharSequence) spannableString).append((CharSequence) aweme.getDesc());
                    Intrinsics.checkNotNullExpressionValue(desc, "append(...)");
                } else {
                    desc = aweme.getDesc();
                }
                duxTextView.setText(desc);
                if (C21629519e6.LJJJIL(aweme)) {
                    c549360LZr.b.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f085261, 0, 0, 0);
                    c549360LZr.b.setText("图文");
                } else {
                    c549360LZr.b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
                    DuxTextView duxTextView2 = c549360LZr.b;
                    Video video2 = aweme.getVideo();
                    if (video2 != null) {
                        duration = video2.getDuration();
                    } else {
                        duration = 0;
                    }
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toMinutes(duration) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(duration))), Long.valueOf(timeUnit.toSeconds(duration) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(duration)))}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    duxTextView2.setText(str);
                }
                DuxTextView duxTextView3 = c549360LZr.d;
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    diggCount = statistics.getDiggCount();
                } else {
                    diggCount = 0;
                }
                duxTextView3.setText(C555110Lj8.LIZ(diggCount));
                if (C21629519e6.LJJLIIIJLLLLLLLZ(aweme)) {
                    c549360LZr.i.setVisibility(0);
                } else {
                    c549360LZr.i.setVisibility(8);
                }
            }
            this.z.getClass();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c549360LZr.setSelected(Intrinsics.areEqual((Object) null, aid));
        }
    }
}
