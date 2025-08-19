package com.bytedance.android.ec.opt.asyncInflate;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.List;

/* loaded from: classes53.dex */
public interface ICachedAsyncInflater extends LifecycleObserver {

    public interface RecycledView {

        public static final class DefaultImpls {
            public static void recycle(RecycledView recycledView) {
            }
        }

        void recycle();
    }

    public interface ViewCreator {
        View createView(Activity activity);
    }

    CachedInflateTransaction asyncInflate();

    void destroy();

    void destroy(String str);

    void destroy(List<String> list);

    View getView(int i, ViewGroup viewGroup, boolean z);

    View getView(String str, ViewCreator viewCreator);

    int getViewCount(Object obj);

    boolean hasView(Object obj);

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    void onDestroy();

    public static final class DefaultImpls {
        public static /* synthetic */ View getView$default(ICachedAsyncInflater iCachedAsyncInflater, String str, ViewCreator viewCreator, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    viewCreator = null;
                }
                return iCachedAsyncInflater.getView(str, viewCreator);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getView");
        }
    }
}
