package X;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardDurationOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.ColdCacheCoverCutSettings;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0976, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0976 {
    public static int LIZ = -1;

    public static int LJ() {
        if (LIZ == -1) {
            AhaUtil.Companion.getClass();
            LIZ = (C553640Lgl.LIZIZ(AppContextManager.INSTANCE.getApplicationContext()) - C23573095k.LIZLLL(12)) / 2;
        }
        return LIZ;
    }

    @JvmStatic
    public static final String LIZJ(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = i / 3600000;
        int i3 = (i / 60000) % 60;
        int i4 = ((i % 3600000) % 60000) / 1000;
        if (i2 > 0) {
            if (i2 < 10 && !((Boolean) CardDurationOpt.LIZ.getValue()).booleanValue()) {
                sb.append(0);
            }
            sb.append(i2);
            sb.append(Constants.COLON_SEPARATOR);
        }
        if (i3 >= 10) {
            sb.append(i3);
        } else if (i3 > 0) {
            sb.append(0);
            sb.append(i3);
        } else {
            sb.append("00");
        }
        sb.append(Constants.COLON_SEPARATOR);
        if (i4 >= 10) {
            sb.append(i4);
        } else if (i4 > 0) {
            sb.append(0);
            sb.append(i4);
        } else {
            sb.append("00");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final Pair<Integer, Integer> LIZLLL(Aweme aweme) {
        int iIntValue;
        int iLJ;
        float fLJ;
        float f;
        Integer height;
        Integer width;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
        if (chanFeedVideoStruct == null) {
            return null;
        }
        UrlModel urlModel = chanFeedVideoStruct.smallCardUrl;
        int iIntValue2 = 0;
        if (urlModel != null && (width = urlModel.getWidth()) != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = 0;
        }
        UrlModel urlModel2 = chanFeedVideoStruct.smallCardUrl;
        if (urlModel2 != null && (height = urlModel2.getHeight()) != null) {
            iIntValue2 = height.intValue();
        }
        if (ColdCacheCoverCutSettings.LIZ(aweme) || iIntValue > iIntValue2) {
            int iLJ2 = LJ();
            fLJ = iLJ2;
            f = 0.75f;
            iLJ = (int) (fLJ * f);
            return new Pair<>(Integer.valueOf(LJ()), Integer.valueOf(iLJ));
        }
        if (iIntValue < iIntValue2) {
            fLJ = LJ();
            f = 1.3333334f;
            iLJ = (int) (fLJ * f);
            return new Pair<>(Integer.valueOf(LJ()), Integer.valueOf(iLJ));
        }
        iLJ = LJ();
        return new Pair<>(Integer.valueOf(LJ()), Integer.valueOf(iLJ));
    }

    @JvmStatic
    public static final void LJFF(final int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08ll
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), UtilityKotlinExtentionsKt.getDp(i));
            }
        });
        view.setClipToOutline(true);
    }

    public static void LJI(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, i, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6, android.widget.TextView r7) {
        /*
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.ugc.aweme.LVideoBriefStruct r1 = r6.lvideoBrief
            if (r1 != 0) goto La
            return
        La:
            if (r7 == 0) goto L3c
            android.content.Context r5 = r7.getContext()
            if (r5 == 0) goto L3c
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r1.albumInfo
            r6 = 0
            if (r0 == 0) goto L75
            java.util.List<java.lang.Integer> r0 = r0.typeList
            if (r0 == 0) goto L75
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L75
            int r4 = r0.intValue()
        L27:
            r3 = 1
            if (r4 != r3) goto L40
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r1.episodeInfo
            if (r0 == 0) goto L3d
            long r2 = r0.duration
        L30:
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 * r0
            int r0 = (int) r2
            java.lang.String r0 = LIZJ(r0)
        L39:
            r7.setText(r0)
        L3c:
            return
        L3d:
            r2 = 0
            goto L30
        L40:
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r1.albumInfo
            if (r0 == 0) goto L72
            int r2 = r0.seqsCount
            int r0 = r0.status
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L72
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L72
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1[r6] = r0
            r0 = 4
            if (r4 != r0) goto L6f
            java.lang.String r0 = "期"
        L62:
            r1[r3] = r0
            r0 = 2131844545(0x7f115dc1, float:1.9322486E38)
            java.lang.String r0 = r5.getString(r0, r1)
        L6b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            goto L39
        L6f:
            java.lang.String r0 = "集"
            goto L62
        L72:
            java.lang.String r0 = "更新中"
            goto L6b
        L75:
            r4 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0976.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, android.widget.TextView):void");
    }

    public static void LIZ(Aweme aweme, TextView textView) {
        LVideoBriefStruct lVideoBriefStruct;
        int iIntValue;
        String strLIZ;
        int length;
        String str;
        List<String> list;
        String str2;
        List<String> list2;
        String str3;
        List<Integer> list3;
        Integer num;
        if (textView == null || aweme == null || (lVideoBriefStruct = aweme.lvideoBrief) == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
        int i = 0;
        if (albumInfoStruct != null && (list3 = albumInfoStruct.typeList) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        AlbumInfoStruct albumInfoStruct2 = lVideoBriefStruct.albumInfo;
        if (albumInfoStruct2 == null || (strLIZ = albumInfoStruct2.albumType) == null) {
            strLIZ = C09EQ.LIZ(iIntValue);
        }
        if (strLIZ != null && strLIZ.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(' ');
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
        }
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.BGInput);
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary);
        final int dp = (int) UtilityKotlinExtentionsKt.getDp(2);
        final int dp2 = (int) UtilityKotlinExtentionsKt.getDp(4);
        ReplacementSpan replacementSpan = new ReplacementSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, dp, dp2) { // from class: X.048k
            public final int a;
            public final int b;
            public final int c;
            public final int d;

            {
                this.a = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                this.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
                this.c = dp;
                this.d = dp2;
            }

            @Override // android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                return (int) (paint.measureText(charSequence, i2, i3) + (this.d * 2));
            }

            @Override // android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
                CharSequence charSequence2 = charSequence;
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(paint, "paint");
                int color = paint.getColor();
                paint.setColor(this.a);
                RectF rectF = new RectF(f, i4, paint.measureText(charSequence2, i2, i3) + f + (this.d * 2), i6);
                int i7 = this.c;
                canvas.drawRoundRect(rectF, i7, i7, paint);
                paint.setColor(this.b);
                if (charSequence2 == null) {
                    charSequence2 = "";
                }
                canvas.drawText(charSequence2, i2, i3, f + this.d, i5, paint);
                paint.setColor(color);
            }
        };
        if (strLIZ != null) {
            length = strLIZ.length();
        } else {
            length = 0;
        }
        spannableStringBuilder.setSpan(replacementSpan, 0, length, 33);
        AlbumInfoStruct albumInfoStruct3 = lVideoBriefStruct.albumInfo;
        if (albumInfoStruct3 != null && (list2 = albumInfoStruct3.categoryStrType) != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str3);
            sb2.append('|');
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
        }
        AlbumInfoStruct albumInfoStruct4 = lVideoBriefStruct.albumInfo;
        if (albumInfoStruct4 != null && (list = albumInfoStruct4.categoryStrTopic) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str2);
            sb3.append('|');
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb3));
        }
        AlbumInfoStruct albumInfoStruct5 = lVideoBriefStruct.albumInfo;
        if (albumInfoStruct5 != null && (str = albumInfoStruct5.region) != null) {
            spannableStringBuilder.append((CharSequence) str);
        }
        Drawable drawable = ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f0848d6);
        if (drawable != null) {
            drawable.setBounds(0, (int) UtilityKotlinExtentionsKt.getDp(1), (int) UtilityKotlinExtentionsKt.getDp(1), (int) UtilityKotlinExtentionsKt.getDp(10));
            int i2 = 0;
            while (i < spannableStringBuilder.length()) {
                int i3 = i2 + 1;
                if (spannableStringBuilder.charAt(i) == '|') {
                    try {
                        spannableStringBuilder.setSpan(new C2186408ah(drawable), i2, i3, 33);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ut.dou28", "bialbty", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                i++;
                i2 = i3;
            }
        }
        textView.setText(spannableStringBuilder);
    }
}
