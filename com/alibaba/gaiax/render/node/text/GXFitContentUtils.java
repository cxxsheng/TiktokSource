package com.alibaba.gaiax.render.node.text;

import X.C14PH;
import X.C14PI;
import X.C14PJ;
import X.C20300214On;
import X.C2283341EIv;
import X.C2296541Eo5;
import X.C2296551Eo6;
import android.content.Context;
import android.view.View;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.api.GXIDataListener;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.model.GXTextData;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.render.node.GXStretchNode;
import com.alibaba.gaiax.render.node.GXTemplateNode;
import com.alibaba.gaiax.render.view.GXViewExtKt;
import com.alibaba.gaiax.render.view.basic.GXText;
import com.alibaba.gaiax.template.GXCss;
import com.alibaba.gaiax.template.GXFlexBox;
import com.alibaba.gaiax.template.GXStyle;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXFitContentUtils {
    public static final GXFitContentUtils INSTANCE = new GXFitContentUtils();

    public final C2296551Eo6<C14PH> fitContent(GXTemplateContext gxTemplateContext, GXNode gxNode, GXTemplateNode gxTemplateNode, GXStretchNode gxStretchNode, JSONObject templateData) throws JSONException {
        GXCss finalCss;
        C14PH c14ph;
        boolean z;
        float fLIZIZ;
        float fLIZIZ2;
        C14PH c14ph2;
        C14PH c14ph3;
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(gxTemplateNode, "gxTemplateNode");
        Intrinsics.checkNotNullParameter(gxStretchNode, "gxStretchNode");
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        Context context = gxTemplateContext.getContext();
        String nodeId = gxTemplateNode.getNodeId();
        C2296551Eo6<C14PH> c2296551Eo6 = null;
        if (gxTemplateNode.getDataBinding() != null && (finalCss = gxTemplateNode.getFinalCss()) != null) {
            GXFlexBox flexBox = finalCss.getFlexBox();
            GXStyle style = finalCss.getStyle();
            C2296541Eo5 layoutByBind = gxStretchNode.getLayoutByBind();
            if (layoutByBind == null) {
                layoutByBind = gxStretchNode.getLayoutByCreate();
            }
            if (layoutByBind != null) {
                GXText gXTextObtain = GXMeasureViewPool.INSTANCE.obtain(context);
                gXTextObtain.setTextStyle(finalCss);
                Object measureContent = getMeasureContent(gxTemplateContext, nodeId, gXTextObtain, finalCss, gxTemplateNode, templateData);
                if (measureContent == null) {
                    GXMeasureViewPool.INSTANCE.release(gXTextObtain);
                    return null;
                }
                gXTextObtain.setText(measureContent);
                Integer fontLines = style.getFontLines();
                float f = layoutByBind.LIZJ;
                float fLIZIZ3 = layoutByBind.LIZLLL;
                C2296551Eo6<C14PH> size = flexBox.getSize();
                if (size != null) {
                    c14ph = size.LIZIZ;
                } else {
                    c14ph = null;
                }
                if (gxStretchNode.getLayoutByBind() == null && (c14ph instanceof C20300214On) && fLIZIZ3 != c14ph.LIZIZ()) {
                    fLIZIZ3 = c14ph.LIZIZ();
                }
                boolean z2 = true;
                if (fontLines != null && fontLines.intValue() != 1) {
                    if (fontLines.intValue() == 0) {
                        GXViewExtKt.setFontLines(gXTextObtain, fontLines);
                        if (f == 0.0f) {
                            GXRegisterCenter.GXIExtensionCompatibility extensionCompatibility$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionCompatibility$GaiaX();
                            if (extensionCompatibility$GaiaX == null || !extensionCompatibility$GaiaX.isPreventFitContentThrowException()) {
                                throw new IllegalArgumentException("If lines = 0 or lines > 1, you must set text width");
                            }
                        } else if (f > 0) {
                            gXTextObtain.measure(View.MeasureSpec.makeMeasureSpec((int) f, Integer.MIN_VALUE), 0);
                            c2296551Eo6 = new C2296551Eo6<>(new C20300214On(f), new C20300214On(gXTextObtain.getMeasuredHeight()));
                        }
                    } else if (fontLines.intValue() > 1) {
                        GXViewExtKt.setFontLines(gXTextObtain, fontLines);
                        if (f == 0.0f) {
                            GXRegisterCenter.GXIExtensionCompatibility extensionCompatibility$GaiaX2 = GXRegisterCenter.Companion.getInstance().getExtensionCompatibility$GaiaX();
                            if (extensionCompatibility$GaiaX2 == null || !extensionCompatibility$GaiaX2.isPreventFitContentThrowException()) {
                                throw new IllegalArgumentException("If lines = 0 or lines > 1, you must set text width");
                            }
                        } else if (f > 0) {
                            gXTextObtain.measure(View.MeasureSpec.makeMeasureSpec((int) f, Integer.MIN_VALUE), 0);
                            c2296551Eo6 = new C2296551Eo6<>(new C20300214On(gXTextObtain.getMeasuredWidth()), new C20300214On(gXTextObtain.getMeasuredHeight()));
                        }
                    }
                } else {
                    gXTextObtain.setSingleLine(true);
                    gXTextObtain.measure(0, 0);
                    float measuredWidth = gXTextObtain.getMeasuredWidth();
                    float measuredHeight = gXTextObtain.getMeasuredHeight();
                    C2296551Eo6<C14PH> size2 = finalCss.getFlexBox().getSize();
                    if (size2 != null && size2.LIZ != null && !(finalCss.getFlexBox().getSize().LIZ instanceof C14PI) && !(finalCss.getFlexBox().getSize().LIZ instanceof C14PJ)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (finalCss.getFlexBox().getMinSize() == null || ((finalCss.getFlexBox().getMinSize().LIZ instanceof C14PI) && (finalCss.getFlexBox().getMinSize().LIZ instanceof C14PJ))) {
                        z2 = false;
                    }
                    if (z && z2) {
                        if (measuredWidth < f) {
                            measuredWidth = f;
                        }
                        f = 0.0f;
                    }
                    if (fLIZIZ3 == 0.0f) {
                        fLIZIZ3 = measuredHeight;
                    }
                    C2283341EIv<C14PH> padding = flexBox.getPadding();
                    if (padding != null && (c14ph3 = padding.LIZ) != null) {
                        fLIZIZ = c14ph3.LIZIZ();
                    } else {
                        fLIZIZ = 0.0f;
                    }
                    C2283341EIv<C14PH> padding2 = flexBox.getPadding();
                    if (padding2 != null && (c14ph2 = padding2.LIZIZ) != null) {
                        fLIZIZ2 = c14ph2.LIZIZ();
                    } else {
                        fLIZIZ2 = 0.0f;
                    }
                    c2296551Eo6 = (f == 0.0f || f == fLIZIZ + fLIZIZ2 || measuredWidth < f) ? new C2296551Eo6<>(new C20300214On(measuredWidth), new C20300214On(fLIZIZ3)) : new C2296551Eo6<>(new C20300214On(f), new C20300214On(fLIZIZ3));
                }
                GXMeasureViewPool.INSTANCE.release(gXTextObtain);
            }
        }
        return c2296551Eo6;
    }

    private final Object getMeasureContent(GXTemplateContext gXTemplateContext, String str, View view, GXCss gXCss, GXTemplateNode gXTemplateNode, JSONObject jSONObject) throws JSONException {
        Object objOpt;
        CharSequence highLightContent;
        JSONObject data = gXTemplateNode.getData(jSONObject);
        if (data != null) {
            objOpt = data.opt("value");
        } else {
            objOpt = null;
        }
        if ((objOpt instanceof String) && (highLightContent = GXHighLightUtil.INSTANCE.getHighLightContent(view, gXTemplateNode, jSONObject, (String) objOpt)) != null) {
            return highLightContent;
        }
        Object textData = getTextData(gXTemplateContext, str, view, gXCss, gXTemplateNode, jSONObject);
        if (textData != null) {
            if (textData instanceof CharSequence) {
                return textData;
            }
            return textData.toString();
        }
        if (objOpt == null) {
            return null;
        }
        return objOpt;
    }

    private final Object getTextData(GXTemplateContext gXTemplateContext, String str, View view, GXCss gXCss, GXTemplateNode gXTemplateNode, JSONObject jSONObject) throws JSONException {
        String strOptString;
        GXIDataListener dataListener;
        CharSequence charSequenceOnTextProcess;
        GXTemplateData templateData = gXTemplateContext.getTemplateData();
        if (templateData != null && templateData.getDataListener() != null) {
            JSONObject data = gXTemplateNode.getData(jSONObject);
            GXTextData gXTextData = new GXTextData();
            if (data == null || (strOptString = data.optString("value", null)) == null) {
                strOptString = null;
            }
            gXTextData.setText(strOptString);
            gXTextData.setView(view);
            gXTextData.setNodeId(str);
            gXTextData.setTemplateItem(gXTemplateContext.getTemplateItem());
            gXTextData.setNodeData(data);
            gXTextData.setIndex(Integer.valueOf(gXTemplateContext.getIndexPosition()));
            gXTextData.setExtendData(gXTemplateNode.getExtend(jSONObject));
            GXTemplateData templateData2 = gXTemplateContext.getTemplateData();
            if (templateData2 != null && (dataListener = templateData2.getDataListener()) != null && (charSequenceOnTextProcess = dataListener.onTextProcess(gXTextData)) != null) {
                return charSequenceOnTextProcess;
            }
        }
        return null;
    }
}
