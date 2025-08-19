package X;

import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Gpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC431740Gpd {
    void LIZ(List<String> list, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener);

    void LIZIZ(List<String> list, boolean z, Map<String, String> map, IFetchEffectListListener iFetchEffectListListener);

    void LIZLLL(Effect effect);

    void LJFF(C431710Gpa c431710Gpa, C707150Rhm c707150Rhm);

    void fetchEffect(Effect effect, IFetchEffectListener iFetchEffectListener);
}
