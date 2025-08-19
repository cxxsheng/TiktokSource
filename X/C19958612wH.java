package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ml.infra.TriggerConfig;

/* renamed from: X.12wH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19958612wH {
    public static final /* synthetic */ int LIZ = 0;

    public static TriggerConfig LIZ(int i, TriggerConfig triggerConfig) {
        String str = "play_first_frame";
        String str2 = null;
        switch (i) {
            case 100:
                str = "play_prepare";
                break;
            case 101:
                str = "play_call_playtime";
                break;
            case 102:
                break;
            case 103:
                str = "play_stop";
                break;
            case 104:
                str2 = "xiaoyi_card_show_flag=1";
                break;
            case 105:
                str = "c2_feed_scroll_dragging";
                break;
            case 106:
                str = "c2_feed_scroll_idel";
                break;
            case 107:
                str = "app_restart";
                break;
            case 108:
                str = "app_cold_start";
                break;
            default:
                str = "windows_focus_changed";
                switch (i) {
                    case 202:
                        str2 = "hasFocus=false";
                        break;
                    case 203:
                        str2 = "hasFocus=true";
                        break;
                    case 204:
                        str = "load_more_result_back";
                        break;
                    default:
                        return triggerConfig;
                }
        }
        if (triggerConfig == null) {
            triggerConfig = new TriggerConfig();
        }
        JsonObject jsonObject = new JsonObject();
        if (str2 != null) {
            jsonObject.addProperty("filter", str2);
        }
        if (triggerConfig.getSmartEvent() == null) {
            triggerConfig.setSmartEvent(new JsonObject());
        }
        JsonObject smartEvent = triggerConfig.getSmartEvent();
        if (smartEvent != null) {
            smartEvent.add(str, jsonObject);
            return triggerConfig;
        }
        return triggerConfig;
    }
}
