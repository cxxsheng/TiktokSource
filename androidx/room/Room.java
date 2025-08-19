package androidx.room;

import android.content.Context;
import androidx.room.RoomDatabase;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class Room {
    public static <T extends RoomDatabase> RoomDatabase.Builder<T> inMemoryDatabaseBuilder(Context context, Class<T> cls) {
        return new RoomDatabase.Builder<>(context, cls, null);
    }

    public static <T, C> T getGeneratedImplementation(Class<C> cls, String str) {
        String strRelease;
        String name = cls.getPackage().getName();
        String canonicalName = cls.getCanonicalName();
        if (!name.isEmpty()) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(canonicalName.replace('.', '_'));
        sb.append(str);
        String strRelease2 = StringBuilderCache.release(sb);
        try {
            if (name.isEmpty()) {
                strRelease = strRelease2;
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(name);
                sb2.append(".");
                sb2.append(strRelease2);
                strRelease = StringBuilderCache.release(sb2);
            }
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strRelease, true, cls.getClassLoader()).newInstance();
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cannot find implementation for ");
            sb3.append(cls.getCanonicalName());
            sb3.append(". ");
            sb3.append(strRelease2);
            sb3.append(" does not exist");
            throw new RuntimeException(StringBuilderCache.release(sb3));
        } catch (IllegalAccessException unused2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Cannot access the constructor");
            sb4.append(cls.getCanonicalName());
            throw new RuntimeException(StringBuilderCache.release(sb4));
        } catch (InstantiationException unused3) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Failed to create an instance of ");
            sb5.append(cls.getCanonicalName());
            throw new RuntimeException(StringBuilderCache.release(sb5));
        }
    }

    public static <T extends RoomDatabase> RoomDatabase.Builder<T> databaseBuilder(Context context, Class<T> cls, String str) {
        if (str != null && str.trim().length() != 0) {
            return new RoomDatabase.Builder<>(context, cls, str);
        }
        throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
    }
}
