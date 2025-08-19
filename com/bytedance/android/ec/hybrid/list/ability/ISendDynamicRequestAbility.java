package com.bytedance.android.ec.hybrid.list.ability;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public interface ISendDynamicRequestAbility extends IAbility {
    void sendDynamicRequest(String str, Map<String, ? extends Object> map, Map<String, String> map2, Function1<? super Map<String, ? extends Object>, Unit> function1);
}
