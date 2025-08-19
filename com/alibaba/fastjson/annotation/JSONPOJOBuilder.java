package com.alibaba.fastjson.annotation;

/* loaded from: classes49.dex */
public @interface JSONPOJOBuilder {
    String buildMethod() default "build";

    String withPrefix() default "with";
}
