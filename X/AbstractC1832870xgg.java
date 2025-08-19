package X;

import Y.ACListenerS40S0100000_2;
import Y.ATListenerS443S0200000_2;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1832870xgg<T> extends AbstractC1832320xfn<T> {

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f3799t;
    public ViewGroup u;
    public View v;
    public DuxTextView w;
    public DuxTextView x;
    public DmtEditText y;
    public final int s = 16;
    public final MutableLiveData<String> z = new MutableLiveData<>();
    public final MutableLiveData<View> A = new MutableLiveData<>();

    public abstract boolean LJJIIJZLJL();

    public abstract C1832900xgj LJJIIZ(String str);

    public abstract void LJJIIZI();

    public abstract void LJJIJ(String str);

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final boolean LJJ() {
        DmtEditText dmtEditText = this.y;
        if (dmtEditText != null && dmtEditText.hasFocus()) {
            KeyboardUtils.dismissKeyboard(dmtEditText);
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public void onCreate() {
        DmtEditText dmtEditText;
        DuxTextView duxTextView;
        DmtEditText dmtEditText2;
        int i;
        super.onCreate();
        View viewLJIILJJIL = LJIILJJIL();
        this.f3799t = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILJJIL, R.id.zub);
        this.u = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILJJIL, R.id.fnr);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILJJIL, R.id.dtd);
        this.w = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILJJIL, R.id.v4j);
        this.x = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILJJIL, R.id.title);
        this.y = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILJJIL, R.id.lxk);
        final String strLIZLLL = LJIILLIIL().LIZLLL();
        C1832900xgj c1832900xgjLJJIIZ = LJJIIZ(strLIZLLL);
        if (c1832900xgjLJJIIZ != null) {
            DuxTextView duxTextView2 = this.w;
            if (duxTextView2 != null) {
                if (Intrinsics.areEqual(c1832900xgjLJJIIZ.LJ(), Boolean.TRUE)) {
                    i = 0;
                } else {
                    i = 8;
                }
                duxTextView2.setVisibility(i);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(c1832900xgjLJJIIZ.LIZLLL()) && (dmtEditText2 = this.y) != null) {
                dmtEditText2.setHint(c1832900xgjLJJIIZ.LIZLLL());
            }
            if (IMExtensionsKt.isNonNullOrEmpty(c1832900xgjLJJIIZ.LJFF()) && (duxTextView = this.x) != null) {
                duxTextView.setText(c1832900xgjLJJIIZ.LJFF());
            }
            if (c1832900xgjLJJIIZ.LIZJ() != null && (dmtEditText = this.y) != null) {
                dmtEditText.setMaxLines(c1832900xgjLJJIIZ.LIZJ().intValue());
            }
        }
        LJJIIZI();
        Runnable runnable = new Runnable(this) { // from class: X.051S
            public CallbackRunnable _d_p;
            public final /* synthetic */ AbstractC1832870xgg<Object> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DmtEditText dmtEditText3 = this.a.y;
                if (dmtEditText3 != null && !dmtEditText3.hasFocus()) {
                    this.a.A.setValue(null);
                }
            }
        };
        DmtEditText dmtEditText3 = this.y;
        if (dmtEditText3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtEditText3, new ATListenerS443S0200000_2(this, runnable, 2));
        }
        DmtEditText dmtEditText4 = this.y;
        if (dmtEditText4 != null) {
            dmtEditText4.setOnKeyListener(new View.OnKeyListener(this) { // from class: X.051b
                public final /* synthetic */ AbstractC1832870xgg<Object> a;

                {
                    this.a = this;
                }

                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    if (i2 == 66) {
                        DmtEditText dmtEditText5 = this.a.y;
                        if (dmtEditText5 != null) {
                            dmtEditText5.clearFocus();
                        }
                        KeyboardUtils.dismissKeyboard(view);
                        return true;
                    }
                    return false;
                }
            });
        }
        DmtEditText dmtEditText5 = this.y;
        if (dmtEditText5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(dmtEditText5, new View.OnLongClickListener(this) { // from class: X.0518
                public final /* synthetic */ AbstractC1832870xgg<Object> a;

                {
                    this.a = this;
                }

                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, AnonymousClass0518.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(AnonymousClass0518 anonymousClass0518, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(anonymousClass0518.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.publc.EditTextBaseBlock$realInit$4", "com_ss_android_ugc_aweme_im_group_impl_business_create_publc_EditTextBaseBlock$realInit$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    anonymousClass0518.a.A.setValue(null);
                    if (Boolean.FALSE != null) {
                        return false;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        DmtEditText dmtEditText6 = this.y;
        if (dmtEditText6 != null) {
            dmtEditText6.addTextChangedListener(new TextWatcher(this) { // from class: X.0xgi
                public final /* synthetic */ AbstractC1832870xgg<Object> a;

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                {
                    this.a = this;
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                    String string;
                    View view;
                    View view2;
                    View view3;
                    Editable text;
                    int iIntValue;
                    String strLIZIZ;
                    Integer numLIZ;
                    C1832900xgj c1832900xgjLJJIIZ2 = this.a.LJJIIZ(strLIZLLL);
                    if (c1832900xgjLJJIIZ2 != null) {
                        DmtEditText dmtEditText7 = this.a.y;
                        C964140b5V c964140b5VLIZIZ = c1832900xgjLJJIIZ2.LIZIZ();
                        if (c964140b5VLIZIZ != null && (numLIZ = c964140b5VLIZIZ.LIZ()) != null) {
                            iIntValue = numLIZ.intValue();
                        } else {
                            iIntValue = 20;
                        }
                        C964140b5V c964140b5VLIZIZ2 = c1832900xgjLJJIIZ2.LIZIZ();
                        if (c964140b5VLIZIZ2 == null || (strLIZIZ = c964140b5VLIZIZ2.LIZIZ()) == null) {
                            strLIZIZ = "最多输入20个字符";
                        }
                        if (dmtEditText7 != null) {
                            Editable text2 = dmtEditText7.getText();
                            if (text2.length() > iIntValue) {
                                C1745020vOz.LIZJ(C1740710vI2.LIZJ(), strLIZIZ, 12);
                                int selectionEnd = Selection.getSelectionEnd(text2);
                                String strSubstring = text2.toString().substring(0, iIntValue);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                dmtEditText7.setText(strSubstring);
                                Editable text3 = dmtEditText7.getText();
                                if (selectionEnd > text3.length()) {
                                    selectionEnd = text3.length();
                                }
                                Selection.setSelection(text3, selectionEnd);
                            }
                        }
                    }
                    DmtEditText dmtEditText8 = this.a.y;
                    if (dmtEditText8 != null && (text = dmtEditText8.getText()) != null) {
                        string = text.toString();
                    } else {
                        string = null;
                    }
                    this.a.z.postValue(string);
                    this.a.LJJIJ(string);
                    if (this.a.LJJIIJZLJL()) {
                        if (!TextUtils.isEmpty(string) && (view3 = this.a.v) != null && view3.getVisibility() == 8) {
                            View view4 = this.a.v;
                            if (view4 != null) {
                                view4.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        if (!TextUtils.isEmpty(string) || (view = this.a.v) == null || view.getVisibility() != 0 || (view2 = this.a.v) == null) {
                            return;
                        }
                        view2.setVisibility(8);
                    }
                }
            });
        }
        View view = this.v;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2576));
        }
        if (ImSafeGroupBigFontSetting.LIZ()) {
            ViewExtensionKt.setMargin(this.f3799t, UExKt.LIZIZ(32), UExKt.LIZIZ(16), UExKt.LIZIZ(16), 0);
            ViewExtensionKt.setMargin(this.u, UExKt.LIZIZ(16), UExKt.LIZIZ(8), UExKt.LIZIZ(16), 0);
            IMViewExtKt.LJIIIIZZ(this.v, UExKt.LIZIZ(16));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d16a4, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
