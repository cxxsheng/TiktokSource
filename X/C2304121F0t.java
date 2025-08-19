package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import com.ss.android.ugc.aweme.lazydata.LazyDataManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304121F0t {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Object parent, String name) {
        LazyDataBase lazyDataBase;
        String lazyDataKey;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(name, "name");
        if ((parent instanceof LazyDataBase) && (lazyDataKey = (lazyDataBase = (LazyDataBase) parent).getLazyDataKey()) != null && lazyDataKey.length() != 0) {
            Boolean bool = lazyDataBase.getLazyDataInitializedMarkMap().get(name);
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                lazyDataBase.getLazyDataInitializedMarkMap().put(name, bool2);
            }
        }
    }

    public static void LIZLLL(String rootKey, String str, LazyDataBase obj, String name) {
        Intrinsics.checkNotNullParameter(rootKey, "rootKey");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(name, "name");
        if (str != null && str.length() != 0 && obj.getLazyDataKey().length() == 0) {
            obj.setLazyDataInitializedMarkMap(new ConcurrentHashMap<>());
            obj.setLazyDataRootKey(rootKey);
            if (name.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('-');
                sb.append(name);
                str = StringBuilderCache.release(sb);
            }
            obj.setLazyDataKey(str);
        }
    }

    public static Object LIZIZ(Class cls, String name, Object parent, Object obj) {
        LazyDataBase lazyDataBase;
        String lazyDataKey;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(name, "name");
        if ((parent instanceof LazyDataBase) && (lazyDataKey = (lazyDataBase = (LazyDataBase) parent).getLazyDataKey()) != null && lazyDataKey.length() != 0) {
            Boolean bool = lazyDataBase.getLazyDataInitializedMarkMap().get(name);
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(lazyDataBase.getLazyDataKey());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb.append(name);
                String strRelease = StringBuilderCache.release(sb);
                ConcurrentHashMap<String, Pair<Keva, Keva>> concurrentHashMap = LazyDataManager.LIZ;
                Keva kevaLIZJ = LazyDataManager.LIZJ(lazyDataBase.getLazyDataRootKey());
                if (cls != null || (obj != null && (cls = obj.getClass()) != null)) {
                    if (!Intrinsics.areEqual(cls, Integer.class) && !Intrinsics.areEqual(cls, Integer.TYPE)) {
                        if (!Intrinsics.areEqual(cls, Float.class) && !Intrinsics.areEqual(cls, Float.TYPE)) {
                            if (!Intrinsics.areEqual(cls, Boolean.class) && !Intrinsics.areEqual(cls, Boolean.TYPE)) {
                                if (!Intrinsics.areEqual(cls, Double.class) && !Intrinsics.areEqual(cls, Double.TYPE)) {
                                    if (!Intrinsics.areEqual(cls, Long.class) && !Intrinsics.areEqual(cls, Long.TYPE)) {
                                        if (Intrinsics.areEqual(cls, String.class)) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(strRelease);
                                            sb2.append("-string");
                                            String strRelease2 = StringBuilderCache.release(sb2);
                                            if (!(obj instanceof String)) {
                                                obj = null;
                                            }
                                            obj = kevaLIZJ.getString(strRelease2, (String) obj);
                                        }
                                    } else {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(strRelease);
                                        sb3.append("-long");
                                        if (kevaLIZJ.contains(StringBuilderCache.release(sb3))) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append(strRelease);
                                            sb4.append("-long");
                                            obj = Long.valueOf(kevaLIZJ.getLong(StringBuilderCache.release(sb4), 0L));
                                        }
                                    }
                                } else {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(strRelease);
                                    sb5.append("-double");
                                    if (kevaLIZJ.contains(StringBuilderCache.release(sb5))) {
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append(strRelease);
                                        sb6.append("-double");
                                        obj = Double.valueOf(kevaLIZJ.getDouble(StringBuilderCache.release(sb6), 0.0d));
                                    }
                                }
                            } else {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(strRelease);
                                sb7.append("-boolean");
                                if (kevaLIZJ.contains(StringBuilderCache.release(sb7))) {
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append(strRelease);
                                    sb8.append("-boolean");
                                    obj = Boolean.valueOf(kevaLIZJ.getBoolean(StringBuilderCache.release(sb8), false));
                                }
                            }
                        } else {
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append(strRelease);
                            sb9.append("-float");
                            if (kevaLIZJ.contains(StringBuilderCache.release(sb9))) {
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append(strRelease);
                                sb10.append("-float");
                                obj = Float.valueOf(kevaLIZJ.getFloat(StringBuilderCache.release(sb10), 0.0f));
                            }
                        }
                    } else {
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append(strRelease);
                        sb11.append("-int");
                        if (kevaLIZJ.contains(StringBuilderCache.release(sb11))) {
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append(strRelease);
                            sb12.append("-int");
                            obj = Integer.valueOf(kevaLIZJ.getInt(StringBuilderCache.release(sb12), 0));
                        }
                    }
                    lazyDataBase.getLazyDataInitializedMarkMap().put(name, bool2);
                }
            }
        }
        return obj;
    }

    public static ArrayList LIZ(Object parent, List list, Class elementClazz, String name) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(elementClazz, "elementClazz");
        Intrinsics.checkNotNullParameter(name, "name");
        if (parent instanceof LazyDataBase) {
            LazyDataBase lazyDataBase = (LazyDataBase) parent;
            String lazyDataKey = lazyDataBase.getLazyDataKey();
            int i = 0;
            if (lazyDataKey != null && lazyDataKey.length() != 0) {
                Boolean bool = lazyDataBase.getLazyDataInitializedMarkMap().get(name);
                Boolean bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(bool, bool2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(lazyDataBase.getLazyDataKey());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb.append(name);
                    String strRelease = StringBuilderCache.release(sb);
                    ConcurrentHashMap<String, Pair<Keva, Keva>> concurrentHashMap = LazyDataManager.LIZ;
                    Keva kevaLIZJ = LazyDataManager.LIZJ(lazyDataBase.getLazyDataRootKey());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("-size");
                    int i2 = kevaLIZJ.getInt(StringBuilderCache.release(sb2), -1);
                    if (i2 < 0) {
                        lazyDataBase.getLazyDataInitializedMarkMap().put(name, bool2);
                        if (list == null) {
                            return null;
                        }
                        if (list instanceof ArrayList) {
                            return (ArrayList) list;
                        }
                        ArrayList arrayList = new ArrayList();
                        CollectionsKt.toCollection(list, arrayList);
                        return arrayList;
                    }
                    if (i2 == 0) {
                        lazyDataBase.getLazyDataInitializedMarkMap().put(name, bool2);
                        return new ArrayList();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (!Intrinsics.areEqual(elementClazz, Integer.class) && !Intrinsics.areEqual(elementClazz, Integer.TYPE)) {
                        if (!Intrinsics.areEqual(elementClazz, Float.class) && !Intrinsics.areEqual(elementClazz, Float.TYPE)) {
                            if (!Intrinsics.areEqual(elementClazz, Boolean.class) && !Intrinsics.areEqual(elementClazz, Boolean.TYPE)) {
                                if (!Intrinsics.areEqual(elementClazz, Double.class) && !Intrinsics.areEqual(elementClazz, Double.TYPE)) {
                                    if (!Intrinsics.areEqual(elementClazz, Long.class) && !Intrinsics.areEqual(elementClazz, Long.TYPE)) {
                                        if (!Intrinsics.areEqual(elementClazz, String.class)) {
                                            if (!Intrinsics.areEqual(elementClazz, Collection.class) && !Intrinsics.areEqual(elementClazz, Map.class) && !Intrinsics.areEqual(elementClazz, Object[].class)) {
                                                do {
                                                    Object objNewInstance = elementClazz.newInstance();
                                                    if (objNewInstance instanceof LazyDataBase) {
                                                        LIZLLL(lazyDataBase.getLazyDataRootKey(), strRelease, (LazyDataBase) objNewInstance, String.valueOf(i));
                                                    }
                                                    arrayList2.add(objNewInstance);
                                                    i++;
                                                } while (i < i2);
                                            }
                                        } else {
                                            do {
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append(strRelease);
                                                sb3.append('-');
                                                sb3.append(i);
                                                sb3.append("-string");
                                                arrayList2.add(kevaLIZJ.getString(StringBuilderCache.release(sb3), ""));
                                                i++;
                                            } while (i < i2);
                                        }
                                    } else {
                                        do {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append(strRelease);
                                            sb4.append('-');
                                            sb4.append(i);
                                            sb4.append("-long");
                                            arrayList2.add(Long.valueOf(kevaLIZJ.getLong(StringBuilderCache.release(sb4), 0L)));
                                            i++;
                                        } while (i < i2);
                                    }
                                } else {
                                    do {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append(strRelease);
                                        sb5.append('-');
                                        sb5.append(i);
                                        sb5.append("-double");
                                        arrayList2.add(Double.valueOf(kevaLIZJ.getDouble(StringBuilderCache.release(sb5), 0.0d)));
                                        i++;
                                    } while (i < i2);
                                }
                            } else {
                                int i3 = 0;
                                do {
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append(strRelease);
                                    sb6.append('-');
                                    sb6.append(i3);
                                    sb6.append("-boolean");
                                    arrayList2.add(Boolean.valueOf(kevaLIZJ.getBoolean(StringBuilderCache.release(sb6), false)));
                                    i3++;
                                } while (i3 < i2);
                            }
                        } else {
                            do {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(strRelease);
                                sb7.append('-');
                                sb7.append(i);
                                sb7.append("-float");
                                arrayList2.add(Float.valueOf(kevaLIZJ.getFloat(StringBuilderCache.release(sb7), 0.0f)));
                                i++;
                            } while (i < i2);
                        }
                    } else {
                        int i4 = 0;
                        do {
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append(strRelease);
                            sb8.append('-');
                            sb8.append(i4);
                            sb8.append("-int");
                            arrayList2.add(Integer.valueOf(kevaLIZJ.getInt(StringBuilderCache.release(sb8), 0)));
                            i4++;
                        } while (i4 < i2);
                    }
                    lazyDataBase.getLazyDataInitializedMarkMap().put(name, Boolean.TRUE);
                    return arrayList2;
                }
            }
        }
        if (list == null) {
            return null;
        }
        if (list instanceof ArrayList) {
            return (ArrayList) list;
        }
        ArrayList arrayList3 = new ArrayList();
        CollectionsKt.toCollection(list, arrayList3);
        return arrayList3;
    }
}
