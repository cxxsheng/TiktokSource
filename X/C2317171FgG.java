package X;

import bytekn.foundation.io.file.FileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317171FgG {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJIIIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) str);
        FileManager.LIZ.getClass();
        sb.append(FileManager.LJFF);
        sb.append("effect_version");
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) str);
        FileManager.LIZ.getClass();
        sb.append(FileManager.LJFF);
        sb.append("category_version");
        sb.append((Object) str2);
        return StringBuilderCache.release(sb);
    }

    public static String LJIIJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effectchannel");
        sb.append((Object) str2);
        sb.append((Object) str);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(String str, String panel, List categoryIds) {
        ArrayList arrayList;
        String string;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(categoryIds, "categoryIds");
        if (C1767106pG.LIZ(categoryIds)) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Intrinsics.checkNotNull(categoryIds);
            for (Object obj : categoryIds) {
                if (obj == null || (string = obj.toString()) == null) {
                    string = "";
                }
                arrayList.add(string);
            }
        }
        String strStringPlus = Intrinsics.stringPlus(panel, arrayList);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strStringPlus);
        FileManager.LIZ.getClass();
        sb.append(FileManager.LJFF);
        sb.append("effectchannel");
        sb.append((Object) str);
        return StringBuilderCache.release(sb);
    }

    public static String LJ(Integer num, Integer num2, String channel, String panel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(panel, "panel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effectchannelinfosticker");
        sb.append(panel);
        sb.append(channel);
        String strRelease = StringBuilderCache.release(sb);
        if (num != null) {
            strRelease = Intrinsics.stringPlus(strRelease, Integer.valueOf(num.intValue()));
        }
        if (num2 != null) {
            return Intrinsics.stringPlus(strRelease, Integer.valueOf(num2.intValue()));
        }
        return strRelease;
    }

    public static String LIZ(int i, int i2, int i3, String panel, String str) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(panel);
        FileManager.LIZ.getClass();
        sb.append(FileManager.LJFF);
        sb.append("effectchannel");
        sb.append((Object) str);
        sb.append(i);
        sb.append('_');
        sb.append(i2);
        sb.append('_');
        sb.append(i3);
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(int i, int i2, int i3, String panel, String str) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(panel);
        FileManager.LIZ.getClass();
        sb.append(FileManager.LJFF);
        sb.append("effectchannel");
        sb.append((Object) str);
        sb.append(i);
        sb.append('_');
        sb.append(i2);
        sb.append('_');
        sb.append(i3);
        sb.append("paging");
        return StringBuilderCache.release(sb);
    }

    public static String LJFF(int i, int i2, String str, String panel, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(panel);
            sb.append((Object) str2);
            sb.append(i);
            sb.append(i2);
            panel = StringBuilderCache.release(sb);
        }
        String strStringPlus = Intrinsics.stringPlus(panel, "checked");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strStringPlus);
        FileManager.LIZ.getClass();
        sb2.append(FileManager.LJFF);
        sb2.append("effectchannel");
        sb2.append((Object) str);
        return StringBuilderCache.release(sb2);
    }

    public static String LJI(int i, int i2, String str, int i3, String panel, String str2, boolean z) {
        String strStringPlus;
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(panel);
            sb.append((Object) str2);
            sb.append(i);
            sb.append(i2);
            sb.append(i3);
            strStringPlus = StringBuilderCache.release(sb);
        } else {
            strStringPlus = Intrinsics.stringPlus(panel, Integer.valueOf(i3));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strStringPlus);
        FileManager.LIZ.getClass();
        sb2.append(FileManager.LJFF);
        sb2.append("effectchannel");
        sb2.append((Object) str);
        return StringBuilderCache.release(sb2);
    }

    public static String LJII(String str, String panel, int i, int i2, int i3, String str2, String str3, boolean z) {
        String strStringPlus;
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(panel);
            sb.append((Object) str2);
            sb.append(i);
            sb.append(i2);
            sb.append(i3);
            sb.append((Object) str3);
            sb.append("paging_checked");
            strStringPlus = StringBuilderCache.release(sb);
        } else {
            strStringPlus = Intrinsics.stringPlus(panel, "paging_checked");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strStringPlus);
        FileManager.LIZ.getClass();
        sb2.append(FileManager.LJFF);
        sb2.append("effectchannel");
        sb2.append((Object) str);
        return StringBuilderCache.release(sb2);
    }

    public static String LJIIIIZZ(String str, String panel, int i, int i2, int i3, String str2, String str3, boolean z) {
        String strStringPlus;
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(panel);
            sb.append((Object) str2);
            sb.append(i);
            sb.append(i2);
            sb.append(i3);
            sb.append((Object) str3);
            sb.append("paging");
            strStringPlus = StringBuilderCache.release(sb);
        } else {
            strStringPlus = Intrinsics.stringPlus(panel, "paging");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strStringPlus);
        FileManager.LIZ.getClass();
        sb2.append(FileManager.LJFF);
        sb2.append("effectchannel");
        sb2.append((Object) str);
        return StringBuilderCache.release(sb2);
    }
}
