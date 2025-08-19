package anet.channel;

import android.text.TextUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class c {
    public final Map<String, Integer> a = new HashMap();
    public final Map<String, SessionInfo> b = new ConcurrentHashMap();

    public Collection<SessionInfo> a() {
        return this.b.values();
    }

    public SessionInfo a(String str) {
        return this.b.get(str);
    }

    public int b(String str) {
        Integer num;
        synchronized (this.a) {
            num = this.a.get(str);
        }
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public void a(SessionInfo sessionInfo) {
        if (sessionInfo != null) {
            if (!TextUtils.isEmpty(sessionInfo.host)) {
                this.b.put(sessionInfo.host, sessionInfo);
                return;
            }
            throw new IllegalArgumentException("host cannot be null or empty");
        }
        throw new NullPointerException("info is null");
    }

    public void a(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.a) {
                this.a.put(str, Integer.valueOf(i));
            }
            return;
        }
        throw new IllegalArgumentException("host cannot be null or empty");
    }
}
