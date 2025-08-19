package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityUserList;
import com.bytedance.android.live.broadcast.preview.jsb.PaidPreviewVisibilityOptionsMethod;
import com.bytedance.android.live.broadcast.preview.ui.replay.ReplayToolbarVisibilitySettingBehavior;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.Observable;

/* renamed from: X.0nUH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1440780nUH {
    void LIZ(Fragment fragment);

    ReplayToolbarVisibilitySettingBehavior LIZIZ(Context context, Episode episode);

    Observable<C941030aUE<StartLiveVisibilityUserList>> LIZJ(int i);

    View LIZLLL();

    Widget LJ(int i);

    PaidPreviewVisibilityOptionsMethod getPaidPreviewVisibilityOptionsMethod();

    void release();
}
