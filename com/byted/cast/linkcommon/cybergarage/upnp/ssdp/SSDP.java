package com.byted.cast.linkcommon.cybergarage.upnp.ssdp;

/* loaded from: classes43.dex */
public class SSDP {
    public static String IPV6_ADDRESS;

    public static final String getIPv6Address() {
        return IPV6_ADDRESS;
    }

    static {
        setIPv6Address("FF02::C");
    }

    public static final void setIPv6Address(String str) {
        IPV6_ADDRESS = str;
    }

    public static final int getLeaseTime(String str) {
        int iIndexOf = str.indexOf("max-age");
        if (iIndexOf >= 0) {
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            if (iIndexOf2 < 0) {
                iIndexOf2 = str.length();
            }
            try {
                return Integer.parseInt(str.substring(str.indexOf("=", iIndexOf) + 1, iIndexOf2).trim());
            } catch (NumberFormatException e) {
                e.printStackTrace();
                return 0;
            }
        }
        return 0;
    }
}
