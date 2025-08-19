package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskPriority;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceResponse;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.C2ActivityEntranceData;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog.ClickThroughDialogDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bS4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978130bS4 extends AbstractC978140bS5<C977880bRf> {
    public CommonResourceResponse LJIIJJI;
    public float LJIIL = AtomicTaskPriority.CommonDialogPriority.getPriority();

    @Override // X.AbstractC978990bTS
    public final float LIZIZ() {
        return this.LJIIL;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new AbstractC977890bRg(this) { // from class: X.0bRf
            public final CommonResourceResponse LIZLLL;

            @Override // X.InterfaceC979120bTf
            public final String getId() {
                return AtomicTaskProvider.feedCommonDialogTask.getTaskId();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "builder");
                this.LIZLLL = this.LJIIJJI;
            }

            @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
            public final void LJIIJ(C979040bTX context) {
                C977960bRn c977960bRnLIZ;
                MutableLiveData<CommonResourceDataStruct> mutableLiveData;
                List<PopupDataStruct> popupList;
                List<PopupDataStruct> bannerList;
                C980970bWe tabGuide;
                List<ClickThroughDialogDataStruct> pendantThroughPopUpList;
                Intrinsics.checkNotNullParameter(context, "context");
                Fragment fragment = context.LIZIZ;
                if (fragment != null && fragment.getActivity() != null && (c977960bRnLIZ = C976230bP0.LIZ(context.LIZIZ)) != null && (mutableLiveData = c977960bRnLIZ.d) != null) {
                    CommonResourceResponse commonResourceResponse = this.LIZLLL;
                    List<C2ActivityEntranceData> activityEntranceList = null;
                    if (commonResourceResponse != null) {
                        popupList = commonResourceResponse.getPopupList();
                    } else {
                        popupList = null;
                    }
                    CommonResourceResponse commonResourceResponse2 = this.LIZLLL;
                    if (commonResourceResponse2 != null) {
                        bannerList = commonResourceResponse2.getBannerList();
                    } else {
                        bannerList = null;
                    }
                    CommonResourceResponse commonResourceResponse3 = this.LIZLLL;
                    if (commonResourceResponse3 != null) {
                        tabGuide = commonResourceResponse3.getTabGuide();
                    } else {
                        tabGuide = null;
                    }
                    CommonResourceResponse commonResourceResponse4 = this.LIZLLL;
                    if (commonResourceResponse4 != null) {
                        pendantThroughPopUpList = commonResourceResponse4.getPendantThroughPopUpList();
                    } else {
                        pendantThroughPopUpList = null;
                    }
                    CommonResourceResponse commonResourceResponse5 = this.LIZLLL;
                    if (commonResourceResponse5 != null) {
                        activityEntranceList = commonResourceResponse5.getActivityEntranceList();
                    }
                    mutableLiveData.setValue(new CommonResourceDataStruct(true, popupList, bannerList, tabGuide, pendantThroughPopUpList, activityEntranceList, null, null, null));
                }
            }
        };
    }

    @Override // X.AbstractC978140bS5
    public final C978260bSH LJFF() {
        C978260bSH c978260bSH = new C978260bSH();
        c978260bSH.LJFF("dialog");
        c978260bSH.LJ("common_dialog");
        c978260bSH.LJI(2);
        return c978260bSH;
    }

    @Override // X.AbstractC978990bTS
    public final void LJ(float f) {
        this.LJIIL = f;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978990bTS<?> LIZLLL(AtomicTaskStruct struct) {
        Unit unit;
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            if (struct.getData() != null) {
                this.LJIIJJI = (CommonResourceResponse) GsonUtil.fromJson(struct.getData(), CommonResourceResponse.class);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.com16.po.fee17.ta.fee266", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return this;
        }
    }
}
