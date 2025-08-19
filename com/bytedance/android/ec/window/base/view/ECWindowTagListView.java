package com.bytedance.android.ec.window.base.view;

import X.C0BJE;
import X.C0BJF;
import X.C0O20;
import X.C0O27;
import X.C0XNL;
import X.C337620D5h;
import X.C612510NtW;
import X.C612570Ntc;
import X.C617040O1z;
import Y.ACListenerS4S0400000_6;
import Y.ACListenerS7S0300000_6;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.event.IEventAction;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.window.base.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.window.base.product.WindowEventActionImplOpt;
import com.bytedance.android.ec.window.base.repository.vo.ActionType;
import com.bytedance.android.ec.window.base.repository.vo.ClickAction;
import com.bytedance.android.ec.window.base.repository.vo.ECWindowTagContainerDTO;
import com.bytedance.android.ec.window.base.repository.vo.ECWindowTagListDTO;
import com.bytedance.android.ec.window.base.repository.vo.OverLengthStrategy;
import com.bytedance.android.ec.window.base.repository.vo.TagContainerUI;
import com.bytedance.android.ec.window.base.repository.vo.TagListUI;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class ECWindowTagListView extends LinearLayout implements IEventAction {
    public final /* synthetic */ WindowEventActionImplOpt a;
    public boolean b;
    public C0BJF c;
    public final LinkedHashSet<C0BJE> d;
    public String e;
    public String f;
    public C612570Ntc g;
    public ECWindowTagListDTO h;
    public Function0<String> i;
    public String j;
    public final Map<String, String> k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5338m;
    public boolean n;
    public int o;
    public boolean p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECWindowTagListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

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

    public final boolean getSubTagNeedClip() {
        return this.b;
    }

    public final String getTagClickEventName() {
        return this.f;
    }

    public final String getTagShowEventName() {
        return this.e;
    }

    public final boolean getUseDouyinNumberABCTypeface() {
        return this.p;
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public Map<String, String> getBaseParams() {
        return this.a.LIZ();
    }

    public final void LJFF() {
        C617040O1z c617040O1z;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof C617040O1z) && (c617040O1z = (C617040O1z) childAt) != null && c617040O1z.getVisibility() == 0) {
                c617040O1z.LIZJ();
            }
        }
    }

    public final boolean LJI() {
        ECWindowTagListDTO eCWindowTagListDTO = this.h;
        if (eCWindowTagListDTO == null || eCWindowTagListDTO.getOverLengthStrategy() != OverLengthStrategy.HIDE.getStrategy()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (LJI()) {
            int i = this.o;
            if (i == 0) {
                super.requestLayout();
                return;
            } else {
                this.o = i - 1;
                return;
            }
        }
        if (this.n) {
            return;
        }
        super.requestLayout();
    }

    private final int getLowestPriority() {
        List<ECWindowTagContainerDTO> tagContainers;
        ECWindowTagListDTO eCWindowTagListDTO = this.h;
        int priority = Integer.MIN_VALUE;
        if (eCWindowTagListDTO != null && (tagContainers = eCWindowTagListDTO.getTagContainers()) != null) {
            for (ECWindowTagContainerDTO eCWindowTagContainerDTO : tagContainers) {
                if (eCWindowTagContainerDTO.getPriority() > priority) {
                    priority = eCWindowTagContainerDTO.getPriority();
                }
            }
        }
        return priority;
    }

    private final String getTags() {
        List<ECWindowTagContainerDTO> tagContainers;
        String strLJ;
        C0O20 c0o20;
        C0O27 c0o27LJI;
        ECWindowTagListDTO eCWindowTagListDTO = this.h;
        if (eCWindowTagListDTO != null && (tagContainers = eCWindowTagListDTO.getTagContainers()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tagContainers, 10));
            Iterator<T> it = tagContainers.iterator();
            while (it.hasNext()) {
                List<C0O20> subTagList = ((ECWindowTagContainerDTO) it.next()).getSubTagList();
                if (subTagList == null || (c0o20 = (C0O20) CollectionsKt___CollectionsKt.firstOrNull((List) subTagList)) == null || (c0o27LJI = c0o20.LJI()) == null || (strLJ = c0o27LJI.LJ()) == null) {
                    strLJ = "none";
                }
                arrayList.add(strLJ);
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
        }
        return "";
    }

    public final List<ECWindowTagContainerDTO> getVisibleTagList() {
        C617040O1z c617040O1z;
        ECWindowTagContainerDTO tagData;
        C617040O1z c617040O1z2;
        ECWindowTagContainerDTO tagData2;
        if (LJI()) {
            List<View> children = ViewKt.getChildren(this);
            ArrayList arrayList = new ArrayList();
            for (View view : children) {
                if (view.getMeasuredWidth() > 0 && (view instanceof C617040O1z) && (c617040O1z2 = (C617040O1z) view) != null && (tagData2 = c617040O1z2.getTagData()) != null) {
                    arrayList.add(tagData2);
                }
            }
            return arrayList;
        }
        List<View> children2 = ViewKt.getChildren(this);
        ArrayList arrayList2 = new ArrayList();
        for (View view2 : children2) {
            if (view2.getVisibility() == 0 && (view2 instanceof C617040O1z) && (c617040O1z = (C617040O1z) view2) != null && (tagData = c617040O1z.getTagData()) != null) {
                arrayList2.add(tagData);
            }
        }
        return arrayList2;
    }

    public final void setSubTagNeedClip(boolean z) {
        this.b = z;
    }

    public final void setTagClickEventName(String str) {
        this.f = str;
    }

    public final void setTagShowEventName(String str) {
        this.e = str;
    }

    public final void setUseDouyinNumberABCTypeface(boolean z) {
        this.p = z;
    }

    private final void setBaseEventParams(Map<String, String> map) {
        if (map != null) {
            this.k.putAll(map);
        }
    }

    public final void setSchemaProcessor(C0BJF processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.c = processor;
    }

    public final void LJII(ECWindowTagListDTO eCWindowTagListDTO) {
        String clickEventName = eCWindowTagListDTO.getClickEventName();
        if (clickEventName != null) {
            String str = this.j;
            PageFinder pageFinderVia = PageFinder.via((View) this);
            Map<String, String> map = this.k;
            Map<String, String> showEventParams = eCWindowTagListDTO.getShowEventParams();
            if (showEventParams == null) {
                showEventParams = MapsKt__MapsKt.emptyMap();
            }
            doEventAction(clickEventName, str, pageFinderVia, MapsKt__MapsKt.plus(map, showEventParams));
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.v.ECWindowTagListView", "com_bytedance_android_ec_window_base_view_ECWindowTagListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static LinearLayout.LayoutParams LIZJ(ECWindowTagContainerDTO eCWindowTagContainerDTO) {
        LinearLayout.LayoutParams layoutParams;
        int iLIZ;
        int iLIZ2;
        int iLIZ3;
        TagContainerUI tagContainerUI = eCWindowTagContainerDTO.getTagContainerUI();
        if (tagContainerUI != null && tagContainerUI.getFillContainer()) {
            layoutParams = new LinearLayout.LayoutParams(-1, -1);
        } else {
            TagContainerUI tagContainerUI2 = eCWindowTagContainerDTO.getTagContainerUI();
            if (tagContainerUI2 != null) {
                iLIZ = ExtensionsKt.LIZ(Integer.valueOf(tagContainerUI2.getHeight()));
            } else {
                iLIZ = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(-2, iLIZ);
        }
        TagContainerUI tagContainerUI3 = eCWindowTagContainerDTO.getTagContainerUI();
        if (tagContainerUI3 != null) {
            iLIZ2 = ExtensionsKt.LIZ(Integer.valueOf(tagContainerUI3.getMarginLeft()));
        } else {
            iLIZ2 = 0;
        }
        TagContainerUI tagContainerUI4 = eCWindowTagContainerDTO.getTagContainerUI();
        if (tagContainerUI4 != null) {
            iLIZ3 = ExtensionsKt.LIZ(Integer.valueOf(tagContainerUI4.getMarginRight()));
        } else {
            iLIZ3 = 0;
        }
        layoutParams.setMargins(iLIZ2, 0, iLIZ3, 0);
        return layoutParams;
    }

    private final void setTagListLayoutParams(TagListUI tagListUI) {
        int iIntValue;
        float[] fArr;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        float fFloatValue5;
        float fFloatValue6;
        float fFloatValue7;
        if (tagListUI == null) {
            return;
        }
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        String bgColor = tagListUI.getBgColor();
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(bgColor);
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = ViewCompat.MEASURED_SIZE_MASK;
        }
        List<Float> radius = tagListUI.getRadius();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(radius, 10));
        Iterator<T> it = radius.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(ExtensionsKt.LIZIZ(Float.valueOf(((Number) it.next()).floatValue()))));
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (arrayList.size() >= 4) {
            fArr = new float[8];
            Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
            float fFloatValue8 = 0.0f;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            fArr[0] = fFloatValue;
            Float f2 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
            if (f2 != null) {
                fFloatValue2 = f2.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            fArr[1] = fFloatValue2;
            Float f3 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1);
            if (f3 != null) {
                fFloatValue3 = f3.floatValue();
            } else {
                fFloatValue3 = 0.0f;
            }
            fArr[2] = fFloatValue3;
            Float f4 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1);
            if (f4 != null) {
                fFloatValue4 = f4.floatValue();
            } else {
                fFloatValue4 = 0.0f;
            }
            fArr[3] = fFloatValue4;
            Float f5 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 2);
            if (f5 != null) {
                fFloatValue5 = f5.floatValue();
            } else {
                fFloatValue5 = 0.0f;
            }
            fArr[4] = fFloatValue5;
            Float f6 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 2);
            if (f6 != null) {
                fFloatValue6 = f6.floatValue();
            } else {
                fFloatValue6 = 0.0f;
            }
            fArr[5] = fFloatValue6;
            Float f7 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 3);
            if (f7 != null) {
                fFloatValue7 = f7.floatValue();
            } else {
                fFloatValue7 = 0.0f;
            }
            fArr[6] = fFloatValue7;
            Float f8 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 3);
            if (f8 != null) {
                fFloatValue8 = f8.floatValue();
            }
            fArr[7] = fFloatValue8;
        } else {
            fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        gradientDrawable.setCornerRadii(fArr);
        ECColorUtils eCColorUtils2 = ECColorUtils.INSTANCE;
        String borderColor = tagListUI.getBorderColor();
        eCColorUtils2.getClass();
        Integer numLIZIZ2 = ECColorUtils.LIZIZ(borderColor);
        if (numLIZIZ2 != null) {
            gradientDrawable.setStroke(ExtensionsKt.LIZ(Double.valueOf(tagListUI.getBorderWidth())), numLIZIZ2.intValue());
        }
        gradientDrawable.setColor(iIntValue);
        int i = C612510NtW.LIZ;
        Intrinsics.checkNotNullParameter(this, "<this>");
        setBackground(gradientDrawable);
        if (tagListUI.getHeight() > 0.0d) {
            getLayoutParams().height = ExtensionsKt.LIZ(Double.valueOf(tagListUI.getHeight()));
        }
    }

    public final C617040O1z LIZIZ(ECWindowTagContainerDTO eCWindowTagContainerDTO, int i) {
        C617040O1z c617040O1z;
        String scene;
        C612570Ntc c612570Ntc = this.g;
        if (c612570Ntc == null || (c617040O1z = (C617040O1z) c612570Ntc.LIZ(C617040O1z.class, new ALambdaS837S0100000_6(this, 10))) == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c617040O1z = new C617040O1z(context);
        }
        c617040O1z.setBaseEventParams(this.k);
        c617040O1z.setNeedClip(this.b);
        c617040O1z.setShowEventName(this.e);
        c617040O1z.setClickEventName(this.f);
        ECWindowTagListDTO eCWindowTagListDTO = this.h;
        if (eCWindowTagListDTO != null) {
            scene = eCWindowTagListDTO.getScene();
        } else {
            scene = null;
        }
        c617040O1z.LIZ(eCWindowTagContainerDTO, scene, this.g, i, this.p, this.i, this.j);
        return c617040O1z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final void LIZLLL(int i, int i2) {
        C617040O1z c617040O1z;
        int containerShowMax;
        this.n = true;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int childCount = getChildCount();
        ?? r2 = 0;
        int i3 = 0;
        int i4 = 0;
        int iCoerceAtLeast = 0;
        int i5 = 0;
        while (i3 < childCount) {
            View childAt = getChildAt(i3);
            if ((childAt instanceof C617040O1z) && (c617040O1z = (C617040O1z) childAt) != 0) {
                c617040O1z.setVisibility(r2);
                ECWindowTagListDTO eCWindowTagListDTO = this.h;
                if (eCWindowTagListDTO != null) {
                    containerShowMax = eCWindowTagListDTO.getContainerShowMax();
                } else {
                    containerShowMax = UserPublishActiveness.INVALID_VALUE;
                }
                if (i5 >= containerShowMax) {
                    c617040O1z.setVisibility(8);
                } else {
                    measureChild(c617040O1z, i, i2);
                    ViewGroup.LayoutParams layoutParams = c617040O1z.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int measuredWidth = c617040O1z.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                    int measuredHeight = c617040O1z.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    int i6 = measuredWidth + i4;
                    if (i6 > (size - getPaddingLeft()) - getPaddingRight()) {
                        c617040O1z.setVisibility(8);
                    } else {
                        iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, measuredHeight);
                        i5++;
                        c617040O1z.LIZJ();
                        i4 = i6;
                    }
                }
            }
            i3++;
            r2 = 0;
        }
        if (mode != 1073741824) {
            size = getPaddingRight() + i4 + getPaddingLeft();
        }
        if (mode2 != 1073741824) {
            size2 = iCoerceAtLeast + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
        this.n = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d4  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r19, int r20) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.view.ECWindowTagListView.LJ(int, int):void");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer numValueOf;
        ViewGroup.LayoutParams layoutParams;
        int i3;
        int i4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C617040O1z c617040O1z;
        C617040O1z c617040O1z2;
        int priority;
        C617040O1z c617040O1z3;
        int paddingLeft;
        int measuredWidth;
        int iCoerceAtLeast;
        View view;
        C617040O1z c617040O1z4;
        int priority2;
        C617040O1z c617040O1z5;
        int priority3;
        C0O20 c0o20;
        ECUrlModel eCUrlModelLIZIZ;
        List<C0O20> subTagList;
        ECWindowTagListDTO eCWindowTagListDTO = this.h;
        if (eCWindowTagListDTO != null) {
            numValueOf = Integer.valueOf(eCWindowTagListDTO.getOverLengthStrategy());
        } else {
            numValueOf = null;
        }
        int strategy = OverLengthStrategy.HIDE.getStrategy();
        if (numValueOf != null && numValueOf.intValue() == strategy) {
            if (LJI()) {
                LJ(i, i2);
                return;
            } else {
                LIZLLL(i, i2);
                return;
            }
        }
        int strategy2 = OverLengthStrategy.SCALE_LOWEST_PRIORITY.getStrategy();
        if (numValueOf != null && numValueOf.intValue() == strategy2) {
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int size2 = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            int lowestPriority = getLowestPriority();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if ((childAt instanceof C617040O1z) && (c617040O1z5 = (C617040O1z) childAt) != null) {
                    ECWindowTagContainerDTO eCWindowTagContainerDTO = c617040O1z5.o;
                    if (eCWindowTagContainerDTO != null) {
                        priority3 = eCWindowTagContainerDTO.getPriority();
                    } else {
                        priority3 = Integer.MIN_VALUE;
                    }
                    if (priority3 >= lowestPriority) {
                        int childCount2 = c617040O1z5.getChildCount();
                        for (int i6 = 0; i6 < childCount2; i6++) {
                            View childAt2 = c617040O1z5.getChildAt(i6);
                            Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
                            ECWindowTagContainerDTO eCWindowTagContainerDTO2 = c617040O1z5.o;
                            if (eCWindowTagContainerDTO2 != null && (subTagList = eCWindowTagContainerDTO2.getSubTagList()) != null) {
                                c0o20 = (C0O20) CollectionsKt___CollectionsKt.getOrNull(subTagList, i6);
                            } else {
                                c0o20 = null;
                            }
                            if (childAt2 instanceof TextView) {
                                TextView textView = (TextView) childAt2;
                                if (c0o20 != null) {
                                    textView.setTextSize(2, c0o20.LJI().LIZIZ());
                                }
                            } else if ((childAt2 instanceof ECDraweeView) && c0o20 != null && (eCUrlModelLIZIZ = c0o20.LIZIZ()) != null) {
                                childAt2.getLayoutParams().height = ExtensionsKt.LIZ(Integer.valueOf(eCUrlModelLIZIZ.getHeight()));
                            }
                        }
                    }
                }
            }
            int i7 = 6;
            while (true) {
                i7--;
                int childCount3 = getChildCount();
                measuredWidth = 0;
                iCoerceAtLeast = 0;
                view = null;
                for (int i8 = 0; i8 < childCount3; i8++) {
                    View childAt3 = getChildAt(i8);
                    if (Intrinsics.areEqual(childAt3.getTag(), "fillView")) {
                        view = childAt3;
                    }
                    if ((childAt3 instanceof C617040O1z) && childAt3.getVisibility() != 8) {
                        measureChild(childAt3, i, i2);
                        ViewGroup.LayoutParams layoutParams2 = childAt3.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        measuredWidth += childAt3.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                        iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, childAt3.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin);
                    }
                }
                if (measuredWidth <= size || i7 <= 0) {
                    break;
                }
                int lowestPriority2 = getLowestPriority();
                int childCount4 = getChildCount();
                for (int i9 = 0; i9 < childCount4; i9++) {
                    View childAt4 = getChildAt(i9);
                    if ((childAt4 instanceof C617040O1z) && (c617040O1z4 = (C617040O1z) childAt4) != null) {
                        ECWindowTagContainerDTO eCWindowTagContainerDTO3 = c617040O1z4.o;
                        if (eCWindowTagContainerDTO3 != null) {
                            priority2 = eCWindowTagContainerDTO3.getPriority();
                        } else {
                            priority2 = Integer.MIN_VALUE;
                        }
                        if (priority2 >= lowestPriority2) {
                            int childCount5 = c617040O1z4.getChildCount();
                            for (int i10 = 0; i10 < childCount5; i10++) {
                                View childAt5 = c617040O1z4.getChildAt(i10);
                                Intrinsics.checkNotNullExpressionValue(childAt5, "getChildAt(...)");
                                if (childAt5 instanceof TextView) {
                                    TextView textView2 = (TextView) childAt5;
                                    if (textView2.getTextSize() <= 0.0f) {
                                        textView2.setVisibility(8);
                                    } else {
                                        textView2.setTextSize(0, textView2.getTextSize() - 2);
                                    }
                                } else if (childAt5 instanceof ECDraweeView) {
                                    ImageView imageView = (ImageView) childAt5;
                                    if (imageView.getLayoutParams().height <= 0) {
                                        imageView.setVisibility(8);
                                    } else {
                                        imageView.getLayoutParams().height = (int) (imageView.getLayoutParams().height * 0.8f);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (view != null) {
                view.getLayoutParams().width = size - measuredWidth;
                measureChild(view, i, i2);
            }
            LJFF();
            if (mode != 1073741824) {
                size = measuredWidth + getPaddingLeft() + getPaddingRight();
            }
            if (mode2 != 1073741824) {
                size2 = iCoerceAtLeast + getPaddingTop() + getPaddingBottom();
            }
            setMeasuredDimension(size, size2);
            int childCount6 = getChildCount();
            for (int i11 = 0; i11 < childCount6; i11++) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("zhaojian");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i11);
                sb.append("----->+");
                sb.append(getChildAt(i11).getMeasuredWidth());
                eCLoggerTag.i(StringBuilderCache.release(sb));
            }
            return;
        }
        int strategy3 = OverLengthStrategy.TRUNCATE.getStrategy();
        if (numValueOf != null && numValueOf.intValue() == strategy3) {
            super.onMeasure(i, i2);
            return;
        }
        int strategy4 = OverLengthStrategy.ALLHIDE.getStrategy();
        if (numValueOf != null && numValueOf.intValue() == strategy4) {
            int size3 = View.MeasureSpec.getSize(i);
            int mode3 = View.MeasureSpec.getMode(i);
            int size4 = View.MeasureSpec.getSize(i2);
            int mode4 = View.MeasureSpec.getMode(i2);
            int childCount7 = getChildCount();
            int measuredWidth2 = 0;
            int iCoerceAtLeast2 = 0;
            for (int i12 = 0; i12 < childCount7; i12++) {
                View childAt6 = getChildAt(i12);
                if ((childAt6 instanceof C617040O1z) && childAt6 != null && childAt6.getVisibility() != 8) {
                    measureChild(childAt6, i, i2);
                    ViewGroup.LayoutParams layoutParams3 = childAt6.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    measuredWidth2 += childAt6.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                    iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast2, childAt6.getMeasuredHeight() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin);
                }
            }
            if (mode3 == 1073741824) {
                paddingLeft = size3;
            } else {
                paddingLeft = getPaddingLeft() + measuredWidth2 + getPaddingRight();
            }
            if (mode4 != 1073741824) {
                size4 = iCoerceAtLeast2 + getPaddingTop() + getPaddingBottom();
            }
            setMeasuredDimension(paddingLeft, size4);
            if (measuredWidth2 <= size3) {
                return;
            }
            setVisibility(8);
            return;
        }
        int strategy5 = OverLengthStrategy.ALL_SHOW.getStrategy();
        if (numValueOf != null && numValueOf.intValue() == strategy5) {
            super.onMeasure(i, i2);
            int childCount8 = getChildCount();
            for (int i13 = 0; i13 < childCount8; i13++) {
                View childAt7 = getChildAt(i13);
                if ((childAt7 instanceof C617040O1z) && (c617040O1z3 = (C617040O1z) childAt7) != null) {
                    c617040O1z3.LIZJ();
                }
            }
            return;
        }
        int strategy6 = OverLengthStrategy.FIXED_WIDTH_ALL_SHOW.getStrategy();
        if (numValueOf != null && numValueOf.intValue() == strategy6) {
            int size5 = View.MeasureSpec.getSize(i);
            View.MeasureSpec.getMode(i);
            int size6 = View.MeasureSpec.getSize(i2);
            View.MeasureSpec.getMode(i2);
            int lowestPriority3 = getLowestPriority();
            int childCount9 = getChildCount();
            for (int i14 = 0; i14 < childCount9; i14++) {
                View childAt8 = getChildAt(i14);
                if ((childAt8 instanceof C617040O1z) && (c617040O1z2 = (C617040O1z) childAt8) != null) {
                    ECWindowTagContainerDTO eCWindowTagContainerDTO4 = c617040O1z2.o;
                    if (eCWindowTagContainerDTO4 != null) {
                        priority = eCWindowTagContainerDTO4.getPriority();
                    } else {
                        priority = Integer.MIN_VALUE;
                    }
                    if (priority >= lowestPriority3) {
                        int childCount10 = c617040O1z2.getChildCount();
                        for (int i15 = 0; i15 < childCount10; i15++) {
                            View childAt9 = c617040O1z2.getChildAt(i15);
                            Intrinsics.checkNotNullExpressionValue(childAt9, "getChildAt(...)");
                            if (childAt9 instanceof TextView) {
                                ViewGroup.LayoutParams layoutParams4 = childAt9.getLayoutParams();
                                layoutParams4.width = -2;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt9, layoutParams4);
                            }
                        }
                    }
                }
            }
            int childCount11 = getChildCount();
            int i16 = 0;
            int i17 = 0;
            int iCoerceAtLeast3 = 0;
            C617040O1z c617040O1z6 = null;
            View view2 = null;
            for (int i18 = 0; i18 < childCount11; i18++) {
                View childAt10 = getChildAt(i18);
                if (Intrinsics.areEqual(childAt10.getTag(), "fillView")) {
                    view2 = childAt10;
                }
                if ((childAt10 instanceof C617040O1z) && (c617040O1z = (C617040O1z) childAt10) != null && c617040O1z.getVisibility() != 8) {
                    measureChild(c617040O1z, i, i2);
                    ViewGroup.LayoutParams layoutParams5 = c617040O1z.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams5;
                    int measuredWidth3 = c617040O1z.getMeasuredWidth() + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin;
                    int measuredHeight = c617040O1z.getMeasuredHeight() + marginLayoutParams4.topMargin + marginLayoutParams4.bottomMargin;
                    i16 += measuredWidth3;
                    ECWindowTagContainerDTO tagData = c617040O1z.getTagData();
                    if (tagData != null && tagData.getPriority() == lowestPriority3) {
                        c617040O1z6 = c617040O1z;
                    } else {
                        i17 += measuredWidth3;
                    }
                    iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast3, measuredHeight);
                }
            }
            if (i16 > size5) {
                if (c617040O1z6 != null) {
                    layoutParams = c617040O1z6.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    i3 = marginLayoutParams.leftMargin;
                    i4 = marginLayoutParams.rightMargin;
                } else {
                    i3 = 0;
                    i4 = 0;
                }
                int iCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast((size5 - i17) - (i3 + i4), 0);
                if (c617040O1z6 != null) {
                    int childCount12 = c617040O1z6.getChildCount();
                    for (int i19 = 0; i19 < childCount12; i19++) {
                        View childAt11 = c617040O1z6.getChildAt(i19);
                        Intrinsics.checkNotNullExpressionValue(childAt11, "getChildAt(...)");
                        if (childAt11 instanceof TextView) {
                            ViewGroup.LayoutParams layoutParams6 = childAt11.getLayoutParams();
                            layoutParams6.width = iCoerceAtLeast4;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt11, layoutParams6);
                        }
                    }
                    measureChild(c617040O1z6, i, i2);
                }
            }
            if (view2 != null) {
                view2.getLayoutParams().width = RangesKt___RangesKt.coerceAtLeast(size5 - i16, 0);
                measureChild(view2, i, i2);
            }
            LJFF();
            setMeasuredDimension(size5, size6);
            return;
        }
        if (LJI()) {
            LJ(i, i2);
        } else {
            LIZLLL(i, i2);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ECWindowTagListView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = new WindowEventActionImplOpt();
        this.d = new LinkedHashSet<>();
        this.k = new LinkedHashMap();
    }

    public static void LIZ(ECWindowTagListView eCWindowTagListView, ECWindowTagListDTO tagListVO, Integer num, int i) {
        int iIntValue;
        ViewGroup viewGroup;
        if ((i & 2) != 0) {
            num = null;
        }
        Intrinsics.checkNotNullParameter(tagListVO, "tagListVO");
        C612570Ntc c612570Ntc = eCWindowTagListView.g;
        if (c612570Ntc != null) {
            List<View> children = ViewKt.getChildren(eCWindowTagListView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(eCWindowTagListView);
            for (View view : children) {
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    List<View> children2 = ViewKt.getChildren(viewGroup);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    for (View view2 : children2) {
                        c612570Ntc.LIZJ(view2, view2.getClass());
                    }
                }
                c612570Ntc.LIZJ(view, view.getClass());
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(eCWindowTagListView);
        }
        ((LinkedHashMap) eCWindowTagListView.k).clear();
        eCWindowTagListView.d.clear();
        eCWindowTagListView.c = null;
        eCWindowTagListView.setBaseEventParams(null);
        if (eCWindowTagListView.l == null) {
            eCWindowTagListView.l = Integer.valueOf(eCWindowTagListView.getLayoutParams().width);
        }
        eCWindowTagListView.g = null;
        if (num != null && num.intValue() > 0) {
            eCWindowTagListView.getLayoutParams().width = num.intValue();
        } else {
            ViewGroup.LayoutParams layoutParams = eCWindowTagListView.getLayoutParams();
            Integer num2 = eCWindowTagListView.l;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = -2;
            }
            layoutParams.width = iIntValue;
        }
        eCWindowTagListView.h = tagListVO;
        eCWindowTagListView.i = null;
        eCWindowTagListView.j = null;
        if (!eCWindowTagListView.LJI()) {
            List<ECWindowTagContainerDTO> tagContainers = tagListVO.getTagContainers();
            if (tagContainers == null) {
                tagContainers = CollectionsKt__CollectionsKt.emptyList();
            }
            boolean z = false;
            for (ECWindowTagContainerDTO eCWindowTagContainerDTO : tagContainers) {
                TagContainerUI tagContainerUI = eCWindowTagContainerDTO.getTagContainerUI();
                if (tagContainerUI != null && tagContainerUI.getRightAlignment() && !z) {
                    FrameLayout frameLayout = new FrameLayout(eCWindowTagListView.getContext());
                    frameLayout.setTag("fillView");
                    eCWindowTagListView.addView(frameLayout, new LinearLayout.LayoutParams(-2, -2));
                    z = true;
                }
                eCWindowTagListView.addView(eCWindowTagListView.LIZIZ(eCWindowTagContainerDTO, tagListVO.getOverLengthStrategy()), LIZJ(eCWindowTagContainerDTO));
            }
        }
        eCWindowTagListView.setTagListLayoutParams(tagListVO.getTagListUI());
        String showEventName = tagListVO.getShowEventName();
        if (showEventName != null && !tagListVO.getHasReportShow()) {
            tagListVO.setHasReportShow(true);
            String str = eCWindowTagListView.j;
            PageFinder pageFinderVia = PageFinder.via((View) eCWindowTagListView);
            Map<String, String> map = eCWindowTagListView.k;
            Map<String, String> showEventParams = tagListVO.getShowEventParams();
            if (showEventParams == null) {
                showEventParams = MapsKt__MapsKt.emptyMap();
            }
            eCWindowTagListView.doEventAction(showEventName, str, pageFinderVia, MapsKt__MapsKt.plus(map, showEventParams));
        }
        ClickAction clickAction = tagListVO.getClickAction();
        Integer actionType = clickAction.getActionType();
        int type = ActionType.OPEN_SCHEMA.getType();
        if (actionType != null && actionType.intValue() == type && C337620D5h.LIZJ(clickAction.getJumpUrl())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCWindowTagListView, new ACListenerS4S0400000_6(eCWindowTagListView, clickAction, null, tagListVO, 1));
        } else {
            Integer actionType2 = clickAction.getActionType();
            int type2 = ActionType.TOAST.getType();
            if (actionType2 != null && actionType2.intValue() == type2 && C337620D5h.LIZJ(clickAction.getToastText())) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCWindowTagListView, new ACListenerS7S0300000_6(eCWindowTagListView, clickAction, tagListVO, 3));
            }
        }
        eCWindowTagListView.f5338m = true;
    }
}
