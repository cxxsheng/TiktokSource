package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;

/* renamed from: X.0RSX, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0RSX {
    void LIZ();

    void LIZIZ(CreationData creationData);

    C535330KsK LIZJ();

    String LIZLLL(String str);

    C790330Use LJ(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner);

    void LJFF(ViewGroup viewGroup, String str);

    void LJI();

    boolean enableFontScaleModeInCamera();

    boolean enableFontScaleModeOutCamera();

    float fontScale();

    Gson getGson();

    boolean isFontScaleMode();

    boolean isZoomView();

    float viewZoomRatio();

    void zoomView(View view, boolean z);

    void zoomViewGroup(ViewGroup viewGroup, boolean z, boolean z2);
}
