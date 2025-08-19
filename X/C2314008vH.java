package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.EpisodeTitle;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08vH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2314008vH {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public static String LJFF(AlbumInfoStruct albumInfoStruct) {
        List<Integer> list;
        Integer num;
        if (albumInfoStruct == null || (list = albumInfoStruct.typeList) == null || (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null) {
            return "";
        }
        if (num.intValue() == 4) {
            return "期";
        }
        return "集";
    }

    public static String LJII(LVideoBriefStruct lvideoBrief) {
        List<Integer> list;
        Integer num;
        Intrinsics.checkNotNullParameter(lvideoBrief, "lvideoBrief");
        AlbumInfoStruct albumInfoStruct = lvideoBrief.albumInfo;
        if (albumInfoStruct != null && (list = albumInfoStruct.typeList) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            int iIntValue = num.intValue();
            if (iIntValue != 1) {
                if (iIntValue != 13 && iIntValue != 3) {
                    if (iIntValue != 4 && iIntValue != 5) {
                        return "系列剧集";
                    }
                    return "系列节目";
                }
                AlbumInfoStruct albumInfoStruct2 = lvideoBrief.albumInfo;
                if (albumInfoStruct2 == null || albumInfoStruct2.seqsCount != 1) {
                    return "系列剧集";
                }
                return "系列影片";
            }
            return "系列影片";
        }
        return "";
    }

    public static String LIZIZ(int i) {
        if (i == 0) {
            return "";
        }
        if (i < 3600) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZLLL(i / 60));
            sb.append(':');
            sb.append(LIZLLL(i % 60));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZLLL(i / 3600));
        sb2.append(':');
        sb2.append(LIZIZ(i % 3600));
        return StringBuilderCache.release(sb2);
    }

    public static List LIZJ(int i, List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new AnonymousClass0929(i, (EpisodeInfoStructNew) it.next(), 4));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c A[PHI: r0
      0x003c: PHI (r0v28 java.lang.String) = (r0v27 java.lang.String), (r0v31 java.lang.String) binds: [B:17:0x0039, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(com.ss.ugc.aweme.LVideoBriefStruct r4, boolean r5) {
        /*
            java.lang.String r0 = "lvideoBrief"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r4.albumInfo
            r2 = 0
            if (r0 == 0) goto L9b
            int r0 = r0.seqsCount
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L9b
            r0.intValue()
            int r1 = r0.intValue()
            r0 = 1
            java.lang.String r3 = ""
            if (r1 > r0) goto L3d
            if (r5 != 0) goto L2e
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r4.episodeInfo
            if (r0 == 0) goto L2d
            long r1 = r0.duration
            int r0 = (int) r1
            java.lang.String r0 = LIZIZ(r0)
            if (r0 != 0) goto L3c
        L2d:
            return r3
        L2e:
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r4.albumInfo
            if (r0 == 0) goto L2d
            long r1 = r0.duration
            int r0 = (int) r1
            java.lang.String r0 = LIZIZ(r0)
            if (r0 != 0) goto L3c
            return r3
        L3c:
            return r0
        L3d:
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r4.albumInfo
            if (r0 == 0) goto L96
            int r0 = r0.status
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L47:
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r4.albumInfo
            if (r0 == 0) goto L9b
            java.util.List<java.lang.Integer> r0 = r0.typeList
            if (r0 == 0) goto L9b
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L9b
            int r2 = r0.intValue()
            if (r1 == 0) goto L98
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto L98
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r4.albumInfo
            if (r0 == 0) goto L79
            int r0 = r0.seqsCount
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L79
            r3 = r0
        L79:
            r1.append(r3)
            r0 = 32
            r1.append(r0)
            r0 = 4
            if (r2 != r0) goto L93
            java.lang.String r0 = "期"
        L86:
            r1.append(r0)
            r0 = 20840(0x5168, float:2.9203E-41)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L93:
            java.lang.String r0 = "集"
            goto L86
        L96:
            r1 = r2
            goto L47
        L98:
            java.lang.String r0 = "更新中"
            return r0
        L9b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2314008vH.LJ(com.ss.ugc.aweme.LVideoBriefStruct, boolean):java.lang.String");
    }

    public static void LJIIIZ(RecyclerView recyclerView, String str, List list) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (list == null || str == null) {
            return;
        }
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((EpisodeInfoStructNew) it.next()).episodeId, str)) {
                if (i >= 0 && (recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
                    recyclerView.smoothScrollToPosition(i);
                    return;
                }
                return;
            }
            i++;
        }
    }

    public static void LJIIIIZZ(RecyclerView recyclerView, String str, List list) {
        int i;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (list == null || str == null) {
            return;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((EpisodeInfoStructNew) it.next()).episodeId, str)) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        list.size();
        if (i2 >= 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                if (i2 > 0) {
                    i = i2 - 1;
                } else {
                    i = 0;
                }
                linearLayoutManager.scrollToPositionWithOffset(i, 0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.view.View r12, X.AnonymousClass0944 r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2314008vH.LIZ(android.view.View, X.0944, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v54, types: [T, kotlin.Unit] */
    public static SpannableStringBuilder LJI(Context context, String episodeType, EpisodeInfoStructNew episodeInfoStructNew, boolean z) {
        String str;
        boolean z2;
        boolean z3;
        Drawable drawable;
        Drawable drawable2;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(episodeType, "episodeType");
        if (episodeInfoStructNew == null) {
            return null;
        }
        EpisodeTitle episodeTitle = episodeInfoStructNew.titleInfo;
        String str3 = "";
        if (episodeTitle == null || (str = episodeTitle.fullTitle) == null) {
            str = "";
        }
        int i = 0;
        if (str.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            EpisodeTitle episodeTitle2 = episodeInfoStructNew.titleInfo;
            if (episodeTitle2 != null && (str2 = episodeTitle2.fullTitle) != null) {
                str3 = str2;
            }
            if (episodeInfoStructNew.cornerMarkV2 == 2) {
                return new SpannableStringBuilder(str3);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
            if (z) {
                drawable2 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085273);
            } else {
                drawable2 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085272);
            }
            if (z) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
            if (drawable2 == null) {
                return spannableStringBuilder;
            }
            float f = 1;
            drawable2.setBounds(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            int i2 = 0;
            while (i < spannableStringBuilder.length()) {
                int i3 = i2 + 1;
                if (spannableStringBuilder.charAt(i) == 65372) {
                    try {
                        spannableStringBuilder.setSpan(new C2186508ai(drawable2), i2, i3, 33);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.lon5", "getFrameEpisodeTitleByNetwork", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                i++;
                i2 = i3;
            }
            return spannableStringBuilder;
        }
        if (episodeInfoStructNew.cornerMarkV2 == 2) {
            return new SpannableStringBuilder(episodeInfoStructNew.title);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("第 ");
        sb.append(episodeInfoStructNew.rank);
        sb.append(' ');
        sb.append(episodeType);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(StringBuilderCache.release(sb));
        String str4 = episodeInfoStructNew.title;
        if (str4 != null && str4.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('|');
            sb2.append(episodeInfoStructNew.title);
            spannableStringBuilder2.append((CharSequence) StringBuilderCache.release(sb2));
        }
        if (z) {
            drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085273);
        } else {
            drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f085272);
        }
        if (z) {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Unit.INSTANCE;
            }
            callScope2.getCallResult();
        }
        if (drawable != null) {
            float f2 = 1;
            drawable.setBounds(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            int i4 = 0;
            while (i < spannableStringBuilder2.length()) {
                int i5 = i4 + 1;
                if (spannableStringBuilder2.charAt(i) == '|') {
                    try {
                    } catch (Exception e2) {
                        e = e2;
                    }
                    try {
                        spannableStringBuilder2.setSpan(new C2186508ai(drawable), i4, i5, 33);
                    } catch (Exception e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.lon5", "gfraepitit", "java/lang/Exception", ProfileManager.VERSION);
                        i++;
                        i4 = i5;
                    }
                }
                i++;
                i4 = i5;
            }
        }
        return spannableStringBuilder2;
    }
}
