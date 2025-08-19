package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.EpisodeTitle;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08vF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2313808vF {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public static String LIZJ(AlbumInfoStruct albumInfoStruct) {
        Integer num;
        List<Integer> list = albumInfoStruct.typeList;
        if (list != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            if (num.intValue() == 4) {
                return "期";
            }
            return "集";
        }
        return "";
    }

    public static String LIZ(int i) {
        if (i == 0) {
            return "";
        }
        if (i < 3600) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZIZ(i / 60));
            sb.append(':');
            sb.append(LIZIZ(i % 60));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZIZ(i / 3600));
        sb2.append(':');
        sb2.append(LIZ(i % 3600));
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0077 A[PHI: r1
      0x0077: PHI (r1v6 float) = (r1v5 float), (r1v8 float) binds: [B:16:0x006e, B:18:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.text.SpannableStringBuilder LIZLLL(android.content.Context r10, com.ss.ugc.aweme.AlbumInfoStruct r11, boolean r12, boolean r13) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r11.title
            java.lang.String r1 = ""
            if (r0 != 0) goto L10
            r0 = r1
        L10:
            r2.append(r0)
            r8 = 124(0x7c, float:1.74E-43)
            r2.append(r8)
            java.lang.String r0 = r11.subTitle
            if (r0 == 0) goto L1d
            r1 = r0
        L1d:
            r2.append(r1)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            if (r12 == 0) goto L38
            if (r13 == 0) goto L38
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 64
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L38:
            android.text.SpannableStringBuilder r9 = new android.text.SpannableStringBuilder
            r9.<init>(r2)
            r0 = 2131248132(0x7f084404, float:1.8112816E38)
            android.graphics.drawable.Drawable r10 = androidx.core.content.ContextCompat.getDrawable(r10, r0)
            r2 = 1
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "gfraalbtit"
            java.lang.String r4 = "c.s.a.u.aw.ml.vi.pa.uti.lon5"
            r3 = 0
            if (r12 == 0) goto L95
            if (r13 == 0) goto L95
            float r12 = X.C2313908vG.LIZ()
            r0 = 14
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r11 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r1 = 1067869798(0x3fa66666, float:1.3)
            int r0 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r0 >= 0) goto L77
            r1 = 1066611507(0x3f933333, float:1.15)
            int r0 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r0 < 0) goto L7a
        L77:
            float r0 = (float) r11
            float r0 = r0 * r1
            int r11 = (int) r0
        L7a:
            X.08eZ r1 = new X.08eZ     // Catch: java.lang.Throwable -> L8a
            r1.<init>(r11)     // Catch: java.lang.Throwable -> L8a
            r0 = 18
            r9.setSpan(r1, r3, r2, r0)     // Catch: java.lang.Throwable -> L8a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8a
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L8a
            goto L95
        L8a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L95:
            if (r10 == 0) goto Leb
            r0 = 13
            float r11 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r11, r0)
            int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r11, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r10.setBounds(r3, r3, r1, r0)
            r11 = 0
        Lbe:
            int r0 = r9.length()
            if (r3 >= r0) goto Leb
            char r0 = r9.charAt(r3)
            int r2 = r11 + 1
            if (r0 != r8) goto Le7
            com.bytedance.ies.dmt.ui.common.CenterImageSpan r1 = new com.bytedance.ies.dmt.ui.common.CenterImageSpan     // Catch: java.lang.Throwable -> Ldc
            r1.<init>(r10)     // Catch: java.lang.Throwable -> Ldc
            r0 = 33
            r9.setSpan(r1, r11, r2, r0)     // Catch: java.lang.Throwable -> Ldc
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Ldc
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Ldc
            goto Le7
        Ldc:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        Le7:
            int r3 = r3 + 1
            r11 = r2
            goto Lbe
        Leb:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2313808vF.LIZLLL(android.content.Context, com.ss.ugc.aweme.AlbumInfoStruct, boolean, boolean):android.text.SpannableStringBuilder");
    }

    public static SpannableStringBuilder LJ(Context context, String episodeType, AlbumInfoStruct albumInfoStruct, EpisodeInfoStructNew episodeInfoStructNew, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        String strRelease;
        float f;
        String strRelease2;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(episodeType, "episodeType");
        String str = null;
        if (episodeInfoStructNew == null) {
            return null;
        }
        EpisodeTitle episodeTitle = episodeInfoStructNew.titleInfo;
        if (episodeTitle != null) {
            str = episodeTitle.fullTitle;
        }
        if (str != null && str.length() != 0) {
            z4 = false;
        } else {
            z4 = true;
        }
        float f2 = 1.15f;
        if (!z4) {
            EpisodeTitle episodeTitle2 = episodeInfoStructNew.titleInfo;
            if (episodeTitle2 == null || (strRelease2 = episodeTitle2.fullTitle) == null) {
                strRelease2 = "";
            }
            if (z && z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(strRelease2);
                strRelease2 = StringBuilderCache.release(sb);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease2);
            ContextCompat.getDrawable(context, R.drawable.__res_0x7f084404);
            if (z && z2) {
                float fLIZ = C2313908vG.LIZ();
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                try {
                    if (fLIZ >= 1.3f) {
                        f2 = 1.3f;
                    } else {
                        if (fLIZ >= 1.15f) {
                        }
                        spannableStringBuilder.setSpan(new C2210408eZ(iRoundToInt), 0, 1, 18);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    }
                    spannableStringBuilder.setSpan(new C2210408eZ(iRoundToInt), 0, 1, 18);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.pa.uti.lon5", "getFrameEpisodeTitleByNetwork", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                iRoundToInt = (int) (iRoundToInt * f2);
            }
            int i2 = 0;
            int i3 = 0;
            while (i3 < spannableStringBuilder.length()) {
                int i4 = i2 + 1;
                if (spannableStringBuilder.charAt(i3) == 65372) {
                    if (z3) {
                        i = R.color.__res_0x7f06008e;
                    } else {
                        i = R.color.__res_0x7f0600f2;
                    }
                    try {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i)), i2, i4, 17);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ml.vi.pa.uti.lon5", "getFrameEpisodeTitleByNetwork", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                i3++;
                i2 = i4;
            }
            return spannableStringBuilder;
        }
        String str2 = episodeInfoStructNew.title;
        if (str2 != null && str2.length() != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5 && (str2 = albumInfoStruct.title) == null) {
            str2 = albumInfoStruct.subTitle;
        }
        if (str2 != null && str2.length() != 0) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z6) {
            return null;
        }
        if (albumInfoStruct.seqsCount > 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("第 ");
            sb2.append(episodeInfoStructNew.rank);
            sb2.append(' ');
            sb2.append(episodeType);
            sb2.append('|');
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            String str3 = albumInfoStruct.title;
            if (str3 == null) {
                str3 = "";
            }
            sb3.append(str3);
            sb3.append('|');
            String str4 = albumInfoStruct.subTitle;
            if (str4 == null) {
                str4 = "";
            }
            sb3.append(str4);
            strRelease = StringBuilderCache.release(sb3);
        }
        if (z && z2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append('@');
            sb4.append(strRelease);
            strRelease = StringBuilderCache.release(sb4);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strRelease);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084404);
        if (z && z2) {
            float fLIZ2 = C2313908vG.LIZ();
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            try {
                if (fLIZ2 >= 1.3f) {
                    f = iRoundToInt2 * 1.3f;
                } else {
                    if (fLIZ2 >= 1.15f) {
                        f = iRoundToInt2 * 1.15f;
                    }
                    spannableStringBuilder2.setSpan(new C2210408eZ(iRoundToInt2), 0, 1, 18);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
                spannableStringBuilder2.setSpan(new C2210408eZ(iRoundToInt2), 0, 1, 18);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ml.vi.pa.uti.lon5", "gfraepitit", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th3));
            }
            iRoundToInt2 = (int) f;
        }
        if (drawable != null) {
            float f3 = 13;
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int i5 = 0;
            drawable.setBounds(0, 0, iRoundToInt3, iRoundToInt4);
            int i6 = 0;
            while (i5 < spannableStringBuilder2.length()) {
                int i7 = i6 + 1;
                if (spannableStringBuilder2.charAt(i5) == '|') {
                    try {
                        spannableStringBuilder2.setSpan(new CenterImageSpan(drawable), i6, i7, 33);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.ml.vi.pa.uti.lon5", "gfraepitit", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th4));
                    }
                }
                i5++;
                i6 = i7;
            }
        }
        return spannableStringBuilder2;
    }
}
