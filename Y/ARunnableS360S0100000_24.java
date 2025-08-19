package Y;

import X.C1012950cME;
import X.C1029920cnb;
import X.C1030040cnn;
import X.C1067830dmk;
import X.C1074300dxB;
import X.C1074440dxP;
import X.C1077430e2E;
import X.C1077490e2K;
import X.C1077530e2O;
import X.C16YH;
import X.C207000kD;
import X.C817760Vvn;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class ARunnableS360S0100000_24 implements Runnable {
    public final int $t;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS360S0100000_24 aRunnableS360S0100000_24) {
        C1012950cME.LIZJ((View) aRunnableS360S0100000_24.l0);
    }

    public static final void run$6(ARunnableS360S0100000_24 aRunnableS360S0100000_24) {
        EmojiViewHelper.checkEmoji((TextView) aRunnableS360S0100000_24.l0);
    }

    public static final void run$2(ARunnableS360S0100000_24 aRunnableS360S0100000_24) throws Resources.NotFoundException {
        ((C1067830dmk) aRunnableS360S0100000_24.l0).a.LJJLIIIJILLIZJL();
    }

    public static final void run$4(ARunnableS360S0100000_24 aRunnableS360S0100000_24) throws Resources.NotFoundException {
        ((C1077530e2O) aRunnableS360S0100000_24.l0).a.LJJLIIIJILLIZJL();
    }

    public static final void run$10(ARunnableS360S0100000_24 aRunnableS360S0100000_24) {
        Lifecycle lifecycle;
        C1074300dxB c1074300dxB = (C1074300dxB) aRunnableS360S0100000_24.l0;
        Function0<Unit> function0 = c1074300dxB.b;
        if (function0 != null) {
            function0.invoke();
        }
        c1074300dxB.b = null;
        LifecycleOwner lifecycleOwner = c1074300dxB.a;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(c1074300dxB);
        }
        c1074300dxB.a = null;
    }

    public static final void run$11(ARunnableS360S0100000_24 aRunnableS360S0100000_24) {
        Lifecycle lifecycle;
        C1074300dxB c1074300dxB = (C1074300dxB) aRunnableS360S0100000_24.l0;
        LifecycleOwner lifecycleOwner = c1074300dxB.a;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(c1074300dxB);
        }
    }

    public static final void run$12(ARunnableS360S0100000_24 aRunnableS360S0100000_24) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_exp_map_thread_info", (JSONObject) aRunnableS360S0100000_24.l0, "com.ss.android.ugc.aweme.legoImp.task.jarvis.expmap.ThreadMetricsTask", "com.ss.android.ugc.aweme.legoImp.task.jarvis.expmap.ThreadMetricsTask", "lambda$reportTea$0", "(Lorg/json/JSONObject;)V", ProfileManager.VERSION);
    }

    public static final void run$5(ARunnableS360S0100000_24 aRunnableS360S0100000_24) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C1077490e2K) aRunnableS360S0100000_24.l0).a.c, R.id.eez);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.callOnClick();
        }
    }

    public static final void run$8(ARunnableS360S0100000_24 aRunnableS360S0100000_24) {
        SmartRouter.buildRoute(((C1029920cnb) aRunnableS360S0100000_24.l0).getActContext(), "aweme://main").open();
    }

    public static final void run$3(ARunnableS360S0100000_24 aRunnableS360S0100000_24) {
        Activity activity;
        View icon = ((C1074440dxP) aRunnableS360S0100000_24.l0).a.b.LJIIJ(R.id.d_j_res_0x7f0a2055).LJJIJIL();
        OlderGuideManager.LIZ.getClass();
        Intrinsics.checkNotNullParameter(icon, "icon");
        Context context = icon.getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            Keva repo = Keva.getRepo(OlderGuideManager.LJII(false));
            if (!repo.getBoolean("older_guide_comment_pop_show", false)) {
                repo.storeBoolean("older_guide_comment_pop_show", true);
                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                builder.setNeedArrow(true);
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f111b53);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
                builder.setBubbleText(strLJFF);
                builder.setAutoDismissDelayMillis(5000L);
                builder.setOutSideTouchable(true);
                builder.build().show(icon, 3, true);
            }
        }
    }

    public static final void run$7(ARunnableS360S0100000_24 aRunnableS360S0100000_24) {
        AnchorTransData anchorTransData;
        JSONObject jSONObject = (JSONObject) aRunnableS360S0100000_24.l0;
        String strOptString = jSONObject.optString("draftId");
        String strOptString2 = jSONObject.optString(MiPushMessage.KEY_TITLE);
        HashMap map = new HashMap();
        map.put("shop_draft_id", strOptString);
        if (!strOptString.isEmpty()) {
            anchorTransData = new AnchorTransData("user_click", AnchorBusinessType.SHOP.getTYPE(), GsonProtectorUtils.toJson(new Gson(), map), strOptString2, "", 1);
        } else {
            anchorTransData = null;
        }
        EventBusWrapper.post(new C16YH(anchorTransData));
    }

    public static final void run$1(ARunnableS360S0100000_24 aRunnableS360S0100000_24) {
        boolean z;
        C1077430e2E c1077430e2E = (C1077430e2E) aRunnableS360S0100000_24.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1077430e2E.c, R.id.comment_container);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1077430e2E.c, R.id.d_j_res_0x7f0a2055);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
            ViewParent parent2 = parent.getParent();
            boolean z2 = true;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() != 0) {
                z2 = false;
            }
            try {
                c1077430e2E.LJJL(" cv " + z + " iv " + z2 + " isx " + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getScaleX() + " isy " + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getScaleY() + " d " + ((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).getDrawable() + " iw " + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getWidth() + " ih " + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight() + " ia " + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getAlpha() + " ca " + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getAlpha() + " parent:" + parent + ",alpha:" + ((ViewGroup) parent).getAlpha() + " parent2:" + parent2 + ",alpha:" + ((ViewGroup) parent2).getAlpha());
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee126", "lambda$logCommentVisibilityWhenPageSelected$13", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        c1077430e2E.LJJL("onPageSelected, commentImageContainer or commentImage null");
    }

    public static final void run$9(ARunnableS360S0100000_24 aRunnableS360S0100000_24) {
        JSONObject jSONObject = (JSONObject) aRunnableS360S0100000_24.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive asyncGoodsEditInfo, params:");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        ALog.i("EcomAnchorInfo", StringBuilderCache.release(sb));
        String strOptString = jSONObject.optString("draftId");
        String strOptString2 = jSONObject.optString(MiPushMessage.KEY_TITLE);
        HashMap map = new HashMap();
        map.put("shop_draft_id", strOptString);
        AnchorTransData anchorTransData = null;
        if (C207000kD.LIZ()) {
            if (!strOptString.isEmpty()) {
                anchorTransData = new AnchorTransData("user_click", AnchorBusinessType.SHOP.getTYPE(), GsonProtectorUtils.toJson(new Gson(), map), strOptString2, "", 1);
            }
            EventBusWrapper.postSticky(new C1030040cnn(anchorTransData));
        } else {
            if (!strOptString.isEmpty()) {
                anchorTransData = new AnchorTransData("user_click", AnchorBusinessType.SHOP.getTYPE(), GsonProtectorUtils.toJson(new Gson(), map), strOptString2, "", 1);
            }
            EventBusWrapper.post(new C16YH(anchorTransData));
        }
    }

    public ARunnableS360S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
