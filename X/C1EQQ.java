package X;

import Y.ACallableS3S1001000_35;
import Y.AConsumerS136S0100000_49;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.commerce.coupon.LiveAlignTextView;
import com.bytedance.android.livesdk.commerce.coupon.LiveCouponApi;
import com.bytedance.android.livesdk.commerce.coupon.LiveCouponDialog;
import com.bytedance.android.livesdk.commerce.coupon.LiveCouponPriceView;
import com.bytedance.android.livesdk.commerce.coupon.LiveCouponView;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S1200000_49;
import kotlin.jvm.internal.ALambdaS173S1100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1EQQ, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EQQ extends C06GX<C1EQX> implements Observer<KVData> {
    public final Context b;
    public final DataCenter c;
    public long d;
    public long e;
    public C0A43 f;
    public final C2240071CfC g;
    public Disposable h;
    public final C1EQL i;
    public LiveCouponView j;
    public LiveCouponDialog k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public C19852012f5 f4809m;
    public C19852012f5 n;
    public boolean o;
    public long p;
    public final C1EQR q;

    public final void LJJJLIIL() {
        String mMetaId;
        String str = this.l;
        LiveCouponView liveCouponView = this.j;
        if (liveCouponView != null) {
            mMetaId = liveCouponView.getMMetaId();
        } else {
            mMetaId = null;
        }
        if (!StringUtils.equal(str, mMetaId)) {
            this.o = true;
        }
        C1EQX viewInterface = getViewInterface();
        if (viewInterface != null) {
            viewInterface.Pw(this.o);
        }
        LiveCouponDialog liveCouponDialog = this.k;
        if (liveCouponDialog != null) {
            liveCouponDialog.dismiss();
        }
        this.k = null;
        this.j = null;
    }

    @Override // X.C06GX
    public final void detachView() {
        Disposable disposable;
        Map<String, LottieComposition> map;
        super.detachView();
        LJJJLIIL();
        C2240071CfC c2240071CfC = this.g;
        if (c2240071CfC != null && (map = c2240071CfC.LIZ) != null) {
            ((WeakHashMap) map).clear();
        }
        Disposable disposable2 = this.h;
        if (disposable2 != null && disposable2.isDisposed() && (disposable = this.h) != null) {
            disposable.dispose();
        }
        this.c.removeObserver(this);
    }

    public final void LJJJJL() {
        C19852012f5 c19852012f5;
        LiveCouponDialog liveCouponDialog;
        if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live_detail");
            bundle.putString("source", "live");
            InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
            Context context = this.b;
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11a566));
            builder.setEnterFrom("live_detail");
            builder.setSource("live");
            ((UserCenter) interfaceC1485280oe3LJIIIIZZ).login(context, builder.build()).subscribe(new LiveEmptyObserver<IBaseUser>() { // from class: X.0siX
                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onNext(Object t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    this.a.LJJJJL();
                }
            });
            return;
        }
        LJJJLL("livesdk_coupon_click", new String[0]);
        LiveCouponDialog liveCouponDialog2 = this.k;
        if (liveCouponDialog2 != null && liveCouponDialog2.isShowing()) {
            return;
        }
        LiveCouponView liveCouponView = new LiveCouponView(this.b);
        this.j = liveCouponView;
        C0A43 c0a43 = this.f;
        if (c0a43 != null && c0a43.LIZ == 1) {
            c19852012f5 = this.n;
        } else {
            c19852012f5 = this.f4809m;
        }
        liveCouponView.LIZIZ(c19852012f5);
        LiveCouponView liveCouponView2 = this.j;
        if (liveCouponView2 != null) {
            liveCouponView2.setMLottieHelper(this.g);
        }
        LiveCouponView liveCouponView3 = this.j;
        if (liveCouponView3 != null) {
            liveCouponView3.setMMetaId(this.l);
        }
        LiveCouponView liveCouponView4 = this.j;
        if (liveCouponView4 != null) {
            liveCouponView4.setActivityData(this.f);
        }
        this.k = new LiveCouponDialog(this.b, this.j);
        LiveCouponView liveCouponView5 = this.j;
        if (liveCouponView5 != null) {
            liveCouponView5.setMCouponClick(this.q);
        }
        LiveCouponView liveCouponView6 = this.j;
        if (liveCouponView6 != null) {
            liveCouponView6.setVisibility(0);
        }
        LiveCouponView liveCouponView7 = this.j;
        if (liveCouponView7 != null) {
            C19852012f5 c19852012f52 = liveCouponView7.b;
            if (c19852012f52 != null) {
                C2285241EQd.LIZIZ().LIZ(liveCouponView7.a, new ACallableS3S1001000_35(c19852012f52.LIZLLL, 0), CameraPositionSearchWaitTime.DEFAULT);
            }
            float fLIZIZ = (C1752906my.LIZIZ(liveCouponView7.getContext()) / 2) + C1752906my.LIZ(liveCouponView7.getContext(), 125.0f);
            float fLIZ = C1752906my.LIZ(liveCouponView7.getContext(), 30.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(liveCouponView7.d, (Property<RelativeLayout, Float>) View.TRANSLATION_Y, -fLIZIZ, 0.0f);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            objectAnimatorOfFloat.setDuration(300L);
            float f = -fLIZ;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(liveCouponView7.d, (Property<RelativeLayout, Float>) View.TRANSLATION_Y, 0.0f, f);
            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat2.setDuration(120L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(liveCouponView7.d, (Property<RelativeLayout, Float>) View.TRANSLATION_Y, f, 0.0f);
            objectAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator());
            objectAnimatorOfFloat3.setDuration(120L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet.start();
        }
        Context context2 = this.b;
        if ((context2 instanceof Activity) && !((Activity) context2).isFinishing() && (liveCouponDialog = this.k) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveCouponDialog);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1EQU] */
    public final void LJJJJZ(final int i) {
        final C1EQL c1eql = this.i;
        if (c1eql != null) {
            final Context context = this.b;
            final ?? r3 = new C1EQO() { // from class: X.1EQU
                @Override // X.C1EQO
                public final void onFail() {
                }

                @Override // X.C1EQO
                public final void LIZ(AbstractC1384530m1Y abstractC1384530m1Y) {
                    if (abstractC1384530m1Y instanceof C19852012f5) {
                        if (i == 6) {
                            this.n = (C19852012f5) abstractC1384530m1Y;
                        } else {
                            this.f4809m = (C19852012f5) abstractC1384530m1Y;
                        }
                        LiveCouponView liveCouponView = this.j;
                        if (liveCouponView != null) {
                            liveCouponView.LIZIZ((C19852012f5) abstractC1384530m1Y);
                        }
                        C1EQX viewInterface = this.getViewInterface();
                        if (viewInterface != null) {
                            viewInterface.ok((C19852012f5) abstractC1384530m1Y);
                        }
                    }
                }
            };
            Observable.create(new ObservableOnSubscribe() { // from class: X.12eW
                /* JADX WARN: Removed duplicated region for block: B:58:0x0131  */
                /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
                @Override // io.reactivex.ObservableOnSubscribe
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void subscribe(io.reactivex.ObservableEmitter r9) {
                    /*
                        Method dump skipped, instructions count: 344
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19848512eW.subscribe(io.reactivex.ObservableEmitter):void");
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.1EQN
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    C1EQL c1eql2 = c1eql;
                    int i2 = i;
                    C1EQO c1eqo = r3;
                    Context context2 = context;
                    c1eql2.getClass();
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (str.length() > 0) {
                            if (5 == i2 || 6 == i2) {
                                C19852012f5 c19852012f5 = new C19852012f5(str, i2);
                                if (c19852012f5.LIZ()) {
                                    if (c1eqo != null) {
                                        c1eqo.LIZ(c19852012f5);
                                        return;
                                    }
                                    return;
                                }
                                c1eql2.LIZ(context2, c19852012f5, c1eqo);
                                return;
                            }
                            return;
                        }
                    }
                    if (c1eqo == null) {
                        return;
                    }
                    c1eqo.onFail();
                }
            }, new C694602gf());
        }
    }

    @Override // X.C06GX
    /* renamed from: LJJJJLL, reason: merged with bridge method [inline-methods] */
    public final void attachView(C1EQX c1eqx) {
        super.attachView(c1eqx);
        this.c.observe("DATA_COMMERCE_ECOM_MESSAGE", this);
        C1713006gX.LIZLLL().getClass();
        Observable<C1EQV> observableQueryCurCouponInfo = ((LiveCouponApi) LiveClient.get().getService(LiveCouponApi.class)).queryCurCouponInfo(this.d);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.h = observableQueryCurCouponInfo.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 111), 48), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 112), 48));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1617520s5L c1617520s5L;
        KVData kVData = (KVData) obj;
        C0A43 c0a43 = null;
        if (kVData != null) {
            c1617520s5L = (C1617520s5L) kVData.getData();
        } else {
            c1617520s5L = null;
        }
        if ((c1617520s5L instanceof C1617520s5L) && c1617520s5L != null) {
            int i = c1617520s5L.LIZ;
            if (i == 1) {
                this.o = true;
                C1EQX viewInterface = getViewInterface();
                if (viewInterface != null) {
                    viewInterface.UU();
                }
                this.l = String.valueOf(c1617520s5L.LJ);
                String str = c1617520s5L.LIZJ;
                if (str != null && str.length() > 0) {
                    try {
                        c0a43 = (C0A43) GsonHelper.get().fromJson(str, C0A43.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.com2.cou.liv155", "hcur1cou1ms", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                this.f = c0a43;
                if (c0a43 != null && c0a43.LIZ == 1) {
                    LJJJJZ(6);
                    return;
                } else {
                    LJJJJZ(5);
                    return;
                }
            }
            if (i != 2) {
                if (i == 3) {
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    HashMap map = new HashMap();
                    map.put("coupon_id", this.l);
                    map.put("room_id", String.valueOf(this.d));
                    map.put("anchor_id", String.valueOf(this.e));
                    map.put("coupon_type", String.valueOf(this.p));
                    map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                    map.put("duration", String.valueOf(System.currentTimeMillis() - c1617520s5L.LIZIZ));
                    map.put("type", "finish");
                    iLiveLoggerLIZLLL.sendLog("livesdk_send_coupons_duration", map, new Object[0]);
                } else {
                    return;
                }
            }
            this.o = false;
            this.l = "";
            C1EQX viewInterface2 = getViewInterface();
            if (viewInterface2 != null) {
                viewInterface2.UU();
            }
        }
    }

    public final void LJJJJLI(String str, boolean z) {
        if (z) {
            LJJJLIIL();
        }
        if (!TextUtils.isEmpty(str)) {
            ToastUtil.systemToast(this.b, str);
        } else {
            ToastUtil.systemToast(this.b, C1621630sBy.LJJIII(R.string.__res_0x7f11a167));
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1EQR] */
    public C1EQQ(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = context;
        this.c = dataCenter;
        this.l = "";
        this.o = true;
        this.i = new C1EQL();
        this.g = new C2240071CfC();
        this.q = new C1EQY() { // from class: X.1EQR
            @Override // X.C1EQY
            public final void onCloseClick() {
                this.LIZ.LJJJLIIL();
            }

            @Override // X.C1EQY
            public final void LIZIZ() {
                C1EQQ c1eqq = this.LIZ;
                String[] strArr = {"coupon_result", ProfileManager.VERSION, "button_info", C1621630sBy.LJJIII(R.string.__res_0x7f11a50f)};
                c1eqq.getClass();
                C1EQQ.LJJJLL("livesdk_coupon_more", strArr);
                this.LIZ.LJJJLIIL();
            }

            @Override // X.C1EQY
            public final void LIZ(String str, Function0<Unit> callback) {
                String str2;
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZ.getClass();
                C1EQQ.LJJJLL("livesdk_coupon_get", new String[0]);
                C1EQQ c1eqq = this.LIZ;
                c1eqq.getClass();
                if (TextUtils.isEmpty(str)) {
                    c1eqq.LJJJJLI(C1621630sBy.LJJIII(R.string.__res_0x7f11a167), true);
                    return;
                }
                HashMap map = new HashMap();
                map.put("room_id", String.valueOf(c1eqq.d));
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                map.put("meta_id", str2);
                C1713006gX.LIZLLL().getClass();
                Observable<C1EQW> observableTryApplyCurCouponInfo = ((LiveCouponApi) LiveClient.get().getService(LiveCouponApi.class)).tryApplyCurCouponInfo(map);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                c1eqq.h = observableTryApplyCurCouponInfo.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS129S1200000_49(c1eqq, (C1EQQ) callback, (Function0<Unit>) str, (String) 1), 48), new AConsumerS136S0100000_49((Function1) new ALambdaS173S1100000_49(c1eqq, str, 3), 48));
            }
        };
    }

    public static void LJJJLL(String event, String... extras) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(extras, "extras");
        try {
            HashMap map = new HashMap();
            if (extras.length != 0) {
                z = false;
            } else {
                z = true;
            }
            if ((!z) && extras.length % 2 == 0) {
                for (int i = 0; i < extras.length; i += 2) {
                    map.put(extras[i], extras[i + 1]);
                }
            }
            C2359291HGy.LIZLLL().sendLog(event, map, new C274780Aj3(), Room.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.com2.cou.liv155", "senl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJJJJZI(C1EQW c1eqw, boolean z) {
        boolean zLIZ;
        boolean z2;
        String strLJJIII;
        C0OPI c0opiLIZIZ;
        String strLJJIII2;
        String strLJJIII3;
        boolean z3;
        String str;
        float f;
        String str2;
        if (z) {
            if (c1eqw != null) {
                zLIZ = c1eqw.LIZ();
            } else {
                zLIZ = false;
            }
        } else {
            zLIZ = true;
        }
        this.o = zLIZ;
        if (c1eqw != null && c1eqw.LIZJ() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (z) {
                LiveCouponView liveCouponView = this.j;
                if (liveCouponView != null && (c0opiLIZIZ = c1eqw.LIZIZ()) != null) {
                    liveCouponView.n = c0opiLIZIZ;
                    liveCouponView.f6426m = 1;
                    TextView textView = liveCouponView.f;
                    C0A43 c0a43 = liveCouponView.o;
                    if (c0a43 == null || c0a43.LIZ != 1 || (strLJJIII2 = c0a43.LIZLLL) == null) {
                        strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a19f);
                    }
                    textView.setText(strLJJIII2);
                    TextView textView2 = liveCouponView.e;
                    C0A43 c0a432 = liveCouponView.o;
                    if (c0a432 == null || c0a432.LIZ != 1 || (strLJJIII3 = c0a432.LJ) == null) {
                        strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a50f);
                    }
                    textView2.setText(strLJJIII3);
                    C0A43 c0a433 = liveCouponView.o;
                    if (c0a433 != null && c0a433.LIZ == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        C1EQT c1eqt = new C1EQT(c0opiLIZIZ.LJIIL, liveCouponView.j);
                        ImageView imageView = c1eqt.LIZ;
                        if (imageView != null) {
                            C19852012f5 c19852012f5 = liveCouponView.b;
                            if (c19852012f5 != null) {
                                str2 = c19852012f5.LJIIIIZZ;
                            } else {
                                str2 = null;
                            }
                            imageView.setImageURI(Uri.parse(str2));
                        }
                        View view = c1eqt.LIZLLL;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        long j = c1eqt.LIZJ;
                        float f2 = 44.0f;
                        if (j == 1) {
                            String strLIZ = C1EQT.LIZ(String.valueOf(c0opiLIZIZ.LJIILJJIL));
                            TextView textView3 = c1eqt.LJII;
                            if (textView3 != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strLIZ);
                                sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a166));
                                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(c1eqt.LIZIZ, 44.0f)), 0, strLIZ.length(), 17);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, strLIZ.length(), 17);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(c1eqt.LIZIZ, 11.0f)), strLIZ.length(), strLIZ.length() + 1, 17);
                                textView3.setText(spannableString);
                            }
                            TextView textView4 = c1eqt.LJFF;
                            if (textView4 != null) {
                                textView4.setText(c0opiLIZIZ.LJIJI);
                            }
                            c1eqt.LIZIZ(c0opiLIZIZ);
                        } else if (j == 2) {
                            String strLIZ2 = C1EQT.LIZ(String.valueOf(c0opiLIZIZ.LJIIJ / 100.0f));
                            TextView textView5 = c1eqt.LJFF;
                            if (textView5 != null) {
                                textView5.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a165));
                            }
                            LiveCouponPriceView liveCouponPriceView = c1eqt.LJI;
                            if (liveCouponPriceView != null) {
                                liveCouponPriceView.setPriceText(strLIZ2);
                            }
                            LiveCouponPriceView liveCouponPriceView2 = c1eqt.LJI;
                            if (liveCouponPriceView2 != null) {
                                Context context = c1eqt.LIZIZ;
                                if (strLIZ2.length() >= 6) {
                                    f2 = 24.0f;
                                }
                                float fDip2Px = UIUtils.dip2Px(context, f2);
                                float fDip2Px2 = UIUtils.dip2Px(c1eqt.LIZIZ, 17.0f);
                                liveCouponPriceView2.k = fDip2Px;
                                liveCouponPriceView2.b.setTextSize(fDip2Px);
                                liveCouponPriceView2.c.setTextSize(fDip2Px2);
                                liveCouponPriceView2.requestLayout();
                                liveCouponPriceView2.invalidate();
                            }
                            c1eqt.LIZIZ(c0opiLIZIZ);
                        } else if (j == 3) {
                            String strLIZ3 = C1EQT.LIZ(String.valueOf(c0opiLIZIZ.LJIIJ / 100.0f));
                            TextView textView6 = c1eqt.LJFF;
                            if (textView6 != null) {
                                textView6.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a169, C1EQT.LIZ(String.valueOf(c0opiLIZIZ.LJIIIZ / 100.0f))));
                            }
                            LiveCouponPriceView liveCouponPriceView3 = c1eqt.LJI;
                            if (liveCouponPriceView3 != null) {
                                liveCouponPriceView3.setPriceText(strLIZ3);
                            }
                            LiveCouponPriceView liveCouponPriceView4 = c1eqt.LJI;
                            if (liveCouponPriceView4 != null) {
                                Context context2 = c1eqt.LIZIZ;
                                if (strLIZ3.length() < 6) {
                                    f = 44.0f;
                                } else {
                                    f = 24.0f;
                                }
                                float fDip2Px3 = UIUtils.dip2Px(context2, f);
                                float fDip2Px4 = UIUtils.dip2Px(c1eqt.LIZIZ, 17.0f);
                                liveCouponPriceView4.k = fDip2Px3;
                                liveCouponPriceView4.b.setTextSize(fDip2Px3);
                                liveCouponPriceView4.c.setTextSize(fDip2Px4);
                                liveCouponPriceView4.requestLayout();
                                liveCouponPriceView4.invalidate();
                            }
                            c1eqt.LIZIZ(c0opiLIZIZ);
                        }
                    } else {
                        C1EQS c1eqs = new C1EQS(c0opiLIZIZ.LJIIL, liveCouponView.j);
                        ImageView imageView2 = c1eqs.LIZ;
                        if (imageView2 != null) {
                            C19852012f5 c19852012f52 = liveCouponView.b;
                            if (c19852012f52 != null) {
                                str = c19852012f52.LJIIIIZZ;
                            } else {
                                str = null;
                            }
                            imageView2.setImageURI(Uri.parse(str));
                        }
                        View view2 = c1eqs.LIZJ;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                        long j2 = c1eqs.LIZIZ;
                        if (j2 == 1) {
                            String strLIZ4 = C1EQS.LIZ(String.valueOf(c0opiLIZIZ.LJIILJJIL));
                            String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a166);
                            ArrayList arrayList = new ArrayList();
                            if (strLIZ4 != null) {
                                arrayList.add(new C04DJ(strLIZ4, C1621630sBy.LJJIJIIJIL(36.0f), C1621630sBy.LJ(R.color.__res_0x7f061d4b), 0, c1eqs.LJI));
                            }
                            if (strLJJIII4 != null) {
                                arrayList.add(new C04DJ(strLJJIII4, C1621630sBy.LJJIJIIJIL(13.0f), C1621630sBy.LJ(R.color.__res_0x7f061d4b), 0, Typeface.DEFAULT_BOLD));
                            }
                            LiveAlignTextView liveAlignTextView = c1eqs.LJFF;
                            if (liveAlignTextView != null) {
                                liveAlignTextView.setTextList(CollectionsKt___CollectionsKt.toList(arrayList));
                            }
                            c1eqs.LIZIZ(c0opiLIZIZ);
                        } else if (j2 == 2) {
                            String strLIZ5 = C1EQS.LIZ(String.valueOf(c0opiLIZIZ.LJIIJ / 100.0f));
                            String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f11a165);
                            ArrayList arrayList2 = new ArrayList();
                            if (strLIZ5 != null) {
                                arrayList2.add(new C04DJ(strLIZ5, C1621630sBy.LJJIJIIJIL(36.0f), C1621630sBy.LJ(R.color.__res_0x7f061d4b), 0, c1eqs.LJI));
                            }
                            if (strLJJIII5 != null) {
                                arrayList2.add(new C04DJ(strLJJIII5, C1621630sBy.LJJIJIIJIL(13.0f), C1621630sBy.LJ(R.color.__res_0x7f061d4b), C1621630sBy.LIZJ(4.0f), Typeface.DEFAULT_BOLD));
                            }
                            LiveAlignTextView liveAlignTextView2 = c1eqs.LJFF;
                            if (liveAlignTextView2 != null) {
                                liveAlignTextView2.setTextList(CollectionsKt___CollectionsKt.toList(arrayList2));
                            }
                            c1eqs.LIZIZ(c0opiLIZIZ);
                        } else if (j2 == 3) {
                            String strLIZ6 = C1EQS.LIZ(String.valueOf(c0opiLIZIZ.LJIIJ / 100.0f));
                            ArrayList arrayList3 = new ArrayList();
                            if (strLIZ6 != null) {
                                arrayList3.add(new C04DJ(strLIZ6, C1621630sBy.LJJIJIIJIL(36.0f), C1621630sBy.LJ(R.color.__res_0x7f061d4b), 0, c1eqs.LJI));
                            }
                            LiveAlignTextView liveAlignTextView3 = c1eqs.LJFF;
                            if (liveAlignTextView3 != null) {
                                liveAlignTextView3.setTextList(CollectionsKt___CollectionsKt.toList(arrayList3));
                            }
                            TextView textView7 = c1eqs.LIZLLL;
                            if (textView7 != null) {
                                textView7.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a169, C1EQS.LIZ(String.valueOf(c0opiLIZIZ.LJIIIZ / 100.0f))));
                            }
                            c1eqs.LIZIZ(c0opiLIZIZ);
                        }
                    }
                    C1775590wCI c1775590wCI = liveCouponView.p;
                    if (c1775590wCI != null && c1775590wCI.LIZ == 5) {
                        liveCouponView.g.removeAnimatorListener(liveCouponView.f6427t);
                        liveCouponView.g.addAnimatorListener(liveCouponView.f6427t);
                        C2240071CfC c2240071CfC = liveCouponView.c;
                        if (c2240071CfC != null) {
                            c2240071CfC.LIZ(c1775590wCI, liveCouponView.g, true);
                        }
                    }
                }
                LJJJLL("livesdk_coupon_result", "coupon_result", ProfileManager.VERSION);
                return;
            }
        } else {
            if (z) {
                if (c1eqw == null || (strLJJIII = c1eqw.LIZLLL()) == null) {
                    strLJJIII = "";
                }
                if (TextUtils.isEmpty(strLJJIII)) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a167);
                }
            }
            LJJJJLI(strLJJIII, z);
            LJJJLL("livesdk_coupon_result", "coupon_result", "0");
        }
        LiveCouponView liveCouponView2 = this.j;
        if (liveCouponView2 != null) {
            liveCouponView2.f6426m = 0;
        }
        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a168);
        LJJJJLI(strLJJIII, z);
        LJJJLL("livesdk_coupon_result", "coupon_result", "0");
    }

    public static void LJJJLZIJ(Integer num, String[] strArr, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            int iIntValue = 1;
            if (strArr.length != 0 && strArr.length % 2 == 0) {
                for (int i = 0; i < strArr.length; i += 2) {
                    jSONObject.put(strArr[i], strArr[i + 1]);
                }
            }
            InterfaceC936960aNf interfaceC936960aNfLJIIJ = C1606010rmm.LIZIZ.monitor();
            if (num != null) {
                iIntValue = num.intValue();
            }
            interfaceC936960aNfLJIIJ.monitorStatusRate(str, iIntValue, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.com2.cou.liv155", "senmo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
