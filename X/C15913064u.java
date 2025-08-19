package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15913064u extends AbstractC15943065y<C1567305y8> {
    @Override // X.AbstractC15943065y
    public final List LIZ(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        ArrayList arrayList = new ArrayList();
        arrayList.add(layerContext2.getElementList().getBroadcastToolbar());
        arrayList.add(layerContext2.getElementList().getComment());
        arrayList.add(layerContext2.getElementList().getPortraitRoomTopNavigator());
        arrayList.add(layerContext2.getElementList().getSandboxWaterMark());
        if (new SSettingKey<Boolean>() { // from class: X.065u
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            arrayList.add(layerContext2.getElementList().getDigg());
        }
        arrayList.add(layerContext2.getElementList().getNetSpeedMonitor());
        arrayList.add(layerContext2.getElementList().getAnchorStatusPanel());
        arrayList.add(layerContext2.getElementList().getAnchorStatusPanelEntrance());
        arrayList.add(layerContext2.getElementList().getAnchorSilenceStatus());
        arrayList.add(layerContext2.getElementList().getPortraitPublicScreen());
        arrayList.add(layerContext2.getElementList().getIllegalLoading());
        arrayList.add(layerContext2.getElementList().getRoomNotify());
        arrayList.add(layerContext2.getElementList().getPortraitCarnivalBarrage());
        arrayList.add(layerContext2.getElementList().getWelfareAnchorService());
        arrayList.add(layerContext2.getElementList().getProfileServiceWidget());
        arrayList.add(C15909064q.LJJIJIIJIL);
        arrayList.add(C15909064q.LJJLIIIJL);
        arrayList.add(C15909064q.LJJLL);
        arrayList.add(C15909064q.LJJLIL);
        arrayList.add(C15909064q.LJJLJ);
        arrayList.add(C15909064q.LJLJJL);
        arrayList.add(C15909064q.LJLJLJ);
        arrayList.add(C15909064q.LJJLJLI);
        arrayList.add(C15909064q.LJLIIIL);
        arrayList.add(C15909064q.LJLIL);
        arrayList.add(C15909064q.LJJJJZ);
        arrayList.add(C15909064q.LJLJI);
        arrayList.add(C15909064q.LJLILLLLZI);
        arrayList.add(C15909064q.LJLIIL);
        arrayList.add(C15909064q.LJJLIIIJLJLI);
        arrayList.add(C15909064q.LJJJJI);
        arrayList.add(C15909064q.LJJJJZI);
        arrayList.add(C15909064q.LJJJLIIL);
        arrayList.add(C15909064q.LJJZZI);
        arrayList.add(C15909064q.LJJJZ);
        arrayList.add(C15909064q.LJZI);
        arrayList.add(C15909064q.LLFF);
        arrayList.add(C15909064q.LLFFF);
        arrayList.add(C15909064q.LLFII);
        arrayList.add(C15909064q.LJLJJI);
        arrayList.add(C15909064q.LJJLIIIJJIZ);
        arrayList.add(C15909064q.LJLJLLL);
        arrayList.add(C15909064q.LJJJI);
        arrayList.add(C15909064q.LJJJJIZL);
        arrayList.add(C15909064q.LJLJJLL);
        arrayList.add(C15909064q.LLF);
        arrayList.add(C15909064q.LJJJJ);
        arrayList.add(C15909064q.LJJIZ);
        arrayList.add(C15909064q.LJJIJLIJ);
        arrayList.add(C15909064q.LJJIJIL);
        arrayList.add(C15909064q.LJJJ);
        arrayList.add(C15909064q.LJLJL);
        arrayList.add(C15909064q.LJL);
        arrayList.add(C15909064q.LJJLIIJ);
        arrayList.add(C15909064q.LJJJIL);
        arrayList.add(C15909064q.LJJJJLI);
        arrayList.add(C15909064q.LJJJJLL);
        arrayList.add(C15909064q.LJJJLL);
        arrayList.add(C15909064q.LJJJLZIJ);
        arrayList.add(C15909064q.LJJJJL);
        arrayList.add(C15909064q.LJJL);
        arrayList.add(C15909064q.LJJLI);
        arrayList.add(C15909064q.LJJZZIII);
        arrayList.add(C15909064q.LJJLIIIIJ);
        arrayList.add(C15909064q.LJLL);
        arrayList.add(C15909064q.LJJLIIIJ);
        arrayList.add(C15909064q.LJLLI);
        arrayList.add(C15909064q.LJLLILLLL);
        arrayList.add(C15909064q.LJLLJ);
        arrayList.add(C15909064q.LJLLL);
        arrayList.add(C15909064q.LJLLLL);
        arrayList.add(C15909064q.LJLLLLLL);
        arrayList.add(C15909064q.LJJIJL);
        arrayList.add(C15909064q.LJLZ);
        arrayList.add(C15909064q.LJZ);
        arrayList.add(C15909064q.LJJJJJ);
        arrayList.add(C15909064q.LJJJJJL);
        arrayList.add(C15909064q.LJJLIIIJJI);
        arrayList.add(C15909064q.LJLI);
        arrayList.add(C15909064q.LJJLIIIJLLLLLLLZ);
        arrayList.add(C15909064q.LLD);
        arrayList.add(C15909064q.LL);
        return arrayList;
    }
}
