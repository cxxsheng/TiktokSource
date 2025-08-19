package anet.channel.strategy;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class ConnProtocol implements Serializable {
    public static final long serialVersionUID = -3523201990674557001L;
    public final int isHttp;
    public final String name;
    public final String protocol;
    public final String publicKey;
    public final String rtt;
    public static final Map<String, ConnProtocol> protocolMap = new HashMap();
    public static final ConnProtocol HTTP = valueOf("http", null, null);
    public static final ConnProtocol HTTPS = valueOf("https", null, null);

    public String toString() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = 527 + this.protocol.hashCode();
        String str = this.rtt;
        if (str != null) {
            iHashCode = (iHashCode * 31) + str.hashCode();
        }
        String str2 = this.publicKey;
        if (str2 != null) {
            return (iHashCode * 31) + str2.hashCode();
        }
        return iHashCode;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConnProtocol)) {
            return false;
        }
        return this.name.equals(((ConnProtocol) obj).name);
    }

    public static String buildName(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(18);
        sb.append(str);
        if (!TextUtils.isEmpty(str2)) {
            sb.append("_");
            sb.append(str2);
        } else {
            sb.append("_0rtt");
        }
        sb.append("_");
        sb.append(str3);
        return sb.toString();
    }

    public static ConnProtocol valueOf(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strBuildName = buildName(str, str2, str3);
        Map<String, ConnProtocol> map = protocolMap;
        synchronized (map) {
            if (map.containsKey(strBuildName)) {
                return map.get(strBuildName);
            }
            ConnProtocol connProtocol = new ConnProtocol(strBuildName, str, str2, str3);
            map.put(strBuildName, connProtocol);
            return connProtocol;
        }
    }

    public ConnProtocol(String str, String str2, String str3, String str4) {
        int i;
        this.name = str;
        this.protocol = str2;
        this.rtt = str3;
        this.publicKey = str4;
        if (!"http".equalsIgnoreCase(str2) && !"https".equalsIgnoreCase(str2)) {
            i = 0;
        } else {
            i = 1;
        }
        this.isHttp = i;
    }
}
