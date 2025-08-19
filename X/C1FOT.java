package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.precisefuse.BusinessTokenType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignPendantAndDialogService;
import com.ss.android.ugc.aweme.campaign_impl.CampaignPendantAndDialogManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeActivity;
import com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance;
import com.ss.android.ugc.aweme.specact.interactVideo.ActivityVideoShowSmallOptimize;
import com.ss.android.ugc.aweme.specact.interactVideo.AlphaPlayerVideoEntrance;
import com.ss.android.ugc.aweme.specact.interactVideo.IInteractVideoService;
import com.ss.android.ugc.aweme.specact.interactVideo.InteractVideoService;
import com.ss.android.ugc.aweme.specact.interactVideo.LottieViewEntrance;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.1FOT, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FOT implements InterfaceC1140980fgj, InterfaceC1652700t05 {
    public static final C19Q0 f = new Object() { // from class: X.19Q0
    };
    public static final Keva g = Keva.getRepo("universal_activity_entrance_view");
    public final C1FOU a = new C1FOU();
    public AbstractActivityVideoEntrance b;
    public Integer c;
    public Integer d;
    public Aweme e;

    @Override // X.InterfaceC1652700t05
    public final void LIZLLL() {
        AbstractActivityVideoEntrance abstractActivityVideoEntrance = this.b;
        if (abstractActivityVideoEntrance != null) {
            abstractActivityVideoEntrance.unBind();
        }
        LJII(150, this.e);
    }

    @Override // X.InterfaceC1140980fgj
    public final void LJ() {
        AbstractActivityVideoEntrance abstractActivityVideoEntrance = this.b;
        if ((abstractActivityVideoEntrance instanceof InterfaceC1140980fgj) && abstractActivityVideoEntrance != null) {
            abstractActivityVideoEntrance.LJ();
        }
    }

    @Override // X.InterfaceC1652700t05
    public final boolean LJFF() {
        String activityId;
        AwemeActivity awemeActivity;
        C1FOU c1fou = this.a;
        if (c1fou.LIZ && c1fou.LIZJ) {
            String str = c1fou.LJFF;
            Aweme aweme = c1fou.LIZIZ;
            if (aweme != null && (awemeActivity = aweme.getAwemeActivity()) != null) {
                activityId = awemeActivity.getActivityId();
            } else {
                activityId = null;
            }
            if (!c1fou.LIZJ(str, activityId)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1652700t05
    public final void onViewHolderUnSelected() {
        Boolean boolValueOf;
        FrameLayout frameLayout;
        AbstractActivityVideoEntrance abstractActivityVideoEntrance = this.b;
        if (abstractActivityVideoEntrance != null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AbstractActivityVideoEntrance onViewHolderUnSelected():bigRootLayout?.isVisibile()=");
            FrameLayout frameLayout2 = abstractActivityVideoEntrance.b;
            if (frameLayout2 != null) {
                boolValueOf = Boolean.valueOf(ViewExtensionsKt.isVisibile(frameLayout2));
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            campaignLogger.i("activity_video", StringBuilderCache.release(sb));
            FrameLayout frameLayout3 = abstractActivityVideoEntrance.b;
            if (frameLayout3 != null && ViewExtensionsKt.isVisibile(frameLayout3) && (frameLayout = abstractActivityVideoEntrance.b) != null) {
                ViewExtensionsKt.makeGone(frameLayout);
            }
            AbstractActivityVideoEntrance.LJIIIIZZ(false);
        }
    }

    @Override // X.InterfaceC1652700t05
    public final void LJI(Aweme aweme) {
        String activityId;
        AwemeActivity awemeActivity;
        AbstractActivityVideoEntrance abstractActivityVideoEntrance = this.b;
        if (abstractActivityVideoEntrance != null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AbstractActivityVideoEntrance onViewHolderSelected(): mob=");
            sb.append(true);
            sb.append(", aweme=");
            sb.append(aweme);
            campaignLogger.i("activity_video", StringBuilderCache.release(sb));
            abstractActivityVideoEntrance.f = aweme;
            if (!abstractActivityVideoEntrance.a.LIZ) {
                campaignLogger.i("activity_video", "AbstractActivityVideoEntrance onViewHolderSelected(): mSubData.isInteractVideo=false,不是互动视频");
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("group_id", abstractActivityVideoEntrance.LJII());
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) abstractActivityVideoEntrance.LJFF());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("interact_video_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance", "mobActivityVideoPlay", "()V", "0");
            C1FOU c1fou = abstractActivityVideoEntrance.a;
            String activityId2 = c1fou.LIZLLL;
            int i = c1fou.LJIIIZ;
            String str = c1fou.LJFF;
            Intrinsics.checkNotNullParameter(activityId2, "activityId");
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("activity_id", activityId2);
                linkedHashMap.put("video_type", Integer.valueOf(i));
                linkedHashMap.put("aweme_id", str);
                JSONObject jSONObject = new JSONObject(linkedHashMap);
                TerminalMonitor.monitorStatusRate("activity_video_start_play", 0, jSONObject);
                campaignLogger.w("activity_video", "activity_video_start_play  -  status=0 - " + jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.int24.ter2", "moacvipl", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            campaignLogger2.i("activity_video", "AbstractActivityVideoEntrance onViewHolderSelected(): 互动视频");
            AbstractActivityVideoEntrance.LJIIIIZZ(true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("interact_video_play,group_id=");
            sb2.append(abstractActivityVideoEntrance.LJII());
            campaignLogger2.i("activity_video", StringBuilderCache.release(sb2));
            if ((!StringsKt__StringsKt.isBlank(abstractActivityVideoEntrance.a.LIZ())) && abstractActivityVideoEntrance.a.LIZIZ()) {
                if (((Boolean) ActivityVideoShowSmallOptimize.LIZ.getValue()).booleanValue()) {
                    abstractActivityVideoEntrance.LIZJ("follow_video");
                    return;
                }
                C1FOU c1fou2 = abstractActivityVideoEntrance.a;
                if (c1fou2.LIZJ) {
                    String str2 = c1fou2.LJFF;
                    if (aweme != null && (awemeActivity = aweme.getAwemeActivity()) != null) {
                        activityId = awemeActivity.getActivityId();
                    } else {
                        activityId = null;
                    }
                    if (!c1fou2.LIZJ(str2, activityId)) {
                        return;
                    }
                }
                ICampaignPendantAndDialogService iCampaignPendantAndDialogServiceLIZIZ = CampaignPendantAndDialogManager.LIZIZ();
                if (iCampaignPendantAndDialogServiceLIZIZ == null || !iCampaignPendantAndDialogServiceLIZIZ.LIZ()) {
                    return;
                }
                campaignLogger2.i("activity_video", "AbstractActivityVideoEntrance onViewHolderSelected():展示小挂件");
                abstractActivityVideoEntrance.LIZJ("follow_video");
                return;
            }
            campaignLogger2.i("activity_video", "AbstractActivityVideoEntrance onViewHolderSelected(): mSubData不合法或者不在活动时间范围内");
            abstractActivityVideoEntrance.LIZLLL();
        }
    }

    @Override // X.InterfaceC1652700t05
    public final void LIZ(Aweme aweme, float f2) {
        AbstractActivityVideoEntrance abstractActivityVideoEntrance = this.b;
        if (abstractActivityVideoEntrance != null) {
            abstractActivityVideoEntrance.LIZ(aweme, f2);
        }
    }

    @Override // X.InterfaceC1652700t05
    public final void LIZIZ(int i, int i2) {
        this.c = Integer.valueOf(R.id._3tn_res_0x7f0ac177);
        this.d = Integer.valueOf(R.id._3tq_res_0x7f0ac17a);
    }

    public static void LJII(int i, Aweme aweme) {
        Object objCreateFailure;
        String activityId;
        long jLongValue;
        if (aweme != null) {
            try {
                IInteractVideoService iInteractVideoServiceLIZLLL = InteractVideoService.LIZLLL();
                AwemeActivity awemeActivity = aweme.getAwemeActivity();
                if (awemeActivity == null || (activityId = awemeActivity.getActivityId()) == null) {
                    activityId = "";
                }
                C1140990fgk c1140990fgkLIZ = iInteractVideoServiceLIZLLL.LIZ(activityId);
                if (c1140990fgkLIZ != null) {
                    if (StringUtilsKt.isNonNullOrEmpty(c1140990fgkLIZ.LJII())) {
                        JsonObject jsonObject = new JsonObject();
                        Long lLJI = c1140990fgkLIZ.LJI();
                        if (lLJI != null) {
                            jLongValue = lLJI.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        jsonObject.add("activityTime", new JsonPrimitive((Number) Long.valueOf(jLongValue)));
                        C1259590im2.LIZJ(c1140990fgkLIZ.LJII(), BusinessTokenType.SPEC_INTERACT_VIDEO, i, jsonObject);
                    }
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.int24.uni29", "rslatok", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    @Override // X.InterfaceC1652700t05
    public final void LIZJ(View view, Aweme aweme, boolean z, FragmentActivity fragmentActivity) {
        String activityId;
        int iIntValue;
        Integer numValueOf;
        AwemeActivity awemeActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        LJII(50, aweme);
        AbstractActivityVideoEntrance abstractActivityVideoEntrance = this.b;
        if (abstractActivityVideoEntrance != null) {
            abstractActivityVideoEntrance.LIZLLL();
        }
        if (!C1141000fgl.LIZ(aweme)) {
            return;
        }
        this.e = aweme;
        if (aweme == null || (awemeActivity = aweme.getAwemeActivity()) == null || (activityId = awemeActivity.getActivityId()) == null) {
            activityId = "";
        }
        C1140990fgk c1140990fgkLIZ = InteractVideoService.LIZLLL().LIZ(activityId);
        AbstractActivityVideoEntrance alphaPlayerVideoEntrance = null;
        if (c1140990fgkLIZ != null && (numValueOf = Integer.valueOf(c1140990fgkLIZ.LJIIIIZZ())) != null) {
            if (numValueOf.intValue() == 0) {
                alphaPlayerVideoEntrance = new LottieViewEntrance(this.a);
            } else if (numValueOf.intValue() == 1) {
                alphaPlayerVideoEntrance = new AlphaPlayerVideoEntrance(this.a);
            }
        }
        this.b = alphaPlayerVideoEntrance;
        if (alphaPlayerVideoEntrance != null) {
            Integer num = this.c;
            int iIntValue2 = 0;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Integer num2 = this.d;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            alphaPlayerVideoEntrance.LJI(iIntValue, iIntValue2);
        }
        AbstractActivityVideoEntrance abstractActivityVideoEntrance2 = this.b;
        if (abstractActivityVideoEntrance2 != null) {
            abstractActivityVideoEntrance2.LIZIZ(view, aweme, z, fragmentActivity);
        }
    }
}
