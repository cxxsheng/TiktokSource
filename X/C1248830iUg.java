package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.timon_monitor_api.pipeline.UIActionData;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248830iUg {
    public static InterfaceC1248840iUh LIZ;

    public static Activity LIZIZ(ContextWrapper contextWrapper) {
        Context baseContext = contextWrapper.getBaseContext();
        if (baseContext instanceof Activity) {
            Context baseContext2 = contextWrapper.getBaseContext();
            if (baseContext2 != null) {
                return (Activity) baseContext2;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
        if (baseContext instanceof ContextWrapper) {
            Context baseContext3 = contextWrapper.getBaseContext();
            if (baseContext3 != null) {
                return LIZIZ((ContextWrapper) baseContext3);
            }
            throw new TypeCastException("null cannot be cast to non-null type android.content.ContextWrapper");
        }
        return null;
    }

    public static UIActionData LIZ(Activity activity, String str, Map map) {
        String string;
        String string2;
        String string3;
        String string4;
        String strLIZIZ;
        String strLIZ;
        map.put("page_name_source", activity.getClass().getName());
        InterfaceC1248840iUh interfaceC1248840iUh = LIZ;
        if (interfaceC1248840iUh != null && (strLIZ = interfaceC1248840iUh.LIZ(activity)) != null) {
            map.put("url", strLIZ);
        }
        InterfaceC1248840iUh interfaceC1248840iUh2 = LIZ;
        if (interfaceC1248840iUh2 != null && (strLIZIZ = interfaceC1248840iUh2.LIZIZ(activity)) != null) {
            map.put("page_type", strLIZIZ);
        }
        Intent intent = activity.getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent, "activity.intent");
        Bundle extras = intent.getExtras();
        if (extras != null && (string4 = extras.getString("ui_action_last_page_name_source")) != null) {
            map.put("last_page_name_source", string4);
        }
        Intent intent2 = activity.getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent2, "activity.intent");
        Bundle extras2 = intent2.getExtras();
        if (extras2 != null && (string3 = extras2.getString("ui_action_last_sub_page_name_source")) != null) {
            map.put("last_sub_page_name_source", string3);
        }
        Intent intent3 = activity.getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent3, "activity.intent");
        Bundle extras3 = intent3.getExtras();
        if (extras3 != null && (string2 = extras3.getString("ui_action_last_page_name_type")) != null) {
            map.put("last_page_name_type", string2);
        }
        Intent intent4 = activity.getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent4, "activity.intent");
        Bundle extras4 = intent4.getExtras();
        if (extras4 != null && (string = extras4.getString("ui_action_last_page_name_url")) != null) {
            map.put("last_page_name_url", string);
        }
        return new UIActionData(str, System.currentTimeMillis(), map);
    }
}
