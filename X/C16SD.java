package X;

import Y.ACListenerS29S1100000_2;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16SD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16SD {
    public static final C16SD LIZ = new C16SD();

    @JvmStatic
    public static final void LIZ(boolean z, C16OA trackResponder) {
        Intrinsics.checkNotNullParameter(trackResponder, "trackResponder");
        if (z) {
            trackResponder.LIZIZ("life_favourite_product", MapsKt__MapsKt.plus(trackResponder.LIZ(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "project_detail_page"))));
            trackResponder.LIZJ("groupon_collect_click", "groupon_collect", null);
        } else {
            trackResponder.LIZIZ("life_cancel_favourite_product", MapsKt__MapsKt.plus(trackResponder.LIZ(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "project_detail_page"))));
            trackResponder.LIZJ("groupon_cancel_collect", "groupon_collect", null);
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str, boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("eventName", "awe_favorite_goods_action");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("item_id", str);
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject2.put("action", i);
            jSONObject.put("data", jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.col24.col25", "sencol1e", "org/json/JSONException", ProfileManager.VERSION);
            ALog.w("CollectActionHelper", "sendCollectEvent build params error, ", e);
        }
        EventBusWrapper.post(new C895903Vi("awe_favorite_goods_action", jSONObject));
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.16SG, java.lang.Object] */
    @JvmStatic
    public static final void LIZJ(final Activity activity, View anchor, int i, final C16S0 collectBubbleHelper, C20819116Sc bubbleEntity, final C16OA trackResponder) throws Throwable {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(collectBubbleHelper, "collectBubbleHelper");
        Intrinsics.checkNotNullParameter(bubbleEntity, "bubbleEntity");
        Intrinsics.checkNotNullParameter(trackResponder, "trackResponder");
        final ?? r6 = new InterfaceC1260204ph() { // from class: X.16SG
            @Override // X.InterfaceC1260204ph
            public final void onHide() {
            }

            @Override // X.InterfaceC1260204ph
            public final void onShow() {
                InterfaceC20819516Sg trackResponder2 = trackResponder;
                Intrinsics.checkNotNullParameter(trackResponder2, "trackResponder");
                trackResponder2.LIZIZ("show_favourite_hint", MapsKt__MapsKt.plus(trackResponder2.LIZ(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "project_detail_page"))));
            }

            @Override // X.InterfaceC1260204ph
            public final void LIZ(String str) {
                InterfaceC20819516Sg trackResponder2 = trackResponder;
                Intrinsics.checkNotNullParameter(trackResponder2, "trackResponder");
                trackResponder2.LIZIZ("click_favourite_hint", MapsKt__MapsKt.plus(trackResponder2.LIZ(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "project_detail_page"))));
                SmartRouter.buildRoute(activity, str).open();
            }
        };
        DuxPopover duxPopover = collectBubbleHelper.LIZ;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        ViewGroup viewGroup = null;
        collectBubbleHelper.LIZ = null;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(anchor.getContext());
        ViewParent parent = anchor.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d3778, viewGroup, false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._04m_res_0x7f0ab04a);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._04l_res_0x7f0ab049);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._04k_res_0x7f0ab048);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._04j_res_0x7f0ab047);
        String str = bubbleEntity.LIZ;
        String str2 = bubbleEntity.LIZIZ;
        ACListenerS29S1100000_2 aCListenerS29S1100000_2 = new ACListenerS29S1100000_2(r6, bubbleEntity.LIZJ, 55);
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = !z;
        if (str != null && str.length() != 0) {
            textView.setText(str);
            if (!z2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, aCListenerS29S1100000_2);
                textView2.setVisibility(8);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                imageView.setVisibility(8);
            }
            textView2.setText(str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, aCListenerS29S1100000_2);
        } else if (!z2) {
            textView2.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            imageView.setVisibility(8);
        } else {
            textView2.setText(str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, aCListenerS29S1100000_2);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        DuxPopover.Builder builder = new DuxPopover.Builder(activity);
        builder.setOutSideTouchable(true);
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
        builder.LJJIJIIJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        builder.setUseDefaultView(false);
        builder.setView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.04pi
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
            public final void clickBubble() {
                InterfaceC1260204ph interfaceC1260204ph = r6;
                if (interfaceC1260204ph != null) {
                    interfaceC1260204ph.onHide();
                }
            }
        });
        builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.16Se
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
            public final void bubbleDismiss() {
                InterfaceC1260204ph interfaceC1260204ph = r6;
                if (interfaceC1260204ph != null) {
                    interfaceC1260204ph.onHide();
                }
                collectBubbleHelper.LIZ = null;
            }
        });
        builder.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.16Si
            @Override // X.InterfaceC1036180cxh
            public final void bubbleShow() {
                InterfaceC1260204ph interfaceC1260204ph = r6;
                if (interfaceC1260204ph != null) {
                    interfaceC1260204ph.onShow();
                }
            }
        };
        DuxPopover duxPopover2 = new DuxPopover(builder);
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchor, iArr);
        int i2 = iArr[0];
        int measuredWidth = anchor.getMeasuredWidth() / 2;
        Context context = anchor.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZJ = DuxUnitExtensionKt.LIZJ(context);
        int measuredWidth2 = duxPopover2.getMeasuredWidth();
        int i3 = i2 + measuredWidth;
        float f = 10;
        duxPopover2.show(anchor, 80, false, ((i3 - ((iLIZJ - measuredWidth2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))) - duxPopover2.LJI()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + measuredWidth, (iLIZJ - ((i3 + measuredWidth2) - duxPopover2.LJI())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), i);
        collectBubbleHelper.LIZ = duxPopover2;
    }
}
