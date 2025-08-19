package com.bytedance.android.live.revlink.link.biz.service;

import X.C20900316jm;
import X.InterfaceC20523115Cg;
import X.InterfaceC20908616l7;
import X.InterfaceC20910516lQ;
import X.InterfaceC20912116lg;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.link.biz.multipkcomponent.MultiAnchorPkComponent;
import com.bytedance.android.live.revlink.link.biz.multipkcomponent.MultiAnchorTeamPkComponent;
import com.bytedance.android.live.revlink.link.biz.multipkcomponent.MultiBreakThroughComponent;
import com.bytedance.android.live.revlink.link.biz.multipkcomponent.MultiSurvivalBattleComponent;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiPKComponent$attach$1 extends FunctionReferenceImpl implements Function1<PlayMode, Unit> {
    public MultiPKComponent$attach$1(Object obj) {
        super(1, obj, MultiPKComponent.class, "onPlayModeChange", "onPlayModeChange(Lcom/bytedance/android/live/revlink/impl/multianchor/constants/PlayMode;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PlayMode playMode) {
        invoke2(playMode);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PlayMode playMode) {
        Map<String, Long> mapJ0;
        InterfaceC20908616l7 interfaceC20908616l7LJJJJLL;
        InterfaceC20908616l7 interfaceC20908616l7LJJJJLL2;
        InterfaceC20523115Cg multiAnchorPkComponent;
        MultiPKComponent multiPKComponent = (MultiPKComponent) this.receiver;
        multiPKComponent.getClass();
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(multiPKComponent);
        if (interfaceC20912116lgLJJL != null) {
            InterfaceC20910516lQ battleSettings = interfaceC20912116lgLJJL.getBattleSettings();
            if (battleSettings != null) {
                if (playMode == PlayMode.PERSONAL_PK) {
                    multiPKComponent.LIZ(playMode);
                    InterfaceC20912116lg interfaceC20912116lgLJJL2 = C20900316jm.LJJL(multiPKComponent);
                    if (interfaceC20912116lgLJJL2 != null && (interfaceC20908616l7LJJJJLL2 = C20900316jm.LJJJJLL(multiPKComponent)) != null && battleSettings.getDuration() > 0 && multiPKComponent.f == null) {
                        if (interfaceC20912116lgLJJL2.LJJLI() && interfaceC20912116lgLJJL2.dc1() != null) {
                            multiAnchorPkComponent = new MultiBreakThroughComponent(multiPKComponent.a, multiPKComponent.b, interfaceC20912116lgLJJL2, interfaceC20908616l7LJJJJLL2.t90(), interfaceC20912116lgLJJL2.dc1(), multiPKComponent.c);
                        } else if (interfaceC20908616l7LJJJJLL2.xi()) {
                            multiAnchorPkComponent = new MultiSurvivalBattleComponent(multiPKComponent.a, multiPKComponent.b, interfaceC20912116lgLJJL2, interfaceC20908616l7LJJJJLL2.t90());
                        } else {
                            multiAnchorPkComponent = new MultiAnchorPkComponent(multiPKComponent.a, multiPKComponent.b, interfaceC20912116lgLJJL2, interfaceC20908616l7LJJJJLL2.t90());
                        }
                        multiPKComponent.f = multiAnchorPkComponent;
                        multiAnchorPkComponent.LIZIZ();
                    }
                }
                InterfaceC20908616l7 interfaceC20908616l7LJJJJLL3 = C20900316jm.LJJJJLL(multiPKComponent);
                if (interfaceC20908616l7LJJJJLL3 != null) {
                    mapJ0 = interfaceC20908616l7LJJJJLL3.j0();
                } else {
                    mapJ0 = null;
                }
                if (playMode == PlayMode.TEAM_PK && mapJ0 != null) {
                    multiPKComponent.LIZ(playMode);
                    InterfaceC20912116lg interfaceC20912116lgLJJL3 = C20900316jm.LJJL(multiPKComponent);
                    if (interfaceC20912116lgLJJL3 != null && (interfaceC20908616l7LJJJJLL = C20900316jm.LJJJJLL(multiPKComponent)) != null && battleSettings.getDuration() > 0 && multiPKComponent.f == null) {
                        MultiAnchorTeamPkComponent multiAnchorTeamPkComponent = new MultiAnchorTeamPkComponent(multiPKComponent.a, multiPKComponent.b, interfaceC20912116lgLJJL3, interfaceC20908616l7LJJJJLL.t90());
                        multiPKComponent.f = multiAnchorTeamPkComponent;
                        multiAnchorTeamPkComponent.LIZIZ();
                    }
                }
            }
            if (playMode == null) {
                multiPKComponent.LIZ(null);
            }
        }
    }
}
