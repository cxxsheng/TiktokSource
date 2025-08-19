package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;

@ABKey("search_ai_feed_schema_config")
/* renamed from: X.0hJv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203720hJv {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        C1204190hKg c1204190hKg = (C1204190hKg) ABManager.getInstance().getValueSafely(true, "search_ai_feed_schema_config", 31744, C1204190hKg.class, new Object() { // from class: X.0hKg

            @SerializedName("search_ai_feed_summary")
            public final String LIZ = "aweme://lynxview/?channel=morphling_normal&bundle=search_ai_feed_summary%2Findex%2Ftemplate.js&group=morphling_normal&dynamic=1&enable_code_cache=1&fe_enable_preserve_data=1&loader_name=forest&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fsearch%2Ffe%2Fdouyin%2Fmorphling_normal%2Fsearch_ai_feed_summary%2Findex%2Ftemplate.js";

            @SerializedName("search_ai_feed_rs")
            public final String LIZIZ = "aweme://lynxview/?channel=morphling_normal&bundle=search_ai_feed_rs%2Findex%2Ftemplate.js&group=morphling_normal&dynamic=1&enable_code_cache=1&fe_enable_preserve_data=1&loader_name=forest&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fsearch%2Ffe%2Fdouyin%2Fmorphling_normal%2Fsearch_ai_feed_rs%2Findex%2Ftemplate.js";

            public final String LIZ() {
                return this.LIZIZ;
            }

            public final String LIZIZ() {
                return this.LIZ;
            }
        });
        C1204190hKg c1204190hKg2 = c1204190hKg;
        if (c1204190hKg == null) {
            c1204190hKg2 = new Object() { // from class: X.0hKg

                @SerializedName("search_ai_feed_summary")
                public final String LIZ = "aweme://lynxview/?channel=morphling_normal&bundle=search_ai_feed_summary%2Findex%2Ftemplate.js&group=morphling_normal&dynamic=1&enable_code_cache=1&fe_enable_preserve_data=1&loader_name=forest&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fsearch%2Ffe%2Fdouyin%2Fmorphling_normal%2Fsearch_ai_feed_summary%2Findex%2Ftemplate.js";

                @SerializedName("search_ai_feed_rs")
                public final String LIZIZ = "aweme://lynxview/?channel=morphling_normal&bundle=search_ai_feed_rs%2Findex%2Ftemplate.js&group=morphling_normal&dynamic=1&enable_code_cache=1&fe_enable_preserve_data=1&loader_name=forest&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fsearch%2Ffe%2Fdouyin%2Fmorphling_normal%2Fsearch_ai_feed_rs%2Findex%2Ftemplate.js";

                public final String LIZ() {
                    return this.LIZIZ;
                }

                public final String LIZIZ() {
                    return this.LIZ;
                }
            };
        }
        LIZ = c1204190hKg2.LIZIZ();
        LIZIZ = c1204190hKg2.LIZ();
        LIZJ = "bundle=search_ai_feed_rs";
    }
}
