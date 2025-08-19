package com.bytedance.android.live.base.sp;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes21.dex */
public class TTLiveSPUtil {
    public static boolean showRecordPublishChannelDot(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache", 0)) == null) {
            return false;
        }
        return sharedPreferences.getBoolean("key_ttlive_sdk_record_publish_channel_tools", true);
    }

    public static void updateFlowRemind(Context context) {
        SharedPreferences sharedPreferences;
        if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache", 0)) != null) {
            sharedPreferences.edit().putLong("key_ttlive_sdk_flow_remind", System.currentTimeMillis()).apply();
        }
    }

    public static void updateRecordPublishChannel(Context context) {
        SharedPreferences sharedPreferences;
        if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache", 0)) != null) {
            sharedPreferences.edit().putBoolean("key_ttlive_sdk_record_publish_channel_tools", false).apply();
        }
    }

    public static boolean hasShowFlowRemindInOneMonth(Context context) {
        SharedPreferences sharedPreferences;
        if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache", 0)) != null) {
            if (((int) ((System.currentTimeMillis() - sharedPreferences.getLong("key_ttlive_sdk_flow_remind", 0L)) / 86400000)) <= 30) {
                return true;
            }
        }
        return false;
    }
}
