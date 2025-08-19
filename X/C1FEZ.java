package X;

import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.OldImpl;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1FEZ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FEZ {
    @JvmStatic
    public static final Workspace LIZ() {
        return new Workspace(new OldImpl());
    }

    @JvmStatic
    public static final String LIZLLL() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LJII);
        sb.append(simpleDateFormat.format(new Date()));
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final String LIZJ(String str) {
        String strMd5Hex = DigestUtils.md5Hex(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LIZJ);
        sb.append(strMd5Hex);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final Workspace LIZIZ(String str, String str2, String str3, String str4) {
        OldImpl oldImpl = new OldImpl();
        oldImpl.a = 1;
        oldImpl.d = str;
        oldImpl.e = str2;
        oldImpl.g = str3;
        oldImpl.f = str4;
        oldImpl.c = LIZJ(str);
        return new Workspace(oldImpl);
    }
}
