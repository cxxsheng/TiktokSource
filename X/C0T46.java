package X;

import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T46, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T46 extends C0T6T {
    public InterfaceC744940T3x LJ;

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
    }

    public C0T46() {
        super(null, PublishNodeTag.CREATE_AWEME, 2);
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        CreationData creationData;
        Object next;
        VideoPublishEditModel videoPublishEditModel;
        Object next2;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            creationData = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0T41) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T41)) {
            next = null;
        }
        C0T41 c0t41 = (C0T41) next;
        if (c0t41 != null) {
            videoPublishEditModel = c0t41.LIZ;
        } else {
            videoPublishEditModel = null;
        }
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C744950T3y) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C744950T3y)) {
            next2 = null;
        }
        C744950T3y c744950T3y = (C744950T3y) next2;
        if (c744950T3y != null) {
            creationData = c744950T3y.LIZ;
        }
        this.LJ = new C0TEP(videoPublishEditModel, creationData).LIZIZ(0);
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        C20350814dL gameTraceMonitor;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        InterfaceC744940T3x interfaceC744940T3x = this.LJ;
        InterfaceC744940T3x interfaceC744940T3x2 = null;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x = null;
        }
        interfaceC744940T3x.oo(AnchorStage.CREATE_AWEME, null);
        if (!EditorPerfOptSwitch.LIZ().getPublishTaskForbidAnchorNoteOpt()) {
            CreativeMonitorExperiment.LJII("anchor_stage_monitor", new ALambdaS900S0100000_16(this, 1175));
        }
        IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
        InterfaceC744940T3x interfaceC744940T3x3 = this.LJ;
        if (interfaceC744940T3x3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x3 = null;
        }
        String creationId = interfaceC744940T3x3.getEditContextModel().getCreationId();
        InterfaceC744940T3x interfaceC744940T3x4 = this.LJ;
        if (interfaceC744940T3x4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x4 = null;
        }
        String enterFrom = interfaceC744940T3x4.getEditReportModel().getEnterFrom();
        InterfaceC744940T3x interfaceC744940T3x5 = this.LJ;
        if (interfaceC744940T3x5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x5 = null;
        }
        String shootWay = interfaceC744940T3x5.getEditReportModel().getShootWay();
        InterfaceC744940T3x interfaceC744940T3x6 = this.LJ;
        if (interfaceC744940T3x6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x6 = null;
        }
        CommerceModel commerceModel = interfaceC744940T3x6.getCommerceModel();
        InterfaceC744940T3x interfaceC744940T3x7 = this.LJ;
        if (interfaceC744940T3x7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x7 = null;
        }
        MicroAppModel microAppModel = interfaceC744940T3x7.getMicroAppModel();
        InterfaceC744940T3x interfaceC744940T3x8 = this.LJ;
        if (interfaceC744940T3x8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x8 = null;
        }
        POIModel poiModel = interfaceC744940T3x8.getPoiModel();
        InterfaceC744940T3x interfaceC744940T3x9 = this.LJ;
        if (interfaceC744940T3x9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x9 = null;
        }
        iAVPublishServicePublishService.anchorMonitoringMob(creationId, enterFrom, shootWay, commerceModel, microAppModel, poiModel, interfaceC744940T3x9.getEditReportModel().getNonCommerceAnchor(), "create_aweme");
        IAVPublishService iAVPublishServicePublishService2 = AVExternalServiceImpl.LIZ().publishService();
        InterfaceC744940T3x interfaceC744940T3x10 = this.LJ;
        if (interfaceC744940T3x10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x10 = null;
        }
        iAVPublishServicePublishService2.anchorMonitoringTerminalMonitor(interfaceC744940T3x10.Ri());
        InterfaceC744940T3x interfaceC744940T3x11 = this.LJ;
        if (interfaceC744940T3x11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            interfaceC744940T3x11 = null;
        }
        Anchor anchor = interfaceC744940T3x11.getCommerceModel().getAnchor();
        if (anchor != null && anchor.getType() == 13017 && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && (gameTraceMonitor = iLiveOuterServiceLLLLLLIL.getGameTraceMonitor()) != null) {
            InterfaceC744940T3x interfaceC744940T3x12 = this.LJ;
            if (interfaceC744940T3x12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            } else {
                interfaceC744940T3x2 = interfaceC744940T3x12;
            }
            String creationId2 = interfaceC744940T3x2.getEditContextModel().getCreationId();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse");
            gameTraceMonitor.reportTraceEvent("video_promote", "active_promote", "publish_finish", creationId2, ((CreateBaseAwemeResponse) obj).itemAwemeId, null, null, null, null);
        }
    }
}
