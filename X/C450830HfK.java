package X;

import Y.AComparatorS64S0000000_10;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.ka.IKADepend;
import com.bytedance.platform.ka.IKAServiceDepend;
import com.bytedance.platform.ka.ProcessUtils;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0HfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450830HfK {
    public final IKAServiceDepend LIZ;
    public final Application LIZIZ;
    public String LIZJ;

    public final IKADepend LIZ() {
        Object config = this.LIZ.getConfig("ka_depend");
        if (config instanceof IKADepend) {
            return (IKADepend) config;
        }
        return null;
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append("/first_kill_start_success");
        return StringBuilderCache.release(sb);
    }

    public final String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append("/host_start_success");
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ() {
        String str = (String) this.LIZ.getConfig("name");
        if (str == null || str.isEmpty()) {
            str = "InstrStrategyConfig";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append("/");
        sb.append(str);
        sb.append("-host");
        return StringBuilderCache.release(sb);
    }

    public final String LJFF() {
        String str = (String) this.LIZ.getConfig("name");
        if (str == null || str.isEmpty()) {
            str = "InstrStrategyConfig";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append("/");
        sb.append(str);
        sb.append("-watching");
        return StringBuilderCache.release(sb);
    }

    public final String LJI() {
        String str = (String) this.LIZ.getConfig("work_dir");
        if (str == null || str.isEmpty()) {
            return this.LIZIZ.getDir("sys-plat", 0).getAbsolutePath();
        }
        return str;
    }

    public final int LJ() {
        List list = (List) this.LIZ.getConfig("watching_process");
        if (this.LIZJ == null) {
            String curProcessName = (String) this.LIZ.getConfig("cur_process_name");
            if (curProcessName == null || curProcessName.isEmpty()) {
                curProcessName = ProcessUtils.getCurProcessName();
            }
            this.LIZJ = curProcessName;
        }
        String str = this.LIZJ;
        if (!list.contains(str)) {
            return 0;
        }
        Collections.sort(list, new AComparatorS64S0000000_10(7));
        if (TextUtils.equals((String) list.get(list.size() - 1), str)) {
            return 1;
        }
        if (!TextUtils.equals((String) list.get(0), str)) {
            return 0;
        }
        return 2;
    }

    public C450830HfK(IKAServiceDepend iKAServiceDepend) {
        this.LIZ = iKAServiceDepend;
        this.LIZIZ = (Application) iKAServiceDepend.getConfig("application");
    }
}
