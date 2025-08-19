package com.bytedance.alliance.settings;

import X.C0HCH;
import X.C0HKJ;
import X.C0HKN;
import X.C0HW1;
import X.C0HXY;
import X.C0HY1;
import X.C0HYW;
import X.C446860HXl;
import X.C446890HXo;
import X.C446920HXr;
import X.C447050HYe;
import X.C447090HYi;
import X.C447130HYm;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.push.settings.IDataChangedListener;
import com.bytedance.push.settings.Migration;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class AllianceLocalSetting$$SettingImpl implements AllianceLocalSetting {
    public final C0HCH LIZ;
    public final ArrayList<Migration> LIZIZ;
    public final C0HY1 LIZJ;

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLIFFJFJJ() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("has_mark_user_as_active_status", true);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final boolean LJLJJI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("depths_in_main_process")) {
            return this.LIZ.getBoolean("depths_in_main_process");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("depths_in_main_process") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "depths_in_main_process");
                editorEdit.putBoolean("depths_in_main_process", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final boolean LJLJJLL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("is_strategy_by_server")) {
            return this.LIZ.getBoolean("is_strategy_by_server");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("is_strategy_by_server") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "is_strategy_by_server");
                editorEdit.putBoolean("is_strategy_by_server", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final boolean LJLJLJ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("enable_uri_config")) {
            return this.LIZ.getBoolean("enable_uri_config");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("enable_uri_config") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "enable_uri_config");
                editorEdit.putBoolean("enable_uri_config", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return true;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final boolean LLILLJJLI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("need_report_enter_background_event")) {
            return this.LIZ.getBoolean("need_report_enter_background_event");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("need_report_enter_background_event") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "need_report_enter_background_event");
                editorEdit.putBoolean("need_report_enter_background_event", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final boolean LLJJIJIIJIL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("has_mark_user_as_active_status")) {
            return this.LIZ.getBoolean("has_mark_user_as_active_status");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("has_mark_user_as_active_status") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "has_mark_user_as_active_status");
                editorEdit.putBoolean("has_mark_user_as_active_status", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final long LJIIIIZZ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("next_request_compose_data_time_in_second")) {
            return this.LIZ.getLong("next_request_compose_data_time_in_second");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("next_request_compose_data_time_in_second") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                long j = next.getLong("next_request_compose_data_time_in_second");
                editorEdit.putLong("next_request_compose_data_time_in_second", j);
                editorEdit.apply();
                return j;
            }
        }
        return 5L;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final C446920HXr LJIIJ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("app_alive_info")) {
            String string = this.LIZ.getString("app_alive_info");
            C0HKN.LIZ(C447090HYi.class, this.LIZJ).getClass();
            return new C446920HXr(string);
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("app_alive_info") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string2 = next.getString("app_alive_info");
                editorEdit.putString("app_alive_info", string2);
                editorEdit.apply();
                C0HKN.LIZ(C447090HYi.class, this.LIZJ).getClass();
                return new C446920HXr(string2);
            }
        }
        C0HKN.LIZ(C447090HYi.class, this.LIZJ).getClass();
        return new C446920HXr();
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final String LJJLIIIJLLLLLLLZ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("self_partner_name")) {
            return this.LIZ.getString("self_partner_name");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("self_partner_name") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string = next.getString("self_partner_name");
                editorEdit.putString("self_partner_name", string);
                editorEdit.apply();
                return string;
            }
        }
        return "";
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final long LJJLL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("next_request_config_interval_in_second")) {
            return this.LIZ.getLong("next_request_config_interval_in_second");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("next_request_config_interval_in_second") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                long j = next.getLong("next_request_config_interval_in_second");
                editorEdit.putLong("next_request_config_interval_in_second", j);
                editorEdit.apply();
                return j;
            }
        }
        return 300L;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final long LJLI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("last_enter_background_time_stamp")) {
            return this.LIZ.getLong("last_enter_background_time_stamp");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("last_enter_background_time_stamp") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                long j = next.getLong("last_enter_background_time_stamp");
                editorEdit.putLong("last_enter_background_time_stamp", j);
                editorEdit.apply();
                return j;
            }
        }
        return 0L;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final boolean LJLILLLLZI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("support_wakeup")) {
            return this.LIZ.getBoolean("support_wakeup");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("support_wakeup") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "support_wakeup");
                editorEdit.putBoolean("support_wakeup", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final long LJLLI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("last_request_config_time_in_millisecond")) {
            return this.LIZ.getLong("last_request_config_time_in_millisecond");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("last_request_config_time_in_millisecond") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                long j = next.getLong("last_request_config_time_in_millisecond");
                editorEdit.putLong("last_request_config_time_in_millisecond", j);
                editorEdit.apply();
                return j;
            }
        }
        return 0L;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final String LJZI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("connect_sdk_list")) {
            return this.LIZ.getString("connect_sdk_list");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("connect_sdk_list") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string = next.getString("connect_sdk_list");
                editorEdit.putString("connect_sdk_list", string);
                editorEdit.apply();
                return string;
            }
        }
        return "";
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final C0HXY LLFFF() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("activity_jump_dialog_status")) {
            String string = this.LIZ.getString("activity_jump_dialog_status");
            C0HKN.LIZ(C447050HYe.class, this.LIZJ).getClass();
            return new C0HXY(string);
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("activity_jump_dialog_status") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string2 = next.getString("activity_jump_dialog_status");
                editorEdit.putString("activity_jump_dialog_status", string2);
                editorEdit.apply();
                C0HKN.LIZ(C447050HYe.class, this.LIZJ).getClass();
                return new C0HXY(string2);
            }
        }
        C0HKN.LIZ(C447050HYe.class, this.LIZJ).getClass();
        return new C0HXY();
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final String LLIILII() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("last_valid_request_result")) {
            return this.LIZ.getString("last_valid_request_result");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("last_valid_request_result") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string = next.getString("last_valid_request_result");
                editorEdit.putString("last_valid_request_result", string);
                editorEdit.apply();
                return string;
            }
        }
        return "";
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final long LLIZ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("conservative_wakeup_interval_in_second")) {
            return this.LIZ.getLong("conservative_wakeup_interval_in_second");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("conservative_wakeup_interval_in_second") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                long j = next.getLong("conservative_wakeup_interval_in_second");
                editorEdit.putLong("conservative_wakeup_interval_in_second", j);
                editorEdit.apply();
                return j;
            }
        }
        return 300L;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final String LLJILJIL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("wake_up_partners_v2")) {
            return this.LIZ.getString("wake_up_partners_v2");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("wake_up_partners_v2") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string = next.getString("wake_up_partners_v2");
                editorEdit.putString("wake_up_partners_v2", string);
                editorEdit.apply();
                return string;
            }
        }
        return "";
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final String LLJZIJLIL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("depths_server_account_retry_config")) {
            return this.LIZ.getString("depths_server_account_retry_config");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("depths_server_account_retry_config") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string = next.getString("depths_server_account_retry_config");
                editorEdit.putString("depths_server_account_retry_config", string);
                editorEdit.apply();
                return string;
            }
        }
        return "";
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final String LLLFFI() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("wake_up_pair_aid_and_device_ids")) {
            return this.LIZ.getString("wake_up_pair_aid_and_device_ids");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("wake_up_pair_aid_and_device_ids") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string = next.getString("wake_up_pair_aid_and_device_ids");
                editorEdit.putString("wake_up_pair_aid_and_device_ids", string);
                editorEdit.apply();
                return string;
            }
        }
        return "";
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final int LLLILZJ() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("today_enter_background_times")) {
            return this.LIZ.getInt("today_enter_background_times");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("today_enter_background_times") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                int i = next.getInt("today_enter_background_times");
                editorEdit.putInt("today_enter_background_times", i);
                editorEdit.apply();
                return i;
            }
        }
        return 0;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final long LLLLLLL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("last_request_compose_data_time_in_millisecond")) {
            return this.LIZ.getLong("last_request_compose_data_time_in_millisecond");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("last_request_compose_data_time_in_millisecond") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                long j = next.getLong("last_request_compose_data_time_in_millisecond");
                editorEdit.putLong("last_request_compose_data_time_in_millisecond", j);
                editorEdit.apply();
                return j;
            }
        }
        return 0L;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final boolean LLLLLZIL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("opt_activity_lifecycle")) {
            return this.LIZ.getBoolean("opt_activity_lifecycle");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("opt_activity_lifecycle") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                boolean zLIZ = C446860HXl.LIZ(next, "opt_activity_lifecycle");
                editorEdit.putBoolean("opt_activity_lifecycle", zLIZ);
                editorEdit.apply();
                return zLIZ;
            }
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final String getAbVersion() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("ab_version")) {
            return this.LIZ.getString("ab_version");
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("ab_version") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string = next.getString("ab_version");
                editorEdit.putString("ab_version", string);
                editorEdit.apply();
                return string;
            }
        }
        return "";
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final C0HYW LLILZIL() {
        C0HCH c0hch;
        C0HCH c0hch2 = this.LIZ;
        if (c0hch2 != null && c0hch2.contains("widget_flipper_depths_server_config")) {
            String string = this.LIZ.getString("widget_flipper_depths_server_config");
            C0HKN.LIZ(C447130HYm.class, this.LIZJ).getClass();
            C0HYW c0hyw = (C0HYW) C0HW1.LIZ(C0HYW.class, string);
            if (c0hyw == null) {
                return new C0HYW();
            }
            return c0hyw;
        }
        Iterator<Migration> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Migration next = it.next();
            if (next.contains("widget_flipper_depths_server_config") && (c0hch = this.LIZ) != null) {
                SharedPreferences.Editor editorEdit = c0hch.edit();
                String string2 = next.getString("widget_flipper_depths_server_config");
                editorEdit.putString("widget_flipper_depths_server_config", string2);
                editorEdit.apply();
                C0HKN.LIZ(C447130HYm.class, this.LIZJ).getClass();
                C0HYW c0hyw2 = (C0HYW) C0HW1.LIZ(C0HYW.class, string2);
                if (c0hyw2 == null) {
                    return new C0HYW();
                }
                return c0hyw2;
            }
        }
        C0HKN.LIZ(C447130HYm.class, this.LIZJ).getClass();
        return new C0HYW();
    }

    @Override // com.bytedance.push.settings.ILocalSettings
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LIZJ(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("ab_version", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LJIILJJIL(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("depths_server_account_retry_config", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LJIIZILJ(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("connect_sdk_list", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LJJIFFI(boolean z) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("is_strategy_by_server", z);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LJJII(boolean z) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("enable_uri_config", z);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LJJIJIIJI(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_request_config_time_in_millisecond", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LJJIL(int i) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putInt("self_app_id", i);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LJJJJJ(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_request_compose_data_time_in_millisecond", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LJLLLL(boolean z) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("need_report_enter_background_event", z);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLD(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("wake_up_partners_v2", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLI(C0HXY c0hxy) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            C0HKN.LIZ(C447050HYe.class, this.LIZJ).getClass();
            editorEdit.putString("activity_jump_dialog_status", c0hxy.toString());
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLIIIILZ(boolean z) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("depths_in_main_process", z);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLIIZ(boolean z) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("opt_activity_lifecycle", z);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLILZ(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("conservative_wakeup_interval_in_second", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLJILJILJ(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("last_enter_background_time_stamp", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLJJJJJIL(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("last_valid_request_result", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLJLL(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("self_partner_name", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLJZ(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("wake_up_pair_aid_and_device_ids", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLLIILIL(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("next_request_compose_data_time_in_second", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLLLII(int i) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putInt("today_enter_background_times", i);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLLLIIIILLL(boolean z) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("support_wakeup", z);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLLLLLLLL(long j) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putLong("next_request_config_interval_in_second", j);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLLLLLZ(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("blacklist", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LLLLZLL(C446920HXr c446920HXr) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            C0HKN.LIZ(C447090HYi.class, this.LIZJ).getClass();
            editorEdit.putString("app_alive_info", c446920HXr.toString());
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceLocalSetting
    public final void LJIJJLI(C0HYW c0hyw) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            C0HKN.LIZ(C447130HYm.class, this.LIZJ).getClass();
            editorEdit.putString("widget_flipper_depths_server_config", C0HW1.LIZIZ(c0hyw));
            editorEdit.apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0HKJ, X.0HY1] */
    public AllianceLocalSetting$$SettingImpl(Context context, C0HCH c0hch) {
        ArrayList<Migration> arrayList = new ArrayList<>();
        this.LIZIZ = arrayList;
        ?? r1 = new C0HKJ() { // from class: X.0HY1
            @Override // X.C0HKJ
            public final <T> T create(Class<T> cls) {
                if (cls == C447090HYi.class) {
                    return (T) new Object() { // from class: X.0HYi
                    };
                }
                if (cls == C447050HYe.class) {
                    return (T) new Object() { // from class: X.0HYe
                    };
                }
                if (cls == C447130HYm.class) {
                    return (T) new Object() { // from class: X.0HYm
                    };
                }
                if (cls == C446890HXo.class) {
                    return (T) new C446890HXo();
                }
                return null;
            }
        };
        this.LIZJ = r1;
        this.LIZ = c0hch;
        arrayList.add(C0HKN.LIZ(C446890HXo.class, r1));
    }

    @Override // com.bytedance.push.settings.ILocalSettings
    public final void registerValChanged(Context context, String str, String str2, IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            c0hch.registerValChanged(context, str, str2, iDataChangedListener);
        }
    }
}
