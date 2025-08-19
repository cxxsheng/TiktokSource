package X;

import O.O;
import android.graphics.Rect;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.MotionEvent;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.utils.NativeDimenUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.keyboarddetect.KeyBoardHeightService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.util.Stack;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.1HGQ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HGQ extends EditText {
    public final int a;
    public String b;
    public final C1CCA c;
    public final C1HGP d;
    public C2359101HGf e;
    public C1HGU f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public final Stack<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public int f4968m;
    public int n;
    public int o;
    public int p;
    public final int q;
    public int r;
    public C1HGZ s;

    /* renamed from: t, reason: collision with root package name */
    public int f4969t;
    public final C1HGX u;
    public boolean v;

    @Override // android.view.View
    public final boolean hasFocus() {
        return this.v;
    }

    public final boolean LIZIZ() {
        C1HGU c1hgu = this.f;
        if (c1hgu != null && c1hgu.LJIL) {
            return true;
        }
        return false;
    }

    public final Rect LIZ() {
        Rect rect = new Rect();
        int selectionStart = getSelectionStart();
        Layout layout = getLayout();
        if (layout != null) {
            layout.getLineBounds(layout.getLineForOffset(selectionStart), rect);
        }
        return rect;
    }

    public final boolean LIZJ() {
        int keyboardHeight = ((KeyBoardHeightService) this.d.a.getService(KeyBoardHeightService.class)).getKeyboardHeight();
        int measuredHeight = LIZ().bottom;
        if (LIZIZ()) {
            C1HGU c1hgu = this.f;
            if (measuredHeight < c1hgu.LIZLLL) {
                measuredHeight = LIZ().bottom;
            } else {
                int i = c1hgu.LJ;
                if (measuredHeight > i && i > 0) {
                    measuredHeight = i;
                }
            }
        } else if (measuredHeight > getMeasuredHeight()) {
            measuredHeight = getMeasuredHeight();
        }
        int i2 = this.r;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        int i3 = iArr[1];
        int i4 = i2 + i3;
        int i5 = this.q - keyboardHeight;
        if (i4 > i5 && measuredHeight + i3 > i5) {
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        if (!this.j) {
            LJ();
            TimonTransmit.android_view_View_removeCallbacks(this, this.u);
        }
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("value", getText().toString());
        ((ArrayMap) c477550IhK.LIZIZ).put("inputId", Integer.valueOf(this.a));
        ((ArrayMap) c477550IhK.LIZIZ).put("cursor", Integer.valueOf(getSelectionStart()));
        publishEventToWebView("onKeyboardComplete", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c477550IhK.LIZ()));
        this.j = false;
        this.f4969t = 0;
    }

    public final void LJ() throws JSONException {
        if (!this.j) {
            C477550IhK c477550IhK = new C477550IhK();
            ((ArrayMap) c477550IhK.LIZIZ).put("inputId", Integer.valueOf(this.a));
            ((ArrayMap) c477550IhK.LIZIZ).put("height", Integer.valueOf(NativeDimenUtil.convertPxToRx(((KeyBoardHeightService) this.d.a.getService(KeyBoardHeightService.class)).getKeyboardHeight())));
            publishEventToWebView("onKeyboardShow", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c477550IhK.LIZ()));
            this.j = true;
        }
    }

    public final void LJFF() throws JSONException {
        try {
            int height = LIZ().bottom;
            if (LIZIZ()) {
                height = getLayout().getHeight();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Text Content Height: ");
            sb.append(height);
            int lineCount = 0;
            AppBrandLogger.e("tmg_Textarea", StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("height", NativeDimenUtil.convertPxToRx(height));
            jSONObject.put("inputId", this.a);
            if (getText().length() != 0) {
                lineCount = getLineCount();
            }
            jSONObject.put("lineCount", lineCount);
            publishEventToWebView("onTextAreaHeightChange", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.tex2", "syhechatjs", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tmg_Textarea", e.getStackTrace());
        }
    }

    @Override // android.widget.EditText
    public final void setSelection(int i) {
        if (i <= getText().length()) {
            super.setSelection(i);
        }
    }

    public static String LJI(String str) {
        if (!TextUtils.isEmpty(str) && str.charAt(0) == '#' && str.length() == 9) {
            return O.C("#", str.substring(7), str.substring(1, 7));
        }
        return str;
    }

    @Override // android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.tex2", "com_minigame_merge_miniapp_component_nativeview_TextArea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1HGX] */
    public C1HGQ(int i, C1CCA c1cca, C1HGP c1hgp) {
        super(c1cca.getContext());
        this.j = false;
        this.k = 1;
        this.l = new Stack<>();
        this.f4968m = -1;
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = C496360JRv.LJ(getContext());
        this.r = 0;
        this.f4969t = 0;
        this.u = new Runnable() { // from class: X.1HGX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C1HGQ c1hgq = this.a;
                if ((!c1hgq.j && ((KeyBoardHeightService) c1hgq.d.a.getService(KeyBoardHeightService.class)).getKeyboardHeight() > 0) || this.a.f4969t > 20) {
                    this.a.LJ();
                }
                C1HGQ c1hgq2 = this.a;
                if (!c1hgq2.j) {
                    c1hgq2.f4969t++;
                    TimonTransmit.android_view_View_postDelayed(c1hgq2, c1hgq2.u, 100L);
                }
            }
        };
        this.v = false;
        this.a = i;
        this.c = c1cca;
        this.d = c1hgp;
    }
}
