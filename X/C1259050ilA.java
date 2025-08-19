package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.experiment.BindCoreConfig;
import com.ss.android.ugc.aweme.experiment.BindCoreProcessConfig;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

@ABKey("process_bind_core_exp")
/* renamed from: X.0ilA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259050ilA {

    @Group(isDefault = true, value = "默认配置")
    public static final BindCoreConfig LIZ = new BindCoreConfig();

    public static void LIZIZ() {
        Map<String, BindCoreProcessConfig> mapping;
        String[] strArr;
        BindCoreConfig bindCoreConfig = (BindCoreConfig) ABManager.getInstance().getValueSafely(true, "process_bind_core_exp", 31744, BindCoreConfig.class, LIZ);
        if (bindCoreConfig != null) {
            mapping = bindCoreConfig.getMapping();
        } else {
            mapping = null;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("process_bind_core_exp", 1);
        String[] stringArray = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getStringArray("process_name", null);
        if (stringArray != null) {
            for (String str : stringArray) {
                if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(str) && (mapping == null || !mapping.containsKey(str))) {
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.erase(str);
                    Intrinsics.checkNotNull(str);
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.erase(LIZ("priority", str));
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.erase(LIZ("thread_count_factor", str));
                }
            }
        }
        if (mapping != null) {
            for (Map.Entry<String, BindCoreProcessConfig> entry : mapping.entrySet()) {
                String key = entry.getKey();
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt(key, entry.getValue().getConfig());
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt(LIZ("priority", key), entry.getValue().getPriority());
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeFloat(LIZ("thread_count_factor", key), entry.getValue().getThreadCountFactor());
            }
            Set<String> setKeySet = mapping.keySet();
            if (setKeySet != null && (strArr = (String[]) setKeySet.toArray(new String[0])) != null) {
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringArray("process_name", strArr);
                return;
            }
        }
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.erase("process_name");
    }

    public static String LIZ(String str, String processName) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(processName, "processName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(processName);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
