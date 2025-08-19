package com.bytedance.alliance.settings;

import X.C0HCH;
import X.C0HKJ;
import X.C0HKN;
import X.C0HW1;
import X.C0HY5;
import X.C0HY6;
import X.C0HYB;
import X.C0HYR;
import X.C446240HVb;
import X.C446410HVs;
import X.C446860HXl;
import X.C446870HXm;
import X.C446890HXo;
import X.C446900HXp;
import X.C446950HXu;
import X.C447030HYc;
import X.C447040HYd;
import X.C447060HYf;
import X.C447070HYg;
import X.C447080HYh;
import X.C447100HYj;
import X.C447110HYk;
import X.C447120HYl;
import X.C447140HYn;
import X.C447190HYs;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.push.settings.IDataChangedListener;
import com.bytedance.push.settings.Migration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AllianceOnlineSettings$$SettingImpl implements AllianceOnlineSettings {
    public final C0HCH LIZJ;
    public final ArrayList<Migration> LIZLLL;
    public final C446950HXu LJ;

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final boolean LJI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("enable_awareness_depths")) {
            return this.LIZJ.getBoolean("enable_awareness_depths");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("enable_awareness_depths") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "enable_awareness_depths");
                editorEdit.putBoolean("enable_awareness_depths", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final int LJIJ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("alliance_sdk_net_report_interval_in_second")) {
            return this.LIZJ.getInt("alliance_sdk_net_report_interval_in_second");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("alliance_sdk_net_report_interval_in_second") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                int i = next.getInt("alliance_sdk_net_report_interval_in_second");
                editorEdit.putInt("alliance_sdk_net_report_interval_in_second", i);
                editorEdit.apply();
                return i;
            }
        }
        return 5;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final int LJJJ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("max_num_wakeup")) {
            return this.LIZJ.getInt("max_num_wakeup");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("max_num_wakeup") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                int i = next.getInt("max_num_wakeup");
                editorEdit.putInt("max_num_wakeup", i);
                editorEdit.apply();
                return i;
            }
        }
        return 5;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final int LJJL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("flexible_wakeup_interval_in_second")) {
            return this.LIZJ.getInt("flexible_wakeup_interval_in_second");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("flexible_wakeup_interval_in_second") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                int i = next.getInt("flexible_wakeup_interval_in_second");
                editorEdit.putInt("flexible_wakeup_interval_in_second", i);
                editorEdit.apply();
                return i;
            }
        }
        return 5;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final int LJJZ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("max_num_collect_sdk_info")) {
            return this.LIZJ.getInt("max_num_collect_sdk_info");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("max_num_collect_sdk_info") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                int i = next.getInt("max_num_collect_sdk_info");
                editorEdit.putInt("max_num_collect_sdk_info", i);
                editorEdit.apply();
                return i;
            }
        }
        return 5;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final boolean LJJZZI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("need_request_if_sdk_list_is_empty")) {
            return this.LIZJ.getBoolean("need_request_if_sdk_list_is_empty");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("need_request_if_sdk_list_is_empty") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "need_request_if_sdk_list_is_empty");
                editorEdit.putBoolean("need_request_if_sdk_list_is_empty", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return true;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final boolean LJLI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("add_awareness_to_v3")) {
            return this.LIZJ.getBoolean("add_awareness_to_v3");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("add_awareness_to_v3") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "add_awareness_to_v3");
                editorEdit.putBoolean("add_awareness_to_v3", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final boolean LJLIIIL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("enable_check_config_every_time")) {
            return this.LIZJ.getBoolean("enable_check_config_every_time");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("enable_check_config_every_time") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "enable_check_config_every_time");
                editorEdit.putBoolean("enable_check_config_every_time", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return true;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final boolean LJLILLLLZI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("alliance_sdk_enable_net_report")) {
            return this.LIZJ.getBoolean("alliance_sdk_enable_net_report");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("alliance_sdk_enable_net_report") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "alliance_sdk_enable_net_report");
                editorEdit.putBoolean("alliance_sdk_enable_net_report", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return true;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final boolean LJLJJI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("need_collect_real_sdk_set")) {
            return this.LIZJ.getBoolean("need_collect_real_sdk_set");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("need_collect_real_sdk_set") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "need_collect_real_sdk_set");
                editorEdit.putBoolean("need_collect_real_sdk_set", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return true;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final boolean LJLJL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("alliance_sdk_enable_wakeup")) {
            return this.LIZJ.getBoolean("alliance_sdk_enable_wakeup");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("alliance_sdk_enable_wakeup") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "alliance_sdk_enable_wakeup");
                editorEdit.putBoolean("alliance_sdk_enable_wakeup", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final boolean LJLLLL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("enable_hook_resume_activity")) {
            return this.LIZJ.getBoolean("enable_hook_resume_activity");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("enable_hook_resume_activity") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "enable_hook_resume_activity");
                editorEdit.putBoolean("enable_hook_resume_activity", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final boolean LLFII() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("enable_extra_real_success")) {
            return this.LIZJ.getBoolean("enable_extra_real_success");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("enable_extra_real_success") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "enable_extra_real_success");
                editorEdit.putBoolean("enable_extra_real_success", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final boolean allowSyncInSmpWhenProcessIsolate() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("allow_sync_in_smp_when_process_isolate")) {
            return this.LIZJ.getBoolean("allow_sync_in_smp_when_process_isolate");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("allow_sync_in_smp_when_process_isolate") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "allow_sync_in_smp_when_process_isolate");
                editorEdit.putBoolean("allow_sync_in_smp_when_process_isolate", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final long LIZIZ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("detect_partner_alive_time_out")) {
            return this.LIZJ.getLong("detect_partner_alive_time_out");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("detect_partner_alive_time_out") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                long j = next.getLong("detect_partner_alive_time_out");
                editorEdit.putLong("detect_partner_alive_time_out", j);
                editorEdit.apply();
                return j;
            }
        }
        return 1000L;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final String LJII() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("allow_trigger_depths_component_list")) {
            return this.LIZJ.getString("allow_trigger_depths_component_list");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("allow_trigger_depths_component_list") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string = next.getString("allow_trigger_depths_component_list");
                editorEdit.putString("allow_trigger_depths_component_list", string);
                editorEdit.apply();
                return string;
            }
        }
        return "";
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final int LJJIJIIJIL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("detect_partner_alive_min_sdk_update_version_code")) {
            return this.LIZJ.getInt("detect_partner_alive_min_sdk_update_version_code");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("detect_partner_alive_min_sdk_update_version_code") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                int i = next.getInt("detect_partner_alive_min_sdk_update_version_code");
                editorEdit.putInt("detect_partner_alive_min_sdk_update_version_code", i);
                editorEdit.apply();
                return i;
            }
        }
        return 376200100;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final int LJJIL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("alliance_sdk_net_report_batch_num")) {
            return this.LIZJ.getInt("alliance_sdk_net_report_batch_num");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("alliance_sdk_net_report_batch_num") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                int i = next.getInt("alliance_sdk_net_report_batch_num");
                editorEdit.putInt("alliance_sdk_net_report_batch_num", i);
                editorEdit.apply();
                return i;
            }
        }
        return 20;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final String LJJLIIIJJI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("alliance_sdk_enable_net_report_events")) {
            return this.LIZJ.getString("alliance_sdk_enable_net_report_events");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("alliance_sdk_enable_net_report_events") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string = next.getString("alliance_sdk_enable_net_report_events");
                editorEdit.putString("alliance_sdk_enable_net_report_events", string);
                editorEdit.apply();
                return string;
            }
        }
        return "";
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final C446900HXp LJL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("instrumentation_monitor_settings")) {
            String string = this.LIZJ.getString("instrumentation_monitor_settings");
            C0HKN.LIZ(C447100HYj.class, this.LJ).getClass();
            return new C446900HXp(string);
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("instrumentation_monitor_settings") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string2 = next.getString("instrumentation_monitor_settings");
                editorEdit.putString("instrumentation_monitor_settings", string2);
                editorEdit.apply();
                C0HKN.LIZ(C447100HYj.class, this.LJ).getClass();
                return new C446900HXp(string2);
            }
        }
        C0HKN.LIZ(C447100HYj.class, this.LJ).getClass();
        return new C446900HXp();
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final String LJZ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("block_list_of_activity")) {
            return this.LIZJ.getString("block_list_of_activity");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("block_list_of_activity") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string = next.getString("block_list_of_activity");
                editorEdit.putString("block_list_of_activity", string);
                editorEdit.apply();
                return string;
            }
        }
        return "";
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final int LL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("alliance_sdk_net_report_delay_in_second")) {
            return this.LIZJ.getInt("alliance_sdk_net_report_delay_in_second");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("alliance_sdk_net_report_delay_in_second") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                int i = next.getInt("alliance_sdk_net_report_delay_in_second");
                editorEdit.putInt("alliance_sdk_net_report_delay_in_second", i);
                editorEdit.apply();
                return i;
            }
        }
        return 10;
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final C447190HYs LLD() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("un_doze_settings")) {
            String string = this.LIZJ.getString("un_doze_settings");
            C0HKN.LIZ(C447140HYn.class, this.LJ).getClass();
            return (C447190HYs) C0HW1.LIZ(C447190HYs.class, string);
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("un_doze_settings") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string2 = next.getString("un_doze_settings");
                editorEdit.putString("un_doze_settings", string2);
                editorEdit.apply();
                C0HKN.LIZ(C447140HYn.class, this.LJ).getClass();
                return (C447190HYs) C0HW1.LIZ(C447190HYs.class, string2);
            }
        }
        C0HKN.LIZ(C447140HYn.class, this.LJ).getClass();
        return new C447190HYs();
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final C446870HXm LLFFF() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("awareness_pre_load_settings")) {
            String string = this.LIZJ.getString("awareness_pre_load_settings");
            C0HKN.LIZ(C447070HYg.class, this.LJ).getClass();
            return new C446870HXm(string);
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("awareness_pre_load_settings") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string2 = next.getString("awareness_pre_load_settings");
                editorEdit.putString("awareness_pre_load_settings", string2);
                editorEdit.apply();
                C0HKN.LIZ(C447070HYg.class, this.LJ).getClass();
                return new C446870HXm(string2);
            }
        }
        C0HKN.LIZ(C447070HYg.class, this.LJ).getClass();
        return new C446870HXm();
    }

    public final String LLIIL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("depths_process_name")) {
            return this.LIZJ.getString("depths_process_name");
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("depths_process_name") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string = next.getString("depths_process_name");
                editorEdit.putString("depths_process_name", string);
                editorEdit.apply();
                return string;
            }
        }
        return "van.gogh";
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final C0HY6 LIZJ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("client_account_retry_config")) {
            String string = this.LIZJ.getString("client_account_retry_config");
            C0HKN.LIZ(C447030HYc.class, this.LJ).getClass();
            C0HY6 c0hy6 = (C0HY6) C0HW1.LIZ(C0HY6.class, string);
            if (c0hy6 == null) {
                return new C0HY6();
            }
            return c0hy6;
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("client_account_retry_config") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string2 = next.getString("client_account_retry_config");
                editorEdit.putString("client_account_retry_config", string2);
                editorEdit.apply();
                C0HKN.LIZ(C447030HYc.class, this.LJ).getClass();
                C0HY6 c0hy62 = (C0HY6) C0HW1.LIZ(C0HY6.class, string2);
                if (c0hy62 == null) {
                    return new C0HY6();
                }
                return c0hy62;
            }
        }
        C0HKN.LIZ(C447030HYc.class, this.LJ).getClass();
        return new C0HY6();
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final C0HY5 LIZLLL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("activity_depths_settings")) {
            String string = this.LIZJ.getString("activity_depths_settings");
            C0HKN.LIZ(C447040HYd.class, this.LJ).getClass();
            C0HY5 c0hy5 = (C0HY5) C0HW1.LIZ(C0HY5.class, string);
            if (c0hy5 == null) {
                return new C0HY5();
            }
            return c0hy5;
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("activity_depths_settings") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string2 = next.getString("activity_depths_settings");
                editorEdit.putString("activity_depths_settings", string2);
                editorEdit.apply();
                C0HKN.LIZ(C447040HYd.class, this.LJ).getClass();
                C0HY5 c0hy52 = (C0HY5) C0HW1.LIZ(C0HY5.class, string2);
                if (c0hy52 == null) {
                    return new C0HY5();
                }
                return c0hy52;
            }
        }
        C0HKN.LIZ(C447040HYd.class, this.LJ).getClass();
        return new C0HY5();
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final C446240HVb LJFF() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("top_app_detect_config")) {
            String string = this.LIZJ.getString("top_app_detect_config");
            C0HKN.LIZ(C447060HYf.class, this.LJ).getClass();
            C446240HVb c446240HVb = (C446240HVb) C0HW1.LIZ(C446240HVb.class, string);
            if (c446240HVb == null) {
                return new C446240HVb();
            }
            return c446240HVb;
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("top_app_detect_config") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string2 = next.getString("top_app_detect_config");
                editorEdit.putString("top_app_detect_config", string2);
                editorEdit.apply();
                C0HKN.LIZ(C447060HYf.class, this.LJ).getClass();
                C446240HVb c446240HVb2 = (C446240HVb) C0HW1.LIZ(C446240HVb.class, string2);
                if (c446240HVb2 == null) {
                    return new C446240HVb();
                }
                return c446240HVb2;
            }
        }
        C0HKN.LIZ(C447060HYf.class, this.LJ).getClass();
        return new C446240HVb();
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final C446410HVs LJJIII() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("mr_depths_config")) {
            String string = this.LIZJ.getString("mr_depths_config");
            C0HKN.LIZ(C447110HYk.class, this.LJ).getClass();
            C446410HVs c446410HVs = (C446410HVs) C0HW1.LIZ(C446410HVs.class, string);
            if (c446410HVs == null) {
                return new C446410HVs();
            }
            return c446410HVs;
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("mr_depths_config") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string2 = next.getString("mr_depths_config");
                editorEdit.putString("mr_depths_config", string2);
                editorEdit.apply();
                C0HKN.LIZ(C447110HYk.class, this.LJ).getClass();
                C446410HVs c446410HVs2 = (C446410HVs) C0HW1.LIZ(C446410HVs.class, string2);
                if (c446410HVs2 == null) {
                    return new C446410HVs();
                }
                return c446410HVs2;
            }
        }
        C0HKN.LIZ(C447110HYk.class, this.LJ).getClass();
        return new C446410HVs();
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final C0HYB LJJIIJ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("depths_rs_config")) {
            String string = this.LIZJ.getString("depths_rs_config");
            C0HKN.LIZ(C447080HYh.class, this.LJ).getClass();
            C0HYB c0hyb = (C0HYB) C0HW1.LIZ(C0HYB.class, string);
            if (c0hyb == null) {
                return new C0HYB();
            }
            return c0hyb;
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("depths_rs_config") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string2 = next.getString("depths_rs_config");
                editorEdit.putString("depths_rs_config", string2);
                editorEdit.apply();
                C0HKN.LIZ(C447080HYh.class, this.LJ).getClass();
                C0HYB c0hyb2 = (C0HYB) C0HW1.LIZ(C0HYB.class, string2);
                if (c0hyb2 == null) {
                    return new C0HYB();
                }
                return c0hyb2;
            }
        }
        C0HKN.LIZ(C447080HYh.class, this.LJ).getClass();
        return new C0HYB();
    }

    @Override // com.bytedance.alliance.settings.AllianceOnlineSettings
    public final C0HYR LJJJLIIL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZJ;
        if (c0hch2 != null && c0hch2.contains("widget_flipper_depths_client_config")) {
            String string = this.LIZJ.getString("widget_flipper_depths_client_config");
            C0HKN.LIZ(C447120HYl.class, this.LJ).getClass();
            C0HYR c0hyr = (C0HYR) C0HW1.LIZ(C0HYR.class, string);
            if (c0hyr == null) {
                return new C0HYR();
            }
            return c0hyr;
        }
        Iterator<Migration> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("widget_flipper_depths_client_config") && (c0hch = this.LIZJ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string2 = next.getString("widget_flipper_depths_client_config");
                editorEdit.putString("widget_flipper_depths_client_config", string2);
                editorEdit.apply();
                C0HKN.LIZ(C447120HYl.class, this.LJ).getClass();
                C0HYR c0hyr2 = (C0HYR) C0HW1.LIZ(C0HYR.class, string2);
                if (c0hyr2 == null) {
                    return new C0HYR();
                }
                return c0hyr2;
            }
        }
        C0HKN.LIZ(C447120HYl.class, this.LJ).getClass();
        return new C0HYR();
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0HKJ, X.0HXu] */
    public AllianceOnlineSettings$$SettingImpl(C0HCH c0hch) {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        ArrayList<Migration> arrayList = new ArrayList<>();
        this.LIZLLL = arrayList;
        ?? r1 = new C0HKJ() { // from class: X.0HXu
            @Override // X.C0HKJ
            public final <T> T create(Class<T> cls) {
                if (cls == C447100HYj.class) {
                    return (T) new Object() { // from class: X.0HYj
                    };
                }
                if (cls == C447070HYg.class) {
                    return (T) new Object() { // from class: X.0HYg
                    };
                }
                if (cls == C447140HYn.class) {
                    return (T) new Object() { // from class: X.0HYn
                    };
                }
                if (cls == C447040HYd.class) {
                    return (T) new Object() { // from class: X.0HYd
                    };
                }
                if (cls == C447120HYl.class) {
                    return (T) new Object() { // from class: X.0HYl
                    };
                }
                if (cls == C447030HYc.class) {
                    return (T) new Object() { // from class: X.0HYc
                    };
                }
                if (cls == C447080HYh.class) {
                    return (T) new Object() { // from class: X.0HYh
                    };
                }
                if (cls == C447110HYk.class) {
                    return (T) new Object() { // from class: X.0HYk
                    };
                }
                if (cls == C447060HYf.class) {
                    return (T) new Object() { // from class: X.0HYf
                    };
                }
                if (cls == C446890HXo.class) {
                    return (T) new C446890HXo();
                }
                return null;
            }
        };
        this.LJ = r1;
        this.LIZJ = c0hch;
        arrayList.add(C0HKN.LIZ(C446890HXo.class, r1));
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void updateSettings(Context context, JSONObject jSONObject) {
        C0HCH c0hch;
        if (jSONObject != null && (c0hch = this.LIZJ) != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            if (jSONObject.has("alliance_sdk_enable_wakeup")) {
                editorEdit.putBoolean("alliance_sdk_enable_wakeup", C446860HXl.LIZIZ(jSONObject, "alliance_sdk_enable_wakeup"));
            }
            if (jSONObject.has("alliance_sdk_enable_net_report_events")) {
                editorEdit.putString("alliance_sdk_enable_net_report_events", jSONObject.optString("alliance_sdk_enable_net_report_events"));
            }
            if (jSONObject.has("alliance_sdk_net_report_delay_in_second")) {
                editorEdit.putInt("alliance_sdk_net_report_delay_in_second", jSONObject.optInt("alliance_sdk_net_report_delay_in_second"));
            }
            if (jSONObject.has("alliance_sdk_net_report_interval_in_second")) {
                editorEdit.putInt("alliance_sdk_net_report_interval_in_second", jSONObject.optInt("alliance_sdk_net_report_interval_in_second"));
            }
            if (jSONObject.has("alliance_sdk_net_report_batch_num")) {
                editorEdit.putInt("alliance_sdk_net_report_batch_num", jSONObject.optInt("alliance_sdk_net_report_batch_num"));
            }
            if (jSONObject.has("alliance_sdk_enable_net_report")) {
                editorEdit.putBoolean("alliance_sdk_enable_net_report", C446860HXl.LIZIZ(jSONObject, "alliance_sdk_enable_net_report"));
            }
            if (jSONObject.has("enable_check_config_every_time")) {
                editorEdit.putBoolean("enable_check_config_every_time", C446860HXl.LIZIZ(jSONObject, "enable_check_config_every_time"));
            }
            if (jSONObject.has("max_num_wakeup")) {
                editorEdit.putInt("max_num_wakeup", jSONObject.optInt("max_num_wakeup"));
            }
            if (jSONObject.has("max_num_collect_sdk_info")) {
                editorEdit.putInt("max_num_collect_sdk_info", jSONObject.optInt("max_num_collect_sdk_info"));
            }
            if (jSONObject.has("flexible_wakeup_interval_in_second")) {
                editorEdit.putInt("flexible_wakeup_interval_in_second", jSONObject.optInt("flexible_wakeup_interval_in_second"));
            }
            if (jSONObject.has("enable_extra_real_success")) {
                editorEdit.putBoolean("enable_extra_real_success", C446860HXl.LIZIZ(jSONObject, "enable_extra_real_success"));
            }
            if (jSONObject.has("need_collect_real_sdk_set")) {
                editorEdit.putBoolean("need_collect_real_sdk_set", C446860HXl.LIZIZ(jSONObject, "need_collect_real_sdk_set"));
            }
            if (jSONObject.has("need_request_if_sdk_list_is_empty")) {
                editorEdit.putBoolean("need_request_if_sdk_list_is_empty", C446860HXl.LIZIZ(jSONObject, "need_request_if_sdk_list_is_empty"));
            }
            if (jSONObject.has("enable_hook_resume_activity")) {
                editorEdit.putBoolean("enable_hook_resume_activity", C446860HXl.LIZIZ(jSONObject, "enable_hook_resume_activity"));
            }
            if (jSONObject.has("block_list_of_activity")) {
                editorEdit.putString("block_list_of_activity", jSONObject.optString("block_list_of_activity"));
            }
            if (jSONObject.has("enable_handle_foreground_service_crash")) {
                editorEdit.putBoolean("enable_handle_foreground_service_crash", C446860HXl.LIZIZ(jSONObject, "enable_handle_foreground_service_crash"));
            }
            if (jSONObject.has("enable_pass_through")) {
                editorEdit.putBoolean("enable_pass_through", C446860HXl.LIZIZ(jSONObject, "enable_pass_through"));
            }
            if (jSONObject.has("boot_time_precision")) {
                editorEdit.putString("boot_time_precision", jSONObject.optString("boot_time_precision"));
            }
            if (jSONObject.has("disable_oppo_old_component_in_isolation")) {
                editorEdit.putBoolean("disable_oppo_old_component_in_isolation", C446860HXl.LIZIZ(jSONObject, "disable_oppo_old_component_in_isolation"));
            }
            if (jSONObject.has("detect_partner_alive_time_out")) {
                editorEdit.putLong("detect_partner_alive_time_out", jSONObject.optLong("detect_partner_alive_time_out"));
            }
            if (jSONObject.has("detect_partner_alive_min_sdk_update_version_code")) {
                editorEdit.putInt("detect_partner_alive_min_sdk_update_version_code", jSONObject.optInt("detect_partner_alive_min_sdk_update_version_code"));
            }
            if (jSONObject.has("instrumentation_monitor_settings")) {
                editorEdit.putString("instrumentation_monitor_settings", jSONObject.optString("instrumentation_monitor_settings"));
            }
            if (jSONObject.has("allow_sync_in_smp_when_process_isolate")) {
                editorEdit.putBoolean("allow_sync_in_smp_when_process_isolate", C446860HXl.LIZIZ(jSONObject, "allow_sync_in_smp_when_process_isolate"));
            }
            if (jSONObject.has("enable_awareness_depths")) {
                editorEdit.putBoolean("enable_awareness_depths", C446860HXl.LIZIZ(jSONObject, "enable_awareness_depths"));
            }
            if (jSONObject.has("add_awareness_to_v3")) {
                editorEdit.putBoolean("add_awareness_to_v3", C446860HXl.LIZIZ(jSONObject, "add_awareness_to_v3"));
            }
            if (jSONObject.has("allow_host_depths_scene_list")) {
                editorEdit.putString("allow_host_depths_scene_list", jSONObject.optString("allow_host_depths_scene_list"));
            }
            if (jSONObject.has("awareness_pre_load_settings")) {
                editorEdit.putString("awareness_pre_load_settings", jSONObject.optString("awareness_pre_load_settings"));
            }
            if (jSONObject.has("un_doze_settings")) {
                editorEdit.putString("un_doze_settings", jSONObject.optString("un_doze_settings"));
            }
            if (jSONObject.has("activity_depths_settings")) {
                editorEdit.putString("activity_depths_settings", jSONObject.optString("activity_depths_settings"));
            }
            if (jSONObject.has("widget_flipper_depths_client_config")) {
                editorEdit.putString("widget_flipper_depths_client_config", jSONObject.optString("widget_flipper_depths_client_config"));
            }
            if (jSONObject.has("client_account_retry_config")) {
                editorEdit.putString("client_account_retry_config", jSONObject.optString("client_account_retry_config"));
            }
            if (jSONObject.has("depths_rs_config")) {
                editorEdit.putString("depths_rs_config", jSONObject.optString("depths_rs_config"));
            }
            if (jSONObject.has("mr_depths_config")) {
                editorEdit.putString("mr_depths_config", jSONObject.optString("mr_depths_config"));
            }
            if (jSONObject.has("depths_process_name")) {
                editorEdit.putString("depths_process_name", jSONObject.optString("depths_process_name"));
            }
            if (jSONObject.has("allow_trigger_depths_component_list")) {
                editorEdit.putString("allow_trigger_depths_component_list", jSONObject.optString("allow_trigger_depths_component_list"));
            }
            if (jSONObject.has("top_app_detect_config")) {
                editorEdit.putString("top_app_detect_config", jSONObject.optString("top_app_detect_config"));
            }
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.ISettings
    public final void registerValChanged(Context context, String str, String str2, IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZJ;
        if (c0hch != null) {
            c0hch.registerValChanged(context, str, str2, iDataChangedListener);
        }
    }
}
