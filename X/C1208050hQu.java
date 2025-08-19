package X;

import Y.ACListenerS19S0200000_6;
import Y.ATListenerS632S0100000_26;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0hQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1208050hQu implements Observer, FunctionAdapter {
    public final /* synthetic */ C1208060hQv a;

    public C1208050hQu(C1208060hQv c1208060hQv) {
        this.a = c1208060hQv;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, C1208060hQv.class, "showLongPressPopupWindow", "showLongPressPopupWindow(Lcom/ss/android/ugc/aweme/search/ai/specificbiz/container/card/quick/text/viewmodel/AiTextLongPressEvent;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v7, types: [T, android.view.View, android.widget.LinearLayout] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        AiContainerScene aiContainerScene;
        LinkedHashMap linkedHashMap;
        InterfaceC1208200hR9 interfaceC1208200hR9;
        RecyclerView recyclerView;
        Fragment fragment;
        FragmentActivity activity;
        boolean z;
        boolean z2;
        int i;
        PopupWindow popupWindow;
        Pair pair;
        ImageView imageView;
        int iRoundToInt;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        C896600Yzf c896600Yzf;
        C1208570hRk c1208570hRk = (C1208570hRk) obj;
        final C1208060hQv c1208060hQv = this.a;
        c1208060hQv.getClass();
        if (c1208570hRk != null) {
            IMarkdownTextView iMarkdownTextView = c1208570hRk.LIZ;
            C1207240hPb c1207240hPb = (C1207240hPb) c1208060hQv.b;
            if (c1207240hPb != null && (c896600Yzf = c1207240hPb.e) != null) {
                aiContainerScene = c896600Yzf.LIZIZ;
            } else {
                aiContainerScene = null;
            }
            if (c1207240hPb != null && (jSONObject = c1207240hPb.p) != null) {
                linkedHashMap = new LinkedHashMap();
                String strOptString = jSONObject.optString("enter_from");
                Intrinsics.checkNotNull(strOptString);
                linkedHashMap.put("enter_from", strOptString);
                String strOptString2 = jSONObject.optString("enter_method");
                Intrinsics.checkNotNull(strOptString2);
                linkedHashMap.put("enter_method", strOptString2);
                String strOptString3 = jSONObject.optString("impr_id");
                Intrinsics.checkNotNull(strOptString3);
                linkedHashMap.put("impr_id", strOptString3);
                String strOptString4 = jSONObject.optString("search_id");
                Intrinsics.checkNotNull(strOptString4);
                linkedHashMap.put("search_id", strOptString4);
                String strOptString5 = jSONObject.optString("search_type");
                Intrinsics.checkNotNull(strOptString5);
                linkedHashMap.put("search_type", strOptString5);
                String strOptString6 = jSONObject.optString("log_pb");
                Intrinsics.checkNotNull(strOptString6);
                linkedHashMap.put("log_pb", strOptString6);
                String strOptString7 = jSONObject.optString("rank");
                Intrinsics.checkNotNull(strOptString7);
                linkedHashMap.put("rank", strOptString7);
                String strOptString8 = jSONObject.optString("enter_from_second");
                Intrinsics.checkNotNull(strOptString8);
                linkedHashMap.put("enter_from_second", strOptString8);
                String strOptString9 = jSONObject.optString("search_keyword");
                Intrinsics.checkNotNull(strOptString9);
                linkedHashMap.put("search_keyword", strOptString9);
                String strOptString10 = jSONObject.optString("search_result_id");
                Intrinsics.checkNotNull(strOptString10);
                linkedHashMap.put("search_result_id", strOptString10);
                String strOptString11 = jSONObject.optString("group_id");
                Intrinsics.checkNotNull(strOptString11);
                linkedHashMap.put("group_id", strOptString11);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sub_result");
                if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                    String strOptString12 = jSONObjectOptJSONObject.optString("aladdin_rank");
                    Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                    linkedHashMap.put("aladdin_rank", strOptString12);
                    String strOptString13 = jSONObjectOptJSONObject.optString("list_item_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
                    linkedHashMap.put("list_item_id", strOptString13);
                    String strOptString14 = jSONObjectOptJSONObject.optString("list_result_type");
                    Intrinsics.checkNotNullExpressionValue(strOptString14, "optString(...)");
                    linkedHashMap.put("list_result_type", strOptString14);
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("second_sub_result");
                    if (jSONArrayOptJSONArray2 != null && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(0)) != null) {
                        String strOptString15 = jSONObjectOptJSONObject2.optString("search_third_item_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString15, "optString(...)");
                        linkedHashMap.put("search_third_item_id", strOptString15);
                        String strOptString16 = jSONObjectOptJSONObject2.optString("entity_type");
                        Intrinsics.checkNotNullExpressionValue(strOptString16, "optString(...)");
                        linkedHashMap.put("entity_type", strOptString16);
                    }
                }
                String strOptString17 = jSONObject.optString("token_type");
                Intrinsics.checkNotNull(strOptString17);
                linkedHashMap.put("token_type", strOptString17);
                C1207490hQ0.LIZJ(linkedHashMap, aiContainerScene);
                linkedHashMap.put("is_aladdin", ProfileManager.VERSION);
                String strOptString18 = jSONObject.optString("root_impr_id");
                if (strOptString18 != null && strOptString18.length() != 0) {
                    linkedHashMap.put("impr_id", strOptString18);
                }
                String strOptString19 = jSONObject.optString("root_search_id");
                if (strOptString19 != null && strOptString19.length() != 0) {
                    linkedHashMap.put("search_id", strOptString19);
                }
                C1207490hQ0.LIZLLL(linkedHashMap, aiContainerScene);
            } else {
                linkedHashMap = null;
            }
            String strU = c1208060hQv.U();
            C1207240hPb c1207240hPb2 = (C1207240hPb) c1208060hQv.b;
            if (c1207240hPb2 != null) {
                interfaceC1208200hR9 = c1207240hPb2.k;
            } else {
                interfaceC1208200hR9 = null;
            }
            C1208250hRE c1208250hREV = c1208060hQv.V();
            C1208270hRG c1208270hRG = (C1208270hRG) C09CR.LIZ(c1208060hQv.getQContext().getUiManager(), C1208270hRG.class);
            Object parent = iMarkdownTextView.asTextView().getParent();
            while (true) {
                if (parent instanceof ViewGroup) {
                    if (parent instanceof RecyclerView) {
                        recyclerView = (RecyclerView) parent;
                        break;
                    }
                    parent = ((View) parent).getParent();
                } else {
                    recyclerView = null;
                    break;
                }
            }
            List listLIZ = C1208100hQz.LIZ(recyclerView, interfaceC1208200hR9, c1208270hRG, c1207240hPb2, c1208570hRk, c1208250hREV, aiContainerScene, strU, linkedHashMap, new ALambdaS499S0200000_26(c1208060hQv, (C1208060hQv) linkedHashMap, (Map<String, Object>) 52));
            C1207240hPb c1207240hPb3 = (C1207240hPb) c1208060hQv.b;
            if (c1207240hPb3 != null && (fragment = c1207240hPb3.b) != null && (activity = fragment.getActivity()) != null) {
                for (Object parent2 = iMarkdownTextView.asTextView().getParent(); parent2 instanceof ViewGroup; parent2 = ((View) parent2).getParent()) {
                    if (parent2 instanceof RecyclerView) {
                        View view = (View) parent2;
                        if (view != null) {
                            Pair pair2 = TuplesKt.to(Integer.valueOf((int) c1208570hRk.LIZLLL), Integer.valueOf((int) c1208570hRk.LJ));
                            Pair pair3 = TuplesKt.to(Integer.valueOf((int) c1208570hRk.LIZLLL), Integer.valueOf((int) c1208570hRk.LJ));
                            TextView textViewAsTextView = iMarkdownTextView.asTextView();
                            if (aiContainerScene == null) {
                                aiContainerScene = AiContainerScene.MAIN_BOT;
                            }
                            C1208070hQw c1208070hQw = new C1208070hQw(activity, pair2, pair3, textViewAsTextView, listLIZ, view, new C1208010hQq(C942003fT.LIZ(aiContainerScene), C942003fT.LIZIZ(aiContainerScene)), new ALambdaS551S0200000_26(c1208060hQv, (C1208060hQv) linkedHashMap, (Map<String, Object>) 47));
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            if (jElapsedRealtime - C1208620hRp.LIZJ < 300) {
                                popupWindow = null;
                            } else {
                                C1208620hRp.LIZJ = jElapsedRealtime;
                                C1208620hRp.LIZ.getClass();
                                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                Activity activity2 = c1208070hQw.LIZ;
                                LinearLayout linearLayout = new LinearLayout(activity2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -2));
                                linearLayout.setPadding(iRoundToInt2, iRoundToInt2, iRoundToInt2, iRoundToInt2);
                                linearLayout.setOrientation(1);
                                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                Iterator<T> it = c1208070hQw.LJ.iterator();
                                int i2 = 0;
                                while (it.hasNext()) {
                                    C1208080hQx c1208080hQx = (C1208080hQx) it.next();
                                    int i3 = i2 % 5;
                                    if (i3 == 0) {
                                        if (i2 >= 5) {
                                            View view2 = new View(activity2);
                                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                            layoutParams.bottomMargin = iRoundToInt2;
                                            layoutParams.topMargin = iRoundToInt2;
                                            layoutParams.leftMargin = iRoundToInt2;
                                            layoutParams.rightMargin = iRoundToInt2;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                                            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2, R.color.__res_0x7f0600f2));
                                            linearLayout.addView(view2);
                                        }
                                        ?? linearLayout2 = new LinearLayout(activity2);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
                                        linearLayout2.setOrientation(0);
                                        float f = 4;
                                        linearLayout2.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                        objectRef.element = linearLayout2;
                                        linearLayout.addView(linearLayout2);
                                    }
                                    if (c1208080hQx.LIZLLL != null) {
                                        SmartImageView smartImageView = new SmartImageView(activity2);
                                        float f2 = 24;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                                        FrescoHelper.LIZ(smartImageView, c1208080hQx.LIZLLL);
                                        imageView = smartImageView;
                                    } else {
                                        ImageView imageView2 = new ImageView(activity2);
                                        float f3 = 24;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                                        imageView2.setImageResource(c1208080hQx.LIZJ);
                                        Integer num = c1208080hQx.LJ;
                                        imageView = imageView2;
                                        if (num != null) {
                                            imageView2.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2, num.intValue()));
                                            imageView = imageView2;
                                        }
                                    }
                                    Integer num2 = c1208080hQx.LJFF;
                                    if (num2 != null) {
                                        imageView.setId(num2.intValue());
                                        SceneContextHookUtil.setViewInvokePoint(imageView, "com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.menu.AiLongPressPopupHandler.createContentView()");
                                    }
                                    TextView textView = new TextView(activity2);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 23, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                                    textView.setText(c1208080hQx.LIZ);
                                    textView.setGravity(81);
                                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity2, R.color.TextPrimary));
                                    if (c1208070hQw.LJI.LIZ) {
                                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    } else {
                                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    }
                                    textView.setTextSize(0, iRoundToInt);
                                    LinearLayout linearLayout3 = new LinearLayout(activity2);
                                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -2);
                                    if (i3 != 0) {
                                        layoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams2);
                                    linearLayout3.setOrientation(1);
                                    linearLayout3.setGravity(1);
                                    linearLayout3.addView(imageView);
                                    linearLayout3.addView(textView);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS19S0200000_6(c1208080hQx, c1208070hQw, 155));
                                    i2++;
                                    ViewGroup viewGroup = (ViewGroup) objectRef.element;
                                    if (viewGroup != null) {
                                        viewGroup.addView(linearLayout3);
                                    }
                                }
                                Context context = c1208070hQw.LIZLLL.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                DuxPopoverLayout duxPopoverLayout = new DuxPopoverLayout(context);
                                duxPopoverLayout.setUseDefaultView(false);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxPopoverLayout, new FrameLayout.LayoutParams(-2, -2));
                                duxPopoverLayout.setMBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1208070hQw.LIZLLL.getContext(), c1208070hQw.LJI.LIZIZ));
                                duxPopoverLayout.setGravity(17);
                                int i4 = Build.VERSION.SDK_INT;
                                if (i4 >= 29) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                duxPopoverLayout.setMNeedArrow(z);
                                duxPopoverLayout.setCornerRadius(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                duxPopoverLayout.addView(linearLayout);
                                int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                duxPopoverLayout.measure(0, 0);
                                if (c1208070hQw.LIZIZ.getSecond().intValue() < C0YN2.LIZLLL(c1208070hQw.LJFF)[1] + duxPopoverLayout.getMHeight() + iRoundToInt3) {
                                    z2 = false;
                                    i = 0;
                                } else {
                                    z2 = true;
                                    i = 3;
                                }
                                duxPopoverLayout.setBubbleOrientation(i);
                                duxPopoverLayout.f7514m = (duxPopoverLayout.getMWidth() + (DuxPopoverLayout.C * 2)) / 2.0f;
                                duxPopoverLayout.n = i;
                                popupWindow = new PopupWindow(duxPopoverLayout, -2, -2);
                                popupWindow.setElevation(50.0f);
                                duxPopoverLayout.setMNeedShadow(false);
                                duxPopoverLayout.LIZ(duxPopoverLayout.getMWidth(), duxPopoverLayout.getMHeight());
                                popupWindow.getContentView().setOutlineProvider(new C1210190hUM(duxPopoverLayout));
                                if (i4 >= 28) {
                                    popupWindow.getContentView().setOutlineSpotShadowColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8C000000"));
                                }
                                popupWindow.getContentView().setClipToOutline(true);
                                popupWindow.setFocusable(false);
                                popupWindow.setOutsideTouchable(true);
                                popupWindow.setTouchInterceptor(new ATListenerS632S0100000_26(popupWindow, 19));
                                if (z2) {
                                    pair = TuplesKt.to(Integer.valueOf(c1208070hQw.LIZIZ.getFirst().intValue() - (duxPopoverLayout.getMeasuredWidth() / 2)), Integer.valueOf((c1208070hQw.LIZIZ.getSecond().intValue() - duxPopoverLayout.getMeasuredHeight()) - iRoundToInt3));
                                } else {
                                    pair = TuplesKt.to(Integer.valueOf(c1208070hQw.LIZJ.getFirst().intValue() - (duxPopoverLayout.getMeasuredWidth() / 2)), c1208070hQw.LIZJ.getSecond());
                                }
                                popupWindow.update();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, c1208070hQw.LIZLLL, 0, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
                                Function0<Unit> function0 = c1208070hQw.LJIIIIZZ;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                c1208070hQw.LJII = popupWindow;
                            }
                            c1208070hQw.LJII = popupWindow;
                            if (popupWindow != null) {
                                popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0hRn
                                    @Override // android.widget.PopupWindow.OnDismissListener
                                    public final void onDismiss() {
                                        EventBusWrapper.unregister(c1208060hQv);
                                    }
                                });
                            }
                            c1208060hQv.j = c1208070hQw.LJII;
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }
}
