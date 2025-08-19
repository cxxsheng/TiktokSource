package X;

import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686870ttC implements InterfaceC934060aIz<C1701930uHU, C0M4M> {
    @Override // X.InterfaceC934060aIz
    public final Class<C0M4M> LIZ() {
        return C0M4M.class;
    }

    @Override // X.InterfaceC934060aIz
    public final C1701930uHU LIZIZ(C0M4N dispatcher, C1701930uHU c1701930uHU, C0M4M c0m4m) {
        C1701930uHU c1701930uHULIZ;
        String aid;
        C1701930uHU data = c1701930uHU;
        C0M4M action = c0m4m;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(action, "action");
        if (C2384211IEu.LIZIZ.LJIIIZ()) {
            List<C2Model> list = data.LIZJ;
            ArrayList arrayList = new ArrayList();
            for (Object objLJIIJ : list) {
                if (objLJIIJ instanceof MLChannelPlayableCardModel) {
                    MLChannelPlayableCardModel mLChannelPlayableCardModel = (MLChannelPlayableCardModel) objLJIIJ;
                    if (Intrinsics.areEqual(mLChannelPlayableCardModel.a.getAid(), action.LIZ)) {
                        if (!action.LIZIZ) {
                            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS844S0100000_13(action, 641));
                        }
                        objLJIIJ = MLChannelPlayableCardModel.LJIIJ(mLChannelPlayableCardModel, null, false, action.LIZIZ, 0, 23);
                    }
                }
                if (objLJIIJ != null) {
                    arrayList.add(objLJIIJ);
                }
            }
            c1701930uHULIZ = C1701930uHU.LIZ(data, false, false, arrayList, 11);
        } else {
            List<C2Model> list2 = data.LIZJ;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                C2Model c2Model = (C2Model) obj;
                if (!(c2Model instanceof MLChannelPlayableCardModel) || !Intrinsics.areEqual(action.LIZ, ((MLChannelPlayableCardModel) c2Model).a.getAid())) {
                    arrayList2.add(obj);
                }
            }
            c1701930uHULIZ = C1701930uHU.LIZ(data, false, false, arrayList2, 11);
        }
        List<C2Model> list3 = c1701930uHULIZ.LIZJ;
        ArrayList arrayList3 = new ArrayList();
        for (Object objLIZIZ : list3) {
            if (objLIZIZ instanceof MLChannelStaticCardModel) {
                MLChannelStaticCardModel mLChannelStaticCardModel = (MLChannelStaticCardModel) objLIZIZ;
                Aweme aweme = mLChannelStaticCardModel.a;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, action.LIZ)) {
                    if (!action.LIZIZ) {
                        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS538S0200000_13(action, mLChannelStaticCardModel, 49));
                    }
                    objLIZIZ = MLChannelStaticCardModel.LIZIZ(mLChannelStaticCardModel, 0, action.LIZIZ, 11);
                }
            }
            if (objLIZIZ != null) {
                arrayList3.add(objLIZIZ);
            }
        }
        return C1701930uHU.LIZ(c1701930uHULIZ, false, false, arrayList3, 11);
    }
}
