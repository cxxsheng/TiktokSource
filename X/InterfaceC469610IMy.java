package X;

import android.content.Context;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;

/* renamed from: X.0IMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC469610IMy {
    void LIZ(Error error, String str);

    String LIZIZ();

    void LIZJ(VideoModel videoModel, String str, boolean z);

    VideoModel LIZLLL();

    Context getContext();

    String getId();

    void onLog(String str);

    void onRetry(Error error);
}
