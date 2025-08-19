package com.bytedance.android.btm.api.util;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class BtmExtKt {
    public static final boolean isNullOrEmpty(PageFinder pageFinder) {
        if (pageFinder != null && !pageFinder.isEmpty()) {
            return false;
        }
        return true;
    }

    public static final <K, V> JSONObject buildJSONObject(Map<K, ? extends V> map) {
        try {
            return new JSONObject(map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.api.uti.BtmExtKt", "buildJSONObject", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "DO NOT USE", replaceWith = @ReplaceWith(expression = "buildJSONObject", imports = {}))
    public static final <K, V> JSONObject toJSONObject(Map<K, ? extends V> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
                K key = entry.getKey();
                if (!(key instanceof String)) {
                    key = (K) null;
                }
                String str = key;
                if (str != null) {
                    jSONObject.put(str, entry.getValue());
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.api.uti.BtmExtKt", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public static final List<Object> toList(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Object value = jSONArray.get(i);
                if (value instanceof JSONArray) {
                    value = toList((JSONArray) value);
                } else if (value instanceof JSONObject) {
                    value = toMap((JSONObject) value);
                }
                Intrinsics.checkExpressionValueIsNotNull(value, "value");
                arrayList.add(value);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bt.api.uti.BtmExtKt", "tli", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }

    public static final String getBtmABC0D0(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) listSplit$default.get(0));
        sb.append(".");
        sb.append((String) listSplit$default.get(1));
        sb.append(".c0.d0");
        return StringBuilderCache.release(sb);
    }

    public static final JSONObject toJSONObject(Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        try {
            Set<String> setKeySet = bundle.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet, "keySet()");
            for (String str : setKeySet) {
                jSONObject.put(str, bundle.get(str));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.api.uti.BtmExtKt", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public static final Map<String, Object> toMap(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String key = itKeys.next();
                Object value = jSONObject.get(key);
                if (value instanceof JSONArray) {
                    value = toList((JSONArray) value);
                } else if (value instanceof JSONObject) {
                    value = toMap((JSONObject) value);
                }
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                Intrinsics.checkExpressionValueIsNotNull(value, "value");
                map.put(key, value);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bt.api.uti.BtmExtKt", "tma", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return map;
    }

    public static final JSONObject putBtmId(JSONObject jSONObject, String str) throws JSONException {
        jSONObject.put("btm_id", str);
        return jSONObject;
    }

    public static final Object getFragment(ViewPager viewPager, int i) {
        PagerAdapter adapter;
        if (i < 0 || (adapter = viewPager.getAdapter()) == null) {
            return null;
        }
        return adapter.instantiateItem((ViewGroup) viewPager, i);
    }

    public static final Bundle putBtmId(Bundle bundle, String str) {
        bundle.putString("btm_id", str);
        return bundle;
    }

    public static final void putBufferBtm(Intent intent, BufferBtm bufferBtm) {
        if (!(bufferBtm instanceof Parcelable)) {
            bufferBtm = null;
        }
        intent.putExtra("buffer_btm", (Parcelable) bufferBtm);
    }

    public static final <K, V, T extends Map<K, V>> T putBtmId(T t2, String str) {
        if (str != null) {
            try {
                t2.put("btm_id", str);
                return t2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bt.api.uti.BtmExtKt", "putBtmId", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return t2;
    }

    public static final <T> T safeApply(T t2, Function1<? super T, Unit> function1) {
        try {
            function1.invoke(t2);
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.api.uti.BtmExtKt", "safeApply", "java/lang/Throwable", ProfileManager.VERSION);
            return t2;
        }
    }
}
