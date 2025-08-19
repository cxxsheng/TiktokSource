package com.bytedance.android.ecom.arch.slice.render.elements.input;

import X.C0DZ4;
import X.C0XNL;
import X.C1870860yfx;
import X.C1885230z38;
import X.C1885240z39;
import X.C1885800z43;
import X.C1885830z46;
import X.C1885880z4B;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.IActionKt;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.SlcBasicTypesKt;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.input.SlcInputElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcTextUtilKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class SlcInputElementViewManager extends BaseSlcViewManager<C1885240z39> {
    public static final C1885830z46 q5 = new C1885830z46();
    public boolean H4;
    public boolean I4;
    public CharSequence J4;
    public boolean K4;
    public int L4;
    public IAction M4;
    public IAction N4;
    public IAction O4;
    public IAction P4;
    public IAction Q4;
    public String R4;
    public Object S4;
    public Object T4;
    public Object U4;
    public String V4;
    public Integer W4;
    public Set<Character> X4;
    public boolean Y4;
    public Object Z4;
    public Object a5;
    public Object b5;
    public boolean c5;
    public Object d5;
    public Object e5;
    public Object f5;
    public Object g5;
    public Object h5;
    public Object i5;
    public Object j5;
    public Object k5;
    public Object l5;
    public Object m5;
    public Object n5;
    public Object o5;
    public boolean p5;

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final String LJI() {
        return "android.widget.EditText";
    }

    public final boolean LJIILLIIL() {
        EditText textInput = getView().getTextInput();
        if (textInput.getVisibility() == 0 && textInput.isFocusable() && textInput.isEnabled()) {
            if (getView().getBottom() > getView().getTop() && getView().getRight() > getView().getLeft()) {
                return true;
            }
            if (getView().isLaidOut() && !getView().isLayoutRequested()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIJ() {
        boolean z;
        if (this.p5) {
            EditText textInput = getView().getTextInput();
            String strLJIILL = C0DZ4.LJIILL(this.m5);
            int iLJFF = C0DZ4.LJFF(this.k5, 400);
            if (getTemplateContext().getRenderContext().getEnableInputLynxTypeface()) {
                C1885880z4B c1885880z4B = new C1885880z4B(this.R4);
                c1885880z4B.setSpan(SlcTextUtilKt.LIZIZ(iLJFF, C0DZ4.LJIILL(this.l5), strLJIILL), 0, this.R4.length(), 18);
                textInput.setText(c1885880z4B);
            } else {
                textInput.setText(this.R4);
                int iLIZJ = SlcTextUtilKt.LIZJ(SlcBasicTypesKt.isFontBold(Integer.valueOf(iLJFF)), Intrinsics.areEqual(C0DZ4.LJIILL(this.l5), "italic"));
                Typeface typefaceLIZLLL = SlcTextUtilKt.LIZLLL(null, iLJFF, iLIZJ, strLJIILL);
                textInput.setTypeface(typefaceLIZLLL);
                TextPaint paint = textInput.getPaint();
                if (strLJIILL != null && !StringsKt__StringsKt.isBlank(strLJIILL)) {
                    z = false;
                } else {
                    z = true;
                }
                SlcTextUtilKt.LIZ(paint, z, iLIZJ);
                if (typefaceLIZLLL == null) {
                    SlcLogUtil slcLogUtil = SlcLogUtil.INSTANCE;
                    AFLambdaS359S0000000_7 aFLambdaS359S0000000_7 = AFLambdaS359S0000000_7.get$arr$(38);
                    slcLogUtil.getClass();
                    ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
                    if (config != null) {
                        config.log(4, aFLambdaS359S0000000_7);
                    }
                }
            }
            this.p5 = false;
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterBindSelf(Map<String, ? extends Object> map) {
        super.onAfterBindSelf(map);
        LJIJ();
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterInitView(SlcElement slcElement) {
        super.onAfterInitView(slcElement);
        LJIJ();
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final View onCreateView(Context context) {
        return new C1885240z39(context);
    }

    /* renamed from: com.bytedance.android.ecom.arch.slice.render.elements.input.SlcInputElementViewManager$onUpdateAction$1, reason: invalid class name */
    public static final class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ IAction b;

        public AnonymousClass1(IAction iAction) {
            this.b = iAction;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view);
            } else {
                OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                LIZ(this, view);
            }
        }

        public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
            Object text;
            String simpleName;
            anonymousClass1.getClass();
            HashMap map = new HashMap();
            SlcInputElementViewManager slcInputElementViewManager = SlcInputElementViewManager.this;
            if (!slcInputElementViewManager.I4) {
                text = slcInputElementViewManager.getView().getTextInput().getText();
            } else {
                text = slcInputElementViewManager.J4;
            }
            map.put("input_value", text.toString());
            SlcInputElementViewManager slcInputElementViewManager2 = SlcInputElementViewManager.this;
            SlcViewExtensionsKt.LJ(slcInputElementViewManager2, anonymousClass1.b, view, slcInputElementViewManager2, new ALambdaS868S0100000_37(anonymousClass1, 11), new ALambdaS832S0100000_1(map, 6));
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(anonymousClass1.toString());
                    sb.append(',');
                    if (view == null) {
                        simpleName = null;
                    } else {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.inp.SlcInputElementViewManager$onUpdateAction$1", "com_bytedance_android_ecom_arch_slice_render_elements_input_SlcInputElementViewManager$onUpdateAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public SlcInputElementViewManager(SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext);
        this.I4 = true;
        this.J4 = "";
        this.L4 = -1;
        this.R4 = "";
        this.f5 = "none";
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C1885230z38 LIZIZ(MotionEvent motionEvent) {
        if (getView().dispatchHoverEvent(motionEvent)) {
            return new C1885230z38(this, true);
        }
        return null;
    }

    public final CharacterStyle LJIIZILJ(String str) {
        Integer numLJII;
        Integer numLJII2;
        int iHashCode = str.hashCode();
        if (iHashCode != -827649017) {
            if (iHashCode != -691434242) {
                if (iHashCode == 98073629 && str.equals("placeholder_text_color")) {
                    Object obj = this.b5;
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    Integer numLJI = C0DZ4.LJI((String) obj);
                    if (numLJI != null) {
                        return new ForegroundColorSpan(numLJI.intValue());
                    }
                }
            } else if (str.equals("placeholder_text_weight") && (numLJII2 = C0DZ4.LJII(this.a5)) != null) {
                return SlcTextUtilKt.LIZIZ(numLJII2.intValue(), LiveAudienceAvatarConfig.DEFAULT, null);
            }
        } else if (str.equals("placeholder_text_size") && (numLJII = C0DZ4.LJII(this.Z4)) != null) {
            return new AbsoluteSizeSpan(Math.round(SlcDimensExtensionsKt.slcSpFloat(Integer.valueOf(numLJII.intValue()), getTemplateContext().getTemplateDisplayMetrics())));
        }
        return null;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateAction(Map<String, ? extends Object> map) {
        super.onUpdateAction(map);
        this.O4 = IActionKt.asSlcAction(map.get("on_focus"));
        this.N4 = IActionKt.asSlcAction(map.get("on_will_change"));
        this.M4 = IActionKt.asSlcAction(map.get("on_change"));
        this.P4 = IActionKt.asSlcAction(map.get("on_blur"));
        IAction iAction = this.Q4;
        this.Q4 = IActionKt.asSlcAction(map.get("on_suffix"));
        if (!Intrinsics.areEqual(iAction, r0)) {
            IAction iAction2 = this.Q4;
            if (iAction2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView().getSuffixIcon(), new AnonymousClass1(iAction2));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView().getSuffixIcon(), null);
                getView().getSuffixIcon().setClickable(false);
            }
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void setFocusState$slice_render_release(boolean z) {
        if (z) {
            if (!LJIILLIIL()) {
                this.H4 = true;
                return;
            } else {
                TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0z45
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SlcInputElementViewManager slcInputElementViewManager = this.a;
                        if (!slcInputElementViewManager.Y4) {
                            return;
                        }
                        EditText textInput = slcInputElementViewManager.getView().getTextInput();
                        textInput.setSelection(textInput.getText().length());
                        textInput.requestFocus();
                        SlcInputElementViewManager slcInputElementViewManager2 = this.a;
                        slcInputElementViewManager2.getClass();
                        try {
                            Object systemService = slcInputElementViewManager2.getContext().getSystemService("input_method");
                            if (!(systemService instanceof InputMethodManager)) {
                                systemService = null;
                            }
                            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                            if (inputMethodManager != null) {
                                inputMethodManager.showSoftInput(slcInputElementViewManager2.getView().getTextInput(), 0);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.ele.inp.SlcInputElementViewManager", "ssofinp", "java/lang/Throwable", ProfileManager.VERSION);
                            SlcDebug.ensureNotReachHere(th, "slc input element soft keyboard show error");
                        }
                    }
                });
                return;
            }
        }
        getView().getTextInput().clearFocus();
        try {
            Object systemService = getContext().getSystemService("input_method");
            if (!(systemService instanceof InputMethodManager)) {
                systemService = null;
            }
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (inputMethodManager != null && inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(getView().getTextInput().getWindowToken(), 0);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.ele.inp.SlcInputElementViewManager", "hisofinp", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.ensureNotReachHere(th, "slc input element soft keyboard close error");
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterCreateView(View view) {
        final C1885240z39 c1885240z39 = (C1885240z39) view;
        super.onAfterCreateView(c1885240z39);
        EditText textInput = c1885240z39.getTextInput();
        textInput.setText("");
        Float fValueOf = Float.valueOf(14.0f);
        textInput.setTextSize(0, SlcDimensExtensionsKt.slcSpFloat(fValueOf, getTemplateContext().getTemplateDisplayMetrics()));
        textInput.setTextColor(-15329245);
        textInput.setFocusableInTouchMode(true);
        textInput.setSingleLine(true);
        textInput.setFocusable(true);
        textInput.setImeOptions(6);
        textInput.setBackground(null);
        textInput.setGravity(16);
        textInput.setIncludeFontPadding(false);
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && i <= 27) {
            textInput.setLayerType(1, null);
            textInput.setImportantForAutofill(2);
        }
        boolean enableInputFormat = getTemplateContext().getRenderContext().getEnableInputFormat();
        this.I4 = enableInputFormat;
        if (!enableInputFormat) {
            textInput.setInputType(1);
        } else {
            textInput.setRawInputType(1);
            textInput.setFilters(new C1885800z43[]{new InputFilter() { // from class: X.0z43
                /* JADX WARN: Removed duplicated region for block: B:91:0x01d3  */
                @Override // android.text.InputFilter
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.CharSequence filter(java.lang.CharSequence r22, int r23, int r24, android.text.Spanned r25, int r26, int r27) {
                    /*
                        Method dump skipped, instructions count: 552
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1885800z43.filter(java.lang.CharSequence, int, int, android.text.Spanned, int, int):java.lang.CharSequence");
                }
            }});
        }
        int iSlcDp = SlcDimensExtensionsKt.slcDp(Float.valueOf(3.0f), getTemplateContext().getTemplateDisplayMetrics());
        int iSlcDp2 = SlcDimensExtensionsKt.slcDp(fValueOf, getTemplateContext().getTemplateDisplayMetrics());
        c1885240z39.d = iSlcDp;
        c1885240z39.e = iSlcDp;
        c1885240z39.b = iSlcDp2;
        c1885240z39.c = iSlcDp2;
        EditText textInput2 = c1885240z39.getTextInput();
        if (c1885240z39.isAttachedToWindow()) {
            getTemplateContext().getRenderContext().checkInitKeyboardMonitor$slice_render_release();
        } else {
            c1885240z39.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0z47
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                    this.a.getTemplateContext().getRenderContext().checkInitKeyboardMonitor$slice_render_release();
                }
            });
        }
        textInput2.addTextChangedListener(new TextWatcher() { // from class: X.0z44
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Editable editable2 = editable;
                if (editable2 != null) {
                    SlcInputElementViewManager slcInputElementViewManager = this.a;
                    if (slcInputElementViewManager.K4) {
                        return;
                    }
                    String str = slcInputElementViewManager.V4;
                    if (slcInputElementViewManager.I4 && str != null && !StringsKt__StringsKt.isBlank(str)) {
                        C1885830z46 c1885830z46 = SlcInputElementViewManager.q5;
                        SlcInputElementViewManager slcInputElementViewManager2 = this.a;
                        CharSequence charSequence = slcInputElementViewManager2.J4;
                        Integer num = slcInputElementViewManager2.W4;
                        c1885830z46.getClass();
                        CharSequence charSequenceLIZ = C1885830z46.LIZ(str, charSequence, num);
                        if (!Intrinsics.areEqual(charSequenceLIZ, editable2.toString())) {
                            this.a.K4 = true;
                            String str2 = (String) charSequenceLIZ;
                            editable2.replace(0, editable2.length(), str2, 0, str2.length());
                        }
                        int selectionEnd = Selection.getSelectionEnd(editable2);
                        int i2 = this.a.L4;
                        if (selectionEnd != i2 && i2 != -1) {
                            Selection.setSelection(editable2, i2);
                            this.a.L4 = -1;
                        }
                    }
                    SlcInputElementViewManager slcInputElementViewManager3 = this.a;
                    CharSequence charSequence2 = editable2;
                    if (slcInputElementViewManager3.I4) {
                        charSequence2 = slcInputElementViewManager3.J4;
                    }
                    String string = charSequence2.toString();
                    SlcInputElementViewManager slcInputElementViewManager4 = this.a;
                    if (!Intrinsics.areEqual(slcInputElementViewManager4.R4, string)) {
                        slcInputElementViewManager4.R4 = string;
                    }
                    SlcInputElementViewManager slcInputElementViewManager5 = this.a;
                    slcInputElementViewManager5.K4 = false;
                    IAction iAction = slcInputElementViewManager5.M4;
                    if (iAction != null) {
                        HashMap map = new HashMap();
                        map.put("input_value", string);
                        SlcInputElementViewManager slcInputElementViewManager6 = this.a;
                        slcInputElementViewManager6.getTemplateContext().dispatchAction(iAction, c1885240z39, slcInputElementViewManager6.getDataCtx(), map);
                    }
                }
            }
        });
        textInput2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0z42
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                Object text;
                SlcInputElementViewManager slcInputElementViewManager = this.a;
                slcInputElementViewManager.Y4 = z;
                if (z) {
                    slcInputElementViewManager.getTemplateContext().getRenderContext().setCurFocusedElement$slice_render_release(this.a);
                    SlcInputElementViewManager slcInputElementViewManager2 = this.a;
                    IAction iAction = slcInputElementViewManager2.O4;
                    if (iAction != null) {
                        slcInputElementViewManager2.getTemplateContext().dispatchAction(iAction, c1885240z39, slcInputElementViewManager2.getDataCtx(), null);
                        return;
                    }
                    return;
                }
                slcInputElementViewManager.getTemplateContext().getRenderContext().setCurFocusedElement$slice_render_release(null);
                IAction iAction2 = this.a.P4;
                if (iAction2 != null) {
                    HashMap map = new HashMap();
                    SlcInputElementViewManager slcInputElementViewManager3 = this.a;
                    if (!slcInputElementViewManager3.I4) {
                        text = c1885240z39.getTextInput().getText();
                    } else {
                        text = slcInputElementViewManager3.J4;
                    }
                    map.put("input_value", text.toString());
                    if (this.a.c5) {
                        map.put("slc_triggered_by", "click_confirm");
                    } else {
                        map.put("slc_triggered_by", "other");
                    }
                    SlcInputElementViewManager slcInputElementViewManager4 = this.a;
                    slcInputElementViewManager4.getTemplateContext().dispatchAction(iAction2, c1885240z39, slcInputElementViewManager4.getDataCtx(), map);
                }
                this.a.c5 = false;
            }
        });
        textInput2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0z48
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                if (i2 != 6 && i2 != 3 && i2 != 4 && i2 != 2) {
                    return false;
                }
                SlcInputElementViewManager slcInputElementViewManager = this.a;
                slcInputElementViewManager.c5 = true;
                slcInputElementViewManager.setFocusState$slice_render_release(false);
                return true;
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateStyle(Map<String, ? extends Object> map) {
        int iIntValue;
        GradientDrawable gradientDrawable;
        super.onUpdateStyle(map);
        EditText textInput = getView().getTextInput();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            switch (key.hashCode()) {
                case -2117277325:
                    if (!key.equals("text_align") || !(!Intrinsics.areEqual(this.n5, value))) {
                        break;
                    } else {
                        this.n5 = value;
                        C1885240z39 view = getView();
                        if (!(value instanceof String)) {
                            value = null;
                        }
                        view.setTextAlign((String) value);
                        break;
                    }
                case -1539906063:
                    if (!key.equals("font_size") || !(!Intrinsics.areEqual(this.j5, value))) {
                        break;
                    } else {
                        this.j5 = value;
                        float f = 14.0f;
                        float fLIZJ = C0DZ4.LIZJ(14.0f, value);
                        if (fLIZJ > 0) {
                            f = fLIZJ;
                        }
                        textInput.setTextSize(0, SlcDimensExtensionsKt.slcSpFloat(Float.valueOf(f), getTemplateContext().getTemplateDisplayMetrics()));
                        break;
                    }
                    break;
                case -1432924870:
                    if (!key.equals("cursor_color") || !(!Intrinsics.areEqual(this.o5, value))) {
                        break;
                    } else {
                        this.o5 = value;
                        C1885240z39 view2 = getView();
                        SlcDisplayMetrics templateDisplayMetrics = getTemplateContext().getTemplateDisplayMetrics();
                        if (!(value instanceof String)) {
                            value = null;
                        }
                        String str = (String) value;
                        if (Build.VERSION.SDK_INT >= 29) {
                            Drawable textCursorDrawable = view2.a.getTextCursorDrawable();
                            if (textCursorDrawable != null && (textCursorDrawable instanceof GradientDrawable)) {
                                gradientDrawable = (GradientDrawable) textCursorDrawable;
                            } else {
                                gradientDrawable = new GradientDrawable();
                            }
                            Integer numLJI = C0DZ4.LJI(str);
                            if (numLJI != null) {
                                gradientDrawable.setColor(numLJI.intValue());
                                gradientDrawable.setCornerRadius(SlcDimensExtensionsKt.slcDpFloat(1, templateDisplayMetrics));
                                gradientDrawable.setSize(SlcDimensExtensionsKt.slcDp((Number) 2, templateDisplayMetrics), -1);
                                view2.a.setTextCursorDrawable(gradientDrawable);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            view2.getClass();
                            break;
                        }
                    }
                    break;
                case -507058317:
                    if (!key.equals("font_color") || !(!Intrinsics.areEqual(this.i5, value))) {
                        break;
                    } else {
                        this.i5 = value;
                        if (!(value instanceof String)) {
                            value = null;
                        }
                        Integer numLJI2 = C0DZ4.LJI((String) value);
                        if (numLJI2 != null) {
                            iIntValue = numLJI2.intValue();
                        } else {
                            iIntValue = -15329245;
                        }
                        textInput.setTextColor(iIntValue);
                        break;
                    }
                    break;
                case -492120639:
                    if (!key.equals("font_style") || !(!Intrinsics.areEqual(this.l5, value))) {
                        break;
                    } else {
                        this.l5 = value;
                        this.p5 = true;
                        break;
                    }
                case 1534043476:
                    if (!key.equals("font_family") || !(!Intrinsics.areEqual(this.m5, value))) {
                        break;
                    } else {
                        this.m5 = value;
                        this.p5 = true;
                        break;
                    }
                case 2024311912:
                    if (!key.equals("font_weight") || !(!Intrinsics.areEqual(this.k5, value))) {
                        break;
                    } else {
                        this.k5 = value;
                        this.p5 = true;
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> map) {
        int iSlcDp;
        Float fLJ;
        Float fLJ2;
        int size;
        int iSlcDp2;
        int iSlcDp3;
        float fFloatValue;
        Object orNull;
        Float fLJ3;
        float fFloatValue2;
        float fFloatValue3;
        Object orNull2;
        Float fLJ4;
        Object orNull3;
        Float fLJ5;
        EditText textInput = getView().getTextInput();
        Iterator<Map.Entry<String, ? extends Object>> it = map.entrySet().iterator();
        boolean z = false;
        boolean z2 = false;
        while (true) {
            int i = 1;
            Object obj = null;
            if (it.hasNext()) {
                Map.Entry<String, ? extends Object> next = it.next();
                String key = next.getKey();
                Object value = next.getValue();
                switch (key.hashCode()) {
                    case -1278082919:
                        if (!key.equals("suffix_icon_size")) {
                            continue;
                        } else if (!Intrinsics.areEqual(this.g5, value)) {
                            this.g5 = value;
                            if (value instanceof List) {
                                obj = value;
                            }
                            List list = (List) obj;
                            if (list != null) {
                                size = list.size();
                            } else {
                                size = 0;
                            }
                            if (size > 1) {
                                if (list != null && (orNull3 = CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (fLJ5 = C0DZ4.LJ(orNull3)) != null) {
                                    fFloatValue2 = fLJ5.floatValue();
                                } else {
                                    fFloatValue2 = 14.0f;
                                }
                                iSlcDp2 = SlcDimensExtensionsKt.slcDp(Float.valueOf(fFloatValue2), getTemplateContext().getTemplateDisplayMetrics());
                                if (list != null && (orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1)) != null && (fLJ4 = C0DZ4.LJ(orNull2)) != null) {
                                    fFloatValue3 = fLJ4.floatValue();
                                } else {
                                    fFloatValue3 = 14.0f;
                                }
                                iSlcDp3 = SlcDimensExtensionsKt.slcDp(Float.valueOf(fFloatValue3), getTemplateContext().getTemplateDisplayMetrics());
                            } else if (size > 0) {
                                if (list != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (fLJ3 = C0DZ4.LJ(orNull)) != null) {
                                    fFloatValue = fLJ3.floatValue();
                                } else {
                                    fFloatValue = 14.0f;
                                }
                                iSlcDp2 = SlcDimensExtensionsKt.slcDp(Float.valueOf(fFloatValue), getTemplateContext().getTemplateDisplayMetrics());
                                iSlcDp3 = iSlcDp2;
                            } else {
                                iSlcDp2 = SlcDimensExtensionsKt.slcDp(Float.valueOf(14.0f), getTemplateContext().getTemplateDisplayMetrics());
                                iSlcDp3 = SlcDimensExtensionsKt.slcDp(Float.valueOf(14.0f), getTemplateContext().getTemplateDisplayMetrics());
                            }
                            int iSlcDp4 = SlcDimensExtensionsKt.slcDp(Float.valueOf(14.0f), getTemplateContext().getTemplateDisplayMetrics());
                            if (iSlcDp2 <= 0) {
                                iSlcDp2 = iSlcDp4;
                            }
                            if (iSlcDp3 <= 0) {
                                iSlcDp3 = iSlcDp4;
                            }
                            C1885240z39 view = getView();
                            view.b = iSlcDp2;
                            view.c = iSlcDp3;
                        }
                        break;
                    case -1268779017:
                        if (!key.equals("format")) {
                            continue;
                        } else if (!Intrinsics.areEqual(this.V4, value)) {
                            this.V4 = C0DZ4.LJIILL(value);
                            if (this.I4) {
                                z = true;
                            }
                        }
                    case -916844246:
                        if (!key.equals("suffix_icon_display")) {
                            continue;
                        } else if (!Intrinsics.areEqual(this.f5, value)) {
                            this.f5 = value;
                            getView().setSuffixDisplay(C0DZ4.LJIILL(value));
                        }
                    case -827649017:
                        if (key.equals("placeholder_text_size") && (!Intrinsics.areEqual(this.Z4, value))) {
                            this.Z4 = value;
                            break;
                        }
                        break;
                    case -691434242:
                        if (key.equals("placeholder_text_weight") && (!Intrinsics.areEqual(this.a5, value))) {
                            this.a5 = value;
                            break;
                        }
                        break;
                    case -56434618:
                        if (!key.equals("suffix_icon_margin")) {
                            continue;
                        } else if (!Intrinsics.areEqual(this.h5, value)) {
                            this.h5 = value;
                            if (!(value instanceof List)) {
                                value = null;
                            }
                            List list2 = (List) value;
                            int iSlcDp5 = SlcDimensExtensionsKt.slcDp(Float.valueOf(3.0f), getTemplateContext().getTemplateDisplayMetrics());
                            if (list2 != null && !list2.isEmpty()) {
                                Object objLIZJ = C1870860yfx.LIZJ(list2);
                                if (objLIZJ != null && (fLJ2 = C0DZ4.LJ(objLIZJ)) != null && fLJ2.floatValue() >= 0) {
                                    iSlcDp = SlcDimensExtensionsKt.slcDp(fLJ2, getTemplateContext().getTemplateDisplayMetrics());
                                } else {
                                    iSlcDp = iSlcDp5;
                                }
                                Object objLIZIZ = C1870860yfx.LIZIZ(list2);
                                if (objLIZIZ != null && (fLJ = C0DZ4.LJ(objLIZIZ)) != null && fLJ.floatValue() >= 0) {
                                    iSlcDp5 = SlcDimensExtensionsKt.slcDp(fLJ, getTemplateContext().getTemplateDisplayMetrics());
                                }
                                C1885240z39 view2 = getView();
                                view2.d = iSlcDp5;
                                view2.e = iSlcDp;
                            } else {
                                C1885240z39 view3 = getView();
                                view3.d = iSlcDp5;
                                view3.e = iSlcDp5;
                            }
                        }
                        break;
                    case 3556653:
                        if (key.equals("text")) {
                            String strLJIILL = C0DZ4.LJIILL(value);
                            if (strLJIILL == null) {
                                strLJIILL = "";
                            }
                            if (!Intrinsics.areEqual(this.R4, strLJIILL)) {
                                this.R4 = strLJIILL;
                                this.p5 = true;
                            }
                        } else {
                            continue;
                        }
                    case 97604824:
                        if (key.equals("focus")) {
                            boolean zLIZ = C0DZ4.LIZ(value);
                            if (this.Y4 != zLIZ) {
                                this.Y4 = zLIZ;
                                setFocusState$slice_render_release(zLIZ);
                            }
                        } else {
                            continue;
                        }
                    case 98073629:
                        if (key.equals("placeholder_text_color") && (!Intrinsics.areEqual(this.b5, value))) {
                            this.b5 = value;
                            break;
                        }
                        break;
                    case 512961100:
                        if (!key.equals("suffix_icon_src")) {
                            continue;
                        } else if (!Intrinsics.areEqual(this.e5, value)) {
                            this.e5 = value;
                            getView().setSuffixIconSrc(C0DZ4.LJIILL(value));
                        }
                    case 598246771:
                        if (key.equals("placeholder") && (!Intrinsics.areEqual(this.S4, value))) {
                            this.S4 = value;
                            break;
                        }
                        break;
                    case 1111390753:
                        if (!key.equals("max_length")) {
                            continue;
                        } else if (!Intrinsics.areEqual(this.T4, value)) {
                            this.T4 = value;
                            if (!this.I4) {
                                getView().setSlcMaxLength(C0DZ4.LJII(value));
                            }
                        }
                    case 1386692239:
                        if (!key.equals("input_type")) {
                            continue;
                        } else if (!Intrinsics.areEqual(this.U4, value)) {
                            this.U4 = value;
                            if (!this.I4) {
                                if (value instanceof String) {
                                    obj = value;
                                }
                                String str = (String) obj;
                                if (str != null && str.hashCode() == -1034364087 && str.equals("number")) {
                                    i = MessageConstant.MessageType.MESSAGE_APP;
                                }
                                textInput.setInputType(i);
                            } else {
                                if (value instanceof String) {
                                    obj = value;
                                }
                                String str2 = (String) obj;
                                if (str2 != null && str2.hashCode() == -1034364087 && str2.equals("number")) {
                                    i = MessageConstant.MessageType.MESSAGE_APP;
                                }
                                textInput.setRawInputType(i);
                            }
                        }
                        break;
                    case 2097322329:
                        if (!key.equals("confirm_type")) {
                            continue;
                        } else if (!Intrinsics.areEqual(this.d5, value)) {
                            this.d5 = value;
                            getView().setSlcConfirmType(C0DZ4.LJIILL(value));
                        }
                }
                z2 = true;
            } else {
                if (z) {
                    String str3 = this.V4;
                    if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                        HashSet hashSet = new HashSet();
                        int length = str3.length();
                        int i2 = 0;
                        boolean z3 = false;
                        for (int i3 = 0; i3 < length; i3++) {
                            char cCharAt = str3.charAt(i3);
                            if (cCharAt != '#') {
                                if (cCharAt != '\\') {
                                    hashSet.add(Character.valueOf(cCharAt));
                                } else {
                                    z3 = true;
                                }
                            } else if (!z3) {
                                i2++;
                            } else {
                                hashSet.add(Character.valueOf(cCharAt));
                            }
                            z3 = false;
                        }
                        this.X4 = hashSet;
                        this.W4 = Integer.valueOf(i2);
                    } else {
                        this.X4 = null;
                        this.W4 = null;
                    }
                }
                String strLJIILL2 = C0DZ4.LJIILL(this.S4);
                if (z2 && strLJIILL2 != null && !StringsKt__StringsKt.isBlank(strLJIILL2)) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLJIILL2);
                    CharacterStyle characterStyleLJIIZILJ = LJIIZILJ("placeholder_text_size");
                    if (characterStyleLJIIZILJ != null) {
                        spannableStringBuilder.setSpan(characterStyleLJIIZILJ, 0, spannableStringBuilder.length(), 33);
                    }
                    CharacterStyle characterStyleLJIIZILJ2 = LJIIZILJ("placeholder_text_weight");
                    if (characterStyleLJIIZILJ2 != null) {
                        spannableStringBuilder.setSpan(characterStyleLJIIZILJ2, 0, spannableStringBuilder.length(), 33);
                    }
                    CharacterStyle characterStyleLJIIZILJ3 = LJIIZILJ("placeholder_text_color");
                    if (characterStyleLJIIZILJ3 != null) {
                        spannableStringBuilder.setSpan(characterStyleLJIIZILJ3, 0, spannableStringBuilder.length(), 33);
                    }
                    textInput.setHint(spannableStringBuilder);
                    return;
                }
                return;
            }
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onSelfLayout(int i, int i2, int i3, int i4) {
        super.onSelfLayout(i, i2, i3, i4);
        if (this.H4 && LJIILLIIL()) {
            setFocusState$slice_render_release(true);
            this.H4 = false;
        }
    }
}
