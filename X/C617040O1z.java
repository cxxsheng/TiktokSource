package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.event.IEventAction;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.window.base.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.window.base.product.WindowEventActionImplOpt;
import com.bytedance.android.ec.window.base.repository.vo.ECWindowTagContainerDTO;
import com.bytedance.android.ec.window.base.repository.vo.OverLengthStrategy;
import com.bytedance.android.ec.window.base.repository.vo.TagContainerUI;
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
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617040O1z extends LinearLayout implements IEventAction {
    public static final /* synthetic */ int r = 0;
    public final /* synthetic */ WindowEventActionImplOpt a;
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
    public C612570Ntc f1898m;
    public final Map<String, String> n;
    public ECWindowTagContainerDTO o;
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

    public final ECWindowTagContainerDTO getTagData() {
        return this.o;
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public Map<String, String> getBaseParams() {
        return this.a.LIZ();
    }

    private final Typeface getDouyinNumberABCTypeface() {
        return (Typeface) this.f.getValue();
    }

    public final void LIZIZ() {
        String tagType;
        Map<String, String> mapEmptyMap;
        String str = this.h;
        if (str != null) {
            String str2 = this.k;
            PageFinder pageFinderVia = PageFinder.via((View) this);
            Map<String, String> map = this.n;
            ECWindowTagContainerDTO eCWindowTagContainerDTO = this.o;
            if (eCWindowTagContainerDTO == null || (mapEmptyMap = eCWindowTagContainerDTO.getClickParams()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            doEventAction(str, str2, pageFinderVia, MapsKt__MapsKt.plus(map, mapEmptyMap));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ECWindowTagContainerDTO eCWindowTagContainerDTO2 = this.o;
        String str3 = "";
        if (eCWindowTagContainerDTO2 == null || (tagType = eCWindowTagContainerDTO2.getTagType()) == null) {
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

    public final void LIZJ() {
        String tagType;
        String str;
        Map<String, String> mapEmptyMap;
        if (!this.i && (str = this.g) != null) {
            this.i = true;
            String str2 = this.k;
            PageFinder pageFinderVia = PageFinder.via((View) this);
            Map<String, String> map = this.n;
            ECWindowTagContainerDTO eCWindowTagContainerDTO = this.o;
            if (eCWindowTagContainerDTO == null || (mapEmptyMap = eCWindowTagContainerDTO.getShowParams()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            doEventAction(str, str2, pageFinderVia, MapsKt__MapsKt.plus(map, mapEmptyMap));
        }
        if (!this.j && C0DU9.LIZIZ(this) > 0.5d) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ECWindowTagContainerDTO eCWindowTagContainerDTO2 = this.o;
            String str3 = "";
            if (eCWindowTagContainerDTO2 == null || (tagType = eCWindowTagContainerDTO2.getTagType()) == null) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.v.ECWindowTagView", "com_bytedance_android_ec_window_base_view_ECWindowTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C617040O1z(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new WindowEventActionImplOpt();
        setGravity(16);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.d = paint;
        this.e = new Path();
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(135));
        this.n = new LinkedHashMap();
        this.q = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setTagLayoutParams(com.bytedance.android.ec.window.base.repository.vo.TagContainerUI r19) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C617040O1z.setTagLayoutParams(com.bytedance.android.ec.window.base.repository.vo.TagContainerUI):void");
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
        ECWindowTagContainerDTO eCWindowTagContainerDTO = this.o;
        if (eCWindowTagContainerDTO != null && (tagContainerUI = eCWindowTagContainerDTO.getTagContainerUI()) != null && this.b && tagContainerUI.getHasBorder()) {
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
                    arrayList.add(Float.valueOf(DimensUtilKt.getDpFloat(Float.valueOf(((Number) it.next()).floatValue()))));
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0267  */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.0O1z, android.view.View, android.view.ViewGroup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12, types: [android.view.View, com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView, com.facebook.drawee.view.GenericDraweeView] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.ec.window.base.repository.vo.ECWindowTagContainerDTO r14, java.lang.String r15, X.C612570Ntc r16, int r17, boolean r18, kotlin.jvm.functions.Function0<java.lang.String> r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 1056
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C617040O1z.LIZ(com.bytedance.android.ec.window.base.repository.vo.ECWindowTagContainerDTO, java.lang.String, X.0Ntc, int, boolean, kotlin.jvm.functions.Function0, java.lang.String):void");
    }
}
