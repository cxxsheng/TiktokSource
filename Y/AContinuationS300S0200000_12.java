package Y;

import X.AbstractC20455714uG;
import X.C0FQE;
import X.C0GDR;
import X.C0GU1;
import X.C0KY1;
import X.C0L25;
import X.C1723450uqC;
import X.C1741550vJO;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1879540ytx;
import X.C503370Jhs;
import X.C525180Kbx;
import X.C531060KlR;
import X.C699860RQn;
import X.InterfaceC503160JhX;
import android.app.Activity;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.ec.host.api.fresco.DownloadImageCallback;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fe.method.upload.PickPhotoUploadFeature;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImBelongErrorReportSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.ThreadInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.ui.widget.StatedButton;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.sticker.prop.fragment.StickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.pendant_base.ad_coins_task.ad_coins_capsule.AdCoinsCapsuleComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;

/* loaded from: classes5.dex */
public class AContinuationS300S0200000_12 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        ((Function1) aContinuationS300S0200000_12.l0).invoke((C1741550vJO) aContinuationS300S0200000_12.l1);
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        ((Function1) aContinuationS300S0200000_12.l0).invoke(((C503370Jhs) aContinuationS300S0200000_12.l1).LIZ);
        return Unit.INSTANCE;
    }

    public static final Object then$10(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        ((Ref.BooleanRef) aContinuationS300S0200000_12.l0).element = true;
        ((InterfaceC503160JhX) aContinuationS300S0200000_12.l1).result(Boolean.valueOf(Intrinsics.areEqual(task.getResult(), Boolean.TRUE)));
        return Unit.INSTANCE;
    }

    public static final Object then$11(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        DmtToast.makePositiveToast((Activity) aContinuationS300S0200000_12.l0, R.string.__res_0x7f117775).show();
        ((DownloadImageCallback) aContinuationS300S0200000_12.l1).onCancel();
        return null;
    }

    public static final Object then$5(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        DmtToast.makePositiveToast((Activity) aContinuationS300S0200000_12.l0, R.string.__res_0x7f117775).show();
        ((StatedButton) ((C0L25) aContinuationS300S0200000_12.l1).LIZ(R.id.nnd)).c = false;
        return null;
    }

    public static final Object then$9(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        ((Function0) aContinuationS300S0200000_12.l0).invoke();
        ((AdCoinsCapsuleComponent) aContinuationS300S0200000_12.l1).e = false;
        return Unit.INSTANCE;
    }

    public static final Object then$6(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        if (task != null && ((Boolean) task.getResult()).booleanValue()) {
            C1879540ytx c1879540ytx = (C1879540ytx) aContinuationS300S0200000_12.l0;
            if (c1879540ytx != null) {
                c1879540ytx.LIZ((AVMusic) aContinuationS300S0200000_12.l1, true);
                return null;
            }
            return null;
        }
        C1879540ytx c1879540ytx2 = (C1879540ytx) aContinuationS300S0200000_12.l0;
        if (c1879540ytx2 == null) {
            return null;
        }
        c1879540ytx2.LIZ((AVMusic) aContinuationS300S0200000_12.l1, false);
        return null;
    }

    public static final Object then$1(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        if (!((PickPhotoUploadFeature) aContinuationS300S0200000_12.l0).isCancelUpload) {
            if (task.getResult() != null) {
                ((PickPhotoUploadFeature) aContinuationS300S0200000_12.l0).onFileSelected.onSuccess((JSONArray) task.getResult());
            } else {
                ((PickPhotoUploadFeature) aContinuationS300S0200000_12.l0).onFileSelected.onFailed(0, "uploadFailed");
            }
            if (((C0KY1) aContinuationS300S0200000_12.l1) == null) {
                Function0<Unit> function0 = ((PickPhotoUploadFeature) aContinuationS300S0200000_12.l0).mOnUploadFinishedListener;
                if (function0 != null) {
                    function0.invoke();
                }
                C531060KlR.LIZLLL(((PickPhotoUploadFeature) aContinuationS300S0200000_12.l0).mImageWidth);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object then$12(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        if (task.isCompleted()) {
            IMLog.i(((AbstractC20455714uG) aContinuationS300S0200000_12.l0).c, "onLoadMoreConversationOpt it.isCompleted");
            Function1 function1 = (Function1) aContinuationS300S0200000_12.l1;
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            function1.invoke(result);
        } else if (task.isFaulted()) {
            String str = ((AbstractC20455714uG) aContinuationS300S0200000_12.l0).c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadMoreConversationOpt error is ");
            sb.append(task.getError());
            IMLog.i(str, StringBuilderCache.release(sb));
        } else if (task.isCancelled()) {
            IMLog.e(((AbstractC20455714uG) aContinuationS300S0200000_12.l0).c, "onLoadMoreConversationOpt it cancel");
        }
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        if (task.isCompleted()) {
            ArrayList arrayList = (ArrayList) task.getResult();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mediaModelList size: ");
            sb.append(arrayList.size());
            IMLog.i("IMShareMediaHelper", StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(arrayList);
            if (!arrayList.isEmpty()) {
                Iterator it = ((List) aContinuationS300S0200000_12.l0).iterator();
                while (it.hasNext()) {
                    C525180Kbx.LIZIZ((String) it.next(), arrayList, false, null, false, null, null, (Function1) aContinuationS300S0200000_12.l1, null, 328);
                }
            }
        } else if (task.isFaulted()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shareLocalVideo task error: ");
            sb2.append(task.getError());
            IMLog.i("IMShareMediaHelper", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        SessionInfo sessionInfo = (SessionInfo) aContinuationS300S0200000_12.l0;
        ImPerfMonitor.LJIILLIIL(sessionInfo.getConversationId(), sessionInfo.getExt().getEnterChatCreateGroupType(), (Map) task.getResult(), sessionInfo.getTargetMsgOrderIndex(), (ThreadInfo) aContinuationS300S0200000_12.l1);
        String conversationId = sessionInfo.getConversationId();
        String enterMethodForMob = sessionInfo.getEnterMethodForMob();
        if (((Boolean) ImBelongErrorReportSettings.LIZJ.getValue()).booleanValue()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            String strLIZ = C0FQE.LIZ();
            if (conversationLJII != null && !ConversationExtKt.LJLLLLLL(conversationLJII, strLIZ)) {
                IMModuleTag iMModuleTag = IMModuleTag.BELONG_ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Wrong messages from conversation: ");
                sb.append(conversationId);
                sb.append("  scene: enter_chat!");
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJIL(conversationLJII.getConversationType(), "conv_type");
                c1849320y7D.LJJIFFI("conv_ids", conversationId);
                c1849320y7D.LJJIFFI("enter_from", enterMethodForMob);
                c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "enter_chat");
                c1849320y7D.LJJIFFI("account_curr_id", strLIZ);
                C1866710yZG.LJFF("im_msg_belong_error", c1849320y7D.builder());
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object then$7(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        boolean z = true;
        if (((C0GDR) task.getResult()).LJJIIJZLJL((Effect) aContinuationS300S0200000_12.l0, true, false)) {
            ((ArrayList) ((StickerPropDetailFragment) aContinuationS300S0200000_12.l1).L1).add(((Effect) aContinuationS300S0200000_12.l0).getEffectId());
        }
        Effect effect = (Effect) aContinuationS300S0200000_12.l0;
        if (effect == null || effect.getEffectType() != 1) {
            z = false;
        }
        if (z) {
            C0GU1 c0gu1 = (C0GU1) task.getResult();
            List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(((Effect) aContinuationS300S0200000_12.l0).getEffectId());
            final StickerPropDetailFragment stickerPropDetailFragment = (StickerPropDetailFragment) aContinuationS300S0200000_12.l1;
            c0gu1.LIZ(listListOf, null, new IFetchEffectListByIdsListener() { // from class: X.0KpR
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    stickerPropDetailFragment.getExternalService().getEffectFetchService().setChildrenEffectListResponse(effectListResponse);
                }
            });
        } else if (!C699860RQn.LJIIJJI((Effect) aContinuationS300S0200000_12.l0) && StringUtilsKt.isNonNullOrEmpty(((Effect) aContinuationS300S0200000_12.l0).getParentId())) {
            C0GU1 c0gu12 = (C0GU1) task.getResult();
            String parentId = ((Effect) aContinuationS300S0200000_12.l0).getParentId();
            Intrinsics.checkNotNull(parentId);
            List<String> listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(parentId);
            final StickerPropDetailFragment stickerPropDetailFragment2 = (StickerPropDetailFragment) aContinuationS300S0200000_12.l1;
            c0gu12.LIZ(listListOf2, null, new IFetchEffectListByIdsListener() { // from class: X.0KpS
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    stickerPropDetailFragment2.getExternalService().getEffectFetchService().setChildrenEffectListResponse(effectListResponse);
                }
            });
            return null;
        }
        return null;
    }

    public static final Object then$8(AContinuationS300S0200000_12 aContinuationS300S0200000_12, Task task) {
        boolean z = true;
        if (((C0GDR) task.getResult()).LJJIIJZLJL((Effect) aContinuationS300S0200000_12.l0, true, false)) {
            ((HalfStickerPropDetailFragment) aContinuationS300S0200000_12.l1).effectReady.add(((Effect) aContinuationS300S0200000_12.l0).getEffectId());
        }
        Effect effect = (Effect) aContinuationS300S0200000_12.l0;
        if (effect == null || effect.getEffectType() != 1) {
            z = false;
        }
        if (z) {
            C0GU1 c0gu1 = (C0GU1) task.getResult();
            List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(((Effect) aContinuationS300S0200000_12.l0).getEffectId());
            final HalfStickerPropDetailFragment halfStickerPropDetailFragment = (HalfStickerPropDetailFragment) aContinuationS300S0200000_12.l1;
            c0gu1.LIZ(listListOf, null, new IFetchEffectListByIdsListener() { // from class: X.0KpT
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    halfStickerPropDetailFragment.getExternalService().getEffectFetchService().setChildrenEffectListResponse(effectListResponse);
                }
            });
        } else if (!C699860RQn.LJIIJJI((Effect) aContinuationS300S0200000_12.l0) && StringUtilsKt.isNonNullOrEmpty(((Effect) aContinuationS300S0200000_12.l0).getParentId())) {
            C0GU1 c0gu12 = (C0GU1) task.getResult();
            String parentId = ((Effect) aContinuationS300S0200000_12.l0).getParentId();
            Intrinsics.checkNotNull(parentId);
            List<String> listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(parentId);
            final HalfStickerPropDetailFragment halfStickerPropDetailFragment2 = (HalfStickerPropDetailFragment) aContinuationS300S0200000_12.l1;
            c0gu12.LIZ(listListOf2, null, new IFetchEffectListByIdsListener() { // from class: X.0KpU
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    halfStickerPropDetailFragment2.getExternalService().getEffectFetchService().setChildrenEffectListResponse(effectListResponse);
                }
            });
            return null;
        }
        return null;
    }

    public AContinuationS300S0200000_12(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
