package com.baichuan.nb_trade.core;

/* loaded from: classes30.dex */
public enum GlobalStatusEnum {
    INIT_SDK_STATUS(1, "初始化成功"),
    INIT_SDK_FAIL(0, "初始化失败"),
    SDK_NEED_UPGRADE(0, "SDK需要升级"),
    SDK_NO_NEED_UPGRADE(1, "SDK正常初始化");

    public int a;
    public String b;

    GlobalStatusEnum(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public static GlobalStatusEnum valueOfStatus(int i) {
        for (GlobalStatusEnum globalStatusEnum : values()) {
            if (i == globalStatusEnum.a) {
                return globalStatusEnum;
            }
        }
        return null;
    }

    public String getMsg() {
        return this.b;
    }

    public int getStatus() {
        return this.a;
    }

    public void setMsg(String str) {
        this.b = str;
    }

    public void setStatus(int i) {
        this.a = i;
    }
}
