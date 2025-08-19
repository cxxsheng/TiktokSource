package com.bytedance.android.gamecp.host_api.model.network;

import java.io.Serializable;

/* loaded from: classes35.dex */
public class NameValuePair implements Cloneable, Serializable {
    public static final long serialVersionUID = -6437800749411518984L;
    public final String name;
    public final String value;

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public Object clone() {
        return super.clone();
    }

    public int hashCode() {
        int iHashCode;
        String str = this.name;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = 629 + iHashCode;
        String str2 = this.value;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return (i * 37) + iHashCode2;
    }

    public String toString() {
        if (this.value == null) {
            return this.name;
        }
        StringBuilder sb = new StringBuilder(this.name.length() + 1 + this.value.length());
        sb.append(this.name);
        sb.append("=");
        sb.append(this.value);
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NameValuePair)) {
            return false;
        }
        NameValuePair nameValuePair = (NameValuePair) obj;
        if (this.name.equals(nameValuePair.name)) {
            String str = this.value;
            String str2 = nameValuePair.value;
            if (str == null) {
                if (str2 == null) {
                    return true;
                }
                return false;
            }
            if (str.equals(str2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public NameValuePair(String str, String str2) {
        if (str != null) {
            this.name = str;
            this.value = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }
}
