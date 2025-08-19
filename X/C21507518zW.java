package X;

import Y.ACListenerS81S0100000_44;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18zW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21507518zW implements InterfaceC21506818zP {
    public final C21505818zF LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public C190P LJFF;

    @Override // X.InterfaceC21506818zP
    public final void LJJJJZ() {
        this.LIZLLL = true;
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LJIILIIL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC21506818zP
    public final long LJIILL() {
        return this.LJ;
    }

    @Override // X.InterfaceC21506818zP
    public final String getType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC21506818zP
    public final boolean isShow() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LIZ() {
        Intrinsics.checkNotNullParameter(this, "this");
        return false;
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LIZIZ() {
        Intrinsics.checkNotNullParameter(this, "this");
        return false;
    }

    @Override // X.InterfaceC21506818zP
    public final void LIZJ() {
        Intrinsics.checkNotNullParameter(this, "this");
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LJII() {
        Intrinsics.checkNotNullParameter(this, "this");
        return false;
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LJIIIIZZ() {
        Intrinsics.checkNotNullParameter(this, "this");
        return false;
    }

    @Override // X.InterfaceC21506818zP
    public final ComponentData LJIIIZ() {
        Intrinsics.checkNotNullParameter(this, "this");
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0YOn, X.190P] */
    @Override // X.InterfaceC21506818zP
    public final InterfaceC877700YOn LJIIJ() {
        ?? r0 = new InterfaceC877700YOn() { // from class: X.190P
            public View LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC877700YOn
            public final View realView() throws Throwable {
                ComponentData componentData;
                Object objCreateFailure;
                Object obj;
                String appIconUrl;
                Object objCreateFailure2;
                Object obj2;
                String appName;
                Object objCreateFailure3;
                Object obj3;
                List<String> tag;
                Object objCreateFailure4;
                Object obj4;
                String calcColor;
                View view = this.LIZ;
                if (view != null) {
                    return view;
                }
                C21507518zW c21507518zW = this.LIZIZ;
                C21505818zF c21505818zF = c21507518zW.LIZ;
                Context context = c21505818zF.LIZ;
                Unit unit = null;
                if (context == null || (componentData = (ComponentData) ((LinkedHashMap) c21505818zF.LJI).get(c21507518zW.LIZIZ)) == null) {
                    return null;
                }
                if (componentData.getDataModel() != null) {
                    Object dataModel = componentData.getDataModel();
                    if (!(dataModel instanceof TemplateData)) {
                        dataModel = null;
                    }
                    obj = (TemplateData) dataModel;
                } else {
                    try {
                        objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.190Q
                        }.getType());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.man1.com3.MannorConverseCardComponent$getComponentView$1", "realView", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    obj = (InterfaceC891803Tt) objCreateFailure;
                    componentData.setDataModel(obj);
                }
                TemplateData templateData = (TemplateData) obj;
                if (templateData == null) {
                    appIconUrl = null;
                } else {
                    appIconUrl = templateData.getAppIconUrl();
                }
                if (componentData.getDataModel() != null) {
                    Object dataModel2 = componentData.getDataModel();
                    if (!(dataModel2 instanceof TemplateData)) {
                        dataModel2 = null;
                    }
                    obj2 = (TemplateData) dataModel2;
                } else {
                    try {
                        objCreateFailure2 = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.190R
                        }.getType());
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.man1.com3.MannorConverseCardComponent$getComponentView$1", "realView", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = null;
                    }
                    obj2 = (InterfaceC891803Tt) objCreateFailure2;
                    componentData.setDataModel(obj2);
                }
                TemplateData templateData2 = (TemplateData) obj2;
                if (templateData2 == null) {
                    appName = null;
                } else {
                    appName = templateData2.getAppName();
                }
                if (componentData.getDataModel() != null) {
                    Object dataModel3 = componentData.getDataModel();
                    if (!(dataModel3 instanceof TemplateData)) {
                        dataModel3 = null;
                    }
                    obj3 = (TemplateData) dataModel3;
                } else {
                    try {
                        objCreateFailure3 = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.190S
                        }.getType());
                        Result.m1866constructorimpl(objCreateFailure3);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.man1.com3.MannorConverseCardComponent$getComponentView$1", "realView", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure3 = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure3);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure3)) {
                        objCreateFailure3 = null;
                    }
                    obj3 = (InterfaceC891803Tt) objCreateFailure3;
                    componentData.setDataModel(obj3);
                }
                TemplateData templateData3 = (TemplateData) obj3;
                if (templateData3 == null) {
                    tag = null;
                } else {
                    tag = templateData3.getTag();
                }
                if (componentData.getDataModel() != null) {
                    Object dataModel4 = componentData.getDataModel();
                    if (!(dataModel4 instanceof TemplateData)) {
                        dataModel4 = null;
                    }
                    obj4 = (TemplateData) dataModel4;
                } else {
                    try {
                        objCreateFailure4 = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.190T
                        }.getType());
                        Result.m1866constructorimpl(objCreateFailure4);
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.s.a.man1.com3.MannorConverseCardComponent$getComponentView$1", "realView", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure4 = ResultKt.createFailure(th4);
                        Result.m1866constructorimpl(objCreateFailure4);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure4)) {
                        objCreateFailure4 = null;
                    }
                    obj4 = (InterfaceC891803Tt) objCreateFailure4;
                    componentData.setDataModel(obj4);
                }
                TemplateData templateData4 = (TemplateData) obj4;
                if (templateData4 == null) {
                    calcColor = null;
                } else {
                    calcColor = templateData4.getCalcColor();
                }
                FrameLayout frameLayout = new FrameLayout(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-2, -2));
                int iIntValue = 0;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d23ad, frameLayout, false);
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.user_avatar);
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setBorder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060201), C04BY.LIZ(context, 0.5f));
                boolean z = true;
                roundingParams.setRoundAsCircle(true);
                GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilderNewInstance = GenericDraweeHierarchyBuilder.newInstance(context.getResources());
                genericDraweeHierarchyBuilderNewInstance.setRoundingParams(roundingParams);
                smartImageView.setHierarchy(genericDraweeHierarchyBuilderNewInstance.build());
                if (appIconUrl != null) {
                    smartImageView.display(new LightenImageRequestBuilder(appIconUrl).LIZ());
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1o2_res_0x7f0ab41f)).setText(appName);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.db);
                View tag1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zw0);
                View tag2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zw1);
                View tag3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zw2);
                Intrinsics.checkNotNullExpressionValue(tag1, "tag1");
                Intrinsics.checkNotNullExpressionValue(tag2, "tag2");
                Intrinsics.checkNotNullExpressionValue(tag3, "tag3");
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(tag1, tag2, tag3);
                Iterator it = listMutableListOf.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setVisibility(8);
                }
                if (tag != null) {
                    int i = 0;
                    for (Object obj5 : tag) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        String str = (String) obj5;
                        if (i < listMutableListOf.size()) {
                            ((View) listMutableListOf.get(i)).setVisibility(0);
                            ((TextView) listMutableListOf.get(i)).setText(str);
                        }
                        i = i2;
                    }
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xh6);
                this.LIZIZ.getClass();
                if (calcColor != null && calcColor.length() != 0) {
                    z = false;
                }
                if (!z) {
                    try {
                        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(calcColor));
                        if (numValueOf != null && numValueOf.intValue() != 0) {
                            int iIntValue2 = (numValueOf.intValue() & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) >> 16;
                            int iIntValue3 = (numValueOf.intValue() & 65280) >> 8;
                            int iIntValue4 = numValueOf.intValue() & 255;
                            double d = 20;
                            if (Math.sqrt(Math.pow(iIntValue2 - 255, 2.0d) + Math.pow(iIntValue3 - 255, 2.0d) + Math.pow(iIntValue4 - 255, 2.0d)) > d && Math.sqrt(Math.pow(iIntValue2, 2.0d) + Math.pow(iIntValue3, 2.0d) + Math.pow(iIntValue4, 2.0d)) > d) {
                                iIntValue = numValueOf.intValue();
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.man1.com3.MannorConverseCardComponent", "gcol", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                if (iIntValue == 0) {
                    iIntValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060209);
                }
                textView.setBackgroundColor(iIntValue);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060204));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS81S0100000_44(this.LIZIZ, 19));
                this.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                C21507518zW c21507518zW2 = this.LIZIZ;
                InterfaceC21506818zP interfaceC21506818zPLIZJ = c21507518zW2.LIZ.LIZJ(c21507518zW2.LIZIZ);
                if (interfaceC21506818zPLIZJ != null) {
                    C21507518zW c21507518zW3 = this.LIZIZ;
                    InterfaceC21504618z3 interfaceC21504618z3LJ = c21507518zW3.LIZ.LJ(c21507518zW3.LIZIZ);
                    if (interfaceC21504618z3LJ != null) {
                        interfaceC21504618z3LJ.LJIIIIZZ(interfaceC21506818zPLIZJ);
                    }
                }
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            @Override // X.InterfaceC877700YOn
            public final void sendEvent(String eventName, Object obj) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C21507518zW c21507518zW = this.LIZIZ;
                if (obj instanceof JSONObject) {
                    jSONObject = (JSONObject) obj;
                } else {
                    jSONObject = null;
                }
                c21507518zW.onHostEvent(eventName, jSONObject, this.LIZ);
            }
        };
        this.LJFF = r0;
        return r0;
    }

    @Override // X.InterfaceC21506818zP
    public final void LJIILLIIL() {
        Intrinsics.checkNotNullParameter(this, "this");
    }

    @Override // X.InterfaceC21506818zP
    public final LokiComponentData LJIIZILJ() {
        Intrinsics.checkNotNullParameter(this, "this");
        return null;
    }

    @Override // X.InterfaceC21506818zP
    public final void render() {
        Intrinsics.checkNotNullParameter(this, "this");
    }

    @Override // X.InterfaceC21506818zP
    public final void destroy() {
        if (this.LJFF == null) {
            return;
        }
        this.LJFF = null;
        InterfaceC21504618z3 interfaceC21504618z3LJ = this.LIZ.LJ(this.LIZIZ);
        if (interfaceC21504618z3LJ != null) {
            interfaceC21504618z3LJ.LIZ(this);
        }
    }

    @Override // X.InterfaceC21506818zP
    public final void LJFF(Function2<? super Boolean, ? super String, Unit> function2) {
        C21507718zY.LIZ(this, function2);
    }

    @Override // X.InterfaceC21506818zP
    public final void LJIIL(long j) {
        this.LJ = j;
    }

    @Override // X.InterfaceC21506818zP
    public final void LJIILJJIL(String str) {
        C21507718zY.LIZLLL(this, str);
    }

    @Override // X.InterfaceC21506818zP
    public final void setGlobalProps(Map<String, ? extends Object> map) {
        C21507718zY.LIZJ(this, map);
    }

    @Override // X.InterfaceC21506818zP
    public final void setShow(boolean z) {
        this.LIZJ = z;
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LIZLLL(String str) {
        return Intrinsics.areEqual(this.LIZIZ, str);
    }

    @Override // X.InterfaceC21506818zP
    public final void LJ(Function2<? super Boolean, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(this, "this");
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LJI(Integer num) {
        Intrinsics.checkNotNullParameter(this, "this");
        return false;
    }

    public C21507518zW(C21505818zF contextHolder, String type) {
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = contextHolder;
        this.LIZIZ = type;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = -1L;
    }

    public final void onHostEvent(String str, JSONObject jSONObject, View view) {
        TextView textView;
        String strOptString = null;
        if ((view instanceof ViewGroup) && view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xh6);
        } else {
            textView = null;
        }
        if (Intrinsics.areEqual(str, "mannor.onDownloadStatus") && textView != null) {
            if (jSONObject != null) {
                strOptString = jSONObject.optString("value");
            }
            textView.setText(strOptString);
        }
    }
}
