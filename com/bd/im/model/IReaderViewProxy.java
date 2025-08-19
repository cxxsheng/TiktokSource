package com.bd.im.model;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public interface IReaderViewProxy {

    public interface Listener {
        void onError(int i, Bundle bundle);

        void onInfo(int i, Bundle bundle);

        void onReport(String str, JSONObject jSONObject);
    }

    View getRealView();

    void openBook(String str, String str2, String str3);

    void release();

    void setHeaderTabView(RecyclerView recyclerView);

    void setListener(Listener listener);

    public static final class DefaultImpls {
        public static /* synthetic */ void openBook$default(IReaderViewProxy iReaderViewProxy, String str, String str2, String str3, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    str2 = null;
                }
                if ((i & 4) != 0) {
                    str3 = null;
                }
                iReaderViewProxy.openBook(str, str2, str3);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openBook");
        }
    }
}
