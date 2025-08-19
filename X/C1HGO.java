package X;

import android.graphics.Rect;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.ArrayMap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.minigame.merge.appbase.base.utils.NativeDimenUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.NativeComponentService;
import com.minigame.merge.miniapp.keyboarddetect.KeyBoardHeightService;
import com.minigame.merge.miniapphost.util.IllegalColorException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.1HGO, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HGO extends EditText implements View.OnFocusChangeListener {
    public static C1HGO q;
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public String j;
    public String k;
    public final C1CCA l;

    /* renamed from: m, reason: collision with root package name */
    public final C1HGS f4967m;
    public final C2359091HGe n;
    public int o;
    public final Runnable p;

    public String getType() {
        return "input";
    }

    public int getCursor() {
        return getSelectionStart();
    }

    public BdpAppContext getMiniAppContext() {
        return this.f4967m.a;
    }

    @Override // android.view.View
    public final boolean hasFocus() {
        return super.hasFocus();
    }

    public String getValue() {
        return getText().toString();
    }

    public int getInputHeight() {
        if (this.b > 0) {
            return getMeasuredHeight() + this.b;
        }
        return getMeasuredHeight();
    }

    public final void LIZIZ() {
        if (!this.f) {
            C477550IhK c477550IhK = new C477550IhK();
            ((ArrayMap) c477550IhK.LIZIZ).put("inputId", Integer.valueOf(this.a));
            ((ArrayMap) c477550IhK.LIZIZ).put("height", Integer.valueOf(NativeDimenUtil.convertPxToRx(((KeyBoardHeightService) getMiniAppContext().getService(KeyBoardHeightService.class)).getKeyboardHeight())));
            publishEventToWebView("onKeyboardShow", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c477550IhK.LIZ()));
            this.f = true;
        }
    }

    public void setValue(String str) {
        this.c = false;
        setText(str);
    }

    public static int LIZ(double d) {
        return (int) Math.round(NativeDimenUtil.convertRxToPx(d));
    }

    @Override // android.widget.EditText
    public void setSelection(int i) {
        if (i <= getText().length()) {
            super.setSelection(i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 3) {
            clearFocus();
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.Input", "com_minigame_merge_miniapp_component_nativeview_Input_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(ParamsProvider paramsProvider) {
        String strOptString;
        int i;
        TransformationMethod singleLineTransformationMethod;
        JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
        if (jSONObjectAsJsonObj.has("fixed")) {
            this.h = jSONObjectAsJsonObj.optBoolean("fixed", this.h);
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectAsJsonObj.optJSONObject("style");
        if (jSONObjectOptJSONObject != null) {
            this.b = LIZ(jSONObjectOptJSONObject.optInt("marginBottom"));
            int iLIZ = LIZ(jSONObjectOptJSONObject.optDouble("width"));
            int iLIZ2 = LIZ(jSONObjectOptJSONObject.optDouble("height"));
            int iLIZ3 = LIZ(jSONObjectOptJSONObject.optDouble("left"));
            int iLIZ4 = LIZ(jSONObjectOptJSONObject.optDouble("top"));
            if (!this.h) {
                iLIZ3 -= this.l.getWebScrollX();
                iLIZ4 -= this.l.getWebScrollY();
            }
            AppBrandLogger.d("tmg_Input", "width ", Integer.valueOf(iLIZ), " height ", Integer.valueOf(iLIZ2), " x ", Integer.valueOf(iLIZ3), " y ", Integer.valueOf(iLIZ4));
            C1CB3 c1cb3 = (C1CB3) getLayoutParams();
            if (c1cb3 == null) {
                c1cb3 = new C1CB3(iLIZ + 1, iLIZ2 + 1, iLIZ3 - 1, iLIZ4);
            } else {
                ((ViewGroup.LayoutParams) c1cb3).width = iLIZ + 1;
                ((ViewGroup.LayoutParams) c1cb3).height = iLIZ2 + 1;
                c1cb3.LIZ = iLIZ3 - 1;
                c1cb3.LIZIZ = iLIZ4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, c1cb3);
            if (jSONObjectOptJSONObject.has("backgroundColor")) {
                String strLJIJ = C496360JRv.LJIJ(jSONObjectOptJSONObject.optString("backgroundColor"), "#00000000");
                if (!TextUtils.isEmpty(strLJIJ)) {
                    try {
                        setBackgroundColor(C496360JRv.LJIILJJIL(strLJIJ));
                    } catch (IllegalColorException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.Input", "uv", "com/minigame/merge/miniapphost/util/IllegalColorException", ProfileManager.VERSION);
                        AppBrandLogger.eWithThrowable("tmg_Input", "input backgroundColor error", e);
                    }
                }
            }
            if (jSONObjectOptJSONObject.has("color")) {
                String strLJIJ2 = C496360JRv.LJIJ(jSONObjectOptJSONObject.optString("color"), "#000000");
                if (!TextUtils.isEmpty(strLJIJ2)) {
                    try {
                        setTextColor(C496360JRv.LJIILJJIL(strLJIJ2));
                    } catch (IllegalColorException e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.m.com3.na.Input", "uv", "com/minigame/merge/miniapphost/util/IllegalColorException", ProfileManager.VERSION);
                        AppBrandLogger.eWithThrowable("tmg_Input", "input textColor color", e2);
                    }
                }
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("fontSize");
            if (iOptInt > 0) {
                setTextSize(iOptInt);
            }
            String strOptString2 = jSONObjectOptJSONObject.optString("fontWeight");
            if (!TextUtils.isEmpty(strOptString2)) {
                this.e = TextUtils.equals(strOptString2, "bold");
            }
            jSONObjectOptJSONObject.optString("fontFamily");
            String strOptString3 = jSONObjectOptJSONObject.optString("textAlign");
            if (TextUtils.equals(strOptString3, "center")) {
                setGravity(17);
            } else if (TextUtils.equals(strOptString3, "left")) {
                setGravity(19);
            } else if (TextUtils.equals(strOptString3, "right")) {
                setGravity(21);
            } else if (LocaleManager.getInst().isRTL()) {
                setTextDirection(4);
                setLayoutDirection(1);
                setGravity(21);
            } else {
                setGravity(19);
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectAsJsonObj.optJSONObject("placeholderStyle");
        if (jSONObjectOptJSONObject2 != null) {
            if (jSONObjectOptJSONObject2.has("color")) {
                String strLJIJ3 = C496360JRv.LJIJ(jSONObjectOptJSONObject2.optString("color"), "#888888");
                if (!TextUtils.isEmpty(strLJIJ3)) {
                    try {
                        setHintTextColor(C496360JRv.LJIILJJIL(strLJIJ3));
                    } catch (IllegalColorException e3) {
                        CatcherTrace.reportThrowable(e3, "c.mi.me.m.com3.na.Input", "uv", "com/minigame/merge/miniapphost/util/IllegalColorException", ProfileManager.VERSION);
                        AppBrandLogger.eWithThrowable("tmg_Input", "input placeHolderColor error", e3);
                    }
                }
            }
            int iOptInt2 = jSONObjectOptJSONObject2.optInt("fontSize");
            if (iOptInt2 > 0) {
                setTextSize(iOptInt2);
            }
            String strOptString4 = jSONObjectOptJSONObject2.optString("fontWeight");
            if (!TextUtils.isEmpty(strOptString4)) {
                this.d = TextUtils.equals(strOptString4, "bold");
            }
        }
        C1CB3 c1cb32 = (C1CB3) getLayoutParams();
        if (jSONObjectAsJsonObj.has("zIndex")) {
            c1cb32.LIZJ = jSONObjectAsJsonObj.optInt("zIndex", c1cb32.LIZJ);
        }
        c1cb32.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, c1cb32);
        this.i = jSONObjectAsJsonObj.optBoolean("adjustPosition", this.i);
        this.j = jSONObjectAsJsonObj.optString("data", this.j);
        this.g = jSONObjectAsJsonObj.optBoolean("autoBlur", this.g);
        int iOptInt3 = jSONObjectAsJsonObj.optInt("maxLength");
        if (iOptInt3 > 0) {
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(iOptInt3)});
        }
        if (jSONObjectAsJsonObj.has("placeholder")) {
            setHint(jSONObjectAsJsonObj.optString("placeholder"));
        }
        if (jSONObjectAsJsonObj.has("value")) {
            String strOptString5 = jSONObjectAsJsonObj.optString("value");
            this.c = false;
            setText(strOptString5);
        }
        if (jSONObjectAsJsonObj.has("password")) {
            if (jSONObjectAsJsonObj.optBoolean("password")) {
                singleLineTransformationMethod = PasswordTransformationMethod.getInstance();
            } else {
                singleLineTransformationMethod = SingleLineTransformationMethod.getInstance();
            }
            setTransformationMethod(singleLineTransformationMethod);
        }
        if (jSONObjectAsJsonObj.has("hidden")) {
            if (jSONObjectAsJsonObj.optBoolean("hidden", true)) {
                i = 8;
            } else {
                i = 0;
            }
            setVisibility(i);
        }
        if (jSONObjectAsJsonObj.has("disabled")) {
            setEnabled(!jSONObjectAsJsonObj.optBoolean("disabled", false));
        }
        if (!TextUtils.isEmpty(jSONObjectAsJsonObj.optString("type"))) {
            strOptString = jSONObjectAsJsonObj.optString("type");
        } else {
            strOptString = this.k;
        }
        this.k = strOptString;
        if ("text".equals(strOptString)) {
            setInputType(1);
        } else if ("digit".equals(this.k)) {
            setInputType(2);
            setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        } else if ("number".equals(this.k)) {
            setInputType(2);
        }
        String strOptString6 = jSONObjectAsJsonObj.optString("confirmType");
        if ("done".equals(strOptString6)) {
            setImeOptions(6);
        } else if ("go".equals(strOptString6)) {
            setImeOptions(2);
        } else if ("next".equals(strOptString6)) {
            setImeOptions(5);
        } else if ("search".equals(strOptString6)) {
            setImeOptions(3);
        } else if ("send".equals(strOptString6)) {
            setImeOptions(4);
        }
        JSONObject jSONObjectAsJsonObj2 = paramsProvider.asJsonObj();
        int iOptInt4 = jSONObjectAsJsonObj2.optInt("cursor", -1);
        int iOptInt5 = jSONObjectAsJsonObj2.optInt("selectionStart", -1);
        int iOptInt6 = jSONObjectAsJsonObj2.optInt("selectionEnd", -1);
        if (iOptInt5 != -1) {
            if (iOptInt6 == -1) {
                setSelection(iOptInt5, getText().length());
            } else {
                if (iOptInt6 > getText().length()) {
                    iOptInt6 = getText().length();
                }
                setSelection(iOptInt5, iOptInt6);
            }
        }
        if (iOptInt4 != -1) {
            if (iOptInt4 > getText().length()) {
                iOptInt4 = getText().length();
            }
            setSelection(iOptInt4);
            if (iOptInt4 != -1) {
                return;
            }
        }
        if (iOptInt5 == -1 && iOptInt6 == -1) {
            setSelection(getText().length());
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (!z) {
            ((NativeComponentService) this.f4967m.a.getService(NativeComponentService.class)).destroyComponent(getComponentId(), null);
        }
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect, boolean z) {
        if (Build.VERSION.SDK_INT <= 23) {
            rect.offset(-getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        }
        return super.requestRectangleOnScreen(rect, z);
    }

    @Override // android.widget.EditText
    public final void setSelection(int i, int i2) {
        int length = getText().length();
        if (i2 <= length && i < length) {
            super.setSelection(i, i2);
        } else {
            if (length >= i2 || length <= i) {
                return;
            }
            super.setSelection(i, length);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1HGe] */
    public C1HGO(int i, C1CCA c1cca, String str, C1HGS c1hgs) {
        super(c1cca.getContext());
        this.c = true;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = true;
        this.h = false;
        this.i = true;
        this.n = new Object() { // from class: X.1HGe
        };
        this.o = 0;
        Runnable runnable = new Runnable() { // from class: X.1HGY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1HGO c1hgo = this.a;
                if ((!c1hgo.f && NativeDimenUtil.convertPxToRx(((KeyBoardHeightService) c1hgo.getMiniAppContext().getService(KeyBoardHeightService.class)).getKeyboardHeight()) > 0) || this.a.o > 20) {
                    this.a.LIZIZ();
                }
                C1HGO c1hgo2 = this.a;
                if (!c1hgo2.f) {
                    c1hgo2.o++;
                    TimonTransmit.android_view_View_postDelayed(c1hgo2, c1hgo2.p, 100L);
                }
            }
        };
        this.p = runnable;
        this.a = i;
        this.l = c1cca;
        this.k = str;
        this.f4967m = c1hgs;
        setSingleLine(true);
        setImeOptions(6);
        setBackgroundColor(0);
        setPadding(0, 0, 0, 0);
        setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1HGW
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) throws JSONException {
                if (i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5 && i2 != 6) {
                    return false;
                }
                C1HGO c1hgo = this.a;
                c1hgo.getClass();
                C477550IhK c477550IhK = new C477550IhK();
                ((ArrayMap) c477550IhK.LIZIZ).put("value", c1hgo.getValue());
                ((ArrayMap) c477550IhK.LIZIZ).put("inputId", Integer.valueOf(c1hgo.a));
                ((ArrayMap) c477550IhK.LIZIZ).put("cursor", Integer.valueOf(c1hgo.getCursor()));
                c1hgo.f4967m.publishEventToWebView("onKeyboardConfirm", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c477550IhK.LIZ()));
                C496460JSf.LIZIZ(this.a, textView.getContext().getApplicationContext());
                return true;
            }
        });
        setOnFocusChangeListener(this);
        addTextChangedListener(new C1F9B() { // from class: X.1HGV
            @Override // X.C1F9B, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) throws JSONException {
                boolean z;
                C1HGO c1hgo = this.a;
                if (c1hgo.c) {
                    c1hgo.getClass();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("value", c1hgo.getValue());
                        jSONObject.put("inputId", c1hgo.a);
                        jSONObject.put("cursor", c1hgo.getCursor());
                        jSONObject.put("data", c1hgo.j);
                        c1hgo.f4967m.publishEventToJsc("onKeyboardValueChange", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.Input", "sychatjs", "org/json/JSONException", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "tmg_Input", e.getStackTrace());
                    }
                } else {
                    c1hgo.c = true;
                }
                TextPaint paint = this.a.getPaint();
                if (TextUtils.isEmpty(editable)) {
                    z = this.a.d;
                } else {
                    z = this.a.e;
                }
                paint.setFakeBoldText(z);
            }
        });
        c1hgs.getWebViewRuntime().LIZIZ();
        TimonTransmit.android_view_View_postDelayed(this, runnable, 100L);
    }
}
