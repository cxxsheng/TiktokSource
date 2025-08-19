package X;

import Y.ACListenerS41S0200000_29;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontDrawableConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.tools.AVViewConfig;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0lgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1371290lgC extends FrameLayout {
    public List<C1371380lgL> a;
    public InterfaceC1371310lgE b;
    public final List<C1371430lgQ> c;
    public String d;
    public C291750BOw e;
    public ViewGroup f;
    public int g;
    public InterfaceC1370990lfi h;
    public boolean i;
    public int j;
    public TextFontTypeLayoutConfig k;

    public void LJ() {
        if (((ArrayList) this.c).size() > 0 && (((View) ((ArrayList) this.c).get(0)).getTag() instanceof String)) {
            C0T36.LJIIIIZZ().LJIJ(this.g, (String) ((View) ((ArrayList) this.c).get(0)).getTag());
        } else {
            C0T36.LJIIIIZZ().LJIJ(this.g, "default");
        }
        this.e.scrollTo(0, 0);
    }

    public void LJFF() {
        String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(this.g);
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            C1371430lgQ c1371430lgQ = (C1371430lgQ) it.next();
            if (!TextUtils.isEmpty(strLIZLLL) && strLIZLLL.equals(c1371430lgQ.getTag())) {
                if (c1371430lgQ.LIZJ()) {
                    c1371430lgQ.setBackground(1);
                    this.e.LIZ(c1371430lgQ);
                }
            } else {
                c1371430lgQ.setBackground(0);
            }
            c1371430lgQ.LIZIZ();
        }
    }

    public void setClickFontStyleListener(InterfaceC1371310lgE interfaceC1371310lgE) {
        this.b = interfaceC1371310lgE;
    }

    public void setFontUIConfig(TextFontTypeLayoutConfig textFontTypeLayoutConfig) {
        this.k = textFontTypeLayoutConfig;
    }

    public void setItemClickable(boolean z) {
        this.i = z;
    }

    public void setItemRadius(int i) {
        this.j = i;
    }

    public void setMobFontStateListener(InterfaceC1370990lfi interfaceC1370990lfi) {
        this.h = interfaceC1370990lfi;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.TextSelectFontStyleLayout", "com_ss_android_ugc_aweme_editSticker_text_view_TextSelectFontStyleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LIZJ(List<C1371380lgL> list) {
        if (!C676810QZw.LIZ(this.a)) {
            return false;
        }
        if (C676810QZw.LIZ(list)) {
            C0T36.LJIIIIZZ().LJIIZILJ(getContext(), false);
            return false;
        }
        this.a = list;
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i) != null) {
                C1371430lgQ c1371430lgQLIZIZ = LIZIZ(i, this.a.get(i));
                ((ArrayList) this.c).add(c1371430lgQLIZIZ);
                this.f.addView(c1371430lgQLIZIZ);
            }
        }
        return true;
    }

    public void LIZLLL(int i) {
        this.g = i;
        this.f = new LinearLayout(getContext());
        this.e = new C291750BOw(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f.setPadding((int) UIUtils.dip2Px(getContext(), 12.0f), 0, 0, 0);
        this.e.addView(this.f, layoutParams);
        this.e.setHorizontalScrollBarEnabled(false);
        addView(this.e, new FrameLayout.LayoutParams(-1, -1));
    }

    public static C1371290lgC LIZ(int i, Context context) {
        C1371290lgC c1371290lgC = new C1371290lgC(context, null, i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1371290lgC, new LinearLayout.LayoutParams(-2, -2));
        return c1371290lgC;
    }

    public C1371430lgQ LIZIZ(int i, C1371380lgL c1371380lgL) {
        C1371430lgQ c1371430lgQ;
        if (this.k != null) {
            c1371430lgQ = new C1371430lgQ(getContext(), this.k);
        } else {
            Context context = getContext();
            int i2 = this.j;
            c1371430lgQ = new C1371430lgQ(context, new TextFontTypeLayoutConfig((int) UIUtils.dip2Px(CukaieManifest.LIZ(), 64.0f), (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 28.0f), new TextFontDrawableConfig(-1, ViewCompat.MEASURED_SIZE_MASK, (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 2.0f), i2, -1), new TextFontDrawableConfig(889192447, ViewCompat.MEASURED_SIZE_MASK, 1, i2, -1), (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 6.0f), (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 6.0f), (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 12.0f)));
        }
        if (c1371380lgL != null) {
            c1371430lgQ.setFontData(c1371380lgL);
            c1371430lgQ.LIZLLL();
            c1371430lgQ.LIZIZ();
            c1371430lgQ.setContentDescription(c1371380lgL.LIZIZ);
            C1473905j4.LIZJ(c1371430lgQ, c1371380lgL.LIZIZ, c1371430lgQ.getContext().getResources().getString(R.string.__res_0x7f118c51));
        }
        c1371430lgQ.setBackground(0);
        if (C0T36.LJIIIIZZ().LJIIL(this.g)) {
            if (i == 0 && c1371380lgL != null && c1371430lgQ.LIZJ()) {
                C0T36.LJIIIIZZ().LJIJ(this.g, c1371380lgL.LJ);
                c1371430lgQ.setBackground(1);
            }
        } else {
            String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(this.g);
            if (!TextUtils.isEmpty(strLIZLLL) && strLIZLLL.equals(c1371380lgL.LJ) && c1371430lgQ.LIZJ()) {
                c1371430lgQ.setBackground(1);
            }
        }
        c1371430lgQ.setTag(c1371380lgL.LJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1371430lgQ, new ACListenerS41S0200000_29(this, c1371430lgQ, 13));
        c1371430lgQ.setDownloadCallback(new InterfaceC1371330lgG() { // from class: X.0lgD
            @Override // X.InterfaceC1371330lgG
            public final void onError() {
            }

            @Override // X.InterfaceC1371330lgG
            public final void LIZ(C1371380lgL c1371380lgL2, boolean z) {
                if (z && c1371380lgL2 != null && !TextUtils.isEmpty(c1371380lgL2.LJ) && c1371380lgL2.LJ.equals(this.a.d)) {
                    C1371290lgC c1371290lgC = this.a;
                    InterfaceC1371310lgE interfaceC1371310lgE = c1371290lgC.b;
                    if (interfaceC1371310lgE != null) {
                        interfaceC1371310lgE.LIZ(c1371380lgL2);
                    }
                    c1371290lgC.LJFF();
                }
            }
        });
        return c1371430lgQ;
    }

    public C1371290lgC(Context context, AttributeSet attributeSet, int i) {
        int i2;
        super(context, attributeSet);
        this.a = new ArrayList();
        this.c = new ArrayList();
        this.i = true;
        if (AVViewConfig.LIZ().LJI.invoke().booleanValue()) {
            i2 = 6;
        } else {
            i2 = 4;
        }
        this.j = (int) UIUtils.dip2Px(getContext(), i2);
        this.k = null;
        LIZLLL(i);
    }
}
