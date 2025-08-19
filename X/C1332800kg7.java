package X;

import Y.AConsumerS115S0100000_28;
import Y.AFunctionS461S0100000_28;
import Y.ASListenerS18S0100000_28;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.model.IChallengeSelectCallback;
import com.ss.android.ugc.aweme.challenge.ui.select.search.ChallengeSearchPresenter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332800kg7 {
    public final IChallengeSelectCallback LIZ;
    public final BehaviorSubject<Challenge> LIZIZ;
    public final Context LIZJ;
    public final FrameLayout LIZLLL;
    public final DoubleColorBallAnimationView LJ;
    public final View LJFF;
    public final DmtEditText LJI;
    public final View LJII;
    public final DmtTextView LJIIIIZZ;
    public final Function1<Challenge, Unit> LJIIIZ;
    public final C1332900kgH LJIIJ;
    public final C1332810kg8 LJIIJJI;
    public final ChallengeSearchPresenter LJIIL;

    public C1332800kg7(View rootView, ChallengeSelectParams params, C1332780kg5 callback, BehaviorSubject currentChallengeSubject) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(currentChallengeSubject, "currentChallengeSubject");
        this.LIZ = callback;
        this.LIZIZ = currentChallengeSubject;
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZJ = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mub);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJ = (DoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.w5d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.w5c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DmtEditText dmtEditText = (DmtEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJI = dmtEditText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.w5b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.w5e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cgj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.LJIIIIZZ = dmtTextView;
        ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(this, 29);
        this.LJIIIZ = aLambdaS912S0100000_28;
        C1332900kgH c1332900kgH = new C1332900kgH(aLambdaS912S0100000_28);
        this.LJIIJ = c1332900kgH;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(c1332900kgH);
        recyclerView.setItemAnimator(null);
        recyclerView.addOnScrollListener(new ASListenerS18S0100000_28(this, 1));
        dmtEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0kgA
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 3 || i == 4 || (keyEvent != null && keyEvent.getKeyCode() == 66)) {
                    C1332800kg7 c1332800kg7 = this.a;
                    c1332800kg7.LJI.clearFocus();
                    KeyboardUtils.dismissKeyboard(c1332800kg7.LJI);
                    return false;
                }
                return false;
            }
        });
        dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.0kg9
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
            @Override // android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void afterTextChanged(android.text.Editable r7) {
                /*
                    r6 = this;
                    X.0kg7 r5 = r6.a
                    if (r7 == 0) goto L38
                    java.lang.String r0 = r7.toString()
                L8:
                    r4 = 0
                    if (r0 == 0) goto L36
                    r5.getClass()
                    int r0 = r0.length()
                    if (r0 == 0) goto L36
                    r3 = 0
                L15:
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r5.LJIIIIZZ
                    r0 = r3 ^ 1
                    r1.setEnabled(r0)
                    r2 = 2131099990(0x7f060156, float:1.7812349E38)
                    if (r3 == 0) goto L3a
                    android.view.View r1 = r5.LJII
                    r0 = 8
                    com.bytedance.common.utility.UIUtils.setViewVisibility(r1, r0)
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r5.LJIIIIZZ
                    android.content.res.Resources r0 = r1.getResources()
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r0, r2)
                    r1.setTextColor(r0)
                    return
                L36:
                    r3 = 1
                    goto L15
                L38:
                    r0 = 0
                    goto L8
                L3a:
                    android.view.View r0 = r5.LJII
                    com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r4)
                    com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r5.LJIIIIZZ
                    android.content.res.Resources r0 = r1.getResources()
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r0, r2)
                    r1.setTextColor(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1332820kg9.afterTextChanged(android.text.Editable):void");
            }
        });
        dmtEditText.setFilters(new InputFilter[]{new InputFilter() { // from class: X.05Fs
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                int length = 23 - (spanned.length() - (i4 - i3));
                if (length <= 0) {
                    TextUtils.isEmpty(charSequence);
                    return "";
                }
                if (length >= i2 - i) {
                    return null;
                }
                int i5 = length + i;
                int i6 = i5 - 1;
                if (Character.isHighSurrogate(charSequence.charAt(i6))) {
                    if (i6 == i) {
                        return "";
                    }
                    i5 = i6;
                }
                return charSequence.subSequence(i, i5);
            }
        }, new InputFilter() { // from class: X.0TjK
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                boolean z;
                if (charSequence != null && charSequence.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append((Object) charSequence);
                if (!C763440TqN.LIZ(StringBuilderCache.release(sb))) {
                    return "";
                }
                return charSequence;
            }
        }});
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new DebounceOnClickListener() { // from class: X.0kfw
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                String string;
                String input;
                Editable text = this.a.LJI.getText();
                if (text != null && (string = text.toString()) != null && (input = StringsKt__StringsKt.trim((CharSequence) string).toString()) != null && input.length() != 0) {
                    C1332800kg7 c1332800kg7 = this.a;
                    c1332800kg7.LJI.clearFocus();
                    KeyboardUtils.dismissKeyboard(c1332800kg7.LJI);
                    Challenge value = this.a.LIZIZ.getValue();
                    ChallengeSearchPresenter challengeSearchPresenter = this.a.LJIIL;
                    challengeSearchPresenter.getClass();
                    Intrinsics.checkNotNullParameter(input, "input");
                    Disposable disposable = challengeSearchPresenter.d;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    InterfaceC1332700kfx interfaceC1332700kfx = (InterfaceC1332700kfx) challengeSearchPresenter.mView;
                    if (interfaceC1332700kfx != null) {
                        interfaceC1332700kfx.gg0(true);
                    }
                    Observable observableFlatMap = Observable.just(input).map(new AFunctionS461S0100000_28(new ALambdaS912S0100000_28(challengeSearchPresenter, 32), 2)).flatMap(new AFunctionS461S0100000_28(new ALambdaS501S0200000_28(challengeSearchPresenter, value, 14), 2));
                    Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
                    challengeSearchPresenter.d = observableFlatMap.compose(new C1631570sS0()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(challengeSearchPresenter, 30), 21), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(challengeSearchPresenter, 31), 21));
                }
            }
        });
        dmtTextView.setEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new View.OnClickListener() { // from class: X.04fs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1199304fs.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1199304fs viewOnClickListenerC1199304fs, View view) {
                String simpleName;
                viewOnClickListenerC1199304fs.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1199304fs.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.sel2.sea.ChallengeSearchController$5", "com_ss_android_ugc_aweme_challenge_ui_select_search_ChallengeSearchController$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C1332810kg8 c1332810kg8 = new C1332810kg8(this);
        this.LJIIJJI = c1332810kg8;
        ChallengeSearchPresenter challengeSearchPresenter = new ChallengeSearchPresenter(params, callback);
        challengeSearchPresenter.LJJ(c1332810kg8);
        challengeSearchPresenter.LJJJJL();
        this.LJIIL = challengeSearchPresenter;
    }
}
