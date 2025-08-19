package com.bytedance.android.livehostapi.business.depend.livead;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes23.dex */
public interface ILiveFeedbackManager {

    public interface Callback {
        void onFeedbackSubmitted();
    }

    boolean addFeedbackView(View view, ViewGroup viewGroup, List<View> list, JSONArray jSONArray, JSONArray jSONArray2, Callback callback);

    boolean enableOptionsStyle();

    void showFeedbackView();
}
