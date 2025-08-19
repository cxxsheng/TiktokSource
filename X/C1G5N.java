package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Objects;
import java.util.logging.Logger;

/* renamed from: X.1G5N, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1G5N {
    public static final C1G5O LIZ;

    public abstract C1G5G LIZIZ();

    static {
        Logger logger = Logger.getLogger(C1G5N.class.getName());
        C1G5F c1g5fLIZ = C1G5E.LIZ("service.name");
        C1G5F c1g5fLIZ2 = C1G5E.LIZ("telemetry.sdk.language");
        C1G5F c1g5fLIZ3 = C1G5E.LIZ("telemetry.sdk.name");
        C1G5F c1g5fLIZ4 = C1G5E.LIZ("telemetry.sdk.version");
        C1G5J c1g5j = C1G5J.d;
        C1G5O c1g5oLIZ = LIZ(null, c1g5j);
        if (!c1g5fLIZ.LIZIZ.isEmpty()) {
            c1g5j = new C1G5J(new Object[]{c1g5fLIZ, "unknown_service:java"});
        }
        C1G5O c1g5oLIZ2 = LIZ(null, c1g5j);
        C1G5I c1g5i = new C1G5I();
        c1g5i.LIZIZ(c1g5fLIZ3, "opentelemetry");
        c1g5i.LIZIZ(c1g5fLIZ2, "java");
        c1g5i.LIZIZ(c1g5fLIZ4, "unknown_version");
        C1G5O c1g5oLIZ3 = LIZ(null, c1g5i.LIZ());
        if (c1g5oLIZ3 != c1g5oLIZ) {
            C1G5I c1g5i2 = new C1G5I();
            c1g5i2.LIZJ(c1g5oLIZ2.LIZJ);
            c1g5i2.LIZJ(c1g5oLIZ3.LIZJ);
            String str = c1g5oLIZ3.LIZIZ;
            if (str == null) {
                c1g5oLIZ2 = LIZ(c1g5oLIZ2.LIZIZ, c1g5i2.LIZ());
            } else {
                String str2 = c1g5oLIZ2.LIZIZ;
                if (str2 == null) {
                    c1g5oLIZ2 = LIZ(c1g5oLIZ3.LIZIZ, c1g5i2.LIZ());
                } else if (!str.equals(str2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Attempting to merge Resources with different schemaUrls. The resulting Resource will have no schemaUrl assigned. Schema 1: ");
                    sb.append(c1g5oLIZ2.LIZIZ);
                    sb.append(" Schema 2: ");
                    sb.append(c1g5oLIZ3.LIZIZ);
                    logger.info(StringBuilderCache.release(sb));
                    c1g5oLIZ2 = LIZ(null, c1g5i2.LIZ());
                } else {
                    c1g5oLIZ2 = LIZ(c1g5oLIZ2.LIZIZ, c1g5i2.LIZ());
                }
            }
        }
        LIZ = c1g5oLIZ2;
    }

    public static C1G5O LIZ(String str, C1G5J c1g5j) {
        Objects.requireNonNull(c1g5j, "attributes");
        c1g5j.forEach(new C187I() { // from class: X.1G5M
            @Override // X.C187I
            public final void accept(Object obj, Object obj2) {
                C1G5L c1g5l = (C1G5L) obj;
                if (!c1g5l.getKey().isEmpty()) {
                    String key = c1g5l.getKey();
                    if (key.length() <= 255) {
                        for (int i = 0; i < key.length(); i++) {
                            char cCharAt = key.charAt(i);
                            if (cCharAt >= ' ' && cCharAt <= '~') {
                            }
                        }
                        Objects.requireNonNull(obj2, "Attribute value should be a ASCII string with a length not exceed 255 characters.");
                        return;
                    }
                }
                throw new IllegalArgumentException("Attribute key should be a ASCII string with a length greater than 0 and not exceed 255 characters.");
            }
        });
        return new C1G5O(str, c1g5j);
    }
}
