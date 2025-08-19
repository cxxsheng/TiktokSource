package com.bytedance.android.ecom.arch.slice.action;

import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public final class ActionTypes {
    public static final ActionTypes INSTANCE = new ActionTypes();
    public static final HashMap<String, Function0<IActionHandler<SlcCommonAction>>> LIZ = new HashMap<>();

    public final void registerCustomAction(final String str, Function0<? extends IActionHandler<SlcCommonAction>> function0) {
        HashMap<String, Function0<IActionHandler<SlcCommonAction>>> map = LIZ;
        if (map.containsKey(str)) {
            SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.action.ActionTypes.registerCustomAction.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("element type:");
                    sb.append(str);
                    sb.append(" 已经注册过了:");
                    sb.append(ActionTypes.LIZ.get(str));
                    return StringBuilderCache.release(sb);
                }
            });
        } else {
            map.put(str, function0);
        }
    }
}
