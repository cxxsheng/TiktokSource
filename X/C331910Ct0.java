package X;

import Y.ACListenerS19S0200000_6;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelper$postEvent$2;
import com.bytedance.android.shopping.anchorv3.track.AnchorV3TrackerHelper$postEvent$3;
import com.bytedance.android.shopping.anchorv4.components.topbanner.HalfStrandMeta;
import com.bytedance.android.shopping.anchorv4.components.topbanner.HalfStrandVO;
import com.bytedance.android.shopping.anchorv4.components.topbanner.LiveEntryMeta;
import com.bytedance.android.shopping.anchorv4.components.topbanner.LiveEntryVO;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.widget.legacy.AvatarImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.base.utils.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Ct0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331910Ct0 extends AbstractC333690Cvs implements InterfaceC328170Cmy {
    public final Context c;
    public final FrameLayout d;
    public final int e;
    public boolean f;
    public C331800Csp g;
    public boolean h;
    public boolean i;

    @Override // X.InterfaceC328170Cmy
    public final boolean LJJJJLI() {
        return this.i;
    }

    @Override // X.InterfaceC328170Cmy
    public final void LIZJ(C331800Csp sharedUIVariables) {
        Intrinsics.checkNotNullParameter(sharedUIVariables, "sharedUIVariables");
        this.g = sharedUIVariables;
    }

    @Override // X.InterfaceC328170Cmy
    public final void LJ(float f) {
        int iLIZ;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        float fCoerceAtLeast = 1.0f - RangesKt___RangesKt.coerceAtLeast(0.0f, f);
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.setAlpha(fCoerceAtLeast);
        }
        int iLIZIZ = C357840Dtj.LIZIZ(8);
        if (this.f) {
            iLIZ = C333640Cvn.LIZ(R.dimen.__res_0x7f07029f);
        } else {
            iLIZ = C333640Cvn.LIZ(R.dimen.__res_0x7f0702bb);
        }
        int i3 = iLIZIZ + iLIZ;
        C331800Csp c331800Csp = this.g;
        int i4 = 0;
        if (c331800Csp != null) {
            i = c331800Csp.LIZJ;
        } else {
            i = 0;
        }
        int i5 = (i - i3) + this.e;
        FrameLayout frameLayout2 = this.d;
        if (frameLayout2 != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (f >= 0.0f) {
                    i2 = (int) (i5 * (1 - f));
                } else {
                    C331800Csp c331800Csp2 = this.g;
                    if (c331800Csp2 != null) {
                        i4 = c331800Csp2.LIZLLL;
                    }
                    i2 = i5 - ((int) (i4 * f));
                }
                marginLayoutParams.topMargin = i2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, marginLayoutParams);
            }
        }
        FrameLayout frameLayout3 = this.d;
        if (frameLayout3 != null) {
            frameLayout3.requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.0BQt, android.view.View] */
    @Override // X.InterfaceC328170Cmy
    public final void LJJIL(HalfStrandVO halfStrandVO) {
        HalfStrandMeta halfStrandMeta;
        LiveEntryMeta liveEntry;
        ECUrlModel remote;
        if (halfStrandVO == null || this.h) {
            return;
        }
        this.h = true;
        if (halfStrandVO.getLiveEntry() != null && (halfStrandMeta = halfStrandVO.getHalfStrandMeta()) != null && halfStrandMeta.getLiveEntry() != null) {
            this.i = true;
            LiveEntryVO liveEntry2 = halfStrandVO.getLiveEntry();
            HalfStrandMeta halfStrandMeta2 = halfStrandVO.getHalfStrandMeta();
            if (halfStrandMeta2 != null && (liveEntry = halfStrandMeta2.getLiveEntry()) != null) {
                FrameLayout frameLayout = this.d;
                this.f = true;
                final String logExtras = liveEntry.getLogExtras();
                ImageModel authorAvatar = liveEntry2.getAuthorAvatar();
                if (authorAvatar != null) {
                    remote = authorAvatar.getRemote();
                } else {
                    remote = null;
                }
                String authorName = liveEntry2.getAuthorName();
                String livingSchema = liveEntry2.getLivingSchema();
                if (livingSchema == null) {
                    livingSchema = liveEntry.getSchema();
                }
                C292260BQv c292260BQv = new C292260BQv(remote, livingSchema, authorName);
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c96654.d093142", null);
                btmItemBuilder.withView(frameLayout);
                final String strObtainEventBtmParams = btmItemBuilder.obtainEventBtmParams();
                C335400Cyd c335400Cyd = C335400Cyd.LIZ;
                final String itemId = liveEntry.getItemId();
                final Context context = this.c;
                c335400Cyd.getClass();
                C335740CzB.LIZ.getClass();
                if (!C335740CzB.LIZ()) {
                    C331940Ct3 c331940Ct3 = new C331940Ct3();
                    c331940Ct3.c = "click";
                    c331940Ct3.d = itemId;
                    c331940Ct3.b = "live_trabecula";
                    c331940Ct3.a = "product_detail_page";
                    c331940Ct3.e = strObtainEventBtmParams;
                    if (C337620D5h.LIZJ(logExtras)) {
                        c331940Ct3.LIZ(logExtras);
                    }
                    C335970CzY.LIZLLL(c331940Ct3, context);
                } else {
                    Single.fromCallable(new Callable() { // from class: X.0Ct1
                        public final /* synthetic */ int a = 2;
                        public final /* synthetic */ String d = "live_trabecula";

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            C331940Ct3 c331940Ct32 = new C331940Ct3();
                            c331940Ct32.c = "click";
                            c331940Ct32.d = itemId;
                            c331940Ct32.b = this.d;
                            c331940Ct32.a = "product_detail_page";
                            c331940Ct32.e = strObtainEventBtmParams;
                            if (C337620D5h.LIZJ(logExtras)) {
                                c331940Ct32.LIZ(logExtras);
                            }
                            int i = this.a;
                            if (i != 0) {
                                if (i == 2) {
                                    C335970CzY.LIZIZ(c331940Ct32, context);
                                }
                            } else {
                                C335970CzY.LIZJ(c331940Ct32, context);
                            }
                            c331940Ct32.buildLogParams();
                            InterfaceC330220CqH.LIZ.getClass();
                            c331940Ct32.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                            return c331940Ct32;
                        }
                    }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 109), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 109));
                }
                final Context context2 = this.c;
                Intrinsics.checkNotNullParameter(context2, "context");
                ?? r2 = new RelativeLayout(context2) { // from class: X.0BQt
                    public static final /* synthetic */ int d = 0;
                    public Map<Integer, View> a;
                    public final Lazy b;
                    public final Lazy c;

                    private final AvatarImageView getAnchorAvatar() {
                        return (AvatarImageView) this.b.getValue();
                    }

                    private final TextView getAuthorNickName() {
                        return (TextView) this.c.getValue();
                    }

                    public final View LIZ() {
                        if (this.a == null) {
                            this.a = new LinkedHashMap();
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.nbm));
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nbm);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                this.a.put(Integer.valueOf(R.id.nbm), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            } else {
                                return null;
                            }
                        }
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context2, null, 0);
                        Intrinsics.checkNotNullParameter(context2, "context");
                        this.a = new LinkedHashMap();
                        C2162908Sq.LIZ(context2, R.layout.__res_0x7f0d0d4b, this, true);
                        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 226));
                        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS531S0200000_6(this, context2, 50));
                    }

                    public final void LIZIZ(C292260BQv liveStand) {
                        Intrinsics.checkNotNullParameter(liveStand, "liveStand");
                        ((LottieAnimationView) LIZ()).setAnimation("commerce_anchor_v3_live_wave.json");
                        ((LottieAnimationView) LIZ()).loop(true);
                        ((LottieAnimationView) LIZ()).playAnimation();
                        getAuthorNickName().setText(liveStand.LIZJ);
                        ECFrescoHelper.bindImage(getAnchorAvatar(), liveStand.LIZ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS19S0200000_6(liveStand, this, 52));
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
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.LiveBroadcastHintStrand", "com_bytedance_android_shopping_anchorv3_view_LiveBroadcastHintStrand_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                r2.LIZIZ(c292260BQv);
                FrameLayout frameLayout2 = this.d;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
                FrameLayout frameLayout3 = this.d;
                if (frameLayout3 != 0) {
                    frameLayout3.addView((View) r2, -1, -1);
                }
                LJ(0.0f);
                return;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        this.i = false;
    }

    public C331910Ct0(Context context, FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
        this.d = frameLayout;
        this.e = StatusBarUtils.INSTANCE.getStatusBarHeight(context);
    }
}
