package com.bytedance.android.ecom.arch.slice.action;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.actions.schema.SchemaParams;
import com.bytedance.android.ecom.arch.slice.action.actions.toast.ToastParams;
import com.bytedance.android.ecom.arch.slice.action.actions.tracker.LogData;
import java.util.Map;

/* loaded from: classes53.dex */
public interface ISlcActionAbilityProvider {
    void logEvent(LogData logData, Map<String, ? extends Object> map, View view);

    void openSchema(Activity activity, SchemaParams schemaParams);

    void reportAction(IAction iAction, ActionUIContext actionUIContext, Map<String, String> map, int i);

    void toast(Context context, ToastParams toastParams);
}
