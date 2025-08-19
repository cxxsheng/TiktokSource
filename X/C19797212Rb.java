package X;

import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;

/* renamed from: X.12Rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19797212Rb {
    public static final String LIZ() {
        if (DebugHelper.LIZ() && DebugHelper.LJIILJJIL) {
            return "https://tosv.byted.org/obj/hamlet-douyin-scmcdn/hamlet_sc_perf.apk";
        }
        if (DebugHelper.LIZ() && C12QW.LIZIZ("use_qa_apk")) {
            return "https://tosv.byted.org/obj/hamlet-douyin-scmcdn/hamlet_sc_qa.apk";
        }
        if (((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).enableBoe()) {
            return "https://tosv.byted.org/obj/hamlet-douyin-scmcdn/hamlet_sc_boe.apk";
        }
        return "https://tosv.byted.org/obj/hamlet-douyin-scmcdn/hamlet_sc.apk";
    }
}
