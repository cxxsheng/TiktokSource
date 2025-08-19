package X;

import android.content.Context;
import android.graphics.RectF;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.settings.PlaySettings;

/* renamed from: X.18lk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21422118lk {
    PlayEntity getBindPlayEntity();

    Context getContext();

    ViewGroup getLayerForePlayContainer();

    ViewGroup getLayerMainContainer();

    ViewGroup getLayerRootContainer();

    Lifecycle getObservedLifecycle();

    PlayEntity getPlayEntity();

    PlaySettings getPlaySettings();

    RectF getTextureRealRectF();

    float getTextureScaleX();

    float getTextureScaleY();

    int getTextureViewHeight();

    int getTextureViewWidth();

    VideoStateInquirer getVideoStateInquirer();

    void registerVideoPlayListener(IVideoPlayListener iVideoPlayListener);

    void unregisterVideoPlayListener(IVideoPlayListener iVideoPlayListener);
}
