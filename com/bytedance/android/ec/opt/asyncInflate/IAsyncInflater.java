package com.bytedance.android.ec.opt.asyncInflate;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes53.dex */
public interface IAsyncInflater {
    InflateTransaction asyncInflate();

    View getView(int i, ViewGroup viewGroup, boolean z);

    int getViewCount(int i);

    boolean hasView(int i);

    InflateTransaction syncInflate();

    public static final class DefaultImpls {
        public static /* synthetic */ View getView$default(IAsyncInflater iAsyncInflater, int i, ViewGroup viewGroup, boolean z, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    viewGroup = null;
                }
                if ((i2 & 4) != 0) {
                    z = false;
                }
                return iAsyncInflater.getView(i, viewGroup, z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getView");
        }
    }
}
