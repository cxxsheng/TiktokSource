package com.bytedance.android.btm.api.bst;

import android.view.View;

/* loaded from: classes47.dex */
public interface IBstDebugService {

    public static final class DefaultImpls {
    }

    void init(Object obj);

    boolean isOpen();

    void openDebug();

    void stopDebug();

    void testAlogUpload();

    void testErrorMonitor();

    void trackView(View view, int i);
}
