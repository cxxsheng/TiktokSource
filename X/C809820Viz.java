package X;

import com.bytedance.android.sdk.bdticketguard.setting.BaseTicketGuardSettings;
import com.bytedance.android.sdk.bdticketguard.setting.BaseTicketGuardSettings$ticketSettingInt$1;
import com.bytedance.android.sdk.bdticketguard.setting.BaseTicketGuardSettings$ticketSettingLong$1;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0Viz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809820Viz extends BaseTicketGuardSettings {
    public static final /* synthetic */ KProperty[] LIZLLL;
    public static final C0VZ5 LJ;
    public static final C809830Vj0 LJFF;
    public static final C0VZ5 LJI;
    public static final C0VZ5 LJII;
    public static final C0VZ5 LJIIIIZZ;
    public static final C0VZ5 LJIIIZ;
    public static final C0VZ5 LJIIJ;
    public static final C809830Vj0 LJIIJJI;
    public static final C809830Vj0 LJIIL;
    public static final C809830Vj0 LJIILIIL;
    public static final C809830Vj0 LJIILJJIL;
    public static final C809830Vj0 LJIILL;
    public static final C809830Vj0 LJIILLIIL;
    public static final C809830Vj0 LJIIZILJ;
    public static final C809830Vj0 LJIJ;
    public static final C809830Vj0 LJIJI;
    public static final C809830Vj0 LJIJJ;
    public static final C809830Vj0 LJIJJLI;
    public static final C809830Vj0 LJIL;
    public static final C809830Vj0 LJJ;
    public static final C809830Vj0 LJJI;
    public static final C809830Vj0 LJJIFFI;
    public static final C809830Vj0 LJJII;
    public static final C809830Vj0 LJJIII;
    public static final C809830Vj0 LJJIIJ;
    public static final C809830Vj0 LJJIIJZLJL;
    public static final C809830Vj0 LJJIIZ;
    public static final C809830Vj0 LJJIIZI;
    public static final C809830Vj0 LJJIJ;
    public static final C809820Viz LJJIJIIJI;

    public static C0VZ6 LJ() {
        C809830Vj0 c809830Vj0 = LJIILJJIL;
        KProperty[] kPropertyArr = LIZLLL;
        return c809830Vj0.LIZ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "useStandardizedHmacAlgorithm", "getUseStandardizedHmacAlgorithm()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "ticketGuardConfigVersion", "getTicketGuardConfigVersion()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableInitOpt", "getEnableInitOpt()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableTeeReeParallelInit", "getEnableTeeReeParallelInit()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableHighThreadPriorityInit", "getEnableHighThreadPriorityInit()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableInitRefactor", "getEnableInitRefactor()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableHmacCache", "getEnableHmacCache()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableKeyAttestation", "getEnableKeyAttestation()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "keyAttestationInitialDelay", "getKeyAttestationInitialDelay()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "keyAttestationRetryInterval", "getKeyAttestationRetryInterval()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "keyAttestationMaxAttempts", "getKeyAttestationMaxAttempts()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "keyAttestationDetectKeyChange", "getKeyAttestationDetectKeyChange()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "keyAttestationEnableInvalidate", "getKeyAttestationEnableInvalidate()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "keyAttestationEnableWaitForSettings", "getKeyAttestationEnableWaitForSettings()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enablePrioritizeAccountInitParam", "getEnablePrioritizeAccountInitParam()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableAttestationSnapshotReport", "getEnableAttestationSnapshotReport()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableAttestationRegenKeyIfFailed", "getEnableAttestationRegenKeyIfFailed()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableAttestationMonitorSuccessIfHasReport", "getEnableAttestationMonitorSuccessIfHasReport()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "needAttestationSnapshotLocalErrorCodes", "getNeedAttestationSnapshotLocalErrorCodes()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "needAttestationSnapshotRemoteErrorCodes", "getNeedAttestationSnapshotRemoteErrorCodes()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableHuaweiAttestationAdapter", "getEnableHuaweiAttestationAdapter()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableHuaweiAdapterUpgrade", "getEnableHuaweiAdapterUpgrade()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableHonorAttestationAdapter", "getEnableHonorAttestationAdapter()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableHonorAdapterUpgrade", "getEnableHonorAdapterUpgrade()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "attestationAdapterOverride", "getAttestationAdapterOverride()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableAttestationTriggerInit", "getEnableAttestationTriggerInit()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "attestationWaitForCertRequestTimeoutSeconds", "getAttestationWaitForCertRequestTimeoutSeconds()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "honorSdkAppId", "getHonorSdkAppId()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C809820Viz.class), "enableMagic7Attest", "getEnableMagic7Attest()Lcom/bytedance/android/sdk/bdticketguard/setting/ISettingProvider;");
        Reflection.property1(propertyReference1Impl23);
        LIZLLL = new KProperty[]{mutablePropertyReference1Impl, propertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23};
        C809820Viz c809820Viz = new C809820Viz();
        LJJIJIIJI = c809820Viz;
        LJ = new C0VZ5(Boolean.TRUE);
        LJFF = c809820Viz.LIZJ("ticket_guard_config_version", "<default>");
        Boolean bool = Boolean.FALSE;
        LJI = new C0VZ5(bool);
        LJII = new C0VZ5(bool);
        LJIIIIZZ = new C0VZ5(bool);
        LJIIIZ = new C0VZ5(bool);
        LJIIJ = new C0VZ5(bool);
        LJIIJJI = c809820Viz.LIZIZ("enable_key_attestation", false);
        final BaseTicketGuardSettings$ticketSettingLong$1 baseTicketGuardSettings$ticketSettingLong$1 = new BaseTicketGuardSettings$ticketSettingLong$1(c809820Viz);
        final String str = "key_attestation_initial_delay";
        final long j = 60;
        LJIIL = new C809830Vj0(new C0VZ6<Long>(str, j, baseTicketGuardSettings$ticketSettingLong$1) { // from class: X.0Viv
            {
                Long lValueOf = Long.valueOf(j);
            }

            @Override // X.C0VZ6
            public final Object LIZIZ(String str2, Object obj, JSONObject jSONObject) {
                long jLongValue = ((Number) obj).longValue();
                if (jSONObject != null) {
                    jLongValue = jSONObject.optLong(str2, jLongValue);
                }
                return Long.valueOf(jLongValue);
            }
        });
        final BaseTicketGuardSettings$ticketSettingLong$1 baseTicketGuardSettings$ticketSettingLong$12 = new BaseTicketGuardSettings$ticketSettingLong$1(c809820Viz);
        final String str2 = "key_attestation_retry_delay";
        LJIILIIL = new C809830Vj0(new C0VZ6<Long>(str2, j, baseTicketGuardSettings$ticketSettingLong$12) { // from class: X.0Viv
            {
                Long lValueOf = Long.valueOf(j);
            }

            @Override // X.C0VZ6
            public final Object LIZIZ(String str22, Object obj, JSONObject jSONObject) {
                long jLongValue = ((Number) obj).longValue();
                if (jSONObject != null) {
                    jLongValue = jSONObject.optLong(str22, jLongValue);
                }
                return Long.valueOf(jLongValue);
            }
        });
        final BaseTicketGuardSettings$ticketSettingInt$1 baseTicketGuardSettings$ticketSettingInt$1 = new BaseTicketGuardSettings$ticketSettingInt$1(c809820Viz);
        LJIILJJIL = new C809830Vj0(new C0VZ6<Integer>(baseTicketGuardSettings$ticketSettingInt$1) { // from class: X.0Viw
            @Override // X.C0VZ6
            public final Object LIZIZ(String str3, Object obj, JSONObject jSONObject) {
                int iIntValue = ((Number) obj).intValue();
                if (jSONObject != null) {
                    iIntValue = jSONObject.optInt(str3, iIntValue);
                }
                return Integer.valueOf(iIntValue);
            }
        });
        LJIILL = c809820Viz.LIZIZ("key_attestation_enable_detect_key_change", true);
        LJIILLIIL = c809820Viz.LIZIZ("key_attestation_enable_invalidate", false);
        LJIIZILJ = c809820Viz.LIZIZ("key_attestation_enable_wait_for_settings", true);
        LJIJ = c809820Viz.LIZIZ("enable_prioritize_account_init_param", true);
        LJIJI = c809820Viz.LIZIZ("enable_attestation_snapshot_report", false);
        LJIJJ = c809820Viz.LIZIZ("enable_attestation_regen_key_if_failed", false);
        LJIJJLI = c809820Viz.LIZIZ("enable_attestation_monitor_success_if_has_report", false);
        LJIL = c809820Viz.LIZJ("need_attestation_snapshot_local_error_codes", "");
        LJJ = c809820Viz.LIZJ("need_attestation_snapshot_remote_error_codes", "");
        LJJI = c809820Viz.LIZIZ("enable_huawei_attestation_adapter", false);
        LJJIFFI = c809820Viz.LIZIZ("enable_huawei_adapter_upgrade", true);
        LJJII = c809820Viz.LIZIZ("enable_honor_attestation_adapter", false);
        LJJIII = c809820Viz.LIZIZ("enable_honor_adapter_upgrade", true);
        LJJIIJ = c809820Viz.LIZJ("attestation_adapter_override", "");
        LJJIIJZLJL = c809820Viz.LIZIZ("enable_attestation_trigger_init", true);
        final BaseTicketGuardSettings$ticketSettingLong$1 baseTicketGuardSettings$ticketSettingLong$13 = new BaseTicketGuardSettings$ticketSettingLong$1(c809820Viz);
        final String str3 = "attestation_wait_for_cert_request_timeout_seconds";
        final long j2 = 10;
        LJJIIZ = new C809830Vj0(new C0VZ6<Long>(str3, j2, baseTicketGuardSettings$ticketSettingLong$13) { // from class: X.0Viv
            {
                Long lValueOf = Long.valueOf(j2);
            }

            @Override // X.C0VZ6
            public final Object LIZIZ(String str22, Object obj, JSONObject jSONObject) {
                long jLongValue = ((Number) obj).longValue();
                if (jSONObject != null) {
                    jLongValue = jSONObject.optLong(str22, jLongValue);
                }
                return Long.valueOf(jLongValue);
            }
        });
        LJJIIZI = c809820Viz.LIZJ("honor_sdk_app_id", "");
        LJJIJ = c809820Viz.LIZIZ("enable_magic7_attest", false);
    }
}
