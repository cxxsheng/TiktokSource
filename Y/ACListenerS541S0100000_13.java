package Y;

import X.C1748690vUu;
import X.C1866710yZG;
import X.C20432514qW;
import X.C20433114qc;
import X.C20433614qh;
import X.C561090Lsm;
import X.C562570LvA;
import X.C562580LvB;
import X.C562710LvO;
import X.C809920Vj9;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.SystemClock;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.AckApplyEntry;
import com.bytedance.im.core.proto.ApplyStatusCode;
import com.bytedance.im.core.proto.MultiAckConversationApplyResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.retain_dialog.NewRpLoginDetainDialogShowHelper;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DialogMobEventModel;
import com.ss.android.ugc.aweme.im.sdk.group.review.BottomMultipleChoiceView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity;
import com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2;
import io.reactivex.SingleEmitter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS2S1400100_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ACListenerS541S0100000_13 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
            case 20:
                onClick$20(this, dialogInterface, i);
                break;
            case 21:
                onClick$21(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, dialogInterface, i);
                break;
            case 24:
                onClick$24(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS541S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACListenerS541S0100000_13(Activity activity, int i) {
        this.$t = i;
        if (23 - i != 0) {
            this.l0 = activity;
        } else {
            this.l0 = activity;
        }
    }

    public static final void onClick$24(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        ((Activity) aCListenerS541S0100000_13.l0).finish();
    }

    public static final void onClick$6(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        C809920Vj9.LIZ((IMDBRepairActivity) aCListenerS541S0100000_13.l0);
    }

    public static final void onClick$7(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        C809920Vj9.LIZ((IMDBRepairActivity) aCListenerS541S0100000_13.l0);
    }

    public static final void onClick$8(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        C809920Vj9.LIZ((IMDBRepairActivity) aCListenerS541S0100000_13.l0);
    }

    public static final void onClick$0(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        super/*android.app.Activity*/.finish();
    }

    public static final void onClick$1(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        ((SingleEmitter) aCListenerS541S0100000_13.l0).onSuccess(Boolean.FALSE);
    }

    public static final void onClick$2(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        ((SingleEmitter) aCListenerS541S0100000_13.l0).onSuccess(Boolean.FALSE);
    }

    public static final void onClick$16(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        C562570LvA c562570LvA = IMDBRepairActivity.Companion;
        JSONObject status = ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getStatus();
        c562570LvA.getClass();
        C562570LvA.LIZ(5, 4, -1, status);
        ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).repair();
    }

    public static final void onClick$17(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        C562570LvA c562570LvA = IMDBRepairActivity.Companion;
        JSONObject status = ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getStatus();
        c562570LvA.getClass();
        C562570LvA.LIZ(4, 4, -1, status);
        dialogInterface.dismiss();
    }

    public static final void onClick$5(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        if (i == -2) {
            dialogInterface.dismiss();
        } else if (i == -1 && ((Runnable) aCListenerS541S0100000_13.l0) != null) {
            dialogInterface.dismiss();
            ((Runnable) aCListenerS541S0100000_13.l0).run();
        } else {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$9(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        C562570LvA c562570LvA = IMDBRepairActivity.Companion;
        JSONObject status = ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getStatus();
        c562570LvA.getClass();
        C562570LvA.LIZ(5, 2, -1, status);
        ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).finish();
    }

    public static final void onClick$10(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) throws JSONException {
        ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getStatus().put("cleaned", "0");
        C562570LvA c562570LvA = IMDBRepairActivity.Companion;
        JSONObject status = ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getStatus();
        c562570LvA.getClass();
        C562570LvA.LIZ(4, 3, -1, status);
        ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).showDiskRecheckDialog();
    }

    public static final void onClick$11(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) throws JSONException {
        ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getStatus().put("cleaned", ProfileManager.VERSION);
        C562570LvA c562570LvA = IMDBRepairActivity.Companion;
        JSONObject status = ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getStatus();
        c562570LvA.getClass();
        C562570LvA.LIZ(5, 3, -1, status);
        ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).finish();
    }

    public static final void onClick$12(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        int i2;
        C562570LvA c562570LvA = IMDBRepairActivity.Companion;
        if (((IMDBRepairActivity) aCListenerS541S0100000_13.l0).isRepairing()) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        JSONObject status = ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getStatus();
        c562570LvA.getClass();
        C562570LvA.LIZ(5, i2, -1, status);
        dialogInterface.dismiss();
    }

    public static final void onClick$13(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        int i2;
        C562570LvA c562570LvA = IMDBRepairActivity.Companion;
        if (((IMDBRepairActivity) aCListenerS541S0100000_13.l0).isRepairing()) {
            i2 = 6;
        } else {
            i2 = 5;
        }
        JSONObject status = ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getStatus();
        c562570LvA.getClass();
        C562570LvA.LIZ(4, i2, -1, status);
        if (((IMDBRepairActivity) aCListenerS541S0100000_13.l0).isRepairing()) {
            ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getRepairModel().LJJI(false);
        }
        ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).finish();
    }

    public static final void onClick$14(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        int i2;
        C562570LvA c562570LvA = IMDBRepairActivity.Companion;
        if (((IMDBRepairActivity) aCListenerS541S0100000_13.l0).isRepairing()) {
            i2 = 8;
        } else {
            i2 = 7;
        }
        JSONObject status = ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getStatus();
        c562570LvA.getClass();
        C562570LvA.LIZ(5, i2, -1, status);
        dialogInterface.dismiss();
    }

    public static final void onClick$15(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        int i2;
        C562570LvA c562570LvA = IMDBRepairActivity.Companion;
        if (((IMDBRepairActivity) aCListenerS541S0100000_13.l0).isRepairing()) {
            i2 = 8;
        } else {
            i2 = 7;
        }
        JSONObject status = ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getStatus();
        c562570LvA.getClass();
        C562570LvA.LIZ(4, i2, -1, status);
        if (((IMDBRepairActivity) aCListenerS541S0100000_13.l0).isRepairing()) {
            ((IMDBRepairActivity) aCListenerS541S0100000_13.l0).getRepairModel().LJJI(false);
        }
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
    }

    public static final void onClick$23(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) throws JSONException {
        Log.i("NewRpLoginDetainDialogShowHelper", "negativeButton is called.");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("value", "close");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("login_tostay_pop_click", jSONObject, "com.ss.android.ugc.aweme.goldbooster.retain_dialog.NewRpLoginDetainDialogShowHelper", "com.ss.android.ugc.aweme.goldbooster.retain_dialog.NewRpLoginDetainDialogShowHelper$showInterceptDialog$dialog$2", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        dialogInterface.dismiss();
        NewRpLoginDetainDialogShowHelper.LIZ.getClass();
        NewRpLoginDetainDialogShowHelper.LIZ(false);
        ((Activity) aCListenerS541S0100000_13.l0).finish();
    }

    public static final void onClick$3(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        String strLIZ;
        String strLIZ2;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        DialogMobEventModel dialogMobEventModelLIZIZ = ((C562710LvO) aCListenerS541S0100000_13.l0).LIZIZ();
        Map<String, String> mapLIZIZ = null;
        if (dialogMobEventModelLIZIZ != null) {
            strLIZ = dialogMobEventModelLIZIZ.LIZ();
        } else {
            strLIZ = null;
        }
        if (C1748690vUu.LIZ(strLIZ)) {
            DialogMobEventModel dialogMobEventModelLIZIZ2 = ((C562710LvO) aCListenerS541S0100000_13.l0).LIZIZ();
            if (dialogMobEventModelLIZIZ2 != null) {
                strLIZ2 = dialogMobEventModelLIZIZ2.LIZ();
            } else {
                strLIZ2 = null;
            }
            DialogMobEventModel dialogMobEventModelLIZIZ3 = ((C562710LvO) aCListenerS541S0100000_13.l0).LIZIZ();
            if (dialogMobEventModelLIZIZ3 != null) {
                mapLIZIZ = dialogMobEventModelLIZIZ3.LIZIZ();
            }
            C1866710yZG.LJFF(strLIZ2, mapLIZIZ);
        }
    }

    public static final void onClick$18(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) throws JSONException {
        int i2;
        ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).trySendResultInfoIfNeeded(1, null, null);
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        IMDBRepairActivityV2 iMDBRepairActivityV2 = (IMDBRepairActivityV2) aCListenerS541S0100000_13.l0;
        if (iMDBRepairActivityV2.isRepairing) {
            i2 = 8;
        } else {
            i2 = 7;
        }
        int leaveStatus = iMDBRepairActivityV2.getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(5, i2, leaveStatus, jSONObject);
        IMDBRepairActivityV2 iMDBRepairActivityV22 = (IMDBRepairActivityV2) aCListenerS541S0100000_13.l0;
        if (iMDBRepairActivityV22.isRepairing) {
            iMDBRepairActivityV22.getRepairModel().LJJI(false);
        }
        ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).finish();
    }

    public static final void onClick$19(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) throws JSONException {
        int i2;
        ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).trySendResultInfoIfNeeded(1, null, null);
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        IMDBRepairActivityV2 iMDBRepairActivityV2 = (IMDBRepairActivityV2) aCListenerS541S0100000_13.l0;
        if (iMDBRepairActivityV2.isRepairing) {
            i2 = 8;
        } else {
            i2 = 7;
        }
        int leaveStatus = iMDBRepairActivityV2.getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(5, i2, leaveStatus, jSONObject);
        IMDBRepairActivityV2 iMDBRepairActivityV22 = (IMDBRepairActivityV2) aCListenerS541S0100000_13.l0;
        if (iMDBRepairActivityV22.isRepairing) {
            iMDBRepairActivityV22.getRepairModel().LJJI(false);
        }
        ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).finish();
    }

    public static final void onClick$20(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) throws JSONException {
        int i2;
        ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).trySendResultInfoIfNeeded(1, null, null);
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        IMDBRepairActivityV2 iMDBRepairActivityV2 = (IMDBRepairActivityV2) aCListenerS541S0100000_13.l0;
        if (iMDBRepairActivityV2.isRepairing) {
            i2 = 8;
        } else {
            i2 = 7;
        }
        int leaveStatus = iMDBRepairActivityV2.getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(5, i2, leaveStatus, jSONObject);
        IMDBRepairActivityV2 iMDBRepairActivityV22 = (IMDBRepairActivityV2) aCListenerS541S0100000_13.l0;
        if (iMDBRepairActivityV22.isRepairing) {
            iMDBRepairActivityV22.getRepairModel().LJJI(false);
        }
        ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).finish();
    }

    public static final void onClick$21(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) throws JSONException {
        int i2;
        ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).trySendResultInfoIfNeeded(1, null, null);
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        IMDBRepairActivityV2 iMDBRepairActivityV2 = (IMDBRepairActivityV2) aCListenerS541S0100000_13.l0;
        if (iMDBRepairActivityV2.isRepairing) {
            i2 = 8;
        } else {
            i2 = 7;
        }
        int leaveStatus = iMDBRepairActivityV2.getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(5, i2, leaveStatus, jSONObject);
        IMDBRepairActivityV2 iMDBRepairActivityV22 = (IMDBRepairActivityV2) aCListenerS541S0100000_13.l0;
        if (iMDBRepairActivityV22.isRepairing) {
            iMDBRepairActivityV22.getRepairModel().LJJI(false);
        }
        ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).finish();
    }

    public static final void onClick$22(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) throws JSONException {
        int i2;
        ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).trySendResultInfoIfNeeded(1, null, null);
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        IMDBRepairActivityV2 iMDBRepairActivityV2 = (IMDBRepairActivityV2) aCListenerS541S0100000_13.l0;
        if (iMDBRepairActivityV2.isRepairing) {
            i2 = 8;
        } else {
            i2 = 7;
        }
        int leaveStatus = iMDBRepairActivityV2.getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aCListenerS541S0100000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(5, i2, leaveStatus, jSONObject);
        IMDBRepairActivityV2 iMDBRepairActivityV22 = (IMDBRepairActivityV2) aCListenerS541S0100000_13.l0;
        if (iMDBRepairActivityV22.isRepairing) {
            iMDBRepairActivityV22.getRepairModel().LJJI(false);
        }
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
    }

    public static final void onClick$4(ACListenerS541S0100000_13 aCListenerS541S0100000_13, DialogInterface dialogInterface, int i) {
        final C561090Lsm enterGroupReviewVM = ((BottomMultipleChoiceView) aCListenerS541S0100000_13.l0).getEnterGroupReviewVM();
        if (enterGroupReviewVM != null) {
            final List<Long> value = enterGroupReviewVM.d.getValue();
            if (value == null) {
                value = new ArrayList<>();
            }
            IMModuleTag iMModuleTag = IMModuleTag.ENTER_GROUP_REVIEW;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("batchAgree applyIdListSize:");
            sb.append(value);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList.add(new AckApplyEntry(Long.valueOf(((Number) it.next()).longValue()), ApplyStatusCode.DENY, new HashMap()));
            }
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            final String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C20432514qW c20432514qWLIZ = C20433114qc.LIZ();
            IRequestListener2<MultiAckConversationApplyResponseBody> iRequestListener2 = new IRequestListener2<MultiAckConversationApplyResponseBody>() { // from class: X.0Lsj
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.ENTER_GROUP_REVIEW;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("batchAgree onFailure ");
                    sb2.append(iMError);
                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    List<Long> list = value;
                    C561090Lsm c561090Lsm = enterGroupReviewVM;
                    String str = string;
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        c561090Lsm.cl1(false, false, false, Long.valueOf(((Number) it2.next()).longValue()), iMError, str, null, jElapsedRealtime2);
                    }
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener2
                public final void onSuccessWithInfo(MultiAckConversationApplyResponseBody multiAckConversationApplyResponseBody, IMError iMError) {
                    ThreadExtensionKt.LIZ(new ALambdaS2S1400100_13(multiAckConversationApplyResponseBody, (MultiAckConversationApplyResponseBody) enterGroupReviewVM, (C561090Lsm) jElapsedRealtime, (long) value, (List<Long>) iMError, (IMError) string, (String) 1));
                }
            };
            c20432514qWLIZ.getClass();
            C20433614qh.LIZLLL().N0(arrayList, iRequestListener2);
        }
    }
}
