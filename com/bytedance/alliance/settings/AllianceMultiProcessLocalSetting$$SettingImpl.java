package com.bytedance.alliance.settings;

import X.C0HCH;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.push.settings.IDataChangedListener;

/* loaded from: classes3.dex */
public class AllianceMultiProcessLocalSetting$$SettingImpl implements AllianceMultiProcessLocalSetting {
    public final C0HCH LIZ;

    @Override // com.bytedance.alliance.settings.AllianceMultiProcessLocalSetting
    public final void LJJLJLI() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("enable_hook_activity_task_manager", true);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceMultiProcessLocalSetting
    public final boolean LLFII() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("enable_hook_activity_task_manager")) {
            return this.LIZ.getBoolean("enable_hook_activity_task_manager");
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceMultiProcessLocalSetting
    public final String LLIIJI() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("to_wake_up_by_activity_list")) {
            return this.LIZ.getString("to_wake_up_by_activity_list");
        }
        return "";
    }

    @Override // com.bytedance.alliance.settings.AllianceMultiProcessLocalSetting
    public final boolean LLIIJLIL() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("enable_hook_start_activity")) {
            return this.LIZ.getBoolean("enable_hook_start_activity");
        }
        return false;
    }

    @Override // com.bytedance.alliance.settings.AllianceMultiProcessLocalSetting
    public final String LLLFF() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null && c0hch.contains("waked_by_activity_app_list")) {
            return this.LIZ.getString("waked_by_activity_app_list");
        }
        return "";
    }

    @Override // com.bytedance.alliance.settings.AllianceMultiProcessLocalSetting
    public final void LLLII() {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putBoolean("enable_hook_start_activity", true);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.push.settings.ILocalSettings
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            c0hch.unregisterValChanged(iDataChangedListener);
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceMultiProcessLocalSetting
    public final void LLJJJ(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("to_wake_up_by_activity_list", str);
            editorEdit.apply();
        }
    }

    @Override // com.bytedance.alliance.settings.AllianceMultiProcessLocalSetting
    public final void LLLLL(String str) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            SharedPreferences.Editor editorEdit = c0hch.edit();
            editorEdit.putString("waked_by_activity_app_list", str);
            editorEdit.apply();
        }
    }

    public AllianceMultiProcessLocalSetting$$SettingImpl(Context context, C0HCH c0hch) {
        this.LIZ = c0hch;
    }

    @Override // com.bytedance.push.settings.ILocalSettings
    public final void registerValChanged(Context context, String str, String str2, IDataChangedListener iDataChangedListener) {
        C0HCH c0hch = this.LIZ;
        if (c0hch != null) {
            c0hch.registerValChanged(context, str, str2, iDataChangedListener);
        }
    }
}
