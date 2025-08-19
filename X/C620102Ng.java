package X;

import androidx.collection.RenamedLruCache;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C620102Ng<T> extends RenamedLruCache<T, AbstractC347600DdD> {
    public final String LIZ;
    public final Set<T> LIZIZ;

    public final Set<T> LIZ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(snapshot().keySet());
        linkedHashSet.addAll(this.LIZIZ);
        return linkedHashSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C620102Ng(String prefix) {
        super(10);
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        this.LIZ = prefix;
        this.LIZIZ = new LinkedHashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0DdD, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0DdD, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // androidx.collection.RenamedLruCache
    public final AbstractC347600DdD create(Object key) {
        ?? r2;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Gson gson = GsonHelper.get();
            ECSPService eCSPService = ECSPService.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append('_');
            sb.append(key);
            AbstractC347600DdD abstractC347600DdD = (AbstractC347600DdD) gson.fromJson(eCSPService.getString(StringBuilderCache.release(sb), "{}"), AbstractC347600DdD.class);
            Result.m1866constructorimpl(abstractC347600DdD);
            r2 = abstractC347600DdD;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.at.use87", "c", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            r2 = objCreateFailure;
        }
        ?? Create = super.create(key);
        if (Result.m1872isFailureimpl(r2)) {
            return Create;
        }
        return r2;
    }

    @Override // androidx.collection.RenamedLruCache
    public final int sizeOf(Object key, AbstractC347600DdD value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return super.sizeOf(key, value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.collection.RenamedLruCache
    public final void entryRemoved(boolean z, Object key, AbstractC347600DdD oldValue, AbstractC347600DdD abstractC347600DdD) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        super.entryRemoved(z, key, oldValue, abstractC347600DdD);
        if (z) {
            LIZ().add(key);
            ECSPService eCSPService = ECSPService.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append('_');
            sb.append(key);
            String strRelease = StringBuilderCache.release(sb);
            String json = GsonProtectorUtils.toJson(GsonHelper.get(), oldValue);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            eCSPService.putString(strRelease, json);
        }
    }
}
