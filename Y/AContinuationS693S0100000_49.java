package Y;

import X.C041T;
import X.C084F;
import X.C1002310c54;
import X.C2285481ERb;
import X.C2295061Elh;
import X.InterfaceC2280441E7r;
import X.InterfaceC2295071Eli;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.widget.crop.CustomCoverCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomEmojiCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomPortraitCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomThemeCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomVipGiftCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomVipGiftNPCropFragment;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.poi.model.InStoreCouponMerchantUserInfo;
import com.ss.android.ugc.aweme.poi.model.InStoreCouponPage;
import com.ss.android.ugc.aweme.poi.model.ToastType;
import com.ss.android.ugc.aweme.poi.model.UserCouponCommitResponse;
import com.ss.android.ugc.aweme.poi.widget.UserCouponDialog;
import java.io.File;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AContinuationS693S0100000_49 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            default:
                return null;
        }
    }

    public AContinuationS693S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$7(AContinuationS693S0100000_49 aContinuationS693S0100000_49, Task task) {
        InterfaceC2280441E7r interfaceC2280441E7r = (InterfaceC2280441E7r) aContinuationS693S0100000_49.l0;
        if (task.getResult() != null) {
            interfaceC2280441E7r.LIZ((C2285481ERb) task.getResult());
            return null;
        }
        return null;
    }

    public static final Object then$2(AContinuationS693S0100000_49 aContinuationS693S0100000_49, Task task) {
        String str;
        if (task.isCompleted() && (str = ((C2295061Elh) task.getResult()).LIZ) != null && str.length() != 0) {
            ((CustomPortraitCropFragment) aContinuationS693S0100000_49.l0).getPortraitBackground(new File(((C2295061Elh) task.getResult()).LIZ));
        } else {
            if (task.isCompleted()) {
                ToastUtil.centerToast(((C2295061Elh) task.getResult()).LIZIZ);
            } else {
                ALogger.e("CustomPanelCropFragment", "saveToFile task failed");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveToFile task failed, task complete status:");
            sb.append(task.isCompleted());
            Exception exc = new Exception(StringBuilderCache.release(sb));
            InterfaceC2295071Eli mCropCallback = ((CustomPortraitCropFragment) aContinuationS693S0100000_49.l0).getMCropCallback();
            if (mCropCallback != null) {
                mCropCallback.LIZJ(exc);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS693S0100000_49 aContinuationS693S0100000_49, Task task) {
        String str;
        ((CustomThemeCropFragment) aContinuationS693S0100000_49.l0).hideSavingLoading();
        if (task.isCompleted() && (str = ((C2295061Elh) task.getResult()).LIZ) != null && str.length() != 0) {
            InterfaceC2295071Eli mCropCallback = ((CustomThemeCropFragment) aContinuationS693S0100000_49.l0).getMCropCallback();
            if (mCropCallback != null) {
                mCropCallback.LIZLLL(new File(((C2295061Elh) task.getResult()).LIZ), ((CustomThemeCropFragment) aContinuationS693S0100000_49.l0).mUpLoadListener, 0);
                return null;
            }
            return null;
        }
        if (task.isCompleted()) {
            ToastUtil.centerToast(((C2295061Elh) task.getResult()).LIZIZ);
        } else {
            ALogger.e(CustomThemeCropFragment.TAG, "saveToFile task failed");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveToFile task failed,task complete status:");
        sb.append(task.isCompleted());
        Exception exc = new Exception(StringBuilderCache.release(sb));
        InterfaceC2295071Eli mCropCallback2 = ((CustomThemeCropFragment) aContinuationS693S0100000_49.l0).getMCropCallback();
        if (mCropCallback2 == null) {
            return null;
        }
        mCropCallback2.LIZJ(exc);
        return null;
    }

    public static final Object then$0(AContinuationS693S0100000_49 aContinuationS693S0100000_49, Task task) {
        String str;
        ((CustomCoverCropFragment) aContinuationS693S0100000_49.l0).hideSavingLoading();
        if (task.isCompleted() && (str = ((C2295061Elh) task.getResult()).LIZ) != null && str.length() != 0) {
            InterfaceC2295071Eli mCropCallback = ((CustomCoverCropFragment) aContinuationS693S0100000_49.l0).getMCropCallback();
            if (mCropCallback != null) {
                mCropCallback.LIZLLL(new File(((C2295061Elh) task.getResult()).LIZ), null, 0);
            }
            ((CustomCoverCropFragment) aContinuationS693S0100000_49.l0).dismiss();
        } else {
            if (task.isCompleted()) {
                ToastUtil.centerToast(((C2295061Elh) task.getResult()).LIZIZ);
            } else {
                ALogger.e("CropFragment", "saveToFile task failed");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveToFile task failed,task complete status:");
            sb.append(task.isCompleted());
            Exception exc = new Exception(StringBuilderCache.release(sb));
            InterfaceC2295071Eli mCropCallback2 = ((CustomCoverCropFragment) aContinuationS693S0100000_49.l0).getMCropCallback();
            if (mCropCallback2 != null) {
                mCropCallback2.LIZJ(exc);
                return null;
            }
        }
        return null;
    }

    public static final Object then$1(AContinuationS693S0100000_49 aContinuationS693S0100000_49, Task task) {
        String str;
        ((CustomEmojiCropFragment) aContinuationS693S0100000_49.l0).hideSavingLoading();
        if (task.isCompleted() && (str = ((C2295061Elh) task.getResult()).LIZ) != null && str.length() != 0) {
            InterfaceC2295071Eli mCropCallback = ((CustomEmojiCropFragment) aContinuationS693S0100000_49.l0).getMCropCallback();
            if (mCropCallback != null) {
                mCropCallback.LIZLLL(new File(((C2295061Elh) task.getResult()).LIZ), null, ((CustomEmojiCropFragment) aContinuationS693S0100000_49.l0).mRectRatioType);
            }
            ((CustomEmojiCropFragment) aContinuationS693S0100000_49.l0).dismiss();
        } else {
            if (task.isCompleted()) {
                ToastUtil.centerToast(((C2295061Elh) task.getResult()).LIZIZ);
            } else {
                ALogger.e("CustomEmojiCropFragment", "saveToFile task failed");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveToFile task failed,task complete status:");
            sb.append(task.isCompleted());
            Exception exc = new Exception(StringBuilderCache.release(sb));
            InterfaceC2295071Eli mCropCallback2 = ((CustomEmojiCropFragment) aContinuationS693S0100000_49.l0).getMCropCallback();
            if (mCropCallback2 != null) {
                mCropCallback2.LIZJ(exc);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS693S0100000_49 aContinuationS693S0100000_49, Task task) {
        String str;
        ((CustomVipGiftCropFragment) aContinuationS693S0100000_49.l0).hideSavingLoading();
        if (task.isCompleted() && (str = ((C2295061Elh) task.getResult()).LIZ) != null && str.length() != 0) {
            InterfaceC2295071Eli mCropCallback = ((CustomVipGiftCropFragment) aContinuationS693S0100000_49.l0).getMCropCallback();
            if (mCropCallback != null) {
                mCropCallback.LIZLLL(new File(((C2295061Elh) task.getResult()).LIZ), null, ((CustomVipGiftCropFragment) aContinuationS693S0100000_49.l0).mRectRatioType);
            }
            ((CustomVipGiftCropFragment) aContinuationS693S0100000_49.l0).dismiss();
        } else {
            if (task.isCompleted()) {
                ToastUtil.centerToast(((C2295061Elh) task.getResult()).LIZIZ);
            } else {
                ALogger.e("CustomVipGiftCropFragment", "saveToFile task failed");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveToFile task failed,task complete status:");
            sb.append(task.isCompleted());
            Exception exc = new Exception(StringBuilderCache.release(sb));
            InterfaceC2295071Eli mCropCallback2 = ((CustomVipGiftCropFragment) aContinuationS693S0100000_49.l0).getMCropCallback();
            if (mCropCallback2 != null) {
                mCropCallback2.LIZJ(exc);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS693S0100000_49 aContinuationS693S0100000_49, Task task) {
        String str;
        ((CustomVipGiftNPCropFragment) aContinuationS693S0100000_49.l0).hideSavingLoading();
        if (task.isCompleted() && (str = ((C2295061Elh) task.getResult()).LIZ) != null && str.length() != 0) {
            InterfaceC2295071Eli mCropCallback = ((CustomVipGiftNPCropFragment) aContinuationS693S0100000_49.l0).getMCropCallback();
            if (mCropCallback != null) {
                mCropCallback.LIZLLL(new File(((C2295061Elh) task.getResult()).LIZ), null, ((CustomVipGiftNPCropFragment) aContinuationS693S0100000_49.l0).mRectRatioType);
            }
            ((CustomVipGiftNPCropFragment) aContinuationS693S0100000_49.l0).dismiss();
        } else {
            if (task.isCompleted()) {
                ToastUtil.centerToast(((C2295061Elh) task.getResult()).LIZIZ);
            } else {
                ALogger.e("CustomVipGiftNPCropFragment", "saveToFile task failed");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveToFile task failed,task complete status:");
            sb.append(task.isCompleted());
            Exception exc = new Exception(StringBuilderCache.release(sb));
            InterfaceC2295071Eli mCropCallback2 = ((CustomVipGiftNPCropFragment) aContinuationS693S0100000_49.l0).getMCropCallback();
            if (mCropCallback2 != null) {
                mCropCallback2.LIZJ(exc);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$6(AContinuationS693S0100000_49 aContinuationS693S0100000_49, Task task) {
        boolean z;
        DuxButton userAcceptTitle = ((UserCouponDialog) aContinuationS693S0100000_49.l0).getUserAcceptTitle();
        if (userAcceptTitle != null) {
            userAcceptTitle.endLoading();
        }
        if (((UserCouponDialog) aContinuationS693S0100000_49.l0).isShowing() && task.getResult() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("commit接口成功 ");
            sb.append(task.getResult());
            ALog.d("UserCouponDialog", StringBuilderCache.release(sb));
            InStoreCouponPage inStoreCouponPageLJJLIIIJLJLI = ((UserCouponCommitResponse) task.getResult()).LJJLIIIJLJLI();
            UserCouponDialog userCouponDialog = (UserCouponDialog) aContinuationS693S0100000_49.l0;
            Integer numLJJLIIIJLLLLLLLZ = ((UserCouponCommitResponse) task.getResult()).LJJLIIIJLLLLLLLZ();
            if (numLJJLIIIJLLLLLLLZ != null && numLJJLIIIJLLLLLLLZ.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            userCouponDialog.syncFollowStatus(inStoreCouponPageLJJLIIIJLJLI, z);
            UserCouponDialog userCouponDialog2 = (UserCouponDialog) aContinuationS693S0100000_49.l0;
            userCouponDialog2.intoSecondScene = true;
            userCouponDialog2.fillPage(inStoreCouponPageLJJLIIIJLJLI);
            EventMapBuilder eventMapBuilderBuildCommonParams$default = UserCouponDialog.buildCommonParams$default((UserCouponDialog) aContinuationS693S0100000_49.l0, inStoreCouponPageLJJLIIIJLJLI, false, 2, null);
            eventMapBuilderBuildCommonParams$default.appendParam("enter_from", "others_homepage");
            eventMapBuilderBuildCommonParams$default.appendParam("enter_method", "scan");
            eventMapBuilderBuildCommonParams$default.appendParam("material_id", ((UserCouponDialog) aContinuationS693S0100000_49.l0).materialId);
            eventMapBuilderBuildCommonParams$default.appendParam("material_poi_id", ((UserCouponDialog) aContinuationS693S0100000_49.l0).materialPoiId);
            UserCouponDialog userCouponDialog3 = (UserCouponDialog) aContinuationS693S0100000_49.l0;
            if (C041T.LIZ(userCouponDialog3.pageType)) {
                eventMapBuilderBuildCommonParams$default.appendParam("page_type", userCouponDialog3.pageType);
            }
            Map<String, String> map = ((UserCouponDialog) aContinuationS693S0100000_49.l0).lifeScanLogMap;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    eventMapBuilderBuildCommonParams$default.appendParam(entry.getKey(), entry.getValue());
                }
            }
            Map<String, String> mapBuilder = eventMapBuilderBuildCommonParams$default.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("life_follow_get_coupon_success_panel_show", mapBuilder);
        } else if (task.getError() != null) {
            ((UserCouponDialog) aContinuationS693S0100000_49.l0).commitFailedHappen = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("commit接口失败 ");
            sb2.append(task.getError());
            ALog.d("UserCouponDialog", StringBuilderCache.release(sb2));
            Exception error = task.getError();
            Intrinsics.checkNotNull(error, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
            ApiServerException apiServerException = (ApiServerException) error;
            if (apiServerException.getErrorCode() == 3029015 || apiServerException.getErrorCode() == 3029016) {
                ((UserCouponDialog) aContinuationS693S0100000_49.l0).syncFollowStatus(new InStoreCouponPage(null, new InStoreCouponMerchantUserInfo(null, null, Long.valueOf(((UserCouponDialog) aContinuationS693S0100000_49.l0).toUserId), null, null, null, null), null, null, null, null, null, null), true);
            }
            if (apiServerException.getErrorCode() == 3029017 || apiServerException.getErrorCode() == 3029018) {
                ((UserCouponDialog) aContinuationS693S0100000_49.l0).syncFollowStatus(new InStoreCouponPage(null, new InStoreCouponMerchantUserInfo(null, null, Long.valueOf(((UserCouponDialog) aContinuationS693S0100000_49.l0).toUserId), null, null, null, null), null, null, null, null, null, null), false);
            }
            if (Intrinsics.areEqual(C084F.LIZ.LIZJ(), Boolean.TRUE)) {
                Object rawResponse = apiServerException.getRawResponse();
                Intrinsics.checkNotNull(rawResponse, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.model.UserCouponCommitResponse");
                Integer numLJJLIIJ = ((UserCouponCommitResponse) rawResponse).LJJLIIJ();
                Object rawResponse2 = apiServerException.getRawResponse();
                Intrinsics.checkNotNull(rawResponse2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.model.UserCouponCommitResponse");
                String strLJJLJ = ((UserCouponCommitResponse) rawResponse2).LJJLJ();
                int iOrdinal = ToastType.OLD.ordinal();
                if (numLJJLIIJ != null && numLJJLIIJ.intValue() == iOrdinal) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("get接口失败：");
                    sb3.append(task.getError());
                    ALog.d("UserCouponDialog", StringBuilderCache.release(sb3));
                    DmtToast.makeNeutralToast(((UserCouponDialog) aContinuationS693S0100000_49.l0).getContext(), apiServerException.getErrorMsg()).show();
                } else {
                    int iOrdinal2 = ToastType.SHOW_TOAST.ordinal();
                    if (numLJJLIIJ != null && numLJJLIIJ.intValue() == iOrdinal2 && !TextUtils.isEmpty(strLJJLJ)) {
                        DmtToast.makeNeutralToast(((UserCouponDialog) aContinuationS693S0100000_49.l0).getContext(), strLJJLJ).show();
                    }
                }
            } else {
                DmtToast.makeNeutralToast(((UserCouponDialog) aContinuationS693S0100000_49.l0).getContext(), apiServerException.getErrorMsg()).show();
            }
        }
        return Unit.INSTANCE;
    }

    public AContinuationS693S0100000_49(InterfaceC2280441E7r interfaceC2280441E7r, String str, int i) {
        this.$t = i;
        this.l0 = interfaceC2280441E7r;
    }
}
