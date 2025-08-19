package X;

import com.ss.android.portrait.api.MutablePortraitProducer;
import com.ss.android.portrait.api.PortraitType;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.12sG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19933712sG {
    public static final C134I LIZ = new MutablePortraitProducer() { // from class: X.134I
        public static final /* synthetic */ int c = 0;

        @Override // X.AbstractC19909312oK
        public final ConcurrentHashMap<String, String> LJ() {
            Set<String> setKeySet = LJI().LIZIZ.keySet();
            if (setKeySet != null) {
                Iterator<String> it = setKeySet.iterator();
                while (it.hasNext()) {
                    LIZJ(PortraitType.USER, it.next(), null, null);
                }
            }
            return LJI().LIZLLL();
        }

        @Override // X.AbstractC19909312oK
        public final void LIZIZ() {
            LJI().LIZIZ("cl_ai_fast_slow_predict", new C19931912ry());
            LJI().LIZIZ("cl_ai_pr", null);
            LJI().LIZIZ("cl_ai_har", null);
            LJI().LIZIZ("cl_ai_har_ext", null);
            LJI().LIZIZ("cl_ai_har_ori", null);
            LJI().LIZIZ("cl_ai_har_rct", null);
            LJI().LIZIZ("cl_ai_ohr", null);
            LJI().LIZIZ("cl_ai_app_exit", null);
            LJI().LIZIZ("cl_ai_ohr_habit", null);
            LJI().LIZIZ("cl_ai_ohr_rct", null);
            LJI().LIZIZ("cl_ai_ohr_sp", null);
            LJI().LIZIZ("cl_ai_comment_score", null);
            LJI().LIZIZ("cl_ai_profile_score", null);
            LJI().LIZIZ("cl_ai_block_predict", null);
            LJI().LIZIZ("cl_ai_app_exit_v2", null);
            LJI().LIZIZ("cl_ai_app_exit_v2_proc", null);
            LJI().LIZIZ("cl_ai_app_exit_v2_time", null);
            LJI().LIZIZ("cl_ai_key_board_type", null);
            LJI().LIZIZ("cl_ai_key_board_mode", null);
            LJI().LIZIZ("cl_ai_pythia_main_instant", null);
            LJI().LIZIZ("cl_ai_pythia_main_recent", null);
            LJI().LIZIZ("cl_ai_pythia_main_stable", null);
            LJI().LIZIZ("cl_ai_font_size", null);
            LJI().LIZIZ("cl_ai_app_font_size", null);
            LJI().LIZIZ("cl_ai_hhr", null);
            LJI().LIZIZ("cl_ai_memory_usage_rate", null);
            LJI().LIZIZ("cl_ai_java_memory_usage_rate", null);
            LJI().LIZIZ("cl_ai_pythia_power_instant", null);
            LJI().LIZIZ("cl_ai_pythia_power_recent", null);
            LJI().LIZIZ("cl_ai_pythia_power_stable", null);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:194:0x040e  */
        @Override // X.AbstractC19909312oK
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final X.C1760580vo5 LIZJ(com.ss.android.portrait.api.PortraitType r13, java.lang.String r14, java.lang.String r15, org.json.JSONObject r16) {
            /*
                Method dump skipped, instructions count: 1264
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C134I.LIZJ(com.ss.android.portrait.api.PortraitType, java.lang.String, java.lang.String, org.json.JSONObject):X.0vo5");
        }
    };
}
