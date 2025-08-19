package com.bytedance.android.live.network.impl.interceptor;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class FuseRequestAdaptorInterceptor implements Interceptor {
    public static final List<String> a;
    public static final SettingKey<List<String>> b;
    public static final SettingKey<List<PathPrefixReplaceRule>> c;
    public static final List<String> d;
    public static final SettingKey<List<String>> e;
    public static final SettingKey<List<String>> f;
    public static final List<Triple<String, String, MatchRule>> g;
    public static final List<Pair<String, MatchRule>> h;
    public static final List<String> i;

    public static final class PathPrefixReplaceRule {

        @SerializedName("from")
        public final String fromPath;

        @SerializedName("rule")
        public final int matchRule;

        @SerializedName("to")
        public final String toPath;

        private Object[] getObjects() {
            return new Object[]{this.fromPath, this.toPath, Integer.valueOf(this.matchRule)};
        }

        public final PathPrefixReplaceRule copy(String fromPath, String toPath, int i) {
            Intrinsics.checkNotNullParameter(fromPath, "fromPath");
            Intrinsics.checkNotNullParameter(toPath, "toPath");
            return new PathPrefixReplaceRule(fromPath, toPath, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PathPrefixReplaceRule) {
                return CheckNpe.checkEqual(((PathPrefixReplaceRule) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("FuseRequestAdaptorInterceptor$PathPrefixReplaceRule:%s,%s,%s", getObjects());
        }

        public final String getFromPath() {
            return this.fromPath;
        }

        public final int getMatchRule() {
            return this.matchRule;
        }

        public final String getToPath() {
            return this.toPath;
        }

        public PathPrefixReplaceRule(String fromPath, String toPath, int i) {
            Intrinsics.checkNotNullParameter(fromPath, "fromPath");
            Intrinsics.checkNotNullParameter(toPath, "toPath");
            this.fromPath = fromPath;
            this.toPath = toPath;
            this.matchRule = i;
        }
    }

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
        new FuseRequestAdaptorInterceptor();
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("/linkmic/battle/end_punish/");
        a = listListOf;
        b = new SettingKey<>("live_radical_request_block_list", "", listListOf, listListOf);
        c = new SettingKey<>("live_path_prefix_replace_rule_list", new TypeToken<List<? extends PathPrefixReplaceRule>>() { // from class: X.0zzd
        }.getType(), (Object) null);
        List<String> listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/webcast/ranklist/audience/", "/webcast/content_open/feed/"});
        d = listListOf2;
        e = new SettingKey<>("live_request_host_replace_rule_list", "直播完全同构 saas 域名强制映射", listListOf2, listListOf2);
        f = new SettingKey<>("live_request_host_replace_rule_skip_list", new TypeToken<List<? extends String>>() { // from class: X.0zzc
        }.getType(), (Object) null);
        MatchRule matchRule = MatchRule.FULL;
        MatchRule matchRule2 = MatchRule.PREFIX;
        g = CollectionsKt__CollectionsKt.listOf((Object[]) new Triple[]{new Triple("/webcast/openapi/feed/", "/webcast/content_open/feed/", matchRule), new Triple("/webcast/openapi/room/enter/", "/webcast/room/enter/", matchRule), new Triple("/webcast/openapi/user/", "/webcast/user/", matchRule), new Triple("/webcast/openapi/room/in_room_banner/", "/webcast/room/in_room_banner/", matchRule), new Triple("/webcast/openapi/room/short_touch/", "/webcast/room/short_touch/", matchRule), new Triple("/webcast/openapi/coin/touch_entrance/", "/webcast/content_open/coin/touch_entrance/", matchRule), new Triple("/webcast/openapi/lottery/melon/", "/webcast/lottery/melon/", matchRule2), new Triple("/webcast/openapi/show/", "/webcast/show/", matchRule2), new Triple("/webcast/openapi/wallet/info/", "/webcast/wallet/info/", matchRule), new Triple("/webcast/openapi/v2/wallet/info/", "/webcast/wallet/info/", matchRule), new Triple("/webcast/openapi/diamond/", "/webcast/diamond/", matchRule), new Triple("/webcast/openapi/v2/extra/", "/webcast/diamond/extra/", matchRule), new Triple("/webcast/openapi/v2/first_charge/", "/webcast/diamond/first_charge/", matchRule), new Triple("/webcast/openapi/v2/wallet/", "/webcast/wallet_api/", matchRule2), new Triple("/webcast/wallet_api/withdrawal_qualification/", "/webcast/openapi/wallet/withdrawal_qualification/", matchRule)});
        h = CollectionsKt__CollectionsKt.emptyList();
        i = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/webcast/room/latest_bg/", "/webcast/review/get_latest_ban_record/"});
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019d  */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r25) {
        /*
            Method dump skipped, instructions count: 811
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.network.impl.interceptor.FuseRequestAdaptorInterceptor.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }
}
