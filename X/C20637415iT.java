package X;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.service.IExternalUtilService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.15iT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20637415iT {
    public static final C20637415iT LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C19511611Ff LIZJ;
    public static final C19511611Ff LIZLLL;
    public static int LJ;
    public static boolean LJFF;
    public static boolean LJI;

    public static boolean LIZIZ() {
        if (ABImGlobalPlaneExp.LIZ() && ABImGlobalPlaneExp.LIZIZ().LIZ() >= 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (!IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).isImPageSplitToFamiliar() || LIZIZ()) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL() {
        IExternalUtilService utilService;
        if (!LIZJ() || C1025630cgg.LIZ()) {
            return false;
        }
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (utilService = iIMService.getUtilService()) != null && utilService.LJII()) {
            return false;
        }
        return true;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C20637415iT.class, "isGuidePopShown", "isGuidePopShown()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C20637415iT.class, "isTitleAutoOpened", "isTitleAutoOpened()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LIZ = new C20637415iT();
        LIZJ = new C19511611Ff(10, "familiar_im_guide_shown", null, false);
        LIZLLL = new C19511611Ff(10, "familiar_im_guide_title_opened", null, false);
    }

    public final void onIMUnreadCountEvent(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lastImCount = ");
        sb.append(LJ);
        sb.append(" imCount = ");
        sb.append(i);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (i > LJ) {
            LJFF = true;
        }
        LJ = i;
    }

    public static void LIZ(final FragmentActivity fragmentActivity, final View view) {
        IExternalUtilService utilService;
        if (view != null) {
            C20637415iT c20637415iT = LIZ;
            c20637415iT.getClass();
            if (!LIZJ.LIZ(c20637415iT, LIZIZ[0]) && LIZJ()) {
                IIMService iIMService = IMProxy.get();
                if ((iIMService != null && (utilService = iIMService.getUtilService()) != null && utilService.LJII()) || !IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).hasFamiliarTopData()) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0mJ3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C20637415iT c20637415iT2 = C20637415iT.LIZ;
                            View view2 = view;
                            Activity activity = fragmentActivity;
                            c20637415iT2.getClass();
                            if (activity != null) {
                                c20637415iT2.getClass();
                                C20637415iT.LIZJ.LIZIZ(c20637415iT2, C20637415iT.LIZIZ[0], true);
                                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                                builder.setUseDefaultView(true);
                                builder.setNeedArrow(true);
                                builder.setBubbleText("聊天搬到了这里");
                                builder.setTextSize(12.0f);
                                builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                builder.LJJIJIIJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
                                builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                                builder.build().show(view2, 80, false);
                            }
                        }
                    });
                }
            }
        }
    }

    public static void LJ(int i, Context context) {
        IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).enterMessagesPageFromFamiliar(context, System.currentTimeMillis());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_homepage_message", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("from_homepage_familiar", ProfileManager.VERSION), TuplesKt.to("show_cnt", String.valueOf(i)), TuplesKt.to("notice_type", "number_dot"), TuplesKt.to("enter_from", "homepage_familiar")), "com.ss.android.ugc.aweme.familiar.innerview.skylight.notification.FamiliarIMMigrateController", "com.ss.android.ugc.aweme.familiar.innerview.skylight.notification.FamiliarIMMigrateController", "enterIMDetailPage", "(Landroid/content/Context;I)V", "0");
    }

    public static void LJFF(int i, boolean z) {
        String str;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() != null && FamiliarTabService.INSTANCE.baseService().LLIIL(appMonitor.getCurrentActivity())) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("message_show_cnt", i);
            if (z) {
                str = "profile_dot";
            } else {
                str = "number_dot";
            }
            eventMapBuilderNewBuilder.appendParam("notice_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_message_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.innerview.skylight.notification.FamiliarIMMigrateController", "com.ss.android.ugc.aweme.familiar.innerview.skylight.notification.FamiliarIMMigrateController", "tryMobImUnreadIconShow", "(IZ)V", "0");
        }
    }
}
