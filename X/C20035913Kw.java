package X;

import com.bytedance.frankie.secondary.MonitorService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import org.json.JSONException;

/* renamed from: X.13Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20035913Kw implements InterfaceC2331121G6p {
    @Override // X.InterfaceC2331121G6p
    public final void d(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("frankie/");
        sb.append(str);
        ALog.d(StringBuilderCache.release(sb), str2);
    }

    @Override // X.InterfaceC2331121G6p
    public final void i(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("frankie/");
        sb.append(str);
        ALog.i(StringBuilderCache.release(sb), str2);
    }

    @Override // X.InterfaceC2331121G6p
    public final void w(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("frankie/");
        sb.append(str);
        ALog.w(StringBuilderCache.release(sb), str2);
    }

    @Override // X.InterfaceC2331121G6p
    public final void e(String str, String str2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("frankie/");
        sb.append(str);
        ALog.e(StringBuilderCache.release(sb), str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("frankie/");
        sb2.append(str);
        MonitorService.LIZ(StringBuilderCache.release(sb2), str2, null);
    }

    @Override // X.InterfaceC2331121G6p
    public final void e(String str, String str2, Throwable th) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("\n");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(C1785220wRp.LIZ(th));
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("frankie/");
        sb3.append(str);
        ALog.e(StringBuilderCache.release(sb3), strRelease2);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("frankie/");
        sb4.append(str);
        MonitorService.LIZ(StringBuilderCache.release(sb4), str2, th);
    }
}
