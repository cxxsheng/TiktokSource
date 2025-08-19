package X;

import com.bytedance.helios.api.config.DefaultSampleRateConfig;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

@SettingsKey("helios_settings")
/* renamed from: X.0iU1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248420iU1 {
    public static final C1248420iU1 LIZ = new C1248420iU1();

    @Group("helios_settings")
    public static final C1248410iU0 LIZIZ = new C1248410iU0("default", false, false, false, false, TimeUnit.HOURS.toMillis(2), 1, false, TimeUnit.SECONDS.toMillis(6), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"snpqa_permission_test", "tools_autotest", "local_test", "autotest", "monkey", "qtp"}), new ArrayList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new C1247730iSu(true, 1.0E-5d, 1.0E-4d, 1.0E-4d, 0.1d, 0.1d, 0.1d, 1.0E-4d, new DefaultSampleRateConfig(0.0d, 0.01d, 1.0d, 1.0d, 0.0d), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), TimeUnit.SECONDS.toMillis(2), new C1247850iT6(new C1247820iT3(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), new CopyOnWriteArrayList()), new C1248490iU8(false, new C1248520iUB(0.0d, 0.0d, 0.0d, "legacy", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new AnonymousClass0391(false, new ArrayList()), new C083J(false, MapsKt__MapsKt.emptyMap()), true), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), new C1248470iU6(100, 50), false, new C787690UoO(true, 2000, new String[0]), false, "rule_engine", SetsKt__SetsKt.mutableSetOf("pair_not_close", "pair_delay_close", "CustomAnchor", "no_permission"), new C01JK(CollectionsKt__CollectionsKt.emptyList()), false, new LinkedHashSet(), new C1248430iU2(false, 0, 0, CollectionsKt__CollectionsJVMKt.listOf(new C1248440iU3(SetsKt__SetsKt.setOf((Object[]) new Integer[]{400401, 400402, 400500, 400501}), "before")), CollectionsKt__CollectionsJVMKt.listOf(new C1248450iU4(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.setOf((Object[]) new String[]{"/api/checkLogSensitiveWords/", "/service/2/app_log_test/", "/service/2/app_log/", "/monitor/collect/batch/", "/monitor/collect/c/logcollect", "/monitor/collect/c/exception", "/monitor/collect/c/code_coverage", "/tfe/api/request_combine/v1/", "/tiktok/v1/kids/settings/"}), "around")), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsJVMKt.listOf(new C1248460iU5(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.setOf((Object[]) new String[]{"pns_network", "api_all", "sky_eye_apm_log"}), "around")), CollectionsKt__CollectionsKt.emptyList(), 1000, 1.0E-4d, CollectionsKt__CollectionsJVMKt.listOf("Cookie")));
}
