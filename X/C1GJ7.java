package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GJ7, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GJ7 {
    public static final InterfaceC1416960mrr LIZ(final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (new SSettingKey<Boolean>() { // from class: X.0Om8
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            final Context contextLJI = C1621630sBy.LJI();
            Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
            return new InterfaceC1416960mrr(contextLJI, key) { // from class: X.0BM9
                public final SharedPreferences LIZ;

                @Override // X.InterfaceC1416960mrr
                public final List<String> LIZ(String key2) {
                    Set<String> stringSet;
                    Intrinsics.checkNotNullParameter(key2, "key");
                    if (!this.LIZ.contains(key2) || (stringSet = this.LIZ.getStringSet(key2, SetsKt__SetsKt.emptySet())) == null) {
                        return null;
                    }
                    return CollectionsKt___CollectionsKt.toMutableList((Collection) stringSet);
                }

                @Override // X.InterfaceC1416960mrr
                public final String getString(String key2) {
                    Intrinsics.checkNotNullParameter(key2, "key");
                    if (this.LIZ.contains(key2)) {
                        return this.LIZ.getString(key2, "");
                    }
                    return null;
                }

                @Override // X.InterfaceC1416960mrr
                public final void remove(String key2) {
                    Intrinsics.checkNotNullParameter(key2, "key");
                    this.LIZ.edit().remove(key2).apply();
                }

                {
                    Intrinsics.checkNotNullParameter(contextLJI, "context");
                    Intrinsics.checkNotNullParameter(key, "key");
                    this.LIZ = KevaSpAopHook.getSharedPreferences(contextLJI, key, 0);
                }

                @Override // X.InterfaceC1416960mrr
                public final void LIZIZ(String key2, Collection<String> value) {
                    Intrinsics.checkNotNullParameter(key2, "key");
                    Intrinsics.checkNotNullParameter(value, "value");
                    this.LIZ.edit().putStringSet(key2, CollectionsKt___CollectionsKt.toSet(value)).apply();
                }

                @Override // X.InterfaceC1416960mrr
                public final void putString(String key2, String value) {
                    Intrinsics.checkNotNullParameter(key2, "key");
                    Intrinsics.checkNotNullParameter(value, "value");
                    this.LIZ.edit().putString(key2, value).apply();
                }
            };
        }
        if (C1GJB.LIZIZ) {
            C1GJA c1gja = C1GJB.LIZ;
            C2334231GIo c2334231GIo = c1gja.LIZ.get(key);
            if (c2334231GIo != null) {
                if (c2334231GIo.LIZ) {
                    c2334231GIo.LIZIZ.release();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1gja.LIZIZ);
                    sb.append(File.separator);
                    sb.append(new String(Base64.encode(key.getBytes(), 2)));
                    c2334231GIo = new C2334231GIo(StringBuilderCache.release(sb), c1gja.LIZJ);
                    c1gja.LIZ.put(key, c2334231GIo);
                }
            } else {
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c1gja.LIZIZ);
                    sb2.append(File.separator);
                    sb2.append(new String(Base64.encode(key.getBytes(), 2)));
                    c2334231GIo = new C2334231GIo(StringBuilderCache.release(sb2), c1gja.LIZJ);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.t.superkv.SuperKV$CachedProvider", "g", "java/io/IOException", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Failed to create DataStore: ");
                    sb3.append(key);
                    C2334241GIp.LJ(new IllegalStateException(StringBuilderCache.release(sb3), e));
                    if (c2334231GIo == null) {
                        return new C2334231GIo();
                    }
                }
                c1gja.LIZ.put(key, c2334231GIo);
            }
            return c2334231GIo;
        }
        throw new IllegalStateException("SuperKV must be initialized before using.");
    }
}
