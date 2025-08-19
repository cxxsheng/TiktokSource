package com.bytedance.android.annie.lynx.service.latch;

import X.AbstractC1534390pvG;
import X.C1531470pqY;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import java.net.URI;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class LatchScriptContentLoader implements LatchOptions.ScriptContentLoader {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(36));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(35));

    public interface ILatchRetrofitApi {
        @GET
        Call<String> get(@Url String str);
    }

    public static String LIZIZ(final String str) {
        int iCoerceAtLeast;
        String strSubstring;
        List<String> listLIZ = AnnieConfigSettingKeys.LIVE_OFFLINE_PATTERNS.LIZ();
        Intrinsics.checkNotNullExpressionValue(listLIZ, "LIVE_OFFLINE_PATTERNS.value");
        Matcher matcher = (Matcher) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(listLIZ), new Function1<String, Matcher>() { // from class: com.bytedance.android.annie.lynx.service.latch.LatchScriptContentLoader$extractChannel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Matcher invoke(String str2) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2).matcher(str);
            }
        }), AFLambdaS388S0000000_30.get$arr$(0)));
        if (matcher != null) {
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
            String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.trim(strSubstring, '/'), '/', (String) null, 2, (Object) null);
            if (strSubstringBefore$default != null) {
                return strSubstringBefore$default;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed to extract channel from url: ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public static C1531470pqY LIZJ(String str, String str2, Function1 function1) {
        RequestConfig requestConfig = new RequestConfig(AnnieResType.LYNX_CHILD_RESOURCE);
        function1.invoke(requestConfig);
        Uri uri = Uri.parse(str);
        if (ResourceLoaderHelper.LJIIIIZZ(Intrinsics.areEqual(uri.getQueryParameter("lock_resource"), ProfileManager.VERSION))) {
            requestConfig.LJII = uri.getQueryParameter("forest_session_id");
        }
        requestConfig.LIZJ = ResourceLoaderHelper.LIZJ(IHybridComponent.HybridType.LYNX);
        AbstractC1534390pvG abstractC1534390pvGLJII = ResourceLoaderHelper.LJII(str2, requestConfig);
        if (abstractC1534390pvGLJII != null) {
            return abstractC1534390pvGLJII.LIZIZ();
        }
        return null;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b9  */
    /* JADX WARN: Type inference failed for: r11v2, types: [T, com.bytedance.android.latch.LatchOptions$ScriptContentLoader$Source] */
    /* JADX WARN: Type inference failed for: r1v25, types: [T, com.bytedance.android.latch.LatchOptions$ScriptContentLoader$Source] */
    @Override // com.bytedance.android.latch.LatchOptions.ScriptContentLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r21, X.AbstractC1537740q0f r22, kotlin.jvm.functions.Function2<? super java.lang.String, ? super com.bytedance.android.latch.LatchOptions.ScriptContentLoader.Source, kotlin.Unit> r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1139
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.lynx.service.latch.LatchScriptContentLoader.LIZ(android.content.Context, X.0q0f, kotlin.jvm.functions.Function2):void");
    }

    public final String LIZLLL(Uri uri, String str, String str2, String str3) {
        String strRelease;
        Uri.Builder builderBuildUpon = uri.buildUpon();
        if (str3 != null && str3.length() != 0) {
            strRelease = new URI(str2).resolve(str3).toString();
        } else {
            String str4 = ResourceLoaderHelper.LIZIZ(str, str2).LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str2.substring(0, str2.length() - str4.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("latch.init.js");
            strRelease = StringBuilderCache.release(sb);
        }
        String string = builderBuildUpon.path(strRelease).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "pageUri.buildUpon()\n    …)\n            .toString()");
        return string;
    }
}
