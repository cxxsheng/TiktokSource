package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.livedata.LiveDataLocal;

/* renamed from: X.1523, reason: invalid class name */
/* loaded from: classes37.dex */
public abstract class AnonymousClass1523 extends LiveDataLocal<String> {
    @Override // com.bytedance.ug.sdk.luckydog.api.util.livedata.LiveDataLocal
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void postValue(String str) {
        super.postValue(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger request from ");
        sb.append(str);
        LuckyDogLogger.i("ITrigger", StringBuilderCache.release(sb));
    }
}
