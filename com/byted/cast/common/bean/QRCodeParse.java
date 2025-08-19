package com.byted.cast.common.bean;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes53.dex */
public class QRCodeParse {
    public String cast_id;
    public List<String> ip;
    public Integer mpt;

    /* renamed from: net, reason: collision with root package name */
    public String f5226net;
    public String pcl = "";
    public String pio;
    public Integer port;
    public String protocols;
    public String se;
    public String svn;

    public String getCast_id() {
        return this.cast_id;
    }

    public List<String> getIp() {
        return this.ip;
    }

    public Integer getMpt() {
        return this.mpt;
    }

    public String getNet() {
        return this.f5226net;
    }

    public String getPcl() {
        return this.pcl;
    }

    public String getPio() {
        return this.pio;
    }

    public Integer getPort() {
        return this.port;
    }

    public String getProtocols() {
        return this.protocols;
    }

    public String getSe() {
        return this.se;
    }

    public String getSvn() {
        return this.svn;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QRCodeParse{se='");
        sb.append(this.se);
        sb.append('\'');
        sb.append(", pcl='");
        sb.append(this.pcl);
        sb.append('\'');
        sb.append(", svn='");
        sb.append(this.svn);
        sb.append('\'');
        sb.append(", net='");
        sb.append(this.f5226net);
        sb.append('\'');
        sb.append(", ip=");
        sb.append(this.ip);
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", mpt=");
        sb.append(this.mpt);
        sb.append(", protocols='");
        sb.append(this.protocols);
        sb.append('\'');
        sb.append(", pio='");
        sb.append(this.pio);
        sb.append('\'');
        sb.append(", cast_id='");
        sb.append(this.cast_id);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCast_id(String str) {
        this.cast_id = str;
    }

    public void setIp(List<String> list) {
        this.ip = list;
    }

    public void setMpt(Integer num) {
        this.mpt = num;
    }

    public void setNet(String str) {
        this.f5226net = str;
    }

    public void setPcl(String str) {
        this.pcl = str;
    }

    public void setPio(String str) {
        this.pio = str;
    }

    public void setPort(Integer num) {
        this.port = num;
    }

    public void setProtocols(String str) {
        this.protocols = str;
    }

    public void setSe(String str) {
        this.se = str;
    }

    public void setSvn(String str) {
        this.svn = str;
    }
}
