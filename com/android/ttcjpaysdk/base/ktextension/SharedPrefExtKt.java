package com.android.ttcjpaysdk.base.ktextension;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS132S1100000_6;
import kotlin.jvm.internal.ALambdaS20S2000000_6;
import kotlin.jvm.internal.ALambdaS57S1000000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class SharedPrefExtKt {
    public static final void clear(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        edit(sharedPreferences, AFLambdaS358S0000000_6.get$arr$(0));
    }

    public static final void clear(SharedPreferences sharedPreferences, String key) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        edit(sharedPreferences, new ALambdaS57S1000000_6(key, 0));
    }

    public static final void edit(SharedPreferences sharedPreferences, Function1<? super SharedPreferences.Editor, Unit> action) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Intrinsics.checkNotNull(editorEdit);
        action.invoke(editorEdit);
        editorEdit.apply();
    }

    public static final SharedPreferences getSharePref(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, name, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public static final Map<String, String> getMap(SharedPreferences sharedPreferences, String key) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String string = sharedPreferences.getString(key, "");
        LinkedHashMap linkedHashMap = null;
        if (string != null) {
            if (string.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                string = null;
            }
            if (string != null) {
                JSONObject jSONObject = new JSONObject(string);
                linkedHashMap = new LinkedHashMap();
                try {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj = jSONObject.get(next);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                        linkedHashMap.put(next, (String) obj);
                    }
                } catch (Exception unused) {
                }
            }
        }
        return linkedHashMap;
    }

    public static final void LIZ(SharedPreferences sharedPreferences, String key, Set<String> value) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        edit(sharedPreferences, new ALambdaS132S1100000_6(key, (String) value, (Set<String>) 1));
    }

    public static final void putBoolean(SharedPreferences sharedPreferences, final String key, final boolean z) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        edit(sharedPreferences, new Function1<SharedPreferences.Editor, Unit>() { // from class: com.android.ttcjpaysdk.base.ktextension.SharedPrefExtKt.putBoolean.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SharedPreferences.Editor editor) {
                SharedPreferences.Editor edit = editor;
                Intrinsics.checkNotNullParameter(edit, "$this$edit");
                edit.putBoolean(key, z);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void putMap(SharedPreferences sharedPreferences, String key, Map<String, String> value) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        edit(sharedPreferences, new ALambdaS132S1100000_6(key, (String) value, (Map<String, String>) 0));
    }

    public static final void putString(SharedPreferences sharedPreferences, String key, String value) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        edit(sharedPreferences, new ALambdaS20S2000000_6(key, value, 0));
    }
}
