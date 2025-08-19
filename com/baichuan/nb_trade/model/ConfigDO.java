package com.baichuan.nb_trade.model;

import java.io.Serializable;

/* loaded from: classes41.dex */
public class ConfigDO implements Serializable {
    public String a;
    public int b;
    public int c;
    public String d;
    public int f;
    public String h;
    public String i;
    public int e = 1;
    public int g = 1;

    public int getAllowLaunch() {
        return this.e;
    }

    public String getEncryptParam() {
        return this.d;
    }

    public String getErrorMsg() {
        return this.h;
    }

    public int getSdkStatus() {
        return this.g;
    }

    public String getSign() {
        return this.a;
    }

    public int getStackStatus() {
        return this.c;
    }

    public int getUploadSwitch() {
        return this.b;
    }

    public int getUtUpload() {
        return this.f;
    }

    public String getVersion() {
        return this.i;
    }

    public void setAl(int i) {
        this.e = i;
    }

    public void setEm(String str) {
        this.h = str;
    }

    public void setSc(String str) {
        this.d = str;
    }

    public void setSign(String str) {
        this.a = str;
    }

    public void setSs(int i) {
        this.c = i;
    }

    public void setSt(int i) {
        this.g = i;
    }

    public void setU(int i) {
        this.b = i;
    }

    public void setUl(int i) {
        this.f = i;
    }

    public void setVersion(String str) {
        this.i = str;
    }
}
