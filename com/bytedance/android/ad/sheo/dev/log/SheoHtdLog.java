package com.bytedance.android.ad.sheo.dev.log;

import com.bytedance.news.common.service.manager.IService;

/* loaded from: classes40.dex */
public interface SheoHtdLog extends IService {
    void d(String str, Object obj);

    void e(String str, Object obj, Throwable th);

    void i(String str, Object obj);

    void v(String str, Object obj);

    void w(String str, Object obj, Throwable th);
}
