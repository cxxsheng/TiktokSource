package X;

import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.List;

/* renamed from: X.13TF, reason: invalid class name */
/* loaded from: classes36.dex */
public interface C13TF {
    void onAddMediaList(String str, List<SimVideoUrlModel> list, boolean z);

    void onDestroyScene(String str);

    void onInsertMedia(String str, int i, List<SimVideoUrlModel> list);

    void onMoveMedia(String str, int i, int i2);

    void onMoveToScene(String str);

    void onRemoveMedia(String str, int i, int i2);
}
