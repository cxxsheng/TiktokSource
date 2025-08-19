package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel;
import java.util.List;

/* renamed from: X.1C60, reason: invalid class name */
/* loaded from: classes43.dex */
public interface C1C60 extends C1C64 {
    void LIZ(C492120JBn c492120JBn, C1C62 c1c62, GamePanelModel gamePanelModel);

    void hide();

    void onDestroy();

    void setCurrentAppContext(BdpAppContext bdpAppContext);

    void setData(List<C492110JBm> list);
}
