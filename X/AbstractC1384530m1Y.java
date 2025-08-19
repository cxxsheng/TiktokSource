package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m1Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1384530m1Y {
    public String LIZ;
    public int LIZIZ;
    public final List<String> LIZJ = new ArrayList();

    public final boolean LIZ() {
        String str;
        if (!CollectionUtils.isEmpty(this.LIZJ)) {
            Random random = new Random();
            ArrayList arrayList = (ArrayList) this.LIZJ;
            Object obj = arrayList.get(random.nextInt(arrayList.size()));
            Intrinsics.checkNotNull(obj);
            str = (String) obj;
        } else {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            return new File(str).exists();
        }
        return false;
    }

    public AbstractC1384530m1Y(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        sb.append(".zip");
        this.LIZ = StringBuilderCache.release(sb);
    }
}
