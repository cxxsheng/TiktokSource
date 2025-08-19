package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchContentType;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1174620gYz extends FrameLayout {
    public C08PC a;
    public ImageView b;
    public TextView c;
    public ImageView d;
    public ImageView e;
    public DmtEditText f;
    public View g;
    public ImageView h;
    public View i;
    public FrameLayout j;
    public RelativeLayout k;
    public C1174190gYI l;

    /* renamed from: m, reason: collision with root package name */
    public C1174190gYI f2975m;
    public C1174190gYI n;
    public C1174190gYI o;
    public final C1174630gZ0 p;
    public InterfaceC1095650eVc q;
    public boolean r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2976t;

    public ImageView getBackIconViewV2() {
        return null;
    }

    public ImageView getBackIconView() {
        return this.b;
    }

    public View getEditBgView() {
        return this.i;
    }

    public DmtEditText getEditView() {
        return this.f;
    }

    public final boolean getFlagText() {
        return this.f2976t;
    }

    public int getLayoutId() {
        return this.s;
    }

    public ImageView getScanIconView() {
        return this.h;
    }

    public ImageView getSearchIconView() {
        return this.d;
    }

    public TextView getSearchTextView() {
        return this.c;
    }

    public void LJI() {
        DmtEditText dmtEditText = this.f;
        if (dmtEditText != null) {
            dmtEditText.requestFocus();
        }
    }

    public void LIZ() {
        if (this.r) {
            C1174190gYI c1174190gYI = this.o;
            if (c1174190gYI != null) {
                c1174190gYI.LJ(null);
            }
            this.r = false;
        }
    }

    public String getText() {
        Editable text;
        DmtEditText dmtEditText = this.f;
        if (dmtEditText != null) {
            text = dmtEditText.getText();
        } else {
            text = null;
        }
        return String.valueOf(text);
    }

    public void LIZIZ() {
        DmtEditText dmtEditText = this.f;
        if (dmtEditText != null) {
            dmtEditText.setCursorVisible(true);
        }
        DmtEditText dmtEditText2 = this.f;
        if (dmtEditText2 != null) {
            dmtEditText2.setVisibility(0);
        }
        View view = this.g;
        if (view != null) {
            view.setVisibility(8);
        }
        if (this.f2975m != null) {
            C1174190gYI c1174190gYI = this.f2975m;
            if (c1174190gYI != null) {
                LJIIJ(c1174190gYI, "middle_style");
                return;
            }
            return;
        }
        C1174190gYI c1174190gYI2 = this.l;
        if (c1174190gYI2 == null) {
            return;
        }
        LJIIJ(c1174190gYI2, "middle_style");
    }

    public void LIZJ() {
        DmtEditText dmtEditText = this.f;
        if (dmtEditText != null) {
            dmtEditText.setCursorVisible(false);
        }
        DmtEditText dmtEditText2 = this.f;
        if (dmtEditText2 != null) {
            dmtEditText2.setVisibility(0);
        }
        View view = this.g;
        if (view != null) {
            view.setVisibility(0);
        }
        if (this.o != null) {
            C1174190gYI c1174190gYI = this.o;
            if (c1174190gYI != null) {
                LJIIJ(c1174190gYI, "result_style");
                return;
            }
            return;
        }
        C1174190gYI c1174190gYI2 = this.l;
        if (c1174190gYI2 == null) {
            return;
        }
        LJIIJ(c1174190gYI2, "result_style");
    }

    public void LIZLLL() {
        DmtEditText dmtEditText = this.f;
        if (dmtEditText != null) {
            dmtEditText.setCursorVisible(true);
        }
        DmtEditText dmtEditText2 = this.f;
        if (dmtEditText2 != null) {
            dmtEditText2.setVisibility(0);
        }
        View view = this.g;
        if (view != null) {
            view.setVisibility(8);
        }
        if (this.n != null) {
            C1174190gYI c1174190gYI = this.n;
            if (c1174190gYI != null) {
                LJIIJ(c1174190gYI, "sug_style");
                return;
            }
            return;
        }
        C1174190gYI c1174190gYI2 = this.l;
        if (c1174190gYI2 == null) {
            return;
        }
        LJIIJ(c1174190gYI2, "sug_style");
    }

    public int[] getExtraLocation() {
        int[] iArr = new int[2];
        FrameLayout frameLayout = this.j;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(frameLayout, iArr);
            iArr[0] = iArr[0] + (frameLayout.getMeasuredWidth() / 2);
            iArr[1] = iArr[1] + (frameLayout.getMeasuredHeight() / 2);
        }
        return iArr;
    }

    public void LJFF() {
        float f;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w74);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7__res_0x7f0a9787);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7m);
        this.d = imageView;
        Context context = getContext();
        if (SearchNewDesignEraAB.INSTANCE.enable()) {
            f = 10.0f;
        } else {
            f = 8.0f;
        }
        ViewExtKt.setMarginStart(imageView, (int) UIUtils.dip2Px(context, f));
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w6__res_0x7f0a975d);
        this.f = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7n);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jav);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w76);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w72);
        this.j = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w77);
        this.k = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7__res_0x7f0a9785);
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS42S0100000_4(this, 506));
        }
        ImageView imageView3 = this.e;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS42S0100000_4(this, 507));
        }
        DmtEditText dmtEditText = this.f;
        if (dmtEditText != null) {
            dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.0gZ7
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String string;
                    if (!this.a.getFlagText()) {
                        C08PC c08pc = this.a.a;
                        if (c08pc != null) {
                            if (charSequence != null) {
                                string = charSequence.toString();
                            } else {
                                string = null;
                            }
                            c08pc.onQueryWordChanged(string);
                            return;
                        }
                        return;
                    }
                    this.a.setFlagText(false);
                }
            });
        }
        DmtEditText dmtEditText2 = this.f;
        if (dmtEditText2 != null) {
            dmtEditText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0gZ3
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    Editable text;
                    if (!NoDoubleClickUtils.isDoubleClick(textView) && i == 3) {
                        C1174620gYz c1174620gYz = this.a;
                        DmtEditText dmtEditText3 = c1174620gYz.f;
                        CharSequence hint = null;
                        if (dmtEditText3 != null) {
                            text = dmtEditText3.getText();
                        } else {
                            text = null;
                        }
                        String strLJ = c1174620gYz.LJ(String.valueOf(text));
                        C1174620gYz c1174620gYz2 = this.a;
                        C08PC c08pc = c1174620gYz2.a;
                        if (c08pc != null) {
                            DmtEditText dmtEditText4 = c1174620gYz2.f;
                            if (dmtEditText4 != null) {
                                hint = dmtEditText4.getHint();
                            }
                            c08pc.onSearchBtnSearch(String.valueOf(hint), strLJ, 1);
                        }
                    }
                    return true;
                }
            });
        }
        TextView textView = this.c;
        if (textView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new AbstractC2128308Fi() { // from class: X.0gZ1
                public String b;

                @Override // X.AbstractViewOnTouchListenerC2128208Fh
                public final void LIZIZ(MotionEvent event, View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (this.b != null) {
                        this.b = null;
                    }
                }

                @Override // X.AbstractViewOnTouchListenerC2128208Fh
                public final void LIZJ(MotionEvent event, View view) {
                    Editable text;
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(event, "event");
                    System.currentTimeMillis();
                    this.b = C21579419Qn.LIZJ();
                    C1174620gYz c1174620gYz = this.c;
                    DmtEditText dmtEditText3 = c1174620gYz.f;
                    CharSequence hint = null;
                    if (dmtEditText3 != null) {
                        text = dmtEditText3.getText();
                    } else {
                        text = null;
                    }
                    String strLJ = c1174620gYz.LJ(String.valueOf(text));
                    C1174620gYz c1174620gYz2 = this.c;
                    C08PC c08pc = c1174620gYz2.a;
                    if (c08pc != null) {
                        DmtEditText dmtEditText4 = c1174620gYz2.f;
                        if (dmtEditText4 != null) {
                            hint = dmtEditText4.getHint();
                        }
                        c08pc.onSearchBtnPredictSearch(String.valueOf(hint), strLJ);
                    }
                }

                @Override // X.AbstractViewOnTouchListenerC2128208Fh
                public final void LIZ(boolean z, View view, MotionEvent event) {
                    Editable text;
                    C1174620gYz c1174620gYz;
                    C08PC c08pc;
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(event, "event");
                    C1174620gYz c1174620gYz2 = this.c;
                    DmtEditText dmtEditText3 = c1174620gYz2.f;
                    CharSequence hint = null;
                    if (dmtEditText3 != null) {
                        text = dmtEditText3.getText();
                    } else {
                        text = null;
                    }
                    String strLJ = c1174620gYz2.LJ(String.valueOf(text));
                    if (!z) {
                        if (this.b != null) {
                            this.b = null;
                            return;
                        }
                        return;
                    }
                    System.currentTimeMillis();
                    if (NoDoubleClickUtils.isDoubleClick(view) || (c08pc = (c1174620gYz = this.c).a) == null) {
                        return;
                    }
                    DmtEditText dmtEditText4 = c1174620gYz.f;
                    if (dmtEditText4 != null) {
                        hint = dmtEditText4.getHint();
                    }
                    c08pc.onSearchBtnSearch(String.valueOf(hint), strLJ, 2);
                }
            });
        }
        ImageView imageView4 = this.h;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS42S0100000_4(this, 508));
        }
    }

    public final void setFlagText(boolean z) {
        this.f2976t = z;
    }

    public void setOnSearchEditViewListener(C08PC c08pc) {
        this.a = c08pc;
    }

    public void setSearchEditFactory(InterfaceC1095650eVc interfaceC1095650eVc) {
        this.q = interfaceC1095650eVc;
    }

    public void setSelection(int i) {
        DmtEditText dmtEditText = this.f;
        if (dmtEditText != null) {
            dmtEditText.setSelection(i);
        }
    }

    public void setText(String str) {
        if (str != null) {
            this.f2976t = true;
            DmtEditText dmtEditText = this.f;
            if (dmtEditText != null) {
                dmtEditText.setText(str);
            }
        }
    }

    public void LJIIJJI(C1174420gYf c1174420gYf) {
        this.l = c1174420gYf.LIZIZ();
        this.f2975m = c1174420gYf.LIZJ();
        this.o = c1174420gYf.LIZLLL();
        this.n = c1174420gYf.LJ();
    }

    public String LJ(String originText) {
        Intrinsics.checkNotNullParameter(originText, "originText");
        if (TextUtils.isEmpty(originText) || !StringsKt__StringsKt.contains$default((CharSequence) originText, (CharSequence) "\u200b", false, 2, (Object) null)) {
            return originText;
        }
        return StringsKt__StringsKt.trim((CharSequence) StringsKt__StringsJVMKt.replace$default(originText, "\u200b", "", false, 4, (Object) null)).toString();
    }

    public void LJIIIIZZ(String color) {
        C964390b5u c964390b5uLIZIZ;
        C964390b5u c964390b5uLIZIZ2;
        C964390b5u c964390b5uLIZIZ3;
        Intrinsics.checkNotNullParameter(color, "color");
        C1174190gYI c1174190gYI = this.l;
        if (c1174190gYI != null && (c964390b5uLIZIZ3 = c1174190gYI.LIZIZ()) != null) {
            c964390b5uLIZIZ3.LIZLLL(color);
        }
        C1174190gYI c1174190gYI2 = this.f2975m;
        if (c1174190gYI2 != null && (c964390b5uLIZIZ2 = c1174190gYI2.LIZIZ()) != null) {
            c964390b5uLIZIZ2.LIZLLL(color);
        }
        C1174190gYI c1174190gYI3 = this.n;
        if (c1174190gYI3 != null && (c964390b5uLIZIZ = c1174190gYI3.LIZIZ()) != null) {
            c964390b5uLIZIZ.LIZLLL(color);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.v.ecs69", "com_ss_android_ugc_aweme_search_common_view_ECSearchEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public boolean LJII(String str) {
        FrameLayout frameLayout;
        TextView textView;
        if (!StringExtKt.isNotNullOrEmpty(str) || (frameLayout = this.j) == null || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.gy1)) == null) {
            return false;
        }
        if (str == null) {
            str = "";
        }
        if (str.length() > 8) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, 7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            str = StringBuilderCache.release(sb);
        }
        textView.setText(str);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1174620gYz(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.s = R.layout.__res_0x7f0d2fc4;
        FrameLayout.inflate(context, getLayoutId(), this);
        this.p = new C1174630gZ0();
        LJFF();
    }

    public void LJIIIZ(C1174670gZ4 actionExtra, ECSearchContentType eCSearchContentType) {
        Intrinsics.checkNotNullParameter(actionExtra, "actionExtra");
        C1174190gYI c1174190gYI = this.o;
        if (c1174190gYI == null) {
            return;
        }
        c1174190gYI.LJ(actionExtra);
        this.r = true;
        if (eCSearchContentType == ECSearchContentType.RESULT) {
            LIZJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(X.C1174190gYI r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1174620gYz.LJIIJ(X.0gYI, java.lang.String):void");
    }
}
