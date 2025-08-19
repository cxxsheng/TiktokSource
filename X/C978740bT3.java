package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskPriority;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.HalfScreenDialogOpenParams;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bT3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978740bT3 extends AbstractC978140bS5<C978240bSF> {
    public float LJIIJJI = AtomicTaskPriority.HalfScreenDialogPriority.getPriority();
    public NearbyBottomDialogStruct LJIIL;
    public String LJIILIIL;
    public JSONObject LJIILJJIL;

    @Override // X.AbstractC978990bTS
    public final float LIZIZ() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new C978240bSF(this);
    }

    @Override // X.AbstractC978140bS5
    public final C978260bSH LJFF() {
        C978260bSH c978260bSH = new C978260bSH();
        c978260bSH.LJFF("half_dialog");
        c978260bSH.LJ("default");
        c978260bSH.LJI(2);
        return c978260bSH;
    }

    @Override // X.AbstractC978990bTS
    public final void LJ(float f) {
        this.LJIIJJI = f;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978990bTS<?> LIZLLL(AtomicTaskStruct struct) {
        NearbyBottomDialogStruct guideContext;
        String diamondUpdateInfo;
        NearbyBottomDialogStruct nearbyBottomDialogStruct;
        NearbyHalfScreenStruct nearbyHalfScreenStructCopy;
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            Unit unit = null;
            JSONObject renderCompletedParams = null;
            if (struct.getData() != null) {
                HalfScreenDialogOpenParams halfScreenDialogOpenParams = (HalfScreenDialogOpenParams) GsonUtil.fromJson(struct.getData(), HalfScreenDialogOpenParams.class);
                if (halfScreenDialogOpenParams != null) {
                    guideContext = halfScreenDialogOpenParams.getGuideContext();
                } else {
                    guideContext = null;
                }
                this.LJIIL = guideContext;
                if (C1000490c28.LIZJ() && (nearbyBottomDialogStruct = this.LJIIL) != null) {
                    NearbyHalfScreenStruct halfScreen = nearbyBottomDialogStruct.getHalfScreen();
                    if (halfScreen != null) {
                        nearbyHalfScreenStructCopy = halfScreen.copy(halfScreen.contentUrl, halfScreen.nativeViewType, halfScreen.originHeightPercent, halfScreen.maxHeightPercent, 0, halfScreen.id, halfScreen.requestSource, halfScreen.fixHeight, halfScreen.arrowXOffset, 1, halfScreen.arrowColor, halfScreen.nativeCloseBtn, halfScreen.groupId, halfScreen.nativeCloseStyle, halfScreen.diamondCardHeight, halfScreen.sendViewAppeared, halfScreen.needHighlightFeed, halfScreen.sendBackEvent, halfScreen.halfClosedAction, halfScreen.halfShowedAction, null, halfScreen.bubbleGuideScene, halfScreen.appendCommonParams, halfScreen.forceDragBarStyle, halfScreen.gesturesInfo, halfScreen.paddingTop, halfScreen.windowHeightConfig, halfScreen.trackParams, halfScreen.moduleId, halfScreen.containerType);
                    } else {
                        nearbyHalfScreenStructCopy = null;
                    }
                    nearbyBottomDialogStruct.setHalfScreen(nearbyHalfScreenStructCopy);
                }
                if (halfScreenDialogOpenParams == null) {
                    diamondUpdateInfo = null;
                } else {
                    diamondUpdateInfo = halfScreenDialogOpenParams.getDiamondUpdateInfo();
                }
                this.LJIILIIL = diamondUpdateInfo;
                if (halfScreenDialogOpenParams != null) {
                    renderCompletedParams = halfScreenDialogOpenParams.getRenderCompletedParams();
                }
                this.LJIILJJIL = renderCompletedParams;
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.hal9", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return this;
        }
    }
}
