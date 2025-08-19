package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bf0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214471Bf0 implements C0CPP {
    public final Gson LIZ = new Gson();
    public final ThreadLocal<String> LIZIZ = new ThreadLocal<>();

    public final void LJI(Object obj) {
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = "good_list";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("long_press_");
        sb.append("cell_blank");
        c2214451Bey.LIZIZ = StringBuilderCache.release(sb);
        c2214451Bey.LIZJ = obj;
        LJ(4, c2214451Bey.LIZ());
    }

    public final void LIZ(String str, C2214521Bf5 c2214521Bf5) {
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = str;
        c2214451Bey.LIZIZ = "api_request_begin";
        c2214451Bey.LIZJ = c2214521Bf5;
        LJ(4, c2214451Bey.LIZ());
    }

    public final void LIZIZ(String str, C21439418oX c21439418oX) {
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = str;
        c2214451Bey.LIZIZ = "api_request_fail";
        c2214451Bey.LIZJ = c21439418oX;
        LJ(5, c2214451Bey.LIZ());
    }

    public final void LIZJ(String str, C21439518oY c21439518oY) {
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = str;
        c2214451Bey.LIZIZ = "api_request_success";
        c2214451Bey.LIZJ = c21439518oY;
        LJ(4, c2214451Bey.LIZ());
    }

    public final void LJIIIIZZ(String module, String pageName) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = module;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page_hide_");
        sb.append(pageName);
        c2214451Bey.LIZIZ = StringBuilderCache.release(sb);
        c2214451Bey.LIZJ = null;
        LJ(4, c2214451Bey.LIZ());
    }

    public final void LJ(int i, C2214461Bez c2214461Bez) {
        int i2;
        String str = this.LIZIZ.get();
        String strSubstring = "";
        if (str == null) {
            str = "";
        } else {
            this.LIZIZ.remove();
        }
        try {
            String json = this.LIZ.toJson(c2214461Bez);
            if (json != null) {
                strSubstring = json;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.slo6.ecs116", "lint1", "java/lang/Throwable", ProfileManager.VERSION);
            strSubstring = "toJson error";
        }
        if (strSubstring.length() <= 3072) {
            LJFF(i, str, strSubstring);
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            i2 = 0;
            if (strSubstring.length() <= 3072) {
                break;
            }
            String strSubstring2 = strSubstring.substring(0, 3072);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            arrayList.add(strSubstring2);
            strSubstring = strSubstring.substring(3072);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        arrayList.add(strSubstring);
        int size = arrayList.size();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i2++;
            String str2 = (String) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Part ");
            sb.append(i2);
            sb.append('/');
            sb.append(size);
            sb.append("] ");
            sb.append(str2);
            LJFF(i, str, StringBuilderCache.release(sb));
        }
    }

    public static void LJFF(int i, String str, String str2) {
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                        ECLogService.INSTANCE.tag(str).v(str2);
                        return;
                    } else {
                        ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag(str), str2, null, 2, null);
                        return;
                    }
                }
                ILogger.DefaultImpls.w$default(ECLogService.INSTANCE.tag(str), str2, null, 2, null);
                return;
            }
            ECLogService.INSTANCE.tag(str).i(str2);
            return;
        }
        ECLogService.INSTANCE.tag(str).d(str2);
    }

    public final void LIZLLL(Object obj, String module, String str) {
        Intrinsics.checkNotNullParameter(module, "module");
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = module;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click_");
        sb.append(str);
        c2214451Bey.LIZIZ = StringBuilderCache.release(sb);
        c2214451Bey.LIZJ = obj;
        LJ(4, c2214451Bey.LIZ());
    }

    public final void LJIIIZ(Object obj, String module, String pageName) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = module;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page_show_");
        sb.append(pageName);
        c2214451Bey.LIZIZ = StringBuilderCache.release(sb);
        c2214451Bey.LIZJ = obj;
        LJ(4, c2214451Bey.LIZ());
    }

    public final void LJII(String str, String str2, C2344271Gis c2344271Gis, int i) {
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg_recv_");
        sb.append(str2);
        c2214451Bey.LIZIZ = StringBuilderCache.release(sb);
        c2214451Bey.LIZJ = c2344271Gis;
        LJ(i, c2214451Bey.LIZ());
    }
}
