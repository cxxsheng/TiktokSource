package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.data.DiskDataSource;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.data.RetryDataManager$saveOrUpdate$1;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.data.RetryDataManager$saveOrUpdate$2;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* renamed from: X.0GH0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GH0 {
    public final C0GH1 LIZ;
    public final DiskDataSource LIZIZ;

    public final void LIZ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        C0GH1 c0gh1 = this.LIZ;
        c0gh1.getClass();
        ((ConcurrentHashMap) c0gh1.LIZ).remove(taskId);
        DiskDataSource diskDataSource = this.LIZIZ;
        diskDataSource.getClass();
        ((Keva) diskDataSource.LIZ.getValue()).erase(taskId);
    }

    public final C416920GGh LIZIZ(String taskId) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        C0GH1 c0gh1 = this.LIZ;
        c0gh1.getClass();
        C416920GGh c416920GGh = (C416920GGh) ((ConcurrentHashMap) c0gh1.LIZ).get(taskId);
        if (c416920GGh == null) {
            DiskDataSource diskDataSource = this.LIZIZ;
            diskDataSource.getClass();
            Object obj = null;
            try {
                String string = ((Keva) diskDataSource.LIZ.getValue()).getString(taskId, "");
                if (string != null && string.length() != 0) {
                    objCreateFailure = (C416920GGh) GsonUtil.fromJson(string, C416920GGh.class);
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.qu.retry.dat.DiskDataSource", "g", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            c416920GGh = (C416920GGh) obj;
            if (c416920GGh != null) {
                C0GH1 c0gh12 = this.LIZ;
                c0gh12.getClass();
                ((ConcurrentHashMap) c0gh12.LIZ).put(taskId, c416920GGh);
            }
        }
        return c416920GGh;
    }

    public C0GH0(C0GH1 memoryDataSource, DiskDataSource diskDataSource) {
        Intrinsics.checkNotNullParameter(memoryDataSource, "memoryDataSource");
        Intrinsics.checkNotNullParameter(diskDataSource, "diskDataSource");
        this.LIZ = memoryDataSource;
        this.LIZIZ = diskDataSource;
    }

    public final C0GHW LIZJ(C416940GGj c416940GGj, Effect effect) {
        String str;
        List<? extends UrlModel> list = null;
        if (c416940GGj != null) {
            str = c416940GGj.LIZIZ;
            list = c416940GGj.LIZ;
        } else {
            str = null;
        }
        C0GHV c0ghv = new C0GHV(effect, list, str);
        C0GHW c0ghw = new C0GHW();
        c0ghv.LIZJ = c0ghw;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("effect_param");
                if (jSONObjectOptJSONObject != null) {
                    c0ghv.LIZ(jSONObjectOptJSONObject);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("biz_param");
                if (jSONObjectOptJSONObject2 != null) {
                    c0ghv.LIZ(jSONObjectOptJSONObject2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.retry.dat.ReqJsonParser", "parseReqJson", "java/lang/Exception", ProfileManager.VERSION);
            }
            return c0ghv.LIZJ;
        }
        return c0ghw;
    }

    public final C416920GGh LJ(C416920GGh retryData, String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(retryData, "retryData");
        C0GH1 c0gh1 = this.LIZ;
        c0gh1.getClass();
        C416920GGh c416920GGh = (C416920GGh) ((ConcurrentHashMap) c0gh1.LIZ).get(taskId);
        if (c416920GGh == null) {
            c416920GGh = new C416920GGh(taskId);
        }
        C416940GGj c416940GGj = retryData.LIZLLL;
        if (c416940GGj != null) {
            c416920GGh.LIZLLL = c416940GGj;
        }
        C0GID c0gid = retryData.LIZJ;
        if (c0gid != null) {
            c416920GGh.LIZJ = c0gid;
        }
        String str = retryData.LJ;
        if (str != null) {
            c416920GGh.LJ = str;
        }
        Long l = retryData.LJFF;
        if (l != null) {
            c416920GGh.LJFF = l;
        }
        C0GH1 c0gh12 = this.LIZ;
        c0gh12.getClass();
        ((ConcurrentHashMap) c0gh12.LIZ).put(taskId, c416920GGh);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new RetryDataManager$saveOrUpdate$2(this, taskId, c416920GGh, null), 3, null);
        return c416920GGh;
    }

    public final C416920GGh LIZLLL(String taskId, AigcRetryDetail aigcRetryDetail, String str) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        C0GH1 c0gh1 = this.LIZ;
        c0gh1.getClass();
        C416920GGh c416920GGh = (C416920GGh) ((ConcurrentHashMap) c0gh1.LIZ).get(taskId);
        if (c416920GGh == null) {
            c416920GGh = new C416920GGh(taskId);
        }
        if (aigcRetryDetail != null) {
            String toastContentyImpl = aigcRetryDetail.getToastContentyImpl();
            String buttonContentImpl = aigcRetryDetail.getButtonContentImpl();
            if (buttonContentImpl == null) {
                buttonContentImpl = "重试";
            }
            Integer retryPolicyImpl = aigcRetryDetail.getRetryPolicyImpl();
            if (retryPolicyImpl != null) {
                iIntValue = retryPolicyImpl.intValue();
            } else {
                iIntValue = 1;
            }
            String retrySceneImpl = aigcRetryDetail.getRetrySceneImpl();
            if (retrySceneImpl == null) {
                retrySceneImpl = "";
            }
            c416920GGh.LIZJ = new C0GID(toastContentyImpl, buttonContentImpl, iIntValue, retrySceneImpl);
        }
        if (str != null) {
            c416920GGh.LJ = str;
        }
        C0GH1 c0gh12 = this.LIZ;
        c0gh12.getClass();
        ((ConcurrentHashMap) c0gh12.LIZ).put(taskId, c416920GGh);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new RetryDataManager$saveOrUpdate$1(this, taskId, c416920GGh, null), 3, null);
        return c416920GGh;
    }
}
