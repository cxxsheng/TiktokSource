package X;

import com.bytedance.news.common.settings.api.Storage;
import com.bytedance.news.common.settings.internal.GlobalConfig;
import com.bytedance.news.common.settings.internal.MetaInfo;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.154c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205019154c implements InterfaceC205021154e {
    public static final ConcurrentHashMap<String, C284530Aym> LIZIZ = new ConcurrentHashMap<>();
    public static C205019154c LIZJ;
    public final InterfaceC205021154e LIZ;

    public C205019154c(InterfaceC205021154e interfaceC205021154e) {
        this.LIZ = interfaceC205021154e;
    }

    @Override // X.InterfaceC205021154e
    public final Storage create(String str) {
        return LIZ(str, false);
    }

    public static C205019154c LIZIZ(InterfaceC205021154e interfaceC205021154e) {
        if (LIZJ == null) {
            synchronized (MetaInfo.class) {
                if (LIZJ == null) {
                    LIZJ = new C205019154c(interfaceC205021154e);
                }
            }
        }
        return LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC205021154e
    public final Storage LIZ(String str, boolean z) {
        ConcurrentHashMap<String, C284530Aym> concurrentHashMap = LIZIZ;
        C284530Aym c284530Aym = (C284530Aym) concurrentHashMap.get(str);
        if (c284530Aym != null) {
            return c284530Aym;
        }
        final Storage storageCreate = this.LIZ.create(str);
        Storage storage = new Storage(storageCreate) { // from class: X.0Aym
            public final Storage LIZ;
            public final C284540Ayn LIZIZ;

            @Override // com.bytedance.news.common.settings.api.Storage
            public final void apply() {
                this.LIZ.apply();
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final void clear() {
                this.LIZ.clear();
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final boolean contains(String str2) {
                return this.LIZ.contains(str2);
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final boolean getBoolean(String str2) {
                return getBoolean(str2, false);
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final float getFloat(String str2) {
                return getFloat(str2, 0.0f);
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final int getInt(String str2) {
                return getInt(str2, 0);
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final long getLong(String str2) {
                return getLong(str2, 0L);
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final String getString(String str2) {
                return getString(str2, "");
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final void remove(String str2) {
                this.LIZ.remove(str2);
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final Set<String> getStringSet(String str2) {
                return getStringSet(str2, new HashSet());
            }

            {
                this.LIZ = storageCreate;
                if (C284540Ayn.LIZIZ == null) {
                    synchronized (C284540Ayn.class) {
                        if (C284540Ayn.LIZIZ == null) {
                            C284540Ayn.LIZIZ = new C284540Ayn(GlobalConfig.getContext());
                        }
                    }
                }
                this.LIZIZ = C284540Ayn.LIZIZ;
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final boolean getBoolean(String str2, boolean z2) {
                boolean z3 = this.LIZ.getBoolean(str2, z2);
                C284540Ayn c284540Ayn = this.LIZIZ;
                synchronized (c284540Ayn) {
                    c284540Ayn.LIZ.putBoolean(str2, z3);
                    c284540Ayn.LIZ.apply();
                }
                return z3;
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final float getFloat(String str2, float f) {
                float f2 = this.LIZ.getFloat(str2, f);
                C284540Ayn c284540Ayn = this.LIZIZ;
                synchronized (c284540Ayn) {
                    c284540Ayn.LIZ.putFloat(str2, f2);
                    c284540Ayn.LIZ.apply();
                }
                return f2;
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final int getInt(String str2, int i) {
                int i2 = this.LIZ.getInt(str2, i);
                C284540Ayn c284540Ayn = this.LIZIZ;
                synchronized (c284540Ayn) {
                    c284540Ayn.LIZ.putInt(str2, i2);
                    c284540Ayn.LIZ.apply();
                }
                return i2;
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final long getLong(String str2, long j) {
                long j2 = this.LIZ.getLong(str2, j);
                C284540Ayn c284540Ayn = this.LIZIZ;
                synchronized (c284540Ayn) {
                    c284540Ayn.LIZ.putLong(str2, j2);
                    c284540Ayn.LIZ.apply();
                }
                return j2;
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final String getString(String str2, String str3) {
                String string = this.LIZ.getString(str2, str3);
                C284540Ayn c284540Ayn = this.LIZIZ;
                synchronized (c284540Ayn) {
                    c284540Ayn.LIZ.putString(str2, string);
                    c284540Ayn.LIZ.apply();
                }
                return string;
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final Set<String> getStringSet(String str2, Set<String> set) {
                Set<String> stringSet = this.LIZ.getStringSet(str2, set);
                C284540Ayn c284540Ayn = this.LIZIZ;
                synchronized (c284540Ayn) {
                    c284540Ayn.LIZ.putStringSet(str2, stringSet);
                    c284540Ayn.LIZ.apply();
                }
                return stringSet;
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final void putBoolean(String str2, boolean z2) {
                this.LIZ.putBoolean(str2, z2);
                C284540Ayn c284540Ayn = this.LIZIZ;
                synchronized (c284540Ayn) {
                    c284540Ayn.LIZ.putBoolean(str2, z2);
                    c284540Ayn.LIZ.apply();
                }
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final void putFloat(String str2, float f) {
                this.LIZ.putFloat(str2, f);
                C284540Ayn c284540Ayn = this.LIZIZ;
                synchronized (c284540Ayn) {
                    c284540Ayn.LIZ.putFloat(str2, f);
                    c284540Ayn.LIZ.apply();
                }
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final void putInt(String str2, int i) {
                this.LIZ.putInt(str2, i);
                C284540Ayn c284540Ayn = this.LIZIZ;
                synchronized (c284540Ayn) {
                    c284540Ayn.LIZ.putInt(str2, i);
                    c284540Ayn.LIZ.apply();
                }
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final void putLong(String str2, long j) {
                this.LIZ.putLong(str2, j);
                C284540Ayn c284540Ayn = this.LIZIZ;
                synchronized (c284540Ayn) {
                    c284540Ayn.LIZ.putLong(str2, j);
                    c284540Ayn.LIZ.apply();
                }
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final void putString(String str2, String str3) {
                this.LIZ.putString(str2, str3);
                C284540Ayn c284540Ayn = this.LIZIZ;
                synchronized (c284540Ayn) {
                    c284540Ayn.LIZ.putString(str2, str3);
                    c284540Ayn.LIZ.apply();
                }
            }

            @Override // com.bytedance.news.common.settings.api.Storage
            public final void putStringSet(String str2, Set<String> set) {
                this.LIZ.putStringSet(str2, set);
                C284540Ayn c284540Ayn = this.LIZIZ;
                synchronized (c284540Ayn) {
                    c284540Ayn.LIZ.putStringSet(str2, set);
                    c284540Ayn.LIZ.apply();
                }
            }
        };
        concurrentHashMap.put(str, storage);
        return storage;
    }
}
