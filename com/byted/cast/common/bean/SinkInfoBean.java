package com.byted.cast.common.bean;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes43.dex */
public class SinkInfoBean {
    public String aid;
    public String app_id;
    public int audio;
    public int bitrate;
    public String business_device_id;
    public String cast_id;
    public String device_id;
    public String device_name;
    public String expand;
    public int fps;
    public int height;
    public List<String> ip;
    public int landscape;
    public int mirror_port;
    public String player_info;
    public int port;
    public String private_channel;
    public String project_id;
    public String protocols;
    public String sdk_version;
    public String session_id;
    public int width;

    public String getAid() {
        return this.aid;
    }

    public String getApp_id() {
        return this.app_id;
    }

    public int getAudio() {
        return this.audio;
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public String getBusiness_device_id() {
        return this.business_device_id;
    }

    public String getCast_id() {
        return this.cast_id;
    }

    public String getDevice_id() {
        return this.device_id;
    }

    public String getDevice_name() {
        return this.device_name;
    }

    public String getExpand() {
        return this.expand;
    }

    public int getFps() {
        return this.fps;
    }

    public int getHeight() {
        return this.height;
    }

    public List<String> getIp() {
        return this.ip;
    }

    public int getLandscape() {
        return this.landscape;
    }

    public int getMirror_port() {
        return this.mirror_port;
    }

    public String getPlayer_info() {
        return this.player_info;
    }

    public int getPort() {
        return this.port;
    }

    public String getPrivate_channel() {
        return this.private_channel;
    }

    public String getProject_id() {
        return this.project_id;
    }

    public String getProtocols() {
        return this.protocols;
    }

    public String getSdk_version() {
        return this.sdk_version;
    }

    public String getSession_id() {
        return this.session_id;
    }

    public int getWidth() {
        return this.width;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SinkInfoBean{device_name='");
        sb.append(this.device_name);
        sb.append('\'');
        sb.append(", ip=");
        sb.append(this.ip);
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", mirror_port=");
        sb.append(this.mirror_port);
        sb.append(", cast_id='");
        sb.append(this.cast_id);
        sb.append('\'');
        sb.append(", private_channel='");
        sb.append(this.private_channel);
        sb.append('\'');
        sb.append(", protocols='");
        sb.append(this.protocols);
        sb.append('\'');
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", fps=");
        sb.append(this.fps);
        sb.append(", audio=");
        sb.append(this.audio);
        sb.append(", bitrate=");
        sb.append(this.bitrate);
        sb.append(", landscape=");
        sb.append(this.landscape);
        sb.append(", aid=");
        sb.append(this.aid);
        sb.append(", project_id='");
        sb.append(this.project_id);
        sb.append('\'');
        sb.append(", session_id='");
        sb.append(this.session_id);
        sb.append('\'');
        sb.append(", device_id='");
        sb.append(this.device_id);
        sb.append('\'');
        sb.append(", sdk_version='");
        sb.append(this.sdk_version);
        sb.append('\'');
        sb.append(", player_info='");
        sb.append(this.player_info);
        sb.append('\'');
        sb.append(", expand='");
        sb.append(this.expand);
        sb.append('\'');
        sb.append(", business_device_id='");
        sb.append(this.business_device_id);
        sb.append('\'');
        sb.append(", app_id='");
        sb.append(this.app_id);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAid(String str) {
        this.aid = str;
    }

    public void setApp_id(String str) {
        this.app_id = str;
    }

    public void setAudio(int i) {
        this.audio = i;
    }

    public void setBitrate(int i) {
        this.bitrate = i;
    }

    public void setBusiness_device_id(String str) {
        this.business_device_id = str;
    }

    public void setCast_id(String str) {
        this.cast_id = str;
    }

    public void setDevice_id(String str) {
        this.device_id = str;
    }

    public void setDevice_name(String str) {
        this.device_name = str;
    }

    public void setExpand(String str) {
        this.expand = str;
    }

    public void setFps(int i) {
        this.fps = i;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setIp(List<String> list) {
        this.ip = list;
    }

    public void setLandscape(int i) {
        this.landscape = i;
    }

    public void setMirror_port(int i) {
        this.mirror_port = i;
    }

    public void setPlayer_info(String str) {
        this.player_info = str;
    }

    public void setPort(int i) {
        this.port = i;
    }

    public void setPrivate_channel(String str) {
        this.private_channel = str;
    }

    public void setProject_id(String str) {
        this.project_id = str;
    }

    public void setProtocols(String str) {
        this.protocols = str;
    }

    public void setSdk_version(String str) {
        this.sdk_version = str;
    }

    public void setSession_id(String str) {
        this.session_id = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }
}
