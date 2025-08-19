package com.bytedance.android.live.core.tetris.layout;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes34.dex */
public interface IViewPool {

    public static final class DefaultImpls {
    }

    boolean LIZ(int i);

    View LIZIZ(int i);

    int getCacheCount(int i);

    int getOffScreenCache();

    View inflate(int i, ViewGroup viewGroup, boolean z);

    void preInflateWithParentClass(int i, Class<? extends View> cls);

    /* renamed from: com.bytedance.android.live.core.tetris.layout.IViewPool$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ View inflate$default(IViewPool iViewPool, int i, ViewGroup viewGroup, boolean z, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    viewGroup = null;
                }
                if ((i2 & 4) != 0) {
                    z = true;
                }
                return iViewPool.inflate(i, viewGroup, z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflate");
        }
    }
}
