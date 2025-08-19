package Y;

import X.C1683230tnK;
import X.C1754620veT;
import X.C19449510wM;
import X.C19449610wN;
import X.InterfaceC1863300yTl;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.miniapp.anchor.AnchorApi;
import com.ss.android.ugc.aweme.miniapp.anchor.RecommendAnchorResp;
import com.ss.android.ugc.aweme.profile.api.PostscriptApi;
import com.ss.android.ugc.aweme.profile.ui.widget.PostscriptDialog;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class AContinuationS97S1100000_38 implements Continuation {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS97S1100000_38 aContinuationS97S1100000_38, Task task) {
        MutableLiveData mutableLiveData = (MutableLiveData) aContinuationS97S1100000_38.l1;
        String str = aContinuationS97S1100000_38.s0;
        IRetrofit iRetrofit = AnchorApi.LIZ;
        if (((RecommendAnchorResp) task.getResult()).LIZ() != null && ((RecommendAnchorResp) task.getResult()).LIZ().size() > 0) {
            mutableLiveData.setValue(((RecommendAnchorResp) task.getResult()).LIZ());
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("params_for_special", "game_platform");
            eventMapBuilderNewBuilder.appendParam("target_app_id", "2210");
            eventMapBuilderNewBuilder.appendParam("request_id", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("gc_bind_response", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp.anchor.AnchorApi", "com.ss.android.ugc.aweme.miniapp.anchor.AnchorApi", "lambda$fetchRecommendAnchor$1", "(Landroidx/lifecycle/MutableLiveData;Ljava/lang/String;Lbolts/Task;)Ljava/lang/Void;", ProfileManager.VERSION);
            return null;
        }
        return null;
    }

    public static final Object then$0(AContinuationS97S1100000_38 aContinuationS97S1100000_38, Task task) {
        String str;
        Integer numValueOf;
        String str2;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (task != null && !task.isCancelled() && !task.isFaulted() && task.getResult() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendFollowVerify result ");
            BaseResponse baseResponse = (BaseResponse) task.getResult();
            if (baseResponse != null) {
                numValueOf = Integer.valueOf(baseResponse.status_code);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(' ');
            BaseResponse baseResponse2 = (BaseResponse) task.getResult();
            if (baseResponse2 != null) {
                str2 = baseResponse2.status_msg;
            } else {
                str2 = null;
            }
            sb.append(str2);
            CrashlyticsWrapper.log("follow_postscript_ask", StringBuilderCache.release(sb));
            if (!((PostscriptApi.SendFollowVerify) task.getResult()).isSuccess()) {
                if (!TextUtils.isEmpty(((BaseResponse) task.getResult()).status_msg)) {
                    DmtToast.makeNegativeToast(((PostscriptDialog) aContinuationS97S1100000_38.l1).dialogContext, ((BaseResponse) task.getResult()).status_msg).show();
                } else {
                    DmtToast.makeNegativeToast(applicationContext, applicationContext.getString(R.string.__res_0x7f117019)).show();
                }
            } else {
                DmtToast.makeNeutralToast(applicationContext, applicationContext.getString(R.string.__res_0x7f11701a)).show();
                String str3 = C19449510wM.LIZIZ;
                C19449510wM c19449510wMLIZ = C19449610wN.LIZ();
                String text = aContinuationS97S1100000_38.s0;
                c19449510wMLIZ.getClass();
                Intrinsics.checkNotNullParameter(text, "text");
                c19449510wMLIZ.LIZ.storeString("last_send_postscript_text", text);
            }
        } else {
            DmtToast.makeNegativeToast(applicationContext, applicationContext.getString(R.string.__res_0x7f117019)).show();
            CrashlyticsWrapper.log("follow_postscript_ask", "sendFollowVerify error");
        }
        InterfaceC1863300yTl mobService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
        String uid = ((PostscriptDialog) aContinuationS97S1100000_38.l1).user.getUid();
        String strValueOf = String.valueOf(((PostscriptDialog) aContinuationS97S1100000_38.l1).user.getFollowStatus());
        boolean zImSendSuccess = ((PostscriptApi.SendFollowVerify) task.getResult()).imSendSuccess();
        int rawCheckCode = ((PostscriptApi.SendFollowVerify) task.getResult()).getRawCheckCode();
        mobService.getClass();
        String strLIZJ = C1754620veT.LIZJ(uid);
        if (zImSendSuccess) {
            str = "success";
        } else {
            str = "failure";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("chat_type", "private");
        eventMapBuilderNewBuilder.appendParam("conversation_id", strLIZJ);
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("process_id", "");
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.MESSAGE_TYPE, "text");
        eventMapBuilderNewBuilder.appendParam("is_resend", 0);
        eventMapBuilderNewBuilder.appendParam("relation_tag", strValueOf);
        eventMapBuilderNewBuilder.appendParam("send_status", str);
        eventMapBuilderNewBuilder.appendParam("raw_check_code", rawCheckCode);
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_follow_post");
        eventMapBuilderNewBuilder.appendParam("is_watch_chat_together_status", Boolean.valueOf(C1683230tnK.LIZIZ.LIZJ()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_message_response", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.service.ImMobServiceExtImpl", "com.ss.android.ugc.aweme.im.sdk.service.ImMobServiceExtImpl", "logSendPostscriptMsgResponse", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "0");
        return null;
    }

    public AContinuationS97S1100000_38(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
