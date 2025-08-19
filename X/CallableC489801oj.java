package X;

import com.bytedance.keva.Keva;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy.C2UnRegisterConfigHelper;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01oj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class CallableC489801oj<V> implements Callable {
    public final /* synthetic */ JsonObject a;

    public CallableC489801oj(JsonObject jsonObject) {
        this.a = jsonObject;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ((Keva) C2UnRegisterConfigHelper.LIZ.getValue()).clear();
        Set<Map.Entry<String, JsonElement>> setEntrySet = this.a.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) key, '#', false, 2, (Object) null)) {
                ((Keva) C2UnRegisterConfigHelper.LIZ.getValue()).storeString((String) entry.getKey(), ((JsonElement) entry.getValue()).toString());
            }
        }
        return Unit.INSTANCE;
    }
}
