package com.bytedance.android.annie.lynx.service.latch;

import X.C02LU;
import X.C02LW;
import X.C1484260ocP;
import X.InterfaceC1537030pzW;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class PrefetchContentLoaderImpl implements InterfaceC1537030pzW {
    public final Map<String, C02LU> LIZ;
    public final Function1<String, Unit> LIZIZ;

    @Override // X.InterfaceC1537030pzW
    public final void LJJZ(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        String strLIZ = LIZ(pageUrl);
        if (strLIZ != null) {
            this.LIZIZ.invoke(strLIZ);
        }
    }

    @Override // X.InterfaceC1537030pzW
    public final C02LW LJJZZI(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        C02LU c02lu = this.LIZ.get(LIZ(pageUrl));
        if (c02lu == null) {
            return this.LIZ.get(null);
        }
        return c02lu;
    }

    public static String LIZ(final String str) {
        Object objCreateFailure;
        Object obj = null;
        try {
            ArrayList arrayList = new ArrayList();
            List<String> listLIZ = AnnieConfigSettingKeys.LIVE_OFFLINE_PATTERNS.LIZ();
            Intrinsics.checkNotNullExpressionValue(listLIZ, "LIVE_OFFLINE_PATTERNS.value");
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next());
                Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(it)");
                arrayList.add(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
            }
            Matcher matcher = (Matcher) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(arrayList), new Function1<Pattern, Matcher>() { // from class: com.bytedance.android.annie.lynx.service.latch.PrefetchContentLoaderImpl$getChannelFrom$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Matcher invoke(Pattern pattern) {
                    Pattern it2 = pattern;
                    Intrinsics.checkNotNullParameter(it2, "it");
                    return it2.matcher(str);
                }
            }), (PrefetchContentLoaderImpl$getChannelFrom$1$3) new Function1<Matcher, Boolean>() { // from class: com.bytedance.android.annie.lynx.service.latch.PrefetchContentLoaderImpl$getChannelFrom$1$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Matcher matcher2) {
                    return Boolean.valueOf(matcher2.find());
                }
            }));
            if (matcher != null) {
                objCreateFailure = StringsKt__StringsKt.substringBefore$default(LIZIZ(str, matcher), '/', (String) null, 2, (Object) null);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.se.lat.pre127", "gcha2f", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("extractChannel exception=");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            C1484260ocP.LIZIZ("PrefetchContentLoaderImpl", StringBuilderCache.release(sb), false);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrefetchContentLoaderImpl(Map<String, C02LU> processors, Function1<? super String, Unit> onReload) {
        Intrinsics.checkNotNullParameter(processors, "processors");
        Intrinsics.checkNotNullParameter(onReload, "onReload");
        this.LIZ = processors;
        this.LIZIZ = onReload;
    }

    public static String LIZIZ(String str, Matcher matcher) {
        int iCoerceAtLeast;
        String strSubstring;
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, "#", 0, false, 6, (Object) null);
        Integer numValueOf = Integer.valueOf(RangesKt___RangesKt.coerceAtMost(iIndexOf$default, iIndexOf$default2));
        if (numValueOf.intValue() >= 0) {
            iCoerceAtLeast = numValueOf.intValue();
        } else {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIndexOf$default, iIndexOf$default2);
        }
        if (iCoerceAtLeast != -1) {
            strSubstring = str.substring(matcher.end(), iCoerceAtLeast);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = str.substring(matcher.end());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        return StringsKt__StringsKt.trim(strSubstring, '/');
    }
}
