package com.bytedance.android.livelite.network;

import com.bytedance.android.livelite.utils.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public final class RequestPathReplaceInterceptor implements Interceptor {
    public static final List<Triple<String, String, MatchRule>> a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class MatchRule {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MatchRule[] $VALUES;
        public static final MatchRule FULL;
        public static final MatchRule PREFIX;

        public static EnumEntries<MatchRule> getEntries() {
            return $ENTRIES;
        }

        public static MatchRule[] values() {
            return (MatchRule[]) $VALUES.clone();
        }

        static {
            MatchRule matchRule = new MatchRule("PREFIX", 0);
            PREFIX = matchRule;
            MatchRule matchRule2 = new MatchRule("FULL", 1);
            FULL = matchRule2;
            MatchRule[] matchRuleArr = {matchRule, matchRule2};
            $VALUES = matchRuleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(matchRuleArr);
        }

        public static MatchRule valueOf(String str) {
            return (MatchRule) Enum.valueOf(MatchRule.class, str);
        }

        public MatchRule(String str, int i) {
        }
    }

    static {
        new RequestPathReplaceInterceptor();
        a = CollectionsKt__CollectionsJVMKt.listOf(new Triple("/webcast/openapi/feed/", "/webcast/content_open/feed/", MatchRule.FULL));
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        String strReplaceFirst$default;
        String url;
        Request requestBuild;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        String path = request.getPath();
        Intrinsics.checkNotNull(path);
        Iterator<T> it = a.iterator();
        while (true) {
            if (it.hasNext()) {
                Triple triple = (Triple) it.next();
                String str = (String) triple.getFirst();
                strReplaceFirst$default = (String) triple.getSecond();
                Object third = triple.getThird();
                if (third == MatchRule.PREFIX && StringsKt__StringsJVMKt.startsWith$default(path, str, false, 2, null)) {
                    strReplaceFirst$default = StringsKt__StringsJVMKt.replaceFirst$default(path, str, strReplaceFirst$default, false, 4, (Object) null);
                    break;
                }
                if (third == MatchRule.FULL && Intrinsics.areEqual(path, str)) {
                    break;
                }
            } else {
                strReplaceFirst$default = path;
                break;
            }
        }
        if (!Intrinsics.areEqual(strReplaceFirst$default, path)) {
            String url2 = request.getUrl();
            Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
            url = StringsKt__StringsJVMKt.replace$default(url2, path, strReplaceFirst$default, false, 4, (Object) null);
        } else {
            url = request.getUrl();
        }
        if (!Intrinsics.areEqual(url, request.getUrl())) {
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.url(url);
            requestBuild = builderNewBuilder.build();
        } else {
            requestBuild = request;
        }
        if (!Intrinsics.areEqual(url, request.getUrl())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercept: ");
            sb.append(requestBuild.getPath());
            sb.append(", <- ");
            sb.append(request.getPath());
            ALogger.LIZIZ().d("aggressive_fuse", StringBuilderCache.release(sb));
        }
        SsResponse<?> ssResponseProceed = chain.proceed(requestBuild);
        Intrinsics.checkNotNullExpressionValue(ssResponseProceed, "proceed(...)");
        return ssResponseProceed;
    }
}
