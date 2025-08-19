package com.bytedance.android.live.core.utils.fresco;

import X.C1610950ruk;
import android.view.View;
import java.util.HashMap;

/* loaded from: classes27.dex */
public final class TagCompat {
    public static Object LIZ(View view, String str) {
        Object obj;
        if (view != null) {
            Object tag = view.getTag();
            if ((tag instanceof TagMap) && (obj = ((HashMap) tag).get(str)) != null) {
                return obj;
            }
            return null;
        }
        return null;
    }

    public static class TagMap extends HashMap<String, Object> {
        public TagMap(String str, Object obj, C1610950ruk c1610950ruk) {
            put(str, obj);
        }
    }

    public static void LIZIZ(View view, String str, Object obj) {
        if (view != null) {
            Object tag = view.getTag();
            if (tag instanceof TagMap) {
                ((HashMap) tag).put(str, obj);
            } else {
                view.setTag(new TagMap(str, obj, null));
            }
        }
    }
}
