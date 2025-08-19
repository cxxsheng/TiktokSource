package Y;

import X.AbstractC1859050yMu;
import X.C0BM7;
import X.C0K5T;
import X.C0KNM;
import X.C0L5Z;
import X.C0TIK;
import X.C1720070ukk;
import X.C1865570yXQ;
import X.C500310Jcw;
import X.C537200KvL;
import X.C541430L5e;
import X.C619602Nb;
import X.InterfaceC533810Kps;
import X.InterfaceC537170KvI;
import X.RunnableC537190KvK;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.android.sif.container.upload.MediaModel;
import com.bytedance.android.sif.container.upload.SifImageChooseUploadActivity;
import com.bytedance.ies.android.rifle.xbridge.utils.upload.RifleImageChooseUploadActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusiclistCoverCropActivity;
import com.ss.android.ugc.aweme.emoji.shop.ResourceInfo;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourceDetailResponse;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseActivity;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.GroupActionBarLogic;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.BatchSendComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.SelfFansSessionListActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientLiteInitTask;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientPreInitTask;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendsViewModel;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenProfileCoverCropActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenProfileCoverPreviewActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenHeaderDetailActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.StatedButton;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class AContinuationS663S0100000_12 implements Continuation {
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
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            case 11:
                return then$11(this, task);
            case 12:
                return then$12(this, task);
            case 13:
                return then$13(this, task);
            case 14:
                return then$14(this, task);
            case 15:
                return then$15(this, task);
            case 16:
                return then$16(this, task);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return then$17(this, task);
            case 18:
                return then$18(this, task);
            case 19:
                return then$19(this, task);
            case 20:
                return then$20(this, task);
            case 21:
                return then$21(this, task);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return then$22(this, task);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return then$23(this, task);
            case 24:
                return then$24(this, task);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return then$25(this, task);
            case 26:
                return then$26(this, task);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return then$27(this, task);
            case 28:
                return then$28(this, task);
            case 29:
                return then$29(this, task);
            case 30:
                return then$30(this, task);
            case 31:
                return then$31(this, task);
            case 32:
                return then$32(this, task);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return then$33(this, task);
            default:
                return null;
        }
    }

    public AContinuationS663S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$17(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        Intrinsics.checkNotNull(task);
        ((SmartClientLiteInitTask) aContinuationS663S0100000_12.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object then$19(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        Intrinsics.checkNotNull(task);
        ((SmartClientPreInitTask) aContinuationS663S0100000_12.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object then$25(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        ((Runnable) aContinuationS663S0100000_12.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object then$31(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        Intrinsics.checkNotNull(task);
        ((Runnable) aContinuationS663S0100000_12.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object then$10(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        IMLog.i("inputParams had change,refresh");
        ActionBarLogic.refresh$default((GroupActionBarLogic) aContinuationS663S0100000_12.l0, new C1720070ukk(false, true, true, 9), false, true, false, 10, null);
        return Unit.INSTANCE;
    }

    public static final Object then$15(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            C1865570yXQ c1865570yXQ = (C1865570yXQ) aContinuationS663S0100000_12.l0;
            c1865570yXQ.setData(c1865570yXQ.mItems);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$16(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        Intrinsics.checkNotNull(task);
        SmartClientLiteInitTask.c++;
        ((SmartClientLiteInitTask) aContinuationS663S0100000_12.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object then$18(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        Intrinsics.checkNotNull(task);
        SmartClientPreInitTask.c++;
        ((SmartClientPreInitTask) aContinuationS663S0100000_12.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object then$32(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        TeenProfileCoverPreviewActivity teenProfileCoverPreviewActivity = (TeenProfileCoverPreviewActivity) aContinuationS663S0100000_12.l0;
        DmtToast.makeNeutralToast(teenProfileCoverPreviewActivity, teenProfileCoverPreviewActivity.getString(R.string.__res_0x7f1189d5)).show();
        StatedButton statedButton = ((TeenProfileCoverPreviewActivity) aContinuationS663S0100000_12.l0).c;
        Intrinsics.checkNotNull(statedButton);
        statedButton.c = false;
        return null;
    }

    public static final Object then$33(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        TeenProfileCoverPreviewActivity teenProfileCoverPreviewActivity = (TeenProfileCoverPreviewActivity) aContinuationS663S0100000_12.l0;
        DmtToast.makeNeutralToast(teenProfileCoverPreviewActivity, teenProfileCoverPreviewActivity.getString(R.string.__res_0x7f1189d5)).show();
        StatedButton statedButton = ((TeenProfileCoverPreviewActivity) aContinuationS663S0100000_12.l0).c;
        Intrinsics.checkNotNull(statedButton);
        statedButton.c = false;
        return null;
    }

    public static final Object then$12(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        if (task.isCancelled()) {
            ((TaskCompletionSource) aContinuationS663S0100000_12.l0).LIZ.trySetCancelled();
        }
        if (task.isFaulted()) {
            ((TaskCompletionSource) aContinuationS663S0100000_12.l0).LIZLLL(task.getError());
        }
        if (task.isCompleted()) {
            ((TaskCompletionSource) aContinuationS663S0100000_12.l0).trySetResult(task.getResult());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$20(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        List list = (List) task.getResult();
        if (list != null) {
            List list2 = (List) aContinuationS663S0100000_12.l0;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                C0K5T c0k5t = (C0K5T) CollectionsKt___CollectionsKt.getOrNull(list2, i);
                if (c0k5t != null) {
                    c0k5t.setImageBase64(str);
                }
                i = i2;
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$21(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        List list = (List) task.getResult();
        if (list != null) {
            C0K5T c0k5t = (C0K5T) aContinuationS663S0100000_12.l0;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                c0k5t.setImageBase64((String) obj);
                i = i2;
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$22(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        List list = (List) task.getResult();
        if (list != null) {
            ArrayList arrayList = (ArrayList) aContinuationS663S0100000_12.l0;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                C0KNM c0knm = (C0KNM) CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
                if (c0knm != null) {
                    c0knm.LJI = str;
                }
                i = i2;
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$23(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        List list = (List) task.getResult();
        if (list != null) {
            ArrayList arrayList = (ArrayList) aContinuationS663S0100000_12.l0;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                C0KNM c0knm = (C0KNM) CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
                if (c0knm != null) {
                    c0knm.LJI = str;
                }
                i = i2;
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$26(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        List list;
        if (!task.isFaulted() && !task.isCancelled() && (list = (List) task.getResult()) != null) {
            AtFriendsViewModel atFriendsViewModel = (AtFriendsViewModel) aContinuationS663S0100000_12.l0;
            ((ArrayList) atFriendsViewModel.LJFF).clear();
            ((ArrayList) atFriendsViewModel.LJFF).addAll(list);
        }
        return task;
    }

    public static final Object then$27(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        C537200KvL c537200KvL;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isCompleted() && (c537200KvL = ((TeenProfileCoverCropActivity) aContinuationS663S0100000_12.l0).o) != null) {
            String str = (String) task.getResult();
            c537200KvL.d = str;
            Worker.postMain(new RunnableC537190KvK(str, c537200KvL), 0);
            return null;
        }
        return null;
    }

    public static final Object then$4(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        boolean z;
        List<ResourceInfo> resourcesList;
        ResourceDetailResponse resourceDetailResponse;
        List<ResourceInfo> resourcesList2;
        Intrinsics.checkNotNullParameter(task, "task");
        BaseResponse baseResponse = (BaseResponse) task.getResult();
        if (baseResponse != null && baseResponse.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (resourceDetailResponse = (ResourceDetailResponse) task.getResult()) != null && (resourcesList2 = resourceDetailResponse.getResourcesList()) != null) {
            resourcesList2.isEmpty();
        }
        Function1 function1 = (Function1) aContinuationS663S0100000_12.l0;
        ResourceDetailResponse resourceDetailResponse2 = (ResourceDetailResponse) task.getResult();
        if (resourceDetailResponse2 != null) {
            resourcesList = resourceDetailResponse2.getResourcesList();
        } else {
            resourcesList = null;
        }
        function1.invoke(resourcesList);
        return null;
    }

    public static final Object then$7(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        DmtTextView dmtTextView = ((ImageChooseActivity) aContinuationS663S0100000_12.l0).f;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        C0BM7 c0bm7 = ((ImageChooseActivity) aContinuationS663S0100000_12.l0).g;
        if (c0bm7 != null) {
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            c0bm7.LLLLIL((Collection) result);
        }
        ((ImageChooseActivity) aContinuationS663S0100000_12.l0).p = false;
        return null;
    }

    public static final Object then$8(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        DmtTextView dmtTextView = ((ImageChooseUploadActivity) aContinuationS663S0100000_12.l0).f;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        C0BM7 c0bm7 = ((ImageChooseUploadActivity) aContinuationS663S0100000_12.l0).g;
        if (c0bm7 != null) {
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            c0bm7.LLLLIL((Collection) result);
        }
        ((ImageChooseUploadActivity) aContinuationS663S0100000_12.l0).q = false;
        return null;
    }

    public static final Object then$13(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        List<AbstractC1859050yMu> list;
        if (task != null && (list = (List) task.getResult()) != null) {
            BatchSendComponent batchSendComponent = (BatchSendComponent) aContinuationS663S0100000_12.l0;
            MutableLiveData<Boolean> mutableLiveData = batchSendComponent.j;
            boolean z = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((AbstractC1859050yMu) it.next()).LJJII() > 0) {
                        z = true;
                        break;
                    }
                }
            }
            mutableLiveData.postValue(Boolean.valueOf(z));
            batchSendComponent.i.postValue(list);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$14(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        List<Object> list;
        if (task != null && (list = (List) task.getResult()) != null) {
            SelfFansSessionListActivity selfFansSessionListActivity = (SelfFansSessionListActivity) aContinuationS663S0100000_12.l0;
            selfFansSessionListActivity.getClass();
            if (list.isEmpty()) {
                selfFansSessionListActivity._$_findCachedViewById(R.id.hm7).setVisibility(0);
                selfFansSessionListActivity._$_findCachedViewById(R.id.xqs).setVisibility(8);
            } else {
                selfFansSessionListActivity._$_findCachedViewById(R.id.hm7).setVisibility(8);
                selfFansSessionListActivity._$_findCachedViewById(R.id.xqs).setVisibility(0);
                BaseAdapter<Object> baseAdapter = selfFansSessionListActivity.d;
                if (baseAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    baseAdapter = null;
                }
                baseAdapter.setData(list);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task1) throws JSONException {
        String message;
        String str;
        Intrinsics.checkNotNullParameter(task1, "task1");
        if (!task1.isFaulted() && !task1.isCancelled()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", 0);
            BaseResponse baseResponse = (BaseResponse) task1.getResult();
            if (baseResponse != null) {
                str = baseResponse.status_msg;
            } else {
                str = null;
            }
            jSONObject.put("msg", str);
            ((InterfaceC537170KvI) aContinuationS663S0100000_12.l0).onSuccess(jSONObject);
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("status", ApiServerException.getErrorCode(task1.getError()));
        Exception error = task1.getError();
        if (error != null) {
            message = error.getMessage();
        } else {
            message = null;
        }
        jSONObject2.put("msg", message);
        ((InterfaceC537170KvI) aContinuationS663S0100000_12.l0).onSuccess(jSONObject2);
        return null;
    }

    public static final Object then$29(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        if (((Boolean) task.getResult()).booleanValue()) {
            TeenHeaderDetailActivity teenHeaderDetailActivity = (TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0;
            DmtToast.makeNeutralToast(teenHeaderDetailActivity, teenHeaderDetailActivity.getString(R.string.__res_0x7f1189d5)).show();
        } else {
            TeenHeaderDetailActivity teenHeaderDetailActivity2 = (TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0;
            DmtToast.makeNeutralToast(teenHeaderDetailActivity2, teenHeaderDetailActivity2.getString(R.string.__res_0x7f1189d3)).show();
        }
        ImageView imageView = ((TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0).g;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        ImageView imageView2 = ((TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0).g;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        View view = ((TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0).h;
        if (view != null) {
            view.setVisibility(8);
        }
        ImageView imageView3 = ((TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0).f;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
            return null;
        }
        return null;
    }

    public static final Object then$30(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task1) throws JSONException {
        String message;
        String str;
        Intrinsics.checkNotNullParameter(task1, "task1");
        if (!task1.isFaulted() && !task1.isCancelled()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", 0);
            BaseResponse baseResponse = (BaseResponse) task1.getResult();
            if (baseResponse != null) {
                str = baseResponse.status_msg;
            } else {
                str = null;
            }
            jSONObject.put("msg", str);
            BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aContinuationS663S0100000_12.l0;
            if (iReturn != null) {
                iReturn.onSuccess(jSONObject);
            }
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", ApiServerException.getErrorCode(task1.getError()));
            Exception error = task1.getError();
            if (error != null) {
                message = error.getMessage();
            } else {
                message = null;
            }
            jSONObject2.put("msg", message);
            BaseCommonJavaMethod.IReturn iReturn2 = (BaseCommonJavaMethod.IReturn) aContinuationS663S0100000_12.l0;
            if (iReturn2 != null) {
                iReturn2.onSuccess(jSONObject2);
                return null;
            }
        }
        return null;
    }

    public static final Object then$9(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        if (task.isCompleted()) {
            CompletionBlock completionBlock = (CompletionBlock) aContinuationS663S0100000_12.l0;
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC533810Kps.class);
            InterfaceC533810Kps interfaceC533810Kps = (InterfaceC533810Kps) xBaseModelCreateXModel;
            interfaceC533810Kps.setIconUrl(((C0TIK) task.getResult()).getAvatarThumb().getUrlList());
            interfaceC533810Kps.setName(((C0TIK) task.getResult()).getNickname());
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        } else {
            CompletionBlock.DefaultImpls.onFailure$default((CompletionBlock) aContinuationS663S0100000_12.l0, 0, "task is failed", null, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        RecyclerView.ItemAnimator itemAnimator;
        SimpleItemAnimator simpleItemAnimator;
        SifImageChooseUploadActivity this$0 = (SifImageChooseUploadActivity) aContinuationS663S0100000_12.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View view = this$0.a;
        if (view != null) {
            view.setVisibility(8);
        }
        if (((List) task.getResult()).isEmpty()) {
            TextView textView = this$0.d;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this$0.d;
            if (textView2 != null) {
                textView2.setText(this$0.getResources().getString(R.string.__res_0x7f116312));
            }
        } else {
            C0L5Z c0l5z = this$0.e;
            if (c0l5z != null) {
                Object result = task.getResult();
                Intrinsics.checkNotNullExpressionValue(result, "it.result");
                Collection<? extends MediaModel> mediaTotal = (Collection) result;
                Intrinsics.checkNotNullParameter(mediaTotal, "mediaTotal");
                c0l5z.d.clear();
                c0l5z.d.addAll(mediaTotal);
                int size = c0l5z.d.size();
                List<Integer> list = c0l5z.f;
                if (list == null) {
                    c0l5z.f = new ArrayList();
                } else {
                    ((ArrayList) list).clear();
                }
                List<Integer> list2 = c0l5z.e;
                if (list2 == null) {
                    c0l5z.e = new ArrayList();
                } else {
                    ((ArrayList) list2).clear();
                }
                for (int i = 0; i < size; i++) {
                    List<Integer> list3 = c0l5z.e;
                    if (list3 != null) {
                        ((ArrayList) list3).add(-1);
                    }
                }
                c0l5z.notifyDataSetChanged();
            }
            RecyclerView recyclerView = this$0.b;
            if (recyclerView != null) {
                recyclerView.setAdapter(this$0.e);
            }
            RecyclerView recyclerView2 = this$0.b;
            if (recyclerView2 != null) {
                itemAnimator = recyclerView2.getItemAnimator();
            } else {
                itemAnimator = null;
            }
            if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            C0L5Z c0l5z2 = this$0.e;
            if (c0l5z2 != null) {
                c0l5z2.j = this$0.i;
                c0l5z2.k = this$0.j;
                return null;
            }
        }
        return null;
    }

    public static final Object then$1(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task it) {
        RecyclerView.ItemAnimator itemAnimator;
        RifleImageChooseUploadActivity rifleImageChooseUploadActivity = (RifleImageChooseUploadActivity) aContinuationS663S0100000_12.l0;
        View view = rifleImageChooseUploadActivity.a;
        if (view != null) {
            rifleImageChooseUploadActivity.dismiss(view);
        }
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        if (((List) it.getResult()).isEmpty()) {
            TextView textView = ((RifleImageChooseUploadActivity) aContinuationS663S0100000_12.l0).d;
            if (textView != null) {
                textView.setVisibility(0);
            }
            RifleImageChooseUploadActivity rifleImageChooseUploadActivity2 = (RifleImageChooseUploadActivity) aContinuationS663S0100000_12.l0;
            TextView textView2 = rifleImageChooseUploadActivity2.d;
            if (textView2 != null) {
                textView2.setText(rifleImageChooseUploadActivity2.getResources().getString(R.string.__res_0x7f116312));
            }
        } else {
            C541430L5e c541430L5e = ((RifleImageChooseUploadActivity) aContinuationS663S0100000_12.l0).e;
            if (c541430L5e != null) {
                Object result = it.getResult();
                Intrinsics.checkExpressionValueIsNotNull(result, "it.result");
                c541430L5e.a.clear();
                c541430L5e.a.addAll((Collection) result);
                int size = c541430L5e.a.size();
                List<Integer> list = c541430L5e.c;
                if (list == null) {
                    c541430L5e.c = new ArrayList();
                } else {
                    ((ArrayList) list).clear();
                }
                List<Integer> list2 = c541430L5e.b;
                if (list2 == null) {
                    c541430L5e.b = new ArrayList();
                } else {
                    ((ArrayList) list2).clear();
                }
                for (int i = 0; i < size; i++) {
                    List<Integer> list3 = c541430L5e.b;
                    if (list3 != null) {
                        ((ArrayList) list3).add(-1);
                    }
                }
                c541430L5e.notifyDataSetChanged();
            }
            RifleImageChooseUploadActivity rifleImageChooseUploadActivity3 = (RifleImageChooseUploadActivity) aContinuationS663S0100000_12.l0;
            RecyclerView recyclerView = rifleImageChooseUploadActivity3.b;
            if (recyclerView != null) {
                recyclerView.setAdapter(rifleImageChooseUploadActivity3.e);
            }
            RecyclerView recyclerView2 = ((RifleImageChooseUploadActivity) aContinuationS663S0100000_12.l0).b;
            if (recyclerView2 != null) {
                itemAnimator = recyclerView2.getItemAnimator();
            } else {
                itemAnimator = null;
            }
            if (!(itemAnimator instanceof SimpleItemAnimator)) {
                itemAnimator = null;
            }
            SimpleItemAnimator simpleItemAnimator = (SimpleItemAnimator) itemAnimator;
            if (simpleItemAnimator != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            RifleImageChooseUploadActivity rifleImageChooseUploadActivity4 = (RifleImageChooseUploadActivity) aContinuationS663S0100000_12.l0;
            C541430L5e c541430L5e2 = rifleImageChooseUploadActivity4.e;
            if (c541430L5e2 != null) {
                c541430L5e2.g = rifleImageChooseUploadActivity4.i;
                c541430L5e2.h = rifleImageChooseUploadActivity4.j;
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$11(Y.AContinuationS663S0100000_12 r9, bolts.Task r10) throws java.lang.Throwable {
        /*
            r8 = 0
            if (r10 == 0) goto La1
            java.lang.Object r2 = r10.getResult()
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            if (r2 == 0) goto La1
            java.lang.Object r7 = r9.l0
            com.ss.android.ugc.aweme.im.service.model.IMUser r7 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r7
            java.io.File r5 = new java.io.File
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.io.File r0 = com.ss.android.ugc.aweme.video.FileHelper.LJIIJ()
            java.lang.String r0 = r0.getPath()
            r3.append(r0)
            java.lang.String r0 = "/illegal/"
            r3.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r3.append(r0)
            java.lang.String r0 = ".jpg"
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r5.<init>(r0)
            java.io.File r0 = r5.getParentFile()
            boolean r0 = r0.exists()
            if (r0 != 0) goto L49
            java.io.File r0 = r5.getParentFile()
            r0.mkdir()
        L49:
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L59 java.io.IOException -> L5b
            r0 = 60
            r2.compress(r1, r0, r6)     // Catch: java.lang.Throwable -> L59 java.io.IOException -> L5b
            r6.flush()     // Catch: java.lang.Throwable -> L59 java.io.IOException -> L5b
            goto L77
        L59:
            r0 = move-exception
            goto L73
        L5b:
            r4 = move-exception
            goto L61
        L5d:
            r0 = move-exception
            goto L72
        L5f:
            r4 = move-exception
            r6 = r8
        L61:
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.fea.chatlist.ill"
            java.lang.String r2 = "saimttem1fi"
            java.lang.String r1 = "java/io/IOException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L70
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L70
            goto L77
        L70:
            r0 = move-exception
            r8 = r6
        L72:
            r6 = r8
        L73:
            com.bytedance.common.utility.io.IOUtils.close(r6)
            throw r0
        L77:
            com.bytedance.common.utility.io.IOUtils.close(r6)
            com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.CommercializeApi$RealApi r0 = com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.CommercializeApi.LIZ
            java.lang.String r3 = r7.getSecUid()
            if (r3 != 0) goto L84
            java.lang.String r3 = ""
        L84:
            com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.CommercializeApi$RealApi r2 = com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.CommercializeApi.LIZ
            com.bytedance.retrofit2.mime.TypedFile r1 = new com.bytedance.retrofit2.mime.TypedFile
            java.lang.String r0 = "image/*"
            r1.<init>(r0, r5)
            io.reactivex.Observable r1 = r2.imIllegalImageUpload(r3, r1)
            io.reactivex.Scheduler r0 = com.ss.android.ugc.aweme.im.thread.ImThreadManager.LIZLLL()
            io.reactivex.Observable r1 = r1.observeOn(r0)
            X.02L3 r0 = new X.02L3
            r0.<init>()
            r1.subscribe(r0)
        La1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS663S0100000_12.then$11(Y.AContinuationS663S0100000_12, bolts.Task):java.lang.Object");
    }

    public static final Object then$24(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        CharSequence charSequence;
        if (task.isCompleted() && (charSequence = (CharSequence) ((Pair) task.getResult()).getFirst()) != null && charSequence.length() != 0) {
            CropActivity cropActivity = (CropActivity) aContinuationS663S0100000_12.l0;
            if (cropActivity.r != null) {
                final boolean booleanExtra = cropActivity.getIntent().getBooleanExtra("extra_is_from_camera", false);
                final CropActivity cropActivity2 = (CropActivity) aContinuationS663S0100000_12.l0;
                final AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter = cropActivity2.p;
                if (avatarStoryPublishClickPresenter != null) {
                    final Bitmap originAvatar = cropActivity2.r;
                    Intrinsics.checkNotNull(originAvatar);
                    ((CropActivity) aContinuationS663S0100000_12.l0).getClass();
                    ISocialCampaignManager socialCampaignManager = SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager();
                    Bundle bundle = new Bundle();
                    bundle.putString(MiPushMessage.KEY_TOPIC, "modify_avatar");
                    final boolean z = !socialCampaignManager.isTaskActive(bundle);
                    Intrinsics.checkNotNullParameter(originAvatar, "originAvatar");
                    cropActivity2.showLoading(cropActivity2.getString(R.string.__res_0x7f11083c));
                    avatarStoryPublishClickPresenter.LJ = System.currentTimeMillis();
                    final IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
                    if (iExternalService != null) {
                        iExternalService.asyncService(avatarStoryPublishClickPresenter.LIZ, new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter$onPreviewStoryClicked$1$1
                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onLoad(AsyncAVService service, long j) {
                                Intrinsics.checkNotNullParameter(service, "service");
                                IVideoComposerService iVideoComposerServiceVideoComposerService = iExternalService.videoComposerService();
                                CropActivity cropActivity3 = cropActivity2;
                                boolean z2 = booleanExtra;
                                Bitmap bitmap = originAvatar;
                                AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter2 = avatarStoryPublishClickPresenter;
                                C500310Jcw.LIZ(bitmap, cropActivity3, null, z2, false, new ALambdaS235S0300000_12(iVideoComposerServiceVideoComposerService, cropActivity3, avatarStoryPublishClickPresenter2, 25), avatarStoryPublishClickPresenter2.LIZ, z, true);
                            }
                        });
                        return null;
                    }
                    return null;
                }
                return null;
            }
        }
        if (task.isCompleted()) {
            DmtToast.makeNegativeToast((CropActivity) aContinuationS663S0100000_12.l0, ((Number) ((Pair) task.getResult()).getSecond()).intValue()).show();
            ((CropActivity) aContinuationS663S0100000_12.l0).c4();
            return null;
        }
        DmtToast.makeNegativeToast((CropActivity) aContinuationS663S0100000_12.l0, R.string.__res_0x7f112c1b).show();
        ((CropActivity) aContinuationS663S0100000_12.l0).c4();
        return null;
    }

    public static final Object then$28(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        if (((Boolean) task.getResult()).booleanValue()) {
            TeenHeaderDetailActivity teenHeaderDetailActivity = (TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0;
            DmtToast.makeNeutralToast(teenHeaderDetailActivity, teenHeaderDetailActivity.getString(R.string.__res_0x7f1189d5)).show();
        } else {
            TeenHeaderDetailActivity teenHeaderDetailActivity2 = (TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0;
            DmtToast.makeNeutralToast(teenHeaderDetailActivity2, teenHeaderDetailActivity2.getString(R.string.__res_0x7f1189d3)).show();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveBitmap ");
        sb.append(task.getResult());
        ALog.i("TeenHeaderDetailActivity", StringBuilderCache.release(sb));
        ImageView imageView = ((TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0).g;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        ((TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0).getClass();
        ImageView imageView2 = ((TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0).g;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        View view = ((TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0).h;
        if (view != null) {
            view.setVisibility(8);
        }
        ImageView imageView3 = ((TeenHeaderDetailActivity) aContinuationS663S0100000_12.l0).f;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
            return null;
        }
        return null;
    }

    public static final Object then$3(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        CharSequence charSequence;
        if (task.isCompleted() && (charSequence = (CharSequence) ((Pair) task.getResult()).getFirst()) != null && charSequence.length() != 0) {
            ((Pair) task.getResult()).getFirst();
            MusiclistCoverCropActivity musiclistCoverCropActivity = (MusiclistCoverCropActivity) aContinuationS663S0100000_12.l0;
            String str = (String) ((Pair) task.getResult()).getFirst();
            musiclistCoverCropActivity.getClass();
            Intent intent = new Intent();
            intent.setData(Uri.fromFile(new File(str)));
            intent.putExtra("extra_finish_cropping", true);
            musiclistCoverCropActivity.setResult(-1, intent);
            musiclistCoverCropActivity.finish();
            return null;
        }
        if (task.isCompleted()) {
            DmtToast.makeNegativeToast((MusiclistCoverCropActivity) aContinuationS663S0100000_12.l0, ((Number) ((Pair) task.getResult()).getSecond()).intValue()).show();
            return null;
        }
        DmtToast.makeNegativeToast((MusiclistCoverCropActivity) aContinuationS663S0100000_12.l0, R.string.__res_0x7f112c1b).show();
        return null;
    }

    public static final Object then$5(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        RecyclerView.ItemAnimator itemAnimator;
        SimpleItemAnimator simpleItemAnimator;
        if (C619602Nb.LIZ((Collection) task.getResult())) {
            DmtLoadingDialog dmtLoadingDialog = ((ImageChooseUploadActivity) aContinuationS663S0100000_12.l0).a;
            if (dmtLoadingDialog != null) {
                dmtLoadingDialog.dismiss();
            }
            DmtTextView dmtTextView = ((ImageChooseUploadActivity) aContinuationS663S0100000_12.l0).f;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            ImageChooseUploadActivity imageChooseUploadActivity = (ImageChooseUploadActivity) aContinuationS663S0100000_12.l0;
            DmtTextView dmtTextView2 = imageChooseUploadActivity.f;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(imageChooseUploadActivity.getResources().getString(R.string.__res_0x7f116312));
            }
        } else {
            DmtTextView dmtTextView3 = ((ImageChooseUploadActivity) aContinuationS663S0100000_12.l0).f;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(8);
            }
            DmtLoadingDialog dmtLoadingDialog2 = ((ImageChooseUploadActivity) aContinuationS663S0100000_12.l0).a;
            if (dmtLoadingDialog2 != null) {
                dmtLoadingDialog2.dismiss();
            }
            C0BM7 c0bm7 = ((ImageChooseUploadActivity) aContinuationS663S0100000_12.l0).g;
            if (c0bm7 != null) {
                Object result = task.getResult();
                Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                c0bm7.LLLLLIL((Collection) result);
            }
            ImageChooseUploadActivity imageChooseUploadActivity2 = (ImageChooseUploadActivity) aContinuationS663S0100000_12.l0;
            RecyclerView recyclerView = imageChooseUploadActivity2.b;
            if (recyclerView != null) {
                recyclerView.setAdapter(imageChooseUploadActivity2.g);
            }
            RecyclerView recyclerView2 = ((ImageChooseUploadActivity) aContinuationS663S0100000_12.l0).b;
            if (recyclerView2 != null) {
                itemAnimator = recyclerView2.getItemAnimator();
            } else {
                itemAnimator = null;
            }
            if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            ImageChooseUploadActivity imageChooseUploadActivity3 = (ImageChooseUploadActivity) aContinuationS663S0100000_12.l0;
            C0BM7 c0bm72 = imageChooseUploadActivity3.g;
            if (c0bm72 != null) {
                c0bm72.k = imageChooseUploadActivity3.r;
                c0bm72.l = imageChooseUploadActivity3.s;
            }
        }
        ((ImageChooseUploadActivity) aContinuationS663S0100000_12.l0).q = false;
        return null;
    }

    public static final Object then$6(AContinuationS663S0100000_12 aContinuationS663S0100000_12, Task task) {
        RecyclerView.ItemAnimator itemAnimator;
        SimpleItemAnimator simpleItemAnimator;
        if (C619602Nb.LIZ((Collection) task.getResult())) {
            DmtLoadingDialog dmtLoadingDialog = ((ImageChooseActivity) aContinuationS663S0100000_12.l0).a;
            if (dmtLoadingDialog != null) {
                dmtLoadingDialog.dismiss();
            }
            DmtTextView dmtTextView = ((ImageChooseActivity) aContinuationS663S0100000_12.l0).f;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            ImageChooseActivity imageChooseActivity = (ImageChooseActivity) aContinuationS663S0100000_12.l0;
            DmtTextView dmtTextView2 = imageChooseActivity.f;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(imageChooseActivity.getResources().getString(R.string.__res_0x7f116312));
            }
        } else {
            DmtTextView dmtTextView3 = ((ImageChooseActivity) aContinuationS663S0100000_12.l0).f;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(8);
            }
            DmtLoadingDialog dmtLoadingDialog2 = ((ImageChooseActivity) aContinuationS663S0100000_12.l0).a;
            if (dmtLoadingDialog2 != null) {
                dmtLoadingDialog2.dismiss();
            }
            C0BM7 c0bm7 = ((ImageChooseActivity) aContinuationS663S0100000_12.l0).g;
            if (c0bm7 != null) {
                Object result = task.getResult();
                Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                c0bm7.LLLLLIL((Collection) result);
            }
            ImageChooseActivity imageChooseActivity2 = (ImageChooseActivity) aContinuationS663S0100000_12.l0;
            RecyclerView recyclerView = imageChooseActivity2.b;
            if (recyclerView != null) {
                recyclerView.setAdapter(imageChooseActivity2.g);
            }
            RecyclerView recyclerView2 = ((ImageChooseActivity) aContinuationS663S0100000_12.l0).b;
            if (recyclerView2 != null) {
                itemAnimator = recyclerView2.getItemAnimator();
            } else {
                itemAnimator = null;
            }
            if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            ImageChooseActivity imageChooseActivity3 = (ImageChooseActivity) aContinuationS663S0100000_12.l0;
            C0BM7 c0bm72 = imageChooseActivity3.g;
            if (c0bm72 != null) {
                c0bm72.k = imageChooseActivity3.q;
                c0bm72.l = imageChooseActivity3.r;
            }
        }
        ((ImageChooseActivity) aContinuationS663S0100000_12.l0).p = false;
        return null;
    }
}
