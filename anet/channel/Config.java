package anet.channel;

import android.text.TextUtils;
import anet.channel.util.ALog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class Config {
    public static final Config DEFAULT_CONFIG;
    public static final Map<String, Config> a = new HashMap();
    public String b;
    public String c;

    public String getAppkey() {
        return this.c;
    }

    public String getTag() {
        return this.b;
    }

    public String toString() {
        return this.b;
    }

    public Config() {
    }

    static {
        Builder builder = new Builder();
        builder.setTag("[default]");
        builder.setAppkey("[default]");
        DEFAULT_CONFIG = builder.build();
    }

    public static class Builder {
        public String a;
        public String b;

        public Config build() {
            Config config;
            if (!TextUtils.isEmpty(this.b)) {
                synchronized (Config.a) {
                    Iterator it = Config.a.values().iterator();
                    do {
                        if (it.hasNext()) {
                            config = (Config) it.next();
                        } else {
                            Config config2 = new Config();
                            config2.c = this.b;
                            if (TextUtils.isEmpty(this.a)) {
                                config2.b = this.b;
                            } else {
                                config2.b = this.a;
                            }
                            synchronized (Config.a) {
                                Config.a.put(config2.b, config2);
                            }
                            return config2;
                        }
                    } while (!config.c.equals(this.b));
                    ALog.w("awcn.Config", "duplicated config exist!", null, "appkey", this.b);
                    if (!TextUtils.isEmpty(this.a)) {
                        Config.a.put(this.a, config);
                    }
                    return config;
                }
            }
            throw new RuntimeException("appkey can not be null or empty!");
        }

        public Builder setAppkey(String str) {
            this.b = str;
            return this;
        }

        public Builder setTag(String str) {
            this.a = str;
            return this;
        }
    }

    public static Config getConfigByTag(String str) {
        Config config;
        Map<String, Config> map = a;
        synchronized (map) {
            config = map.get(str);
        }
        return config;
    }
}
