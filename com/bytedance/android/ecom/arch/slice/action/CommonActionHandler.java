package com.bytedance.android.ecom.arch.slice.action;

import com.bytedance.android.ecom.arch.slice.action.actions.toast.ToastParams;
import com.bytedance.android.ecom.arch.slice.action.actions.tracker.LogData;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class CommonActionHandler<ActionParams> implements IActionHandler<SlcCommonAction> {
    public abstract CheckParamResult<ActionParams> checkParam(SlcCommonAction slcCommonAction, Map<String, ? extends Object> map, ActionUIContext actionUIContext);

    public abstract void onHandle(ActionContext actionContext, SlcCommonAction slcCommonAction, ActionParams actionparams, ActionUIContext actionUIContext);

    public final Map<String, String> generateActionParams(SlcCommonAction slcCommonAction, ExecuteContext executeContext) {
        Object obj;
        Map<String, Object> preResult;
        Map<String, Object> preResult2;
        HashMap map = new HashMap();
        String string = null;
        if (executeContext != null && (preResult2 = executeContext.getPreResult()) != null) {
            obj = preResult2.get("action_chain_path");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, obj);
        if (executeContext != null && (preResult = executeContext.getPreResult()) != null) {
            string = ExtensionsKt.getString(preResult, "action_monitor_id", null);
        }
        map.put("action_monitor_id", string);
        map.put("action_type", slcCommonAction.getType());
        return map;
    }

    private final void reportError(ActionContext actionContext, String str, SlcCommonAction slcCommonAction) {
        if (SlcDebug.isDebug()) {
            if (str != null) {
                actionContext.LJI.toast(actionContext.getActivity(), new ToastParams(str, true));
            }
        } else {
            HashMap map = new HashMap();
            if (str != null) {
                map.put("ec_action_type", slcCommonAction.getType());
                map.put("ec_action_error_msg", str);
            }
            actionContext.LJI.logEvent(new LogData("ec_action_error", null, null, null, true, map, null, null), null, null);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.IActionHandler
    public final void handle(ActionContext actionContext, SlcCommonAction slcCommonAction, ActionUIContext actionUIContext, ExecuteContext executeContext) {
        actionContext.LJI.reportAction(slcCommonAction, actionUIContext, generateActionParams(slcCommonAction, executeContext), 0);
        if (Intrinsics.areEqual(slcCommonAction.getType(), "None")) {
            return;
        }
        CheckParamResult<ActionParams> checkParamResultCheckParam = checkParam(slcCommonAction, slcCommonAction.getParams(), actionUIContext);
        String str = checkParamResultCheckParam.LIZIZ;
        if (str != null && str.length() != 0) {
            reportActionError$default(this, checkParamResultCheckParam.LIZIZ, actionContext, slcCommonAction, actionUIContext, executeContext, null, null, 96, null);
        }
        if (!checkParamResultCheckParam.LIZ) {
            reportError(actionContext, checkParamResultCheckParam.LIZIZ, slcCommonAction);
        } else {
            onHandle(actionContext, slcCommonAction, checkParamResultCheckParam.LIZJ, actionUIContext, executeContext);
        }
    }

    public void onHandle(ActionContext actionContext, SlcCommonAction slcCommonAction, ActionParams actionparams, ActionUIContext actionUIContext, ExecuteContext executeContext) {
        onHandle(actionContext, slcCommonAction, actionparams, actionUIContext);
    }

    public final void reportActionError(String str, ActionContext actionContext, SlcCommonAction slcCommonAction, ActionUIContext actionUIContext, ExecuteContext executeContext, String str2, Map<String, String> map) {
        Map<String, String> mapGenerateActionParams = generateActionParams(slcCommonAction, executeContext);
        mapGenerateActionParams.put("message", str);
        mapGenerateActionParams.put("code", str2);
        if (map != null) {
            mapGenerateActionParams.putAll(map);
        }
        actionContext.LJI.reportAction(slcCommonAction, actionUIContext, mapGenerateActionParams, 1);
    }

    public static /* synthetic */ void reportActionError$default(CommonActionHandler commonActionHandler, String str, ActionContext actionContext, SlcCommonAction slcCommonAction, ActionUIContext actionUIContext, ExecuteContext executeContext, String str2, Map map, int i, Object obj) {
        ExecuteContext executeContext2 = executeContext;
        String str3 = str2;
        ActionUIContext actionUIContext2 = actionUIContext;
        if (obj == null) {
            Map map2 = null;
            if ((i & 8) != 0) {
                actionUIContext2 = null;
            }
            if ((i & 16) != 0) {
                executeContext2 = null;
            }
            if ((i & 32) != 0) {
                str3 = "1001";
            }
            if ((i & 64) == 0) {
                map2 = map;
            }
            commonActionHandler.reportActionError(str, actionContext, slcCommonAction, actionUIContext2, executeContext2, str3, map2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportActionError");
    }
}
