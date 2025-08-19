package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.18zj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21508818zj implements InterfaceC21506818zP, InterfaceC21509518zq {
    public final C21505818zF LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public C21508918zk LJFF;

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

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0YOn, X.18zk] */
    @Override // X.InterfaceC21506818zP
    public final InterfaceC877700YOn LJIIJ() {
        ?? r0 = new InterfaceC877700YOn() { // from class: X.18zk
            @Override // X.InterfaceC877700YOn
            public final View realView() {
                Object objCreateFailure;
                Object obj;
                String labelName;
                C04BW c04bwLJIIJJI;
                C21508818zj c21508818zj = this.LIZ;
                C21505818zF c21505818zF = c21508818zj.LIZ;
                Context context = c21505818zF.LIZ;
                if (context == null) {
                    return null;
                }
                ComponentData componentData = (ComponentData) ((LinkedHashMap) c21505818zF.LJI).get(c21508818zj.LIZIZ);
                if (componentData == null) {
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
                        objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.18zl
                        }.getType());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.man1.com3.adtag.MannorAdTagComponent$getComponentView$1", "realView", "java/lang/Throwable", ProfileManager.VERSION);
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
                    labelName = null;
                } else {
                    labelName = templateData.getLabelName();
                }
                if (labelName == null || (c04bwLJIIJJI = this.LIZ.LJIIJJI()) == null) {
                    return null;
                }
                C21508818zj c21508818zj2 = this.LIZ;
                InterfaceC21506818zP interfaceC21506818zPLIZJ = c21508818zj2.LIZ.LIZJ(c21508818zj2.LIZIZ);
                if (interfaceC21506818zPLIZJ != null) {
                    C21508818zj c21508818zj3 = this.LIZ;
                    InterfaceC21504618z3 interfaceC21504618z3LJ = c21508818zj3.LIZ.LJ(c21508818zj3.LIZIZ);
                    if (interfaceC21504618z3LJ != null) {
                        interfaceC21504618z3LJ.LJIIIIZZ(interfaceC21506818zPLIZJ);
                    }
                }
                TextView textView = new TextView(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Intrinsics.stringPlus(labelName, " "));
                spannableStringBuilder.setSpan(c04bwLJIIJJI, 0, labelName.length(), 17);
                textView.setText(spannableStringBuilder);
                return textView;
            }

            @Override // X.InterfaceC877700YOn
            public final void sendEvent(String eventName, Object obj) {
                Intrinsics.checkNotNullParameter(this, "this");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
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

    @Override // X.InterfaceC21509518zq
    public final C04BW LJIIJJI() {
        Object objCreateFailure;
        Object obj;
        String bgColor;
        Object objCreateFailure2;
        Object obj2;
        String labelName;
        Object objCreateFailure3;
        Object obj3;
        String colorText;
        Object objCreateFailure4;
        Object obj4;
        Integer numValueOf;
        float fLIZLLL;
        C21505818zF c21505818zF = this.LIZ;
        Context context = c21505818zF.LIZ;
        if (context == null) {
            return null;
        }
        ComponentData componentData = (ComponentData) ((LinkedHashMap) c21505818zF.LJI).get(this.LIZIZ);
        if (componentData == null) {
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
                objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.18zm
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.com3.adtag.MannorAdTagComponent", "getTagSpan", "java/lang/Throwable", ProfileManager.VERSION);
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
        if (templateData == null || (bgColor = templateData.getBgColor()) == null) {
            return null;
        }
        if (componentData.getDataModel() != null) {
            Object dataModel2 = componentData.getDataModel();
            if (!(dataModel2 instanceof TemplateData)) {
                dataModel2 = null;
            }
            obj2 = (TemplateData) dataModel2;
        } else {
            try {
                objCreateFailure2 = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.18zn
                }.getType());
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.man1.com3.adtag.MannorAdTagComponent", "getTagSpan", "java/lang/Throwable", ProfileManager.VERSION);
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
        if (templateData2 == null || (labelName = templateData2.getLabelName()) == null) {
            return null;
        }
        if (componentData.getDataModel() != null) {
            Object dataModel3 = componentData.getDataModel();
            if (!(dataModel3 instanceof TemplateData)) {
                dataModel3 = null;
            }
            obj3 = (TemplateData) dataModel3;
        } else {
            try {
                objCreateFailure3 = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.18zo
                }.getType());
                Result.m1866constructorimpl(objCreateFailure3);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.man1.com3.adtag.MannorAdTagComponent", "getTagSpan", "java/lang/Throwable", ProfileManager.VERSION);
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
        if (templateData3 == null || (colorText = templateData3.getColorText()) == null) {
            return null;
        }
        if (componentData.getDataModel() != null) {
            Object dataModel4 = componentData.getDataModel();
            if (!(dataModel4 instanceof TemplateData)) {
                dataModel4 = null;
            }
            obj4 = (TemplateData) dataModel4;
        } else {
            try {
                objCreateFailure4 = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.18zp
                }.getType());
                Result.m1866constructorimpl(objCreateFailure4);
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.a.man1.com3.adtag.MannorAdTagComponent", "getTagSpan", "java/lang/Throwable", ProfileManager.VERSION);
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
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(templateData4.getFontScaleType());
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            fLIZLLL = this.LIZ.LIZLLL();
        } else {
            fLIZLLL = 1.0f;
        }
        C04BW c04bw = new C04BW(context, bgColor, labelName, colorText, fLIZLLL);
        if (!TextUtils.isEmpty(colorText) && StringsKt__StringsJVMKt.endsWith$default(colorText, "00000000", false, 2, null)) {
            c04bw.l = true;
        }
        return c04bw;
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

    public C21508818zj(C21505818zF contextHolder, String type) {
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = contextHolder;
        this.LIZIZ = type;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = -1L;
    }
}
