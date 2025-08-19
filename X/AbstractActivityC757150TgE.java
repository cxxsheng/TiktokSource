package X;

import cn.everphoto.model.EpTemplate;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0TgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractActivityC757150TgE extends AbstractActivityC706820RhF {
    public boolean j;
    public final ArrayList<EpTemplate> k = new ArrayList<>();
    public int l = 40;

    public abstract String getTag();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.j = true;
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.j = false;
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mom.sma5.ba.loa12", "com_ss_android_ugc_aweme_tools_moment_smartvideo_base_LoadingBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void v4(int i, long j, String errorState, String str) {
        long templateId;
        String str2;
        Intrinsics.checkNotNullParameter(errorState, "errorState");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTag());
        sb.append("Monitor");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("serviceName:");
        sb2.append("smart_video_loading_page_success_rate");
        sb2.append(", duration:");
        sb2.append(j);
        sb2.append(", templateId=");
        long templateId2 = -1;
        if (this.k.size() > 0) {
            templateId = this.k.get(0).getMergedTemplateItem().getTemplateId();
        } else {
            templateId = -1;
        }
        sb2.append(templateId);
        sb2.append(", errorCode:");
        sb2.append(i);
        sb2.append(", errorMessage:");
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        sb2.append(str2);
        C1G59.LIZLLL(c530450KkS, strRelease, StringBuilderCache.release(sb2));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            if (this.k.size() > 0) {
                templateId2 = this.k.get(0).getMergedTemplateItem().getTemplateId();
            }
            jSONObject.put("template_id", templateId2);
            jSONObject.put("error_state", errorState);
            jSONObject.put("error_code", i);
            if (str == null) {
                str = "";
            }
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str);
            TerminalMonitor.monitorStatusRate("smart_video_loading_page_success_rate", 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mom.sma5.ba.loa12", "moloaer", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
