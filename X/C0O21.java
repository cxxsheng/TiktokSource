package X;

import Y.ACListenerS10S0400000_14;
import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.event.IEventAction;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.product.EventActionImplOpt;
import com.bytedance.android.ec.store.repository.vo.ActionType;
import com.bytedance.android.ec.store.repository.vo.ClickAction;
import com.bytedance.android.ec.store.repository.vo.ECTagContainerDTO;
import com.bytedance.android.ec.store.repository.vo.OverLengthStrategy;
import com.bytedance.android.ec.store.repository.vo.TagContainerUI;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0O21, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O21 extends LinearLayout implements IEventAction {
    public static final /* synthetic */ int r = 0;
    public final /* synthetic */ EventActionImplOpt a;
    public boolean b;
    public int c;
    public final Paint d;
    public final Path e;
    public final Lazy f;
    public String g;
    public String h;
    public boolean i;
    public boolean j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public C605700NiX f1899m;
    public final Map<String, String> n;
    public ECTagContainerDTO o;
    public int p;
    public int q;

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void appendEventParams(Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        this.a.appendEventParams(paramsMap);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void appendEventParams(Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.appendEventParams(params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void bindMonitorId(Long l) {
        this.a.getClass();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void clearEventParams() {
        this.a.clearEventParams();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doAnyEventAction(String actionName, Map<String, ? extends Object> map, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.doAnyEventAction(actionName, map, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doAnyEventActionWithBtm(String btm, PageFinder pageFinder, String actionName, Map<String, ? extends Object> map, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.doAnyEventActionWithBtm(btm, pageFinder, actionName, map, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doEventAction(String actionName, String str, PageFinder pageFinder, Map<String, String> paramMap) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        this.a.doEventAction(actionName, str, pageFinder, paramMap);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doEventAction(String actionName, String str, PageFinder pageFinder, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.doEventAction(actionName, str, pageFinder, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doEventAction(String actionName, Map<String, String> map, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.doEventAction(actionName, map, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doEventAction(String actionName, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.doEventAction(actionName, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public String getBaseParamsJson() {
        return this.a.getBaseParamsJson();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void initEventContext(Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        this.a.initEventContext(paramsMap);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void initEventContext(Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.initEventContext(params);
    }

    public final Paint getBorderPaint() {
        return this.d;
    }

    public final Path getBorderPath() {
        return this.e;
    }

    public final String getBtmId() {
        return this.k;
    }

    public final String getClickEventName() {
        return this.h;
    }

    public final int getCurrentBoderCorlor() {
        return this.c;
    }

    public final boolean getHasReportCommonTagShowEvent() {
        return this.j;
    }

    public final boolean getHasReportSingleTagShowEvent() {
        return this.i;
    }

    public final boolean getNeedClip() {
        return this.b;
    }

    public final String getShowEventName() {
        return this.g;
    }

    public final ECTagContainerDTO getTagData() {
        return this.o;
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public Map<String, String> getBaseParams() {
        return this.a.LIZ();
    }

    private final Typeface getDouyinNumberABCTypeface() {
        return (Typeface) this.f.getValue();
    }

    public final void LIZLLL() {
        String tagType;
        Map<String, String> mapEmptyMap;
        String str = this.h;
        if (str != null) {
            String str2 = this.k;
            PageFinder pageFinderVia = PageFinder.via((View) this);
            Map<String, String> map = this.n;
            ECTagContainerDTO eCTagContainerDTO = this.o;
            if (eCTagContainerDTO == null || (mapEmptyMap = eCTagContainerDTO.getClickParams()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            doEventAction(str, str2, pageFinderVia, MapsKt__MapsKt.plus(map, mapEmptyMap));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ECTagContainerDTO eCTagContainerDTO2 = this.o;
        String str3 = "";
        if (eCTagContainerDTO2 == null || (tagType = eCTagContainerDTO2.getTagType()) == null) {
            tagType = "";
        }
        linkedHashMap.put("type", tagType);
        String str4 = this.l;
        if (str4 != null) {
            str3 = str4;
        }
        linkedHashMap.put(Scene.SCENE_SERVICE, str3);
        doEventAction("ec_shop_tag_click", this.k, PageFinder.via((View) this), MapsKt__MapsKt.plus(this.n, linkedHashMap));
    }

    public final void LJ() {
        String tagType;
        String str;
        Map<String, String> mapEmptyMap;
        if (!this.i && (str = this.g) != null) {
            this.i = true;
            String str2 = this.k;
            PageFinder pageFinderVia = PageFinder.via((View) this);
            Map<String, String> map = this.n;
            ECTagContainerDTO eCTagContainerDTO = this.o;
            if (eCTagContainerDTO == null || (mapEmptyMap = eCTagContainerDTO.getShowParams()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            doEventAction(str, str2, pageFinderVia, MapsKt__MapsKt.plus(map, mapEmptyMap));
        }
        if (!this.j && C0DU9.LIZIZ(this) > 0.5d) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ECTagContainerDTO eCTagContainerDTO2 = this.o;
            String str3 = "";
            if (eCTagContainerDTO2 == null || (tagType = eCTagContainerDTO2.getTagType()) == null) {
                tagType = "";
            }
            linkedHashMap.put("type", tagType);
            String str4 = this.l;
            if (str4 != null) {
                str3 = str4;
            }
            linkedHashMap.put(Scene.SCENE_SERVICE, str3);
            doEventAction("ec_shop_tag_show", this.k, PageFinder.via((View) this), MapsKt__MapsKt.plus(this.n, linkedHashMap));
            this.j = true;
        }
    }

    public final void setBtmId(String str) {
        this.k = str;
    }

    public final void setClickEventName(String str) {
        this.h = str;
    }

    public final void setCurrentBoderCorlor(int i) {
        this.c = i;
    }

    public final void setHasReportCommonTagShowEvent(boolean z) {
        this.j = z;
    }

    public final void setHasReportSingleTagShowEvent(boolean z) {
        this.i = z;
    }

    public final void setNeedClip(boolean z) {
        this.b = z;
    }

    public final void setShowEventName(String str) {
        this.g = str;
    }

    public final void setBaseEventParams(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.n.putAll(params);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECTagView", "com_bytedance_android_ec_store_view_ECTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0O21(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new EventActionImplOpt();
        setGravity(16);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.d = paint;
        this.e = new Path();
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(122));
        this.n = new LinkedHashMap();
        this.q = -1;
    }

    public final void LJFF(int i) {
        int measuredWidth;
        int i2;
        View childAt;
        List<C0O23> subTagList;
        int iIntValue;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3;
        int i4;
        ECTagContainerDTO eCTagContainerDTO = this.o;
        Integer num = null;
        if (eCTagContainerDTO != null && (subTagList = eCTagContainerDTO.getSubTagList()) != null) {
            int i5 = Integer.MIN_VALUE;
            Integer numValueOf = null;
            measuredWidth = 0;
            i2 = 0;
            int i6 = 0;
            for (Object obj : subTagList) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0O23 c0o23 = (C0O23) obj;
                View childAt2 = getChildAt(i6);
                if (childAt2 != null) {
                    Integer numLJIIIIZZ = c0o23.LJIIIIZZ();
                    if (numLJIIIIZZ != null) {
                        iIntValue = numLJIIIIZZ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    measureChild(childAt2, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams = null;
                    }
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    if (marginLayoutParams != null) {
                        i3 = marginLayoutParams.leftMargin;
                    } else {
                        i3 = 0;
                    }
                    int i8 = measuredWidth2 + i3;
                    if (marginLayoutParams != null) {
                        i4 = marginLayoutParams.rightMargin;
                    } else {
                        i4 = 0;
                    }
                    i2 += i8 + i4;
                    if (iIntValue > i5) {
                        numValueOf = Integer.valueOf(i6);
                        measuredWidth = childAt2.getMeasuredWidth();
                        i5 = iIntValue;
                    }
                }
                i6 = i7;
            }
            num = numValueOf;
        } else {
            measuredWidth = 0;
            i2 = 0;
        }
        if (i2 > i) {
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i - (i2 - measuredWidth), 0), i);
            if (num != null && (childAt = getChildAt(num.intValue())) != null && (childAt instanceof TextView)) {
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                layoutParams2.width = iCoerceAtMost;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setTagLayoutParams(com.bytedance.android.ec.store.repository.vo.TagContainerUI r19) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0O21.setTagLayoutParams(com.bytedance.android.ec.store.repository.vo.TagContainerUI):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TagContainerUI tagContainerUI;
        float[] fArr;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        float fFloatValue5;
        float fFloatValue6;
        float fFloatValue7;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        ECTagContainerDTO eCTagContainerDTO = this.o;
        if (eCTagContainerDTO != null && (tagContainerUI = eCTagContainerDTO.getTagContainerUI()) != null && this.b && tagContainerUI.getHasBorder()) {
            float fLIZ = ExtensionsKt.LIZ(Double.valueOf(tagContainerUI.getBorderWidth()));
            this.d.setColor(this.c);
            this.d.setStrokeWidth(fLIZ);
            this.e.reset();
            float f = fLIZ * 0.5f;
            RectF rectF = new RectF(f, f, getWidth() - f, getHeight() - f);
            List<Float> borderRadius = tagContainerUI.getBorderRadius();
            if (borderRadius == null) {
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            } else {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(borderRadius, 10));
                Iterator<T> it = borderRadius.iterator();
                while (it.hasNext()) {
                    arrayList.add(Float.valueOf(ExtensionsKt.LIZIZ(Float.valueOf(((Number) it.next()).floatValue()))));
                }
                if (borderRadius.size() >= 4) {
                    fArr = new float[8];
                    Float f2 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                    float fFloatValue8 = 0.0f;
                    if (f2 != null) {
                        fFloatValue = f2.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    fArr[0] = fFloatValue;
                    Float f3 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                    if (f3 != null) {
                        fFloatValue2 = f3.floatValue();
                    } else {
                        fFloatValue2 = 0.0f;
                    }
                    fArr[1] = fFloatValue2;
                    Float f4 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1);
                    if (f4 != null) {
                        fFloatValue3 = f4.floatValue();
                    } else {
                        fFloatValue3 = 0.0f;
                    }
                    fArr[2] = fFloatValue3;
                    Float f5 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1);
                    if (f5 != null) {
                        fFloatValue4 = f5.floatValue();
                    } else {
                        fFloatValue4 = 0.0f;
                    }
                    fArr[3] = fFloatValue4;
                    Float f6 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 2);
                    if (f6 != null) {
                        fFloatValue5 = f6.floatValue();
                    } else {
                        fFloatValue5 = 0.0f;
                    }
                    fArr[4] = fFloatValue5;
                    Float f7 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 2);
                    if (f7 != null) {
                        fFloatValue6 = f7.floatValue();
                    } else {
                        fFloatValue6 = 0.0f;
                    }
                    fArr[5] = fFloatValue6;
                    Float f8 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 3);
                    if (f8 != null) {
                        fFloatValue7 = f8.floatValue();
                    } else {
                        fFloatValue7 = 0.0f;
                    }
                    fArr[6] = fFloatValue7;
                    Float f9 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 3);
                    if (f9 != null) {
                        fFloatValue8 = f9.floatValue();
                    }
                    fArr[7] = fFloatValue8;
                } else {
                    fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                }
            }
            this.e.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.drawPath(this.e, this.d);
        }
    }

    public static void LIZJ(C0O21 c0o21, C0O23 c0o23) {
        String str;
        String strLJIIIZ = c0o23.LJIIIZ();
        if (strLJIIIZ != null) {
            Map<String, String> mapLIZJ = c0o23.LIZJ();
            if (mapLIZJ == null || (str = mapLIZJ.get("btm_id")) == null) {
                str = "";
            }
            PageFinder pageFinderVia = PageFinder.via((View) c0o21);
            Map<String, String> map = c0o21.n;
            Map<String, String> mapLIZJ2 = c0o23.LIZJ();
            if (mapLIZJ2 == null) {
                mapLIZJ2 = MapsKt__MapsKt.emptyMap();
            }
            c0o21.doEventAction(strLJIIIZ, str, pageFinderVia, MapsKt__MapsKt.plus(map, mapLIZJ2));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.q == OverLengthStrategy.TRUNCATE.getStrategy() && this.p > 0) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.p;
            if (measuredWidth > i3) {
                setMeasuredDimension(i3, getMeasuredHeight());
            }
        }
    }

    public final void LIZIZ(ClickAction clickAction, View view, C0O23 c0o23) {
        if (clickAction != null) {
            Integer actionType = clickAction.getActionType();
            int type = ActionType.OPEN_SCHEMA.getType();
            if (actionType != null && actionType.intValue() == type && C337620D5h.LIZJ(clickAction.getJumpUrl())) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS10S0400000_14(c0o23, this, view, clickAction, 0));
                return;
            }
            Integer actionType2 = clickAction.getActionType();
            int type2 = ActionType.TOAST.getType();
            if (actionType2 == null || actionType2.intValue() != type2 || !C337620D5h.LIZJ(clickAction.getToastText())) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS19S0200000_6(this, clickAction, 5));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0181  */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0O21, android.view.View, android.view.ViewGroup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12, types: [android.view.View, com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView, com.facebook.drawee.view.GenericDraweeView] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.ec.store.repository.vo.ECTagContainerDTO r12, java.lang.String r13, X.C605700NiX r14, int r15, kotlin.jvm.functions.Function0<java.lang.String> r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0O21.LIZ(com.bytedance.android.ec.store.repository.vo.ECTagContainerDTO, java.lang.String, X.0NiX, int, kotlin.jvm.functions.Function0, java.lang.String):void");
    }
}
