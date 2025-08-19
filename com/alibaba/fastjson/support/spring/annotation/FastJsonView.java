package com.alibaba.fastjson.support.spring.annotation;

/* loaded from: classes49.dex */
public @interface FastJsonView {
    FastJsonFilter[] exclude() default {};

    FastJsonFilter[] include() default {};
}
