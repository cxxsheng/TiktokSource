package com.bytedance.android.gamecp.host_api.cloudgame;

import X.C502380JgH;
import java.io.Serializable;

/* loaded from: classes5.dex */
public interface PublishListener extends Serializable {
    public static final C502380JgH Companion = new Object() { // from class: X.0JgH
    };

    public static final class DefaultImpls {
        public static void onFinish(PublishListener publishListener, int i) {
        }
    }

    void onFinish(int i);
}
