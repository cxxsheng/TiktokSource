package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

@Deprecated(message = "use keva")
/* renamed from: X.0BI0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BI0 implements IPigeonKVCacheDepend {
    public final Context LIZ;
    public ConcurrentHashMap<String, Object> LIZIZ;
    public ExecutorService LIZJ;

    public C0BI0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend
    public final boolean getBoolean(String root, String key, boolean z) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(key, "key");
        Object objLIZ = LIZ(root, Boolean.TYPE, key, Boolean.valueOf(z));
        Intrinsics.checkNotNull(objLIZ);
        return ((Boolean) objLIZ).booleanValue();
    }

    @Override // com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend
    public final long getLong(String root, String key, long j) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(key, "key");
        Object objLIZ = LIZ(root, Long.TYPE, key, Long.valueOf(j));
        Intrinsics.checkNotNull(objLIZ);
        return ((Number) objLIZ).longValue();
    }

    @Override // com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend
    public final String getString(String root, String key, String str) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            str = "";
        }
        Object objLIZ = LIZ(root, String.class, key, str);
        Intrinsics.checkNotNull(objLIZ);
        return (String) objLIZ;
    }

    @Override // com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend
    public final void putBoolean(String root, String key, boolean z) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(key, "key");
        LIZIZ(root, Boolean.TYPE, key, Boolean.valueOf(z));
    }

    @Override // com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend
    public final void putLong(String root, String key, long j) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(key, "key");
        LIZIZ(root, Long.TYPE, key, Long.valueOf(j));
    }

    @Override // com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend
    public final void putString(String root, String key, String str) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            str = "";
        }
        LIZIZ(root, String.class, key, str);
    }

    public final void LIZJ(Object obj, String str, String str2) {
        if (!TextUtils.isEmpty(str2) && obj != null) {
            if (this.LIZIZ == null) {
                synchronized (C0BI0.class) {
                    this.LIZIZ = new ConcurrentHashMap<>(3);
                }
            }
            ConcurrentHashMap<String, Object> concurrentHashMap = this.LIZIZ;
            if (concurrentHashMap != null) {
                Intrinsics.checkNotNull(concurrentHashMap);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('#');
                sb.append(str2);
                concurrentHashMap.put(StringBuilderCache.release(sb), obj);
            }
        }
    }

    public final void LIZIZ(final String str, Class cls, String str2, Object obj) {
        LIZJ(obj, str, str2);
        final String[] strArr = {str2};
        final Object[] objArr = {obj};
        final Class[] clsArr = {cls};
        if (str != null) {
            Runnable runnable = new Runnable() { // from class: X.0BI1
                @Override // java.lang.Runnable
                public final void run() {
                    C0BI0 this$0 = this.a;
                    String str3 = str;
                    String[] strArr2 = strArr;
                    Object[] objArr2 = objArr;
                    Class[] clsArr2 = clsArr;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Context context = this$0.LIZ;
                    if (context != null) {
                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, str3, 0);
                        if (sharedPreferences != null) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            int length = strArr2.length;
                            boolean z = false;
                            for (int i = 0; i < length; i++) {
                                String str4 = strArr2[i];
                                Object obj2 = objArr2[i];
                                Class cls2 = clsArr2[i];
                                if (Intrinsics.areEqual(cls2, String.class)) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                    editorEdit.putString(str4, (String) obj2);
                                } else if (Intrinsics.areEqual(cls2, Integer.TYPE)) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                                    editorEdit.putInt(str4, ((Integer) obj2).intValue());
                                } else if (Intrinsics.areEqual(cls2, Float.TYPE)) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
                                    editorEdit.putFloat(str4, ((Float) obj2).floatValue());
                                } else if (Intrinsics.areEqual(cls2, Long.TYPE)) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Long");
                                    editorEdit.putLong(str4, ((Long) obj2).longValue());
                                } else if (Intrinsics.areEqual(cls2, Boolean.TYPE)) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    editorEdit.putBoolean(str4, ((Boolean) obj2).booleanValue());
                                } else if (Intrinsics.areEqual(cls2, Set.class)) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<kotlin.String?>");
                                    editorEdit.putStringSet(str4, TypeIntrinsics.asMutableSet(obj2));
                                }
                                z = true;
                            }
                            if (z) {
                                editorEdit.apply();
                            }
                        }
                    }
                }
            };
            if (this.LIZJ == null) {
                synchronized (C0BI0.class) {
                    this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                }
            }
            ExecutorService executorService = this.LIZJ;
            Intrinsics.checkNotNull(executorService);
            executorService.submit(runnable);
        }
    }

    public final Object LIZ(String str, Class cls, String str2, Object obj) {
        SharedPreferences sharedPreferences;
        ConcurrentHashMap<String, Object> concurrentHashMap = this.LIZIZ;
        Object stringSet = null;
        if (concurrentHashMap != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('#');
            sb.append(str2);
            Object obj2 = concurrentHashMap.get(StringBuilderCache.release(sb));
            if (obj2 != null) {
                return obj2;
            }
        }
        Context context = this.LIZ;
        if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, str, 0)) != null) {
            if (Intrinsics.areEqual(cls, String.class)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                stringSet = sharedPreferences.getString(str2, (String) obj);
            } else if (Intrinsics.areEqual(cls, Integer.TYPE)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                stringSet = Integer.valueOf(sharedPreferences.getInt(str2, ((Integer) obj).intValue()));
            } else if (Intrinsics.areEqual(cls, Float.TYPE)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                stringSet = Float.valueOf(sharedPreferences.getFloat(str2, ((Float) obj).floatValue()));
            } else if (Intrinsics.areEqual(cls, Long.TYPE)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                stringSet = Long.valueOf(sharedPreferences.getLong(str2, ((Long) obj).longValue()));
            } else if (Intrinsics.areEqual(cls, Boolean.TYPE)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                stringSet = Boolean.valueOf(sharedPreferences.getBoolean(str2, ((Boolean) obj).booleanValue()));
            } else if (Intrinsics.areEqual(cls, Set.class)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.MutableSet<kotlin.String>");
                stringSet = sharedPreferences.getStringSet(str2, TypeIntrinsics.asMutableSet(obj));
            }
        }
        LIZJ(stringSet, str, str2);
        return stringSet;
    }
}
