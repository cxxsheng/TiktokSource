package X;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.property.ToolPerformanceRecordPowerStatistic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.AVRecordPowerMonitor;
import com.ss.android.ugc.aweme.sticker.mob.StickerMob;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0REr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696780REr extends C0RQ2 implements StickerViewStateListener, InterfaceC1826580xWX {
    public final ShortVideoContext b;
    public boolean c;
    public final Keva d;

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJI(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJJIIZ() {
        this.c = false;
    }

    @Override // X.InterfaceC1826580xWX
    public final boolean isShow() {
        return this.c;
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJIL() {
        if (!this.d.getBoolean("has_shown_dialog", false)) {
            this.c = true;
        }
    }

    @Override // X.C0RQ2
    public final void LJ() {
        EditReportModel editReportModel;
        StickerMob.LIZ(this.b);
        if (ToolPerformanceRecordPowerStatistic.LIZ()) {
            boolean z = AVRecordPowerMonitor.LIZ;
            AVRecordPowerMonitor.LJ(this.b);
        }
        ShortVideoContext shortVideoContext = this.b;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            editReportModel.setCurrentEffect("");
        }
        C677990Qbq.LJ(this.b, "tool_record_prop", "cancel_prop");
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LIZIZ(View stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        LJIL();
    }

    public C696780REr(ShortVideoContext shortVideoContext) {
        this.b = shortVideoContext;
        Keva repo = Keva.getRepo("compliance_dialog_confirmed");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.d = repo;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJII(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.d.getBoolean("has_shown_dialog", false)) {
            this.c = false;
        }
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EditReportModel editReportModel3;
        String currentEffect;
        String currentEffect2;
        EditReportModel editReportModel4;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        ShortVideoContext shortVideoContext = this.b;
        Triple tripleLIZIZ = null;
        if (shortVideoContext != null && (editReportModel3 = shortVideoContext.getEditReportModel()) != null && (currentEffect = editReportModel3.getCurrentEffect()) != null && currentEffect.length() != 0) {
            ShortVideoContext shortVideoContext2 = this.b;
            if (shortVideoContext2 != null && (editReportModel4 = shortVideoContext2.getEditReportModel()) != null) {
                currentEffect2 = editReportModel4.getCurrentEffect();
            } else {
                currentEffect2 = null;
            }
            if (!TextUtils.equals(currentEffect2, session.LIZ.getEffectId())) {
                StickerMob.LIZ(this.b);
                if (ToolPerformanceRecordPowerStatistic.LIZ()) {
                    boolean z = AVRecordPowerMonitor.LIZ;
                    tripleLIZIZ = AVRecordPowerMonitor.LJ(this.b);
                }
            }
        }
        if (ToolPerformanceRecordPowerStatistic.LIZ() && AVRecordPowerMonitor.LIZ && !CreativeMonitorExperiment.LIZ("tool_performance_record_power_consumption")) {
            if (tripleLIZIZ == null) {
                tripleLIZIZ = AVRecordPowerMonitor.LIZIZ(C765500Tth.LIZIZ());
            }
            AVRecordPowerMonitor.LIZJ = C0RIO.LIZ(AVRecordPowerMonitor.LIZJ, System.currentTimeMillis(), ((Number) tripleLIZIZ.getFirst()).floatValue(), ((Number) tripleLIZIZ.getSecond()).intValue(), ((Number) tripleLIZIZ.getThird()).intValue(), AVRecordPowerMonitor.LIZJ(C765500Tth.LIZIZ()), 0L, 0L, 0.0f, 0, 0, false, 0L, 0L, 0L, 32736);
        }
        ShortVideoContext shortVideoContext3 = this.b;
        if (shortVideoContext3 != null && (editReportModel2 = shortVideoContext3.getEditReportModel()) != null) {
            editReportModel2.setEffectUseTime(System.currentTimeMillis());
        }
        ShortVideoContext shortVideoContext4 = this.b;
        if (shortVideoContext4 != null && (editReportModel = shortVideoContext4.getEditReportModel()) != null) {
            editReportModel.setCurrentEffect(session.LIZ.getEffectId());
        }
        C677990Qbq.LJ(this.b, "tool_record_prop", "use_prop");
    }
}
