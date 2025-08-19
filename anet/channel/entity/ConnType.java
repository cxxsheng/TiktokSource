package anet.channel.entity;

import android.text.TextUtils;
import anet.channel.strategy.ConnProtocol;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class ConnType {
    public static ConnType HTTP = new ConnType("http");
    public static ConnType HTTPS = new ConnType("https");
    public static final Map<ConnProtocol, ConnType> connTypeMap = new HashMap();
    public String name;
    public String publicKey;
    public int spdyProtocol;

    public enum TypeLevel {
        SPDY,
        HTTP
    }

    public boolean isH2S() {
        return false;
    }

    public boolean isHTTP3() {
        return false;
    }

    public int getTnetConType() {
        return this.spdyProtocol;
    }

    public String toString() {
        return this.name;
    }

    private int getPriority() {
        int i = this.spdyProtocol;
        if ((i & 8) != 0) {
            return 0;
        }
        if ((i & 2) == 0) {
            return 2;
        }
        return 1;
    }

    public TypeLevel getTypeLevel() {
        if (isHttpType()) {
            return TypeLevel.HTTP;
        }
        return TypeLevel.SPDY;
    }

    public boolean isPublicKeyAuto() {
        return "auto".equals(this.publicKey);
    }

    public int getType() {
        if (!equals(HTTP) && !equals(HTTPS)) {
            return c.a;
        }
        return c.b;
    }

    public boolean isHttpType() {
        if (!equals(HTTP) && !equals(HTTPS)) {
            return false;
        }
        return true;
    }

    public boolean isSSL() {
        int i = this.spdyProtocol;
        if ((i & 128) == 0 && i != 12 && !equals(HTTPS)) {
            return false;
        }
        return true;
    }

    public ConnType(String str) {
        this.name = str;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ConnType)) {
            if (this == obj) {
                return true;
            }
            return this.name.equals(((ConnType) obj).name);
        }
        return false;
    }

    public int getTnetPublicKey(boolean z) {
        if ("cdn".equals(this.publicKey)) {
            return 1;
        }
        if ("open".equals(this.publicKey)) {
            if (z) {
                return 11;
            }
            return 10;
        }
        if ("acs".equals(this.publicKey)) {
            if (z) {
                return 4;
            }
            return 3;
        }
        return -1;
    }

    public static ConnType valueOf(ConnProtocol connProtocol) {
        if (connProtocol == null) {
            return null;
        }
        if ("http".equalsIgnoreCase(connProtocol.protocol)) {
            return HTTP;
        }
        if ("https".equalsIgnoreCase(connProtocol.protocol)) {
            return HTTPS;
        }
        Map<ConnProtocol, ConnType> map = connTypeMap;
        synchronized (map) {
            if (map.containsKey(connProtocol)) {
                return map.get(connProtocol);
            }
            ConnType connType = new ConnType(connProtocol.toString());
            connType.publicKey = connProtocol.publicKey;
            if ("http2".equalsIgnoreCase(connProtocol.protocol)) {
                connType.spdyProtocol |= 8;
            } else if ("spdy".equalsIgnoreCase(connProtocol.protocol)) {
                connType.spdyProtocol |= 2;
            } else if ("quic".equalsIgnoreCase(connProtocol.protocol)) {
                connType.spdyProtocol = 12;
            }
            if (connType.spdyProtocol == 0) {
                return null;
            }
            if (!TextUtils.isEmpty(connProtocol.publicKey)) {
                connType.spdyProtocol |= 128;
                if ("1rtt".equalsIgnoreCase(connProtocol.rtt)) {
                    connType.spdyProtocol |= 8192;
                } else {
                    if (!"0rtt".equalsIgnoreCase(connProtocol.rtt)) {
                        return null;
                    }
                    connType.spdyProtocol |= 4096;
                }
            }
            map.put(connProtocol, connType);
            return connType;
        }
    }

    public static int compare(ConnType connType, ConnType connType2) {
        return connType.getPriority() - connType2.getPriority();
    }
}
