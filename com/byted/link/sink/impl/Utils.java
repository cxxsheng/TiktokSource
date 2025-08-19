package com.byted.link.sink.impl;

import android.content.Context;
import com.byted.cast.common.PreferenceUtils;
import java.util.UUID;

/* loaded from: classes41.dex */
public class Utils {
    public static String getBdlinkDeviceUuid(Context context) {
        String value = PreferenceUtils.getValue(context, "BDLINK_UUID", (String) null);
        if (value == null) {
            String string = UUID.randomUUID().toString();
            PreferenceUtils.setValue(context, "BDLINK_UUID", string);
            return string;
        }
        return value;
    }
}
