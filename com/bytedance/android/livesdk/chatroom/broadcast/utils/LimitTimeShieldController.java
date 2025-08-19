package com.bytedance.android.livesdk.chatroom.broadcast.utils;

import X.C1263404qD;
import X.C12M5;
import X.C1481430oXq;
import X.C1596160rWt;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1713006gX;
import X.C1872707Fa;
import X.C945080aal;
import X.InterfaceC918970Zue;
import Y.AActionS406S0200000_3;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LimitTimeShieldController implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final Room b;
    public final boolean c;
    public final CompositeDisposable d;
    public boolean e;
    public boolean f;
    public CommonAlertDialog g;
    public C1481430oXq h;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        this.f = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        this.f = false;
        if (this.e) {
            LIZLLL(this.h, this.g);
            this.e = false;
        }
    }

    public final void LIZ() {
        CommonAlertDialog commonAlertDialog;
        this.d.clear();
        CommonAlertDialog commonAlertDialog2 = this.g;
        if (commonAlertDialog2 != null && commonAlertDialog2.isShowing() && (commonAlertDialog = this.g) != null) {
            commonAlertDialog.dismiss();
        }
    }

    public static SpannableString LIZIZ(long j) {
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f1191d1, Long.valueOf(j));
        int length = String.valueOf(j).length() + 2;
        SpannableString spannableString = new SpannableString(strLJJIIJ);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f061e3c));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f062304));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070e57)), 0, strLJJIIJ.length(), 18);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan2, 0, strLJJIIJ.length(), 18);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, length, 18);
        return spannableString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.text.Spannable, java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.03wi, android.view.View] */
    public final void LIZJ(C1481430oXq c1481430oXq) {
        this.h = c1481430oXq;
        if (c1481430oXq != null && c1481430oXq.o > 0) {
            LIZ();
            C1872707Fa c1872707Fa = new C1872707Fa(this.a);
            c1872707Fa.LJI = Float.valueOf(24.0f);
            final FragmentActivity fragmentActivity = this.a;
            ?? r6 = new LinearLayout(fragmentActivity) { // from class: X.03wi
                public Map<Integer, View> a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragmentActivity);
                    Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                    this.a = new LinkedHashMap();
                    View.inflate(getContext(), R.layout.__res_0x7f0d38b4, this);
                }

                public final void setContent(CharSequence charSequence) {
                    String string;
                    TextView textView = (TextView) LIZ(R.id._0i__res_0x7f0aacdc);
                    if (textView != null) {
                        if (charSequence != null) {
                            string = charSequence.toString();
                        } else {
                            string = null;
                        }
                        textView.setText(string);
                    }
                }

                public final void setTitle(CharSequence charSequence) {
                    String string;
                    TextView textView = (TextView) LIZ(R.id._0ja_res_0x7f0aacde);
                    if (textView != null) {
                        if (charSequence != null) {
                            string = charSequence.toString();
                        } else {
                            string = null;
                        }
                        textView.setText(string);
                    }
                }

                public final View LIZ(int i) {
                    if (this.a == null) {
                        this.a = new LinkedHashMap();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        } else {
                            return null;
                        }
                    }
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.v.LimitTimeShieldView", "com_bytedance_android_livesdk_chatroom_broadcast_view_LimitTimeShieldView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
            Text text = c1481430oXq.f3393m;
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1191a4);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            ?? LJII = C1596160rWt.LJII(text, strLJJIII, false);
            Intrinsics.checkNotNullExpressionValue(LJII, "parsePatternAndGetSpannable(...)");
            if (!TextUtils.isEmpty(LJII)) {
                strLJJIII = LJII;
            }
            r6.setTitle(strLJJIII);
            CharSequence charSequence = "";
            CharSequence charSequenceLJII = C1596160rWt.LJII(c1481430oXq.n, "", false);
            Intrinsics.checkNotNullExpressionValue(charSequenceLJII, "parsePatternAndGetSpannable(...)");
            if (!TextUtils.isEmpty(charSequenceLJII)) {
                charSequence = charSequenceLJII;
            }
            r6.setContent(charSequence);
            c1872707Fa.LJ = r6;
            ArrayList arrayList = new ArrayList();
            C1263404qD c1263404qD = new C1263404qD();
            c1263404qD.LIZIZ = LIZIZ(c1481430oXq.o).toString();
            c1263404qD.LIZ = false;
            c1263404qD.LIZLLL = Typeface.defaultFromStyle(0);
            arrayList.add(c1263404qD);
            c1872707Fa.LJFF = arrayList;
            c1872707Fa.LJIIIZ = false;
            CommonAlertDialog commonAlertDialogLIZ = c1872707Fa.LIZ();
            commonAlertDialogLIZ.updateFirstActionText(LIZIZ(c1481430oXq.o));
            commonAlertDialogLIZ.setCancelable(false);
            commonAlertDialogLIZ.setCanceledOnTouchOutside(false);
            this.g = commonAlertDialogLIZ;
            Disposable disposableLIZLLL = ((InterfaceC918970Zue) C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(c1481430oXq.o + 1).map(new AFunctionS439S0100000_3((Function1) new ALambdaS887S0100000_3(c1481430oXq, 195), 12)).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ(this.a))).LIZLLL(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 196), 107), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(150), 107), new AActionS406S0200000_3(this, c1481430oXq, 1));
            if (disposableLIZLLL != null) {
                this.d.add(disposableLIZLLL);
            }
        }
    }

    public final void LIZLLL(C1481430oXq c1481430oXq, CommonAlertDialog commonAlertDialog) {
        if (c1481430oXq == null) {
            return;
        }
        if (this.f && !this.c) {
            this.e = true;
            return;
        }
        if (commonAlertDialog != null) {
            commonAlertDialog.dismiss();
        }
        C1713006gX.LIZLLL().getClass();
        Observable<C12M5<Object>> observableUnblockTimeLimit = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).unblockTimeLimit(this.b.getId(), c1481430oXq.p);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableUnblockTimeLimit.compose(new C945080aal()).subscribe(RxUtil.LIZJ, new Consumer() { // from class: X.04Yf
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        });
    }

    public LimitTimeShieldController(FragmentActivity activity, Room mRoom, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        this.a = activity;
        this.b = mRoom;
        this.c = z;
        activity.getLifecycle().addObserver(this);
        this.d = new CompositeDisposable();
    }
}
