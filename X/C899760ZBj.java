package X;

import Y.ACListenerS58S0100000_21;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.ButtonInfo;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchColumnChangeTipsShowEvent;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899760ZBj extends FrameLayout implements InterfaceC899220Z9h {
    public final Fragment a;
    public final CardView b;
    public final ImageView c;
    public final TextView d;
    public HandlerC276560Alv e;
    public RunnableC922003cF f;
    public final MultiColumnViewModel g;
    public final C1196000h7T h;

    @Override // X.InterfaceC899220Z9h
    public final void LIZIZ(int i) {
    }

    @Override // X.InterfaceC899220Z9h
    public View getView() {
        return this;
    }

    public final Fragment getFragment() {
        return this.a;
    }

    @Override // X.InterfaceC899220Z9h
    public Map<String, String> getBottomBarMobMap() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("change_method", "bottom"));
    }

    @Override // X.InterfaceC899220Z9h
    public final void onDetach() {
        HandlerC276560Alv handlerC276560Alv;
        CardView cardView;
        CardView cardView2 = this.b;
        if (cardView2 != null && cardView2.getVisibility() == 0 && (cardView = this.b) != null) {
            cardView.setVisibility(8);
        }
        RunnableC922003cF runnableC922003cF = this.f;
        if (runnableC922003cF != null && (handlerC276560Alv = this.e) != null) {
            QmiHandler.removeCallbacks2(handlerC276560Alv, runnableC922003cF);
        }
        this.f = null;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.w.bo.SearchMixMultiColumnBottomRightBar", "com_ss_android_ugc_aweme_discover_mixfeed_ui_widget_bottombar_SearchMixMultiColumnBottomRightBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(boolean z) {
        boolean zAreEqual;
        float f;
        NextLiveData<Boolean> nextLiveData;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388693;
        Context context = getContext();
        C1196000h7T c1196000h7T = this.h;
        if (c1196000h7T != null && (nextLiveData = c1196000h7T.b) != null) {
            zAreEqual = Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (z) {
            if (zAreEqual) {
                f = 80.0f;
            } else {
                f = 110.0f;
            }
        } else {
            f = 44.0f;
        }
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(context, f);
        layoutParams.rightMargin = (int) UIUtils.dip2Px(getContext(), 18.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.03cF, java.lang.Runnable] */
    @Override // X.InterfaceC899220Z9h
    public final void LIZ(boolean z) {
        HandlerC276560Alv handlerC276560Alv;
        LifecycleOwner lifecycleOwner;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.b == null) {
            LJ(false);
            return;
        }
        if (z) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setVisibility(0);
            }
            CardView cardView = this.b;
            if (cardView != null) {
                ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
                layoutParams.width = (int) UIUtils.dip2Px(getContext(), 120.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cardView, layoutParams);
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMarginStart(0);
                    }
                } else {
                    marginLayoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, marginLayoutParams);
            }
            Object context = getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null) {
                HandlerC276560Alv handlerC276560Alv2 = this.e;
                if (handlerC276560Alv2 == null) {
                    HandlerC276560Alv handlerC276560Alv3 = new HandlerC276560Alv(lifecycleOwner);
                    QmiHandler.setName2(handlerC276560Alv3, "SearchMixMultiColumnBottomRightBar_triggerBottomBarAnim");
                    handlerC276560Alv2 = handlerC276560Alv3;
                }
                this.e = handlerC276560Alv2;
                RunnableC922003cF runnableC922003cF = this.f;
                if (runnableC922003cF != null && handlerC276560Alv2 != null) {
                    QmiHandler.removeCallbacks2(handlerC276560Alv2, runnableC922003cF);
                }
                ?? r3 = new Runnable() { // from class: X.03cF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        ViewGroup.MarginLayoutParams marginLayoutParams2;
                        C899760ZBj c899760ZBj = this.a;
                        TextView textView2 = c899760ZBj.d;
                        if (textView2 != null) {
                            textView2.setVisibility(4);
                        }
                        CardView cardView2 = c899760ZBj.b;
                        if (cardView2 != null) {
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(cardView2.getWidth(), (int) UIUtils.dip2Px(c899760ZBj.getContext(), 44.0f));
                            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) cardView2, 114));
                            valueAnimatorOfInt.setDuration(360L);
                            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                            valueAnimatorOfInt.start();
                        }
                        ImageView imageView2 = c899760ZBj.c;
                        if (imageView2 != null) {
                            int[] iArr = new int[2];
                            ViewGroup.LayoutParams layoutParams3 = imageView2.getLayoutParams();
                            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                                i = marginLayoutParams2.leftMargin;
                            } else {
                                i = 0;
                            }
                            iArr[0] = i;
                            iArr[1] = (int) UIUtils.dip2Px(c899760ZBj.getContext(), 12.0f);
                            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iArr);
                            valueAnimatorOfInt2.addUpdateListener(new AUListenerS189S0100000_1(imageView2, 115));
                            valueAnimatorOfInt2.setDuration(360L);
                            valueAnimatorOfInt2.setInterpolator(new AccelerateDecelerateInterpolator());
                            valueAnimatorOfInt2.start();
                        }
                    }
                };
                this.f = r3;
                HandlerC276560Alv handlerC276560Alv4 = this.e;
                if (handlerC276560Alv4 != 0) {
                    handlerC276560Alv4.postDelayed(r3, 5000L);
                }
            }
        } else {
            RunnableC922003cF runnableC922003cF2 = this.f;
            if (runnableC922003cF2 != null && (handlerC276560Alv = this.e) != null) {
                QmiHandler.removeCallbacks2(handlerC276560Alv, runnableC922003cF2);
            }
        }
        LJ(z);
    }

    public final void LJ(boolean z) {
        String str;
        SearchCommonMobParam searchCommonMobParamLIZ;
        FragmentActivity fragmentActivity;
        C899580ZAr value;
        CardView cardView;
        if (z) {
            CardView cardView2 = this.b;
            if (cardView2 != null && cardView2.getVisibility() != 0 && (cardView = this.b) != null) {
                cardView.setVisibility(0);
            }
            Context context = getContext();
            String str2 = null;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (value = ((SearchKeywordViewModel) ViewModelProviders.of(fragmentActivity).get(SearchKeywordViewModel.class)).Yk1().getValue()) != null) {
                str = value.LIZ;
            } else {
                str = null;
            }
            SearchColumnChangeTipsShowEvent searchColumnChangeTipsShowEvent = new SearchColumnChangeTipsShowEvent();
            searchColumnChangeTipsShowEvent.LJJIJIIJI("general_search");
            searchColumnChangeTipsShowEvent.LJJJLZIJ("click_search_anchor");
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
                str2 = searchCommonMobParamLIZ.LIZ;
            }
            searchColumnChangeTipsShowEvent.LJJLL(str2);
            searchColumnChangeTipsShowEvent.LJJZ(str);
            searchColumnChangeTipsShowEvent.LJJI("change_method", "bottom");
            searchColumnChangeTipsShowEvent.LJLIIIL("general");
            searchColumnChangeTipsShowEvent.LJJIII(this.a, "a1128.b9768.c89583.d0");
            searchColumnChangeTipsShowEvent.post();
            return;
        }
        CardView cardView3 = this.b;
        if (cardView3 == null) {
            return;
        }
        cardView3.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C899760ZBj(Context context, Fragment fragment) throws Throwable {
        VosViewModel vosViewModel;
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<Boolean> nextLiveData;
        FragmentActivity fragmentActivity;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        MultiColumnViewModel multiColumnViewModel = null;
        this.a = fragment;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            multiColumnViewModel = (MultiColumnViewModel) ViewModelProviders.of(fragmentActivity).get(MultiColumnViewModel.class);
        }
        this.g = multiColumnViewModel;
        if (fragment != null) {
            C1196000h7T c1196000h7T = (C1196000h7T) ViewModelProviders.of(fragment).get(C1196000h7T.class);
            this.h = c1196000h7T;
            if (c1196000h7T != null) {
                NextLiveData<Boolean> nextLiveData2 = c1196000h7T.a;
                if (nextLiveData2 != null) {
                    nextLiveData2.observe(fragment, new C922103cG(new ALambdaS905S0100000_21(this, 56)));
                }
                NextLiveData<Boolean> nextLiveData3 = c1196000h7T.b;
                if (nextLiveData3 != null) {
                    nextLiveData3.observe(fragment, new C922103cG(new ALambdaS905S0100000_21(this, 57)));
                }
            }
            FragmentActivity activity = fragment.getActivity();
            if (activity != null && (vosViewModel = (VosViewModel) ViewModelProviders.of(activity).get(VosViewModel.class)) != null && (nextLiveData = vosViewModel.E) != null) {
                nextLiveData.observe(fragment, new C922103cG(new ALambdaS905S0100000_21(this, 58)));
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d316e, this, true);
        CardView cardView = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xcw);
        this.b = cardView;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xcx);
        this.c = imageView;
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xcy);
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f08557b);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = (int) UIUtils.dip2Px(context, 20.0f);
            layoutParams.height = (int) UIUtils.dip2Px(context, 20.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        }
        LIZLLL(false);
        if (cardView != null) {
            cardView.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cardView, new ACListenerS58S0100000_21(this, 35));
        }
    }

    @Override // X.InterfaceC899220Z9h
    public final void LIZJ(C898510Z6o c898510Z6o, boolean z, boolean z2) {
        JsonObject businessConfigJson;
        JsonObject asJsonObject;
        ButtonInfo buttonInfo;
        if (z) {
            BottomBarConfig bottomBarConfigLIZIZ = C898070Z4w.LIZIZ(c898510Z6o);
            boolean z3 = false;
            if ((bottomBarConfigLIZIZ != null && (((buttonInfo = bottomBarConfigLIZIZ.getButtonInfo()) != null && buttonInfo.isShow()) || bottomBarConfigLIZIZ.isShow())) || (C899020Z8n.LIZ && (businessConfigJson = c898510Z6o.getBusinessConfigJson()) != null && (asJsonObject = businessConfigJson.getAsJsonObject(MiPushMessage.KEY_EXTRA)) != null && asJsonObject.getAsJsonObject("ai_summary_button") != null)) {
                z3 = true;
            }
            LIZLLL(z3);
        }
    }
}
