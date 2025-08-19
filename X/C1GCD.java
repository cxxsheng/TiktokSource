package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1GCD, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GCD implements C1GB2 {
    public static final Map<String, String> LIZJ;
    public final C1GB2 LIZIZ;

    static {
        HashMap map = new HashMap();
        LIZJ = map;
        map.put("warmup.start", "pia_warmup_start");
        map.put("warmup.end", "pia_warmup_end");
        map.put("initialize.start", "pia_initialize_start");
        map.put("request_html.start", "pia_request_html_start");
        map.put("request_html.end", "pia_request_html_end");
        map.put("intercept_html.start", "pia_intercept_html_start");
        map.put("intercept_html.end", "pia_intercept_html_end");
        map.put("manifest_parse.end", "pia_manifest_parsed");
        map.put("request_worker.start", "pia_request_worker_start");
        map.put("request_worker.end", "pia_request_worker_end");
    }

    public C1GCD(C1GB2 c1gb2) {
        this.LIZIZ = c1gb2;
    }

    @Override // X.C1GB2
    public final void LIZ(Object obj, String str) {
        this.LIZIZ.LIZ(obj, str);
    }

    @Override // X.C1GB2
    public final void LIZIZ(String str, long j) {
        this.LIZIZ.LIZIZ(str, j);
        String str2 = (String) ((HashMap) LIZJ).get(str);
        if (str2 != null) {
            this.LIZIZ.LIZIZ(str2, j);
        }
    }
}
