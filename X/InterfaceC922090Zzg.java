package X;

import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import java.util.Map;

/* renamed from: X.0Zzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC922090Zzg {
    void LIZ(View view, Room room, VHPreviewContext vHPreviewContext, Map map, boolean z);

    void LIZIZ();

    void onHolderPause();

    void onHolderResume();

    void onPause();

    void onViewHolderSelected(int i);

    void onViewHolderUnSelected();

    void unBind();

    void update();
}
