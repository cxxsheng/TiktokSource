package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.pendant_base.experiment.VideoWatchExperiment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131800fRv implements InterfaceC1132180fSX {
    public String b;
    public boolean c;
    public String e;
    public long f;
    public final Map<String, Long> a = new LinkedHashMap();
    public String d = "";

    @Override // X.InterfaceC1132180fSX
    public final boolean LLLIL() {
        return this.c;
    }

    @Override // X.InterfaceC1132180fSX
    public final String LJJL() {
        return LIZLLL();
    }

    public final synchronized void LJJJZ() {
        this.b = null;
        this.c = false;
    }

    public final String LIZLLL() {
        if (TextUtils.isEmpty(this.b)) {
            return "0";
        }
        String str = this.b;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final boolean LJJIJL() {
        if (((Boolean) VideoWatchExperiment.LIZ.getValue()).booleanValue()) {
            return this.a.containsKey(this.d);
        }
        return TextUtils.equals(this.e, this.d);
    }

    public final synchronized void LJJLJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.b = tag;
        this.c = true;
    }

    public final void LJJLIIJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.e = tag;
        this.a.put(tag, Long.valueOf(this.f));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStopPlayVideoWhenActive:");
        sb.append(tag);
        ALog.d("pendant", StringBuilderCache.release(sb));
    }

    public final boolean LLIFFJFJJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!TextUtils.equals(this.d, tag)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("next video :");
            sb.append(tag);
            ALog.d("pendant", StringBuilderCache.release(sb));
            this.f = 0L;
            this.e = null;
        }
        this.d = tag;
        return LJJIJL();
    }
}
