package com.bytedance.android.ad.rewarded.draw;

import X.AbstractC21460118rs;
import X.C21458818rf;
import X.C21459618rn;
import X.InterfaceC21459018rh;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.sdk.IFragmentCloseListenerInner;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RewardAdDrawFragmentFactory implements IRewardAdDrawFragmentFactory {
    @Override // com.bytedance.android.ad.rewarded.draw.IRewardAdDrawFragmentFactory
    public final boolean LIZ(VideoCacheModel videoCacheModel) {
        return C21458818rf.LIZ(videoCacheModel);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.18re] */
    @Override // com.bytedance.android.ad.rewarded.draw.IRewardAdDrawFragmentFactory
    public final RewardAdDrawFragment LIZIZ(VideoCacheModel videoCacheModel, IFragmentCloseListenerInner iFragmentCloseListenerInner, C21459618rn c21459618rn) {
        if (videoCacheModel == null || iFragmentCloseListenerInner == null || !LIZ(videoCacheModel)) {
            return null;
        }
        InterfaceC21459018rh[] interfaceC21459018rhArr = new InterfaceC21459018rh[2];
        if (videoCacheModel.getDrawBizInfo() != null) {
            BDAServiceManager.getService(AbstractC21460118rs.class, null);
        }
        interfaceC21459018rhArr[0] = null;
        interfaceC21459018rhArr[1] = videoCacheModel.getClientDrawLifeCycleDepend();
        return new RewardAdDrawFragment(videoCacheModel, iFragmentCloseListenerInner, c21459618rn, new InterfaceC21459018rh(CollectionsKt__CollectionsKt.listOf((Object[]) interfaceC21459018rhArr)) { // from class: X.18re
            public final List<InterfaceC21459018rh> LIZ;

            @Override // X.InterfaceC21459018rh
            public final void onCreate() {
                for (InterfaceC21459018rh interfaceC21459018rh : this.LIZ) {
                    if (interfaceC21459018rh != null) {
                        interfaceC21459018rh.onCreate();
                    }
                }
            }

            @Override // X.InterfaceC21459018rh
            public final void onDestroy() {
                for (InterfaceC21459018rh interfaceC21459018rh : this.LIZ) {
                    if (interfaceC21459018rh != null) {
                        interfaceC21459018rh.onDestroy();
                    }
                }
            }

            @Override // X.InterfaceC21459018rh
            public final void onPause() {
                for (InterfaceC21459018rh interfaceC21459018rh : this.LIZ) {
                    if (interfaceC21459018rh != null) {
                        interfaceC21459018rh.onPause();
                    }
                }
            }

            @Override // X.InterfaceC21459018rh
            public final void onResume() {
                for (InterfaceC21459018rh interfaceC21459018rh : this.LIZ) {
                    if (interfaceC21459018rh != null) {
                        interfaceC21459018rh.onResume();
                    }
                }
            }

            @Override // X.InterfaceC21459018rh
            public final void onStart() {
                for (InterfaceC21459018rh interfaceC21459018rh : this.LIZ) {
                    if (interfaceC21459018rh != null) {
                        interfaceC21459018rh.onStart();
                    }
                }
            }

            @Override // X.InterfaceC21459018rh
            public final void onStop() {
                for (InterfaceC21459018rh interfaceC21459018rh : this.LIZ) {
                    if (interfaceC21459018rh != null) {
                        interfaceC21459018rh.onStop();
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(depends, "depends");
                this.LIZ = depends;
            }
        });
    }
}
