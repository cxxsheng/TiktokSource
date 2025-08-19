package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.text.TextSpanOpt;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10K1, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10K1 extends AbstractC1328450kZ6 {
    public boolean B = true;
    public C1334180kiL C;
    public AnonymousClass0582 D;

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return super.getBasicItemViewType(i);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateFooterViewHolder, "onCreateFooterViewHolder(...)");
        this.C = (C1334180kiL) viewHolderOnCreateFooterViewHolder;
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113111);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        LLLLLIL(strLJFF);
        C1334180kiL c1334180kiL = this.C;
        if (c1334180kiL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreViewHolder");
            c1334180kiL = null;
        }
        View view = c1334180kiL.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        View statusView = ((DmtStatusView) view).getStatusView(1);
        Intrinsics.checkNotNull(statusView, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) statusView;
        textView.setTextColor(C817760Vvn.LIZIZ(R.color.__res_0x7f060098));
        textView.setText(strLJFF);
        C1334180kiL c1334180kiL2 = this.C;
        if (c1334180kiL2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreViewHolder");
            return null;
        }
        return c1334180kiL2;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11bb, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C10K2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ?? r0;
        UrlModel cover;
        ScalingUtils.ScaleType scaleType;
        String string;
        long diggCount;
        MixStatisStruct mixStatisStruct;
        List<T> list = this.mItems;
        Integer numValueOf = null;
        if (list != 0 && i >= 0 && i < list.size()) {
            r0 = (Aweme) this.mItems.get(i);
        } else {
            r0 = 0;
        }
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.screen.viewholder.FlsMediaDetailListViewHolder");
        C10K2 c10k2 = (C10K2) viewHolder;
        if (r0 == 0) {
            c10k2.getClass();
        } else {
            c10k2.a = r0;
            ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
            SmartImageView smartImageView = c10k2.b;
            Video video = r0.getVideo();
            if (video != null) {
                cover = video.getCover();
            } else {
                cover = null;
            }
            imFrescoUtils.getClass();
            ImFrescoUtils.LIZ(smartImageView, cover, "FlsMediaDetailListViewHolder");
            if (!C21629519e6.LJJJJI(r0) && !C21629519e6.LJJJLIIL(r0)) {
                scaleType = ScalingUtils.ScaleType.CENTER_CROP;
            } else {
                scaleType = C659670PnO.LIZ;
            }
            c10k2.b.getHierarchy().setActualImageScaleType(scaleType);
            c10k2.g.setText(r0.getDesc());
            DmtTextView dmtTextView = c10k2.g;
            if (TextUtils.isEmpty(r0.getDesc())) {
                r0.setDesc(" ");
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            StringBuilder sb = StringBuilderCache.get();
            Context contextLIZJ = C840820Wrt.LIZJ();
            Object[] objArr = new Object[1];
            MixStruct mixInfo = r0.getMixInfo();
            if (mixInfo == null || (mixStatisStruct = mixInfo.statis) == null || (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) == null) {
                string = "";
            }
            objArr[0] = string;
            sb.append(contextLIZJ.getString(R.string.__res_0x7f11310d, objArr));
            sb.append(" | ");
            String strRelease = StringBuilderCache.release(sb);
            spannableStringBuilder.append((CharSequence) strRelease);
            spannableStringBuilder.append(dmtTextView.getText());
            final float fSp2px = UnitUtils.sp2px(14.0d);
            final int iLIZIZ = C817760Vvn.LIZIZ(R.color.__res_0x7f060097);
            spannableStringBuilder.setSpan(new ReplacementSpan(fSp2px, iLIZIZ) { // from class: X.04BN
                public final float a;
                public final int b;

                {
                    this.a = fSp2px;
                    this.b = iLIZIZ;
                }

                @Override // android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence text, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
                    CharSequence charSequenceSubSequence;
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    Intrinsics.checkNotNullParameter(text, "text");
                    if (TextSpanOpt.LIZ()) {
                        charSequenceSubSequence = text.toString().subSequence(i2, i3);
                    } else {
                        charSequenceSubSequence = text.subSequence(i2, i3);
                    }
                    TextPaint textPaint = new TextPaint(paint);
                    textPaint.setTextSize(this.a);
                    textPaint.setColor(this.b);
                    return (int) textPaint.measureText(charSequenceSubSequence.toString());
                }

                @Override // android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence text, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
                    CharSequence charSequenceSubSequence;
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    if (TextSpanOpt.LIZ()) {
                        charSequenceSubSequence = text.toString().subSequence(i2, i3);
                    } else {
                        charSequenceSubSequence = text.subSequence(i2, i3);
                    }
                    TextPaint textPaint = new TextPaint(paint);
                    textPaint.setTextSize(this.a);
                    textPaint.setColor(this.b);
                    Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
                    Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                    canvas.drawText(charSequenceSubSequence.toString(), f, (i5 - (((((fontMetricsInt.descent + i5) + i5) + fontMetricsInt.ascent) / 2.0f) - ((((fontMetricsInt2.top + i5) + i5) + fontMetricsInt2.bottom) / 2.0f))) - 0, textPaint);
                }
            }, strRelease.length() - 2, strRelease.length() - 1, 34);
            try {
                dmtTextView.setText(spannableStringBuilder);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.scr1.vie.fls1", "sedes1saf1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
            DmtTextView dmtTextView2 = c10k2.h;
            Video video2 = r0.getVideo();
            if (video2 != null) {
                numValueOf = Integer.valueOf(video2.getDuration());
            }
            long jLJI = C0G0D.LJI(numValueOf);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toMinutes(jLJI) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(jLJI))), Long.valueOf(timeUnit.toSeconds(jLJI) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(jLJI)))}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextView2.setText(str);
            AwemeStatistics statistics = r0.getStatistics();
            if (statistics != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
            c10k2.i.setText(C1HGI.LIZ(diggCount));
            if (C21629519e6.LJJLIIIJLLLLLLLZ(r0)) {
                c10k2.j.setVisibility(0);
            } else {
                c10k2.j.setVisibility(8);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10k2.f, new ACListenerS16S0200000_2(this, (Object) r0, 560));
    }
}
