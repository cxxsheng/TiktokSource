package X;

import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelKevaHelper;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686850ttA implements InterfaceC934060aIz<C1701930uHU, C0YXF> {
    @Override // X.InterfaceC934060aIz
    public final Class<C0YXF> LIZ() {
        return C0YXF.class;
    }

    @Override // X.InterfaceC934060aIz
    public final C1701930uHU LIZIZ(C0M4N dispatcher, C1701930uHU c1701930uHU, C0YXF c0yxf) {
        C1701930uHU data = c1701930uHU;
        C0YXF action = c0yxf;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action.LIZ != C1686790tt4.LIZ) {
            List<C2Model> list = data.LIZJ;
            ArrayList arrayList = new ArrayList();
            for (Object objLJIIJ : list) {
                if (objLJIIJ instanceof MLChannelPlayableCardModel) {
                    objLJIIJ = MLChannelPlayableCardModel.LJIIJ((MLChannelPlayableCardModel) objLJIIJ, null, action.LIZ, false, 0, 29);
                }
                if (objLJIIJ != null) {
                    arrayList.add(objLJIIJ);
                }
            }
            C1701930uHU c1701930uHULIZ = C1701930uHU.LIZ(data, false, false, arrayList, 11);
            boolean z = C1686790tt4.LIZ;
            MLChannelKevaHelper.LIZ().storeBoolean("last_playable_card_mute_state", action.LIZ);
            boolean z2 = action.LIZ;
            C1686790tt4.LIZ = z2;
            dispatcher.Ej0(new C1686860ttB(z2), false);
            return c1701930uHULIZ;
        }
        return data;
    }
}
