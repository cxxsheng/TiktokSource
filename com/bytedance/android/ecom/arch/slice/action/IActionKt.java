package com.bytedance.android.ecom.arch.slice.action;

import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import java.util.List;
import java.util.Map;

/* loaded from: classes53.dex */
public final class IActionKt {
    public static final IAction asSlcAction(Object obj) {
        if (obj instanceof IAction) {
            return (IAction) obj;
        }
        if (obj instanceof Map) {
            return SlcCommonAction.Companion.fromMap((Map) obj);
        }
        if (!(obj instanceof List)) {
            return null;
        }
        SlcCommonAction.Companion.getClass();
        return SlcCommonAction.Companion.LIZ((List) obj);
    }
}
