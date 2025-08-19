package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolderKt;
import com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateView;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateNode;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateSlice;
import com.bytedance.android.ecom.arch.slice.style.SlcStyle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.bottomnav.BottomNavVO;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.helper.SlcTemplateViewHelper;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.0CjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325890CjI extends LinearLayout {
    public BottomNavVO a;
    public final Map<String, C325930CjM<SlcTemplateViewHelper>> b;
    public final Map<String, C325930CjM<IECLiveHybridComponent>> c;
    public SlcContext d;
    public final Map<String, View> e;
    public AnchorV4VM f;
    public boolean g;

    public final void setSlcContext(SlcContext slcContext) {
        if (slcContext == null) {
            return;
        }
        this.d = slcContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C325890CjI(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.e = new LinkedHashMap();
        setOrientation(1);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot28.anc72", "com_bytedance_android_shopping_anchorv4_bottomnav_AnchorV4BottomNavView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(Map map, Set set) {
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!set.contains(entry.getKey())) {
                View view = ((C325930CjM) entry.getValue()).LIZIZ;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
                }
                it.remove();
            }
        }
    }

    public final void LIZIZ(String str, Map<String, ? extends Object> map) {
        List<ISlice> slices;
        List<ISlice> slices2;
        Object next;
        if (str != null) {
            BottomNavVO bottomNavVO = this.a;
            if (bottomNavVO != null && (slices2 = bottomNavVO.getSlices()) != null) {
                Iterator<T> it = slices2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((ISlice) next).getSliceId(), str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ISlice iSlice = (ISlice) next;
                if (iSlice != null) {
                    if (((LinkedHashMap) this.b).get(iSlice.getSliceId()) != null) {
                        LIZJ(iSlice, map, null);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        BottomNavVO bottomNavVO2 = this.a;
        if (bottomNavVO2 == null || (slices = bottomNavVO2.getSlices()) == null) {
            return;
        }
        for (ISlice iSlice2 : slices) {
            if (((LinkedHashMap) this.b).get(iSlice2.getSliceId()) != null) {
                LIZJ(iSlice2, map, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(ISlice iSlice, Map<String, ? extends Object> map, Integer num) {
        SlcTemplateViewHelper slcTemplateViewHelper;
        boolean z;
        SlcTemplateView slcTemplateView;
        int childCount;
        String sliceId = iSlice.getSliceId();
        if (sliceId == null) {
            return;
        }
        C325930CjM c325930CjM = (C325930CjM) ((LinkedHashMap) this.b).get(sliceId);
        if (c325930CjM != null && (slcTemplateViewHelper = (SlcTemplateViewHelper) c325930CjM.LIZ) != null) {
            z = false;
        } else {
            slcTemplateViewHelper = new SlcTemplateViewHelper(null);
            slcTemplateViewHelper.LIZLLL(this.d);
            this.b.put(sliceId, new C325930CjM<>(slcTemplateViewHelper.LIZJ, slcTemplateViewHelper));
            z = true;
        }
        slcTemplateViewHelper.LIZIZ(iSlice, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("native", map)), null);
        if (z && (slcTemplateView = slcTemplateViewHelper.LIZJ) != null) {
            if (num != null) {
                childCount = num.intValue();
            } else {
                childCount = getChildCount();
            }
            addView(slcTemplateView, childCount, new LinearLayout.LayoutParams(-1, -2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback] */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [androidx.lifecycle.Lifecycle] */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r27v0, types: [androidx.lifecycle.LifecycleOwner] */
    /* JADX WARN: Type inference failed for: r28v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r29v0, types: [X.0CjI, android.view.View, android.view.ViewGroup] */
    public final void LIZ(final AnchorV4VM anchorV4VM, final BottomNavVO bottomNavVO, final Map<String, ? extends Object> map) {
        PdpTaskManager pdpTaskManager;
        String url;
        String sliceId;
        ?? ValueOf;
        Object objValueOf;
        ?? r1;
        Object obj;
        int childCount;
        ?? lifecycle;
        Integer numValueOf;
        ComponentActivity componentActivity;
        Map<String, Object> attrs;
        Map<String, Object> attrs2;
        String strLJIJI;
        ArrayList arrayList;
        Integer numValueOf2;
        Integer numValueOf3;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        if (bottomNavVO == null) {
            return;
        }
        this.a = bottomNavVO;
        this.f = anchorV4VM;
        List<ISlice> slices = bottomNavVO.getSlices();
        String str = null;
        if (!anchorV4VM.P2.LIZ) {
            if (slices != null) {
                arrayList = new ArrayList();
                for (Object obj2 : slices) {
                    ISlice iSlice = (ISlice) obj2;
                    if (!Intrinsics.areEqual(iSlice.getSliceType(), "Lynx") || Intrinsics.areEqual(iSlice.getSliceId(), "std_deal_button")) {
                        arrayList.add(obj2);
                    }
                }
                numValueOf2 = Integer.valueOf(slices.size());
            } else {
                arrayList = null;
                numValueOf2 = null;
            }
            if (arrayList != null) {
                numValueOf3 = Integer.valueOf(arrayList.size());
            } else {
                numValueOf3 = null;
            }
            if (!Intrinsics.areEqual(numValueOf2, numValueOf3)) {
                anchorV4VM.P2.LJII(new C0D3Q() { // from class: X.0CjK
                    @Override // X.C0D3Q
                    public final void LIZLLL() {
                        this.LJ.LIZ(anchorV4VM, bottomNavVO, map);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }
                }, true);
                slices = arrayList;
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (slices != null) {
            for (ISlice iSlice2 : slices) {
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(linkedHashSet.size(), getChildCount());
                if (Intrinsics.areEqual(iSlice2.getSliceType(), "Template")) {
                    LIZJ(iSlice2, map, Integer.valueOf(iCoerceAtMost));
                    linkedHashSet.add(iSlice2.getSliceId());
                } else if (Intrinsics.areEqual(iSlice2.getSliceType(), "Lynx") && (iSlice2 instanceof TemplateSlice)) {
                    TemplateSlice templateSlice = (TemplateSlice) iSlice2;
                    Integer numValueOf4 = Integer.valueOf(iCoerceAtMost);
                    TemplateNode template = templateSlice.getTemplate();
                    if (template != null && (url = template.getUrl()) != null && (sliceId = templateSlice.getSliceId()) != null) {
                        SlcStyle style = templateSlice.getStyle();
                        if (style != null && (attrs2 = style.getAttrs()) != null && (strLJIJI = C0DZ4.LJIJI(attrs2, "height", str)) != null) {
                            ValueOf = Integer.valueOf(Integer.parseInt(strLJIJI));
                        } else {
                            ValueOf = str;
                        }
                        SlcStyle style2 = templateSlice.getStyle();
                        if (style2 != null && (attrs = style2.getAttrs()) != null) {
                            objValueOf = Boolean.valueOf(ExtensionsKt.getBoolean(attrs, "wrap_content", false));
                        } else {
                            objValueOf = str;
                        }
                        C325930CjM c325930CjM = (C325930CjM) ((LinkedHashMap) this.c).get(sliceId);
                        if (c325930CjM != null) {
                            r1 = (IECLiveHybridComponent) c325930CjM.LIZ;
                        } else {
                            r1 = str;
                        }
                        if (!Intrinsics.areEqual(templateSlice.getSliceId(), "std_deal_button")) {
                            Map<String, Object> config = templateSlice.getConfig();
                            if (config != null) {
                                str = null;
                                if (!ExtensionsKt.getBoolean(config, "disable_append_data", false)) {
                                }
                            } else {
                                str = null;
                            }
                            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
                            Map<String, Object> data = templateSlice.getData();
                            if (data != null) {
                                for (Map.Entry<String, Object> entry : data.entrySet()) {
                                    builderBuildUpon.appendQueryParameter(entry.getKey(), String.valueOf(entry.getValue()));
                                }
                            }
                            url = builderBuildUpon.build().toString();
                        } else {
                            str = null;
                        }
                        Intrinsics.checkNotNull(url);
                        AnchorV4DataManager.LIZ.getClass();
                        String str2 = AnchorV4DataManager.LJ;
                        if (str2 != null) {
                            url = ECUrlUtil.INSTANCE.replaceOrAppendUriParameter(url, "identifier", str2);
                        }
                        if (r1 == 0) {
                            FrameLayout frameLayout = new FrameLayout(getContext());
                            if (numValueOf4 != null) {
                                childCount = numValueOf4.intValue();
                            } else {
                                childCount = getChildCount();
                            }
                            addView(frameLayout, childCount, new LinearLayout.LayoutParams(-1, -2));
                            ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
                            Context context = getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            Map<String, Object> data2 = templateSlice.getData();
                            ECLiveHybridUtil.HybridType hybridType = ECLiveHybridUtil.HybridType.LYNX;
                            if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
                                lifecycle = componentActivity.getLifecycle();
                            } else {
                                lifecycle = str;
                            }
                            IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent = ECLiveHybridUtil.createLiveHybridComponent(context, url, data2, frameLayout, str, hybridType, lifecycle, true, false, str, str);
                            if (iECLiveHybridComponentCreateLiveHybridComponent != null) {
                                if (ValueOf != 0) {
                                    numValueOf = Integer.valueOf(C357840Dtj.LIZIZ(ValueOf));
                                } else {
                                    if (Intrinsics.areEqual(objValueOf, Boolean.TRUE)) {
                                        numValueOf = -2;
                                    }
                                    this.c.put(sliceId, new C325930CjM<>(frameLayout, iECLiveHybridComponentCreateLiveHybridComponent));
                                }
                                if (numValueOf != null) {
                                    View hybridView = iECLiveHybridComponentCreateLiveHybridComponent.getHybridView();
                                    if (hybridView != null) {
                                        ViewGroup.LayoutParams layoutParams = hybridView.getLayoutParams();
                                        layoutParams.height = numValueOf.intValue();
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridView, layoutParams);
                                    }
                                    requestLayout();
                                }
                                this.c.put(sliceId, new C325930CjM<>(frameLayout, iECLiveHybridComponentCreateLiveHybridComponent));
                            }
                        } else if (Intrinsics.areEqual(sliceId, "std_deal_button")) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                Map<String, Object> data3 = templateSlice.getData();
                                if (data3 == null) {
                                    obj = str;
                                } else {
                                    obj = data3.get("product_status");
                                }
                                jSONObject.put("product_status", obj);
                                Result.m1866constructorimpl(jSONObject.put("schema", url));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot28.anc72", "bilyd", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            r1.sendJsEvent("refresh_market_cart", jSONObject);
                        } else {
                            Map<String, Object> data4 = templateSlice.getData();
                            if (data4 != null) {
                                r1.updateData(data4);
                            }
                        }
                    }
                    linkedHashSet.add(templateSlice.getSliceId());
                }
            }
        }
        LIZLLL(this.b, linkedHashSet);
        LIZLLL(this.c, linkedHashSet);
        if (!this.g) {
            this.g = true;
            AnchorV4VM anchorV4VM2 = this.f;
            if (anchorV4VM2 != null && (pdpTaskManager = anchorV4VM2.P2) != null) {
                pdpTaskManager.LJII(new C0D3Q() { // from class: X.0CjJ
                    @Override // X.C0D3Q
                    public final void LIZLLL() {
                        List<ISlice> slices2;
                        SlcContext slcContext;
                        BottomNavVO bottomNavVO2 = this.LJ.a;
                        if (bottomNavVO2 != null && (slices2 = bottomNavVO2.getSlices()) != null) {
                            C325890CjI c325890CjI = this.LJ;
                            for (ISlice iSlice3 : slices2) {
                                IAction showAction = iSlice3.getShowAction();
                                if (showAction != null && (slcContext = c325890CjI.d) != null) {
                                    SlcBaseViewHolderKt.handleAction(slcContext, iSlice3, showAction, c325890CjI, null);
                                }
                            }
                        }
                    }

                    {
                        super(3);
                    }
                }, false);
            }
        }
    }
}
