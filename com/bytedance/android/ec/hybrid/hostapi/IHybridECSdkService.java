package com.bytedance.android.ec.hybrid.hostapi;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.hybrid.service.IECFontService;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IHybridECSdkService {
    void LIZ();

    void LIZIZ(String str, JSONObject jSONObject);

    IECFontService LIZJ();

    View LIZLLL(Context context, int i, ViewGroup viewGroup);

    View LJ(FragmentActivity fragmentActivity, int i);

    int getHomePageMallSource();

    List getLynxBehaviors();

    void hideTaskBanner(String str);

    String showTaskBanner(Context context, Map<String, ? extends Object> map, FrameLayout frameLayout);

    void switchBannerVisible(String str, boolean z);
}
