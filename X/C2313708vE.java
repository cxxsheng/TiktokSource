package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.EpisodeTitle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08vE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2313708vE {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public static String LIZ(int i) {
        if (i < 3600) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ(i / 60));
            sb.append(':');
            sb.append(LIZJ(i % 60));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZJ(i / 3600));
        sb2.append(':');
        sb2.append(LIZ(i % 3600));
        return StringBuilderCache.release(sb2);
    }

    public static List LIZIZ(int i, List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C092A(i, (EpisodeInfoStructNew) it.next()));
            }
        }
        return arrayList;
    }

    public static void LJ(RecyclerView recyclerView, String str, List list) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (list == null || str == null) {
            return;
        }
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((EpisodeInfoStructNew) it.next()).episodeId, str)) {
                if (i >= 0) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        if (i > 0) {
                            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i - 1, DuxUnitExtensionKt.dp2px(35));
                            return;
                        } else {
                            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, 0);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            i++;
        }
    }

    public static SpannableStringBuilder LIZLLL(Context context, String episodeType, EpisodeInfoStructNew episodeInfoStructNew, String str, boolean z) {
        String str2;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(episodeType, "episodeType");
        EpisodeTitle episodeTitle = episodeInfoStructNew.titleInfo;
        String str3 = null;
        if (episodeTitle != null) {
            str2 = episodeTitle.fullTitle;
        } else {
            str2 = null;
        }
        boolean z5 = true;
        int i2 = 0;
        if (str2 != null && str2.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            EpisodeTitle episodeTitle2 = episodeInfoStructNew.titleInfo;
            if (episodeTitle2 != null) {
                str3 = episodeTitle2.fullTitle;
            }
            if (2 != episodeInfoStructNew.cornerMarkV2) {
                z5 = false;
            }
            if (z5) {
                return new SpannableStringBuilder(str3);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3);
            int i3 = 0;
            while (i2 < spannableStringBuilder.length()) {
                int i4 = i3 + 1;
                if (spannableStringBuilder.charAt(i2) == 65372) {
                    if (z) {
                        i = R.color.__res_0x7f06008e;
                    } else {
                        i = R.color.__res_0x7f0600f2;
                    }
                    try {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i)), i3, i4, 17);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.ut.lon20", "getFrameEpisodeTitleByNetwork", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                i2++;
                i3 = i4;
            }
            return spannableStringBuilder;
        }
        if (2 == episodeInfoStructNew.cornerMarkV2) {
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
        } else {
            if (str != null && str.length() != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z4) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('|');
                sb3.append(str);
                spannableStringBuilder2.append((CharSequence) StringBuilderCache.release(sb3));
            }
        }
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084434);
        if (drawable != null) {
            float f = 1;
            drawable.setBounds(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            int i5 = 0;
            while (i2 < spannableStringBuilder2.length()) {
                int i6 = i5 + 1;
                if (spannableStringBuilder2.charAt(i2) == '|') {
                    try {
                        spannableStringBuilder2.setSpan(new C2186308ag(drawable), i5, i6, 33);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.ut.lon20", "gfraepitit", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                i2++;
                i5 = i6;
            }
        }
        return spannableStringBuilder2;
    }
}
