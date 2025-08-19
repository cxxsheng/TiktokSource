package X;

import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469520IMp {
    public static final LruCache<String, CopyOnWriteArrayList<C0INK>> LIZ = new LruCache<>(100);

    public static String LIZ(String str) {
        String strRelease = "";
        if (!PlayerSettingCenter.INSTANCE.getEnablePreRenderInfoMoc() || str == null) {
            return "";
        }
        CopyOnWriteArrayList<C0INK> copyOnWriteArrayList = LIZ.get(str);
        if (copyOnWriteArrayList != null) {
            Iterator<C0INK> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C0INK next = it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(next);
                strRelease = StringBuilderCache.release(sb);
            }
        }
        return strRelease;
    }

    public static void LIZJ(int i, String str, boolean z) {
        LIZIZ(i, str, "", z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(final int i, String str, final String extraInfo, final boolean z) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        if (!PlayerSettingCenter.INSTANCE.getEnablePreRenderInfoMoc() || str == null) {
            return;
        }
        LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = LIZ;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) lruCache.get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            lruCache.put(str, copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(new Object(z, i, extraInfo) { // from class: X.0INK
            public final boolean LIZ;
            public final int LIZIZ;
            public final String LIZJ;

            public final String toString() {
                if (!TextUtils.isEmpty(this.LIZJ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("(preRender=");
                    sb.append(this.LIZ);
                    sb.append(", code=");
                    sb.append(this.LIZIZ);
                    sb.append(", extraInfo=");
                    sb.append(this.LIZJ);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("(preRender=");
                sb2.append(this.LIZ);
                sb2.append(", code=");
                sb2.append(this.LIZIZ);
                sb2.append(')');
                return StringBuilderCache.release(sb2);
            }

            {
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                this.LIZ = z;
                this.LIZIZ = i;
                this.LIZJ = extraInfo;
            }
        });
    }
}
