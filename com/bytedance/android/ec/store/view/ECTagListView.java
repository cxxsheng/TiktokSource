package com.bytedance.android.ec.store.view;

import X.C046N;
import X.C0BJD;
import X.C0NV7;
import X.C0O21;
import X.C0O23;
import X.C0O2B;
import X.C0XNL;
import X.C337620D5h;
import X.C363000E4x;
import X.C605700NiX;
import Y.ACListenerS4S0400000_6;
import Y.ACListenerS7S0300000_6;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.event.IEventAction;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.product.EventActionImplOpt;
import com.bytedance.android.ec.store.repository.vo.ActionType;
import com.bytedance.android.ec.store.repository.vo.ClickAction;
import com.bytedance.android.ec.store.repository.vo.ECTagContainerDTO;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.android.ec.store.repository.vo.OverLengthStrategy;
import com.bytedance.android.ec.store.repository.vo.TagContainerUI;
import com.bytedance.android.ec.store.repository.vo.TagListUI;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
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
public final class ECTagListView extends LinearLayout implements IEventAction {
    public final /* synthetic */ EventActionImplOpt a;
    public boolean b;
    public final LinkedHashSet<C0BJD> c;
    public String d;
    public String e;
    public C605700NiX f;
    public ECTagListDTO g;
    public Function0<String> h;
    public String i;
    public final Map<String, String> j;
    public Integer k;
    public boolean l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECTagListView(Context context, AttributeSet attributeSet) {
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

    public final void setSchemaProcessor(C0O2B processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
    }

    public final boolean getSubTagNeedClip() {
        return this.b;
    }

    public final String getTagClickEventName() {
        return this.e;
    }

    public final String getTagShowEventName() {
        return this.d;
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public Map<String, String> getBaseParams() {
        return this.a.LIZ();
    }

    public final void LJFF() {
        C0O21 c0o21;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof C0O21) && (c0o21 = (C0O21) childAt) != null && c0o21.getVisibility() == 0) {
                c0o21.LJ();
            }
        }
    }

    private final int getLowestPriority() {
        List<ECTagContainerDTO> tagContainers;
        ECTagListDTO eCTagListDTO = this.g;
        int priority = Integer.MIN_VALUE;
        if (eCTagListDTO != null && (tagContainers = eCTagListDTO.getTagContainers()) != null) {
            for (ECTagContainerDTO eCTagContainerDTO : tagContainers) {
                if (eCTagContainerDTO.getPriority() > priority) {
                    priority = eCTagContainerDTO.getPriority();
                }
            }
        }
        return priority;
    }

    public final List<ECTagContainerDTO> getVisibleTagList() {
        C0O21 c0o21;
        ECTagContainerDTO tagData;
        List<View> children = ViewKt.getChildren(this);
        ArrayList arrayList = new ArrayList();
        for (View view : children) {
            if (view.getVisibility() == 0 && (view instanceof C0O21) && (c0o21 = (C0O21) view) != null && (tagData = c0o21.getTagData()) != null) {
                arrayList.add(tagData);
            }
        }
        return arrayList;
    }

    private final String getTags() {
        List<ECTagContainerDTO> tagContainers;
        ArrayList arrayList;
        ECTagListDTO eCTagListDTO = this.g;
        if (eCTagListDTO != null && (tagContainers = eCTagListDTO.getTagContainers()) != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tagContainers, 10));
            Iterator<T> it = tagContainers.iterator();
            while (it.hasNext()) {
                List<C0O23> subTagList = ((ECTagContainerDTO) it.next()).getSubTagList();
                if (subTagList != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(subTagList, 10));
                    Iterator<T> it2 = subTagList.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((C0O23) it2.next()).LJIIJJI().LJI());
                    }
                } else {
                    arrayList = null;
                }
                arrayList2.add(arrayList);
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
        }
        return "";
    }

    public final void setSubTagNeedClip(boolean z) {
        this.b = z;
    }

    public final void setTagClickEventName(String str) {
        this.e = str;
    }

    public final void setTagShowEventName(String str) {
        this.d = str;
    }

    private final void setBaseEventParams(Map<String, String> map) {
        if (map != null) {
            this.j.putAll(map);
        }
    }

    public final void LJI(ECTagListDTO eCTagListDTO) {
        String clickEventName = eCTagListDTO.getClickEventName();
        if (clickEventName != null) {
            String str = this.i;
            PageFinder pageFinderVia = PageFinder.via((View) this);
            Map<String, String> map = this.j;
            Map<String, String> showEventParams = eCTagListDTO.getShowEventParams();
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECTagListView", "com_bytedance_android_ec_store_view_ECTagListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static LinearLayout.LayoutParams LIZLLL(ECTagContainerDTO eCTagContainerDTO) {
        LinearLayout.LayoutParams layoutParams;
        int iLIZ;
        int iLIZ2;
        int iLIZ3;
        TagContainerUI tagContainerUI = eCTagContainerDTO.getTagContainerUI();
        if (tagContainerUI != null && tagContainerUI.getFillContainer()) {
            layoutParams = new LinearLayout.LayoutParams(-1, -1);
        } else {
            TagContainerUI tagContainerUI2 = eCTagContainerDTO.getTagContainerUI();
            if (tagContainerUI2 != null) {
                iLIZ = C0NV7.LIZ(Integer.valueOf(tagContainerUI2.getHeight()));
            } else {
                iLIZ = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(-2, iLIZ);
        }
        TagContainerUI tagContainerUI3 = eCTagContainerDTO.getTagContainerUI();
        if (tagContainerUI3 != null) {
            iLIZ2 = ExtensionsKt.LIZ(Integer.valueOf(tagContainerUI3.getMarginLeft()));
        } else {
            iLIZ2 = 0;
        }
        TagContainerUI tagContainerUI4 = eCTagContainerDTO.getTagContainerUI();
        if (tagContainerUI4 != null) {
            iLIZ3 = ExtensionsKt.LIZ(Integer.valueOf(tagContainerUI4.getMarginRight()));
        } else {
            iLIZ3 = 0;
        }
        layoutParams.setMargins(iLIZ2, 0, iLIZ3, 0);
        return layoutParams;
    }

    public final void LJIIIIZZ(ECTagListDTO tagListVO) {
        C0O21 c0o21;
        Intrinsics.checkNotNullParameter(tagListVO, "tagListVO");
        List<ECTagContainerDTO> tagContainers = tagListVO.getTagContainers();
        if (tagContainers != null) {
            int i = 0;
            for (Object obj : tagContainers) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ECTagContainerDTO tagVO = (ECTagContainerDTO) obj;
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(ViewKt.getChildren(this), i);
                if ((orNull instanceof C0O21) && (c0o21 = (C0O21) orNull) != null) {
                    int overLengthStrategy = tagListVO.getOverLengthStrategy();
                    Intrinsics.checkNotNullParameter(tagVO, "tagVO");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c0o21);
                    c0o21.LIZ(tagVO, null, null, overLengthStrategy, null, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0o21, LIZLLL(tagVO));
                }
                i = i2;
            }
        }
        setTagListLayoutParams(tagListVO.getTagListUI());
    }

    private final void setTagListLayoutParams(TagListUI tagListUI) {
        int iIntValue;
        float[] fArr;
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
            fArr = new float[]{((Number) arrayList.get(0)).floatValue(), ((Number) arrayList.get(0)).floatValue(), ((Number) arrayList.get(1)).floatValue(), ((Number) arrayList.get(1)).floatValue(), ((Number) arrayList.get(2)).floatValue(), ((Number) arrayList.get(2)).floatValue(), ((Number) arrayList.get(3)).floatValue(), ((Number) arrayList.get(3)).floatValue()};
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
        int i = C363000E4x.LIZ;
        Intrinsics.checkNotNullParameter(this, "<this>");
        setBackground(gradientDrawable);
        if (tagListUI.getHeight() > 0.0d) {
            getLayoutParams().height = C0NV7.LIZ(Double.valueOf(tagListUI.getHeight()));
        }
    }

    public final void LJII(float f) {
        String bgColor;
        int iIntValue;
        String specialBgColor;
        int iIntValue2;
        String borderColor;
        int iIntValue3;
        String specialBorderColor;
        int iIntValue4;
        GradientDrawable gradientDrawable;
        int size;
        ECTagContainerDTO eCTagContainerDTO;
        int size2;
        int iIntValue5;
        int iIntValue6;
        C0O23 c0o23;
        int iIntValue7;
        int iIntValue8;
        int iIntValue9;
        int iIntValue10;
        int iIntValue11;
        int iIntValue12;
        int iIntValue13;
        int iIntValue14;
        GradientDrawable gradientDrawable2;
        int iLIZ;
        ECTagListDTO eCTagListDTO = this.g;
        if (eCTagListDTO == null) {
            return;
        }
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        TagListUI tagListUI = eCTagListDTO.getTagListUI();
        if (tagListUI != null) {
            bgColor = tagListUI.getBgColor();
        } else {
            bgColor = null;
        }
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(bgColor);
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = ViewCompat.MEASURED_SIZE_MASK;
        }
        TagListUI tagListUI2 = eCTagListDTO.getTagListUI();
        if (tagListUI2 != null) {
            specialBgColor = tagListUI2.getSpecialBgColor();
        } else {
            specialBgColor = null;
        }
        Integer numLIZIZ2 = ECColorUtils.LIZIZ(specialBgColor);
        if (numLIZIZ2 != null) {
            iIntValue2 = numLIZIZ2.intValue();
        } else {
            iIntValue2 = iIntValue;
        }
        int iBlendARGB = ColorUtils.blendARGB(iIntValue, iIntValue2, f);
        TagListUI tagListUI3 = eCTagListDTO.getTagListUI();
        if (tagListUI3 != null) {
            borderColor = tagListUI3.getBorderColor();
        } else {
            borderColor = null;
        }
        Integer numLIZIZ3 = ECColorUtils.LIZIZ(borderColor);
        if (numLIZIZ3 != null) {
            iIntValue3 = numLIZIZ3.intValue();
        } else {
            iIntValue3 = ViewCompat.MEASURED_SIZE_MASK;
        }
        TagListUI tagListUI4 = eCTagListDTO.getTagListUI();
        if (tagListUI4 != null) {
            specialBorderColor = tagListUI4.getSpecialBorderColor();
        } else {
            specialBorderColor = null;
        }
        Integer numLIZIZ4 = ECColorUtils.LIZIZ(specialBorderColor);
        if (numLIZIZ4 != null) {
            iIntValue4 = numLIZIZ4.intValue();
        } else {
            iIntValue4 = iIntValue3;
        }
        int iBlendARGB2 = ColorUtils.blendARGB(iIntValue3, iIntValue4, f);
        Drawable background = getBackground();
        if (background instanceof GradientDrawable) {
            gradientDrawable = (GradientDrawable) background;
        } else {
            gradientDrawable = null;
        }
        if (gradientDrawable != null) {
            gradientDrawable.setColor(iBlendARGB);
            TagListUI tagListUI5 = eCTagListDTO.getTagListUI();
            if (tagListUI5 != null) {
                iLIZ = ExtensionsKt.LIZ(Double.valueOf(tagListUI5.getBorderWidth()));
            } else {
                iLIZ = 0;
            }
            gradientDrawable.setStroke(iLIZ, iBlendARGB2);
            int i = C363000E4x.LIZ;
            setBackground(gradientDrawable);
        }
        int i2 = 0;
        for (View view : ViewKt.getChildren(this)) {
            if (view instanceof C0O21) {
                List<ECTagContainerDTO> tagContainers = eCTagListDTO.getTagContainers();
                if (tagContainers != null) {
                    size = tagContainers.size();
                } else {
                    size = 0;
                }
                if (i2 < size) {
                    C0O21 c0o21 = (C0O21) view;
                    List<ECTagContainerDTO> tagContainers2 = eCTagListDTO.getTagContainers();
                    if (tagContainers2 != null) {
                        eCTagContainerDTO = (ECTagContainerDTO) CollectionsKt___CollectionsKt.getOrNull(tagContainers2, i2);
                    } else {
                        eCTagContainerDTO = null;
                    }
                    c0o21.getClass();
                    if (eCTagContainerDTO != null) {
                        TagContainerUI tagContainerUI = eCTagContainerDTO.getTagContainerUI();
                        if (tagContainerUI != null) {
                            ECColorUtils eCColorUtils2 = ECColorUtils.INSTANCE;
                            String bgColor2 = tagContainerUI.getBgColor();
                            eCColorUtils2.getClass();
                            Integer numLIZIZ5 = ECColorUtils.LIZIZ(bgColor2);
                            if (numLIZIZ5 != null) {
                                iIntValue11 = numLIZIZ5.intValue();
                            } else {
                                iIntValue11 = ViewCompat.MEASURED_SIZE_MASK;
                            }
                            Integer numLIZIZ6 = ECColorUtils.LIZIZ(tagContainerUI.getSpecialBgColor());
                            if (numLIZIZ6 != null) {
                                iIntValue12 = numLIZIZ6.intValue();
                            } else {
                                iIntValue12 = iIntValue11;
                            }
                            int iBlendARGB3 = ColorUtils.blendARGB(iIntValue11, iIntValue12, f);
                            Integer numLIZIZ7 = ECColorUtils.LIZIZ(tagContainerUI.getBorderColor());
                            if (numLIZIZ7 != null) {
                                iIntValue13 = numLIZIZ7.intValue();
                            } else {
                                iIntValue13 = ViewCompat.MEASURED_SIZE_MASK;
                            }
                            Integer numLIZIZ8 = ECColorUtils.LIZIZ(tagContainerUI.getSpecialBorderColor());
                            if (numLIZIZ8 != null) {
                                iIntValue14 = numLIZIZ8.intValue();
                            } else {
                                iIntValue14 = iIntValue13;
                            }
                            int iBlendARGB4 = ColorUtils.blendARGB(iIntValue13, iIntValue14, f);
                            c0o21.c = iBlendARGB4;
                            Drawable background2 = c0o21.getBackground();
                            if ((background2 instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background2) != null) {
                                gradientDrawable2.setColor(iBlendARGB3);
                                gradientDrawable2.setStroke(ExtensionsKt.LIZ(Double.valueOf(tagContainerUI.getBorderWidth())), iBlendARGB4);
                                int i3 = C363000E4x.LIZ;
                                c0o21.setBackground(gradientDrawable2);
                            }
                        }
                        int childCount = c0o21.getChildCount();
                        for (int i4 = 0; i4 < childCount; i4++) {
                            View view2 = ViewKt.getChildren(c0o21).get(i4);
                            List<C0O23> subTagList = eCTagContainerDTO.getSubTagList();
                            if (subTagList != null) {
                                size2 = subTagList.size();
                            } else {
                                size2 = 0;
                            }
                            if (i4 >= size2) {
                                break;
                            }
                            if (view2 instanceof TextView) {
                                TextView textView = (TextView) view2;
                                List<C0O23> subTagList2 = eCTagContainerDTO.getSubTagList();
                                if (subTagList2 != null && (c0o23 = (C0O23) CollectionsKt___CollectionsKt.getOrNull(subTagList2, i4)) != null) {
                                    ECColorUtils eCColorUtils3 = ECColorUtils.INSTANCE;
                                    String strLJII = c0o23.LJIIJJI().LJII();
                                    eCColorUtils3.getClass();
                                    Integer numLIZIZ9 = ECColorUtils.LIZIZ(strLJII);
                                    if (numLIZIZ9 != null) {
                                        iIntValue7 = numLIZIZ9.intValue();
                                    } else {
                                        iIntValue7 = ViewCompat.MEASURED_SIZE_MASK;
                                    }
                                    Integer numLIZIZ10 = ECColorUtils.LIZIZ(c0o23.LJIIJJI().LJFF());
                                    if (numLIZIZ10 != null) {
                                        iIntValue8 = numLIZIZ10.intValue();
                                    } else {
                                        iIntValue8 = iIntValue7;
                                    }
                                    int iBlendARGB5 = ColorUtils.blendARGB(iIntValue7, iIntValue8, f);
                                    Integer numLIZIZ11 = ECColorUtils.LIZIZ(c0o23.LJIIJJI().LIZ());
                                    if (numLIZIZ11 != null) {
                                        iIntValue9 = numLIZIZ11.intValue();
                                    } else {
                                        iIntValue9 = ViewCompat.MEASURED_SIZE_MASK;
                                    }
                                    Integer numLIZIZ12 = ECColorUtils.LIZIZ(c0o23.LJIIJJI().LJ());
                                    if (numLIZIZ12 != null) {
                                        iIntValue10 = numLIZIZ12.intValue();
                                    } else {
                                        iIntValue10 = iIntValue9;
                                    }
                                    int iBlendARGB6 = ColorUtils.blendARGB(iIntValue9, iIntValue10, f);
                                    textView.setTextColor(iBlendARGB5);
                                    textView.setBackgroundColor(iBlendARGB6);
                                }
                            } else if (view2 instanceof C046N) {
                                C046N c046n = (C046N) view2;
                                c046n.b.setAlpha(f);
                                c046n.a.setAlpha(1 - f);
                            } else if (view2 instanceof ECStoreVerticalDashLine) {
                                ECStoreVerticalDashLine eCStoreVerticalDashLine = (ECStoreVerticalDashLine) view2;
                                eCStoreVerticalDashLine.getClass();
                                ECColorUtils eCColorUtils4 = ECColorUtils.INSTANCE;
                                String strLIZ = eCStoreVerticalDashLine.c.LIZ();
                                eCColorUtils4.getClass();
                                Integer numLIZIZ13 = ECColorUtils.LIZIZ(strLIZ);
                                if (numLIZIZ13 != null) {
                                    iIntValue5 = numLIZIZ13.intValue();
                                } else {
                                    iIntValue5 = ViewCompat.MEASURED_SIZE_MASK;
                                }
                                Integer numLIZIZ14 = ECColorUtils.LIZIZ(eCStoreVerticalDashLine.c.LJ());
                                if (numLIZIZ14 != null) {
                                    iIntValue6 = numLIZIZ14.intValue();
                                } else {
                                    iIntValue6 = iIntValue5;
                                }
                                eCStoreVerticalDashLine.d = ColorUtils.blendARGB(iIntValue5, iIntValue6, f);
                                eCStoreVerticalDashLine.invalidate();
                            }
                        }
                    }
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public final C0O21 LIZJ(ECTagContainerDTO eCTagContainerDTO, int i) {
        C0O21 c0o21;
        String scene;
        C605700NiX c605700NiX = this.f;
        if (c605700NiX == null || (c0o21 = (C0O21) c605700NiX.LIZ(C0O21.class, new ALambdaS837S0100000_6(this, 8))) == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c0o21 = new C0O21(context);
        }
        c0o21.setBaseEventParams(this.j);
        c0o21.setNeedClip(this.b);
        c0o21.setShowEventName(this.d);
        c0o21.setClickEventName(this.e);
        ECTagListDTO eCTagListDTO = this.g;
        if (eCTagListDTO != null) {
            scene = eCTagListDTO.getScene();
        } else {
            scene = null;
        }
        c0o21.LIZ(eCTagContainerDTO, scene, this.f, i, this.h, this.i);
        return c0o21;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r20, int r21) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.store.view.ECTagListView.LJ(int, int):void");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer numValueOf;
        ViewGroup.LayoutParams layoutParams;
        int i3;
        int i4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0O21 c0o21;
        C0O21 c0o212;
        int priority;
        C0O21 c0o213;
        int paddingLeft;
        int measuredWidth;
        View view;
        int iCoerceAtLeast;
        C0O21 c0o214;
        int priority2;
        C0O21 c0o215;
        int priority3;
        C0O23 c0o23;
        ECUrlModel eCUrlModelLJ;
        List<C0O23> subTagList;
        ECTagListDTO eCTagListDTO = this.g;
        if (eCTagListDTO != null) {
            numValueOf = Integer.valueOf(eCTagListDTO.getOverLengthStrategy());
        } else {
            numValueOf = null;
        }
        int strategy = OverLengthStrategy.HIDE.getStrategy();
        if (numValueOf != null && numValueOf.intValue() == strategy) {
            LJ(i, i2);
            return;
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
                if ((childAt instanceof C0O21) && (c0o215 = (C0O21) childAt) != null) {
                    ECTagContainerDTO eCTagContainerDTO = c0o215.o;
                    if (eCTagContainerDTO != null) {
                        priority3 = eCTagContainerDTO.getPriority();
                    } else {
                        priority3 = Integer.MIN_VALUE;
                    }
                    if (priority3 >= lowestPriority) {
                        int childCount2 = c0o215.getChildCount();
                        for (int i6 = 0; i6 < childCount2; i6++) {
                            View childAt2 = c0o215.getChildAt(i6);
                            Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
                            ECTagContainerDTO eCTagContainerDTO2 = c0o215.o;
                            if (eCTagContainerDTO2 != null && (subTagList = eCTagContainerDTO2.getSubTagList()) != null) {
                                c0o23 = (C0O23) CollectionsKt___CollectionsKt.getOrNull(subTagList, i6);
                            } else {
                                c0o23 = null;
                            }
                            if (childAt2 instanceof TextView) {
                                TextView textView = (TextView) childAt2;
                                if (c0o23 != null) {
                                    textView.setTextSize(2, c0o23.LJIIJJI().LIZIZ());
                                }
                            } else if ((childAt2 instanceof ECDraweeView) && c0o23 != null && (eCUrlModelLJ = c0o23.LJ()) != null) {
                                childAt2.getLayoutParams().height = C0NV7.LIZ(Integer.valueOf(eCUrlModelLJ.getHeight()));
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
                view = null;
                iCoerceAtLeast = 0;
                for (int i8 = 0; i8 < childCount3; i8++) {
                    View childAt3 = getChildAt(i8);
                    if (Intrinsics.areEqual(childAt3.getTag(), "fillView")) {
                        view = childAt3;
                    }
                    if ((childAt3 instanceof C0O21) && childAt3.getVisibility() != 8) {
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
                    if ((childAt4 instanceof C0O21) && (c0o214 = (C0O21) childAt4) != null) {
                        ECTagContainerDTO eCTagContainerDTO3 = c0o214.o;
                        if (eCTagContainerDTO3 != null) {
                            priority2 = eCTagContainerDTO3.getPriority();
                        } else {
                            priority2 = Integer.MIN_VALUE;
                        }
                        if (priority2 >= lowestPriority2) {
                            int childCount5 = c0o214.getChildCount();
                            for (int i10 = 0; i10 < childCount5; i10++) {
                                View childAt5 = c0o214.getChildAt(i10);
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
                if ((childAt6 instanceof C0O21) && childAt6 != null && childAt6.getVisibility() != 8) {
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
                if ((childAt7 instanceof C0O21) && (c0o213 = (C0O21) childAt7) != null) {
                    c0o213.LJ();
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
                if ((childAt8 instanceof C0O21) && (c0o212 = (C0O21) childAt8) != null) {
                    ECTagContainerDTO eCTagContainerDTO4 = c0o212.o;
                    if (eCTagContainerDTO4 != null) {
                        priority = eCTagContainerDTO4.getPriority();
                    } else {
                        priority = Integer.MIN_VALUE;
                    }
                    if (priority >= lowestPriority3) {
                        int childCount10 = c0o212.getChildCount();
                        for (int i15 = 0; i15 < childCount10; i15++) {
                            View childAt9 = c0o212.getChildAt(i15);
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
            C0O21 c0o216 = null;
            View view2 = null;
            for (int i18 = 0; i18 < childCount11; i18++) {
                View childAt10 = getChildAt(i18);
                if (Intrinsics.areEqual(childAt10.getTag(), "fillView")) {
                    view2 = childAt10;
                }
                if ((childAt10 instanceof C0O21) && (c0o21 = (C0O21) childAt10) != null && c0o21.getVisibility() != 8) {
                    measureChild(c0o21, i, i2);
                    ViewGroup.LayoutParams layoutParams5 = c0o21.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams5;
                    int measuredWidth3 = c0o21.getMeasuredWidth() + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin;
                    int measuredHeight = c0o21.getMeasuredHeight() + marginLayoutParams4.topMargin + marginLayoutParams4.bottomMargin;
                    i16 += measuredWidth3;
                    ECTagContainerDTO tagData = c0o21.getTagData();
                    if (tagData != null && tagData.getPriority() == lowestPriority3) {
                        c0o216 = c0o21;
                    } else {
                        i17 += measuredWidth3;
                    }
                    iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast3, measuredHeight);
                }
            }
            if (c0o216 != null) {
                layoutParams = c0o216.getLayoutParams();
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
            if (c0o216 != null) {
                c0o216.LJFF(iCoerceAtLeast4);
                measureChild(c0o216, i, i2);
            }
            if (view2 != null) {
                view2.getLayoutParams().width = RangesKt___RangesKt.coerceAtLeast(size5 - i16, 0);
                measureChild(view2, i, i2);
            }
            LJFF();
            setMeasuredDimension(size5, size6);
            return;
        }
        LJ(i, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ECTagListView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = new EventActionImplOpt();
        this.c = new LinkedHashSet<>();
        this.j = new LinkedHashMap();
    }

    public final void LIZ(ECTagListDTO tagListVO, Integer num, Map<String, String> map, Function0<String> function0, C605700NiX c605700NiX, String str) {
        int iIntValue;
        ECTagListDTO eCTagListDTO;
        ECTagListDTO eCTagListDTO2;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(tagListVO, "tagListVO");
        C605700NiX c605700NiX2 = this.f;
        if (c605700NiX2 != null) {
            List<View> children = ViewKt.getChildren(this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            for (View view : children) {
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    List<View> children2 = ViewKt.getChildren(viewGroup);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    for (View view2 : children2) {
                        ECShopABSettings.LIZ.getClass();
                        if ((ECShopABSettings.LJIIL() == 1 || ECShopABSettings.LJIIL() == 100) && (view2 instanceof TextView)) {
                            TextView textView = (TextView) view2;
                            Intrinsics.checkNotNullParameter(textView, "textView");
                            String string = textView.getText().toString();
                            LinkedList<TextView> linkedList = c605700NiX2.LIZJ.get(string);
                            if (linkedList == null) {
                                linkedList = new LinkedList<>();
                                c605700NiX2.LIZJ.put(string, linkedList);
                            }
                            linkedList.push(textView);
                        } else {
                            c605700NiX2.LIZIZ(view2, view2.getClass());
                        }
                    }
                }
                c605700NiX2.LIZIZ(view, view.getClass());
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        }
        ((LinkedHashMap) this.j).clear();
        this.c.clear();
        setBaseEventParams(map);
        if (this.k == null) {
            this.k = Integer.valueOf(getLayoutParams().width);
        }
        this.f = c605700NiX;
        if (num != null && num.intValue() > 0) {
            getLayoutParams().width = num.intValue();
        } else {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            Integer num2 = this.k;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = -2;
            }
            layoutParams.width = iIntValue;
        }
        this.g = tagListVO;
        this.h = function0;
        this.i = str;
        if (tagListVO.getOverLengthStrategy() != OverLengthStrategy.HIDE.getStrategy() && (((eCTagListDTO = this.g) == null || eCTagListDTO.getOverLengthStrategy() != OverLengthStrategy.SCALE.getStrategy()) && ((eCTagListDTO2 = this.g) == null || eCTagListDTO2.getOverLengthStrategy() != OverLengthStrategy.DEFAULT.getStrategy()))) {
            List<ECTagContainerDTO> tagContainers = tagListVO.getTagContainers();
            if (tagContainers == null) {
                tagContainers = CollectionsKt__CollectionsKt.emptyList();
            }
            boolean z = false;
            for (ECTagContainerDTO eCTagContainerDTO : tagContainers) {
                TagContainerUI tagContainerUI = eCTagContainerDTO.getTagContainerUI();
                if (tagContainerUI != null && tagContainerUI.getRightAlignment() && !z) {
                    FrameLayout frameLayout = new FrameLayout(getContext());
                    frameLayout.setTag("fillView");
                    addView(frameLayout, new LinearLayout.LayoutParams(-2, -2));
                    z = true;
                }
                addView(LIZJ(eCTagContainerDTO, tagListVO.getOverLengthStrategy()), LIZLLL(eCTagContainerDTO));
            }
        }
        setTagListLayoutParams(tagListVO.getTagListUI());
        String showEventName = tagListVO.getShowEventName();
        if (showEventName != null && !tagListVO.getHasReportShow()) {
            tagListVO.setHasReportShow(true);
            String str2 = this.i;
            PageFinder pageFinderVia = PageFinder.via((View) this);
            Map<String, String> map2 = this.j;
            Map<String, String> showEventParams = tagListVO.getShowEventParams();
            if (showEventParams == null) {
                showEventParams = MapsKt__MapsKt.emptyMap();
            }
            doEventAction(showEventName, str2, pageFinderVia, MapsKt__MapsKt.plus(map2, showEventParams));
        }
        ClickAction clickAction = tagListVO.getClickAction();
        Integer actionType = clickAction.getActionType();
        int type = ActionType.OPEN_SCHEMA.getType();
        if (actionType != null && actionType.intValue() == type && C337620D5h.LIZJ(clickAction.getJumpUrl())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS4S0400000_6(this, clickAction, function0, tagListVO, 0));
        } else {
            Integer actionType2 = clickAction.getActionType();
            int type2 = ActionType.TOAST.getType();
            if (actionType2 != null && actionType2.intValue() == type2 && C337620D5h.LIZJ(clickAction.getToastText())) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS7S0300000_6(this, clickAction, tagListVO, 0));
            }
        }
        this.l = true;
    }
}
