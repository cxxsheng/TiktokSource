package X;

import Y.ACListenerS67S0100000_30;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS123S0000000_30;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.recharge.nopassword.NoPasswordScene;
import com.bytedance.android.live.recharge.platform.business.model.diamond.CouponBarInfo;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.live.recharge.platform.model.NoPasswordGuideSource;
import com.bytedance.android.live.recharge.platform.model.NoPasswordPayType;
import com.bytedance.android.live.recharge.trace.RechargeTraceStep;
import com.bytedance.android.live.recharge.utils.RechargeMonitorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.subjects.ReplaySubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17lG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21164317lG extends AbstractC21160417kd {
    public long A;
    public boolean B;
    public boolean C;
    public TextView D;
    public TextView E;
    public TextView F;
    public int G;
    public int H;
    public HSImageView I;

    /* renamed from: J, reason: collision with root package name */
    public HSImageView f4441J;
    public FrameLayout K;
    public boolean L;
    public ConstraintLayout M;
    public ViewTreeObserverOnGlobalLayoutListenerC21182317oA N;
    public View i;
    public TextView j;
    public TextView k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f4442m;
    public TextView n;
    public ViewGroup o;
    public HSImageView p;
    public TextView q;
    public TextView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f4443t;
    public ViewGroup u;
    public ViewGroup v;
    public HSImageView w;
    public HSImageView x;
    public HSImageView y;
    public View z;

    @Override // X.AbstractC21160417kd
    public final void Jg(InterfaceC21156717k2 dealSet) {
        Intrinsics.checkNotNullParameter(dealSet, "dealSet");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40a6;
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ViewTreeObserver viewTreeObserver = this.containerView.getViewTreeObserver();
        ViewTreeObserverOnGlobalLayoutListenerC21182317oA viewTreeObserverOnGlobalLayoutListenerC21182317oA = this.N;
        if (viewTreeObserverOnGlobalLayoutListenerC21182317oA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutListener");
            viewTreeObserverOnGlobalLayoutListenerC21182317oA = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC21182317oA);
    }

    public final void uh() {
        this.G = 206;
        TextView textView = this.D;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11acdf));
        }
        HSImageView hSImageView = this.p;
        if (hSImageView != null) {
            hSImageView.setActualImageResource(R.drawable.__res_0x7f0870a2);
        }
        HSImageView hSImageView2 = this.w;
        if (hSImageView2 != null) {
            hSImageView2.setActualImageResource(R.drawable.__res_0x7f0870a5);
        }
        HSImageView hSImageView3 = this.x;
        if (hSImageView3 != null) {
            hSImageView3.setActualImageResource(R.drawable.__res_0x7f0870a6);
        }
    }

    public final void vh() {
        this.G = 201;
        TextView textView = this.D;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ace5));
        }
        HSImageView hSImageView = this.p;
        if (hSImageView != null) {
            hSImageView.setActualImageResource(R.drawable.__res_0x7f0870a7);
        }
        HSImageView hSImageView2 = this.x;
        if (hSImageView2 != null) {
            hSImageView2.setActualImageResource(R.drawable.__res_0x7f0870a5);
        }
        HSImageView hSImageView3 = this.w;
        if (hSImageView3 != null) {
            hSImageView3.setActualImageResource(R.drawable.__res_0x7f0870a6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Lg() {
        String strRelease;
        ILiteGiftProtocol iLiteGiftProtocolFindLiteGiftById;
        TextView textView;
        C21157217k7 c21157217k7 = this.a;
        NoPasswordScene noPasswordScene = c21157217k7.x;
        NoPasswordScene noPasswordScene2 = NoPasswordScene.SCENE_FANS_CLUB_JOIN;
        if (noPasswordScene != noPasswordScene2 && noPasswordScene != NoPasswordScene.SCENE_FANS_CLUB_SEND_GIFT) {
            C21150017ix c21150017ix = c21157217k7.n.LJIIIZ;
            if (c21150017ix != null && (iLiteGiftProtocolFindLiteGiftById = ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).findLiteGiftById(c21150017ix.LJ)) != null && (textView = this.j) != null) {
                textView.setText(iLiteGiftProtocolFindLiteGiftById.getName());
            }
        } else {
            TextView textView2 = this.j;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ace0));
            }
        }
        long j = C21146917iS.LIZ.LIZIZ;
        long j2 = this.d;
        if (j2 >= j) {
            j = j2;
        }
        this.A = j;
        TextView textView3 = this.k;
        if (textView3 != null) {
            textView3.setText(String.valueOf(j));
        }
        TextView textView4 = this.f4442m;
        if (textView4 != null) {
            textView4.setText(this.l);
        }
        long jLongValue = ((Number) this.f.LJIILJJIL.c).longValue();
        long j3 = this.A;
        long j4 = j3 / 10;
        long j5 = j3 % 10;
        if (j5 == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j4);
            sb.append((char) 20803);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j4);
            sb2.append('.');
            sb2.append(j5);
            sb2.append((char) 20803);
            strRelease = StringBuilderCache.release(sb2);
        }
        TextView textView5 = this.n;
        if (textView5 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(jLongValue);
            sb3.append(this.l);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.A);
            sb4.append(this.l);
            textView5.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ace2, StringBuilderCache.release(sb3), StringBuilderCache.release(sb4), strRelease));
        }
        if (this.a.x == noPasswordScene2) {
            TextView textView6 = this.q;
            if (textView6 != null) {
                textView6.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ace3, strRelease));
                return;
            }
            return;
        }
        TextView textView7 = this.q;
        if (textView7 == null) {
            return;
        }
        textView7.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11acde, strRelease));
    }

    @Override // X.AbstractC21160417kd
    public final void Kg(long j) {
        Lg();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21164317lG(C21157217k7 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = LiveCoinConfigUtils.INSTANCE.getCurrency();
        this.G = 206;
        this.H = 206;
    }

    /* JADX WARN: Type inference failed for: r0v67, types: [X.17oA] */
    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.j = (TextView) findViewById(R.id.title);
        this.k = (TextView) findViewById(R.id.f5e);
        this.n = (TextView) findViewById(R.id.f5g);
        this.f4442m = (TextView) findViewById(R.id.fgk);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.s5__res_0x7f0a7df1);
        this.o = viewGroup;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        findViewById(R.id.s6b);
        this.p = (HSImageView) findViewById(R.id.oo__res_0x7f0a622d);
        this.q = (TextView) findViewById(R.id._3zc_res_0x7f0ac25c);
        this.r = (TextView) findViewById(R.id._4_t_res_0x7f0acaf2);
        this.s = (TextView) findViewById(R.id.t4__res_0x7f0a8400);
        this.f4443t = (ViewGroup) findViewById(R.id.s59);
        this.u = (ViewGroup) findViewById(R.id.s6a);
        this.v = (ViewGroup) findViewById(R.id.s6c);
        this.w = (HSImageView) findViewById(R.id.xog);
        this.x = (HSImageView) findViewById(R.id.xpx);
        this.y = (HSImageView) findViewById(R.id.s5__res_0x7f0a7df4);
        this.z = findViewById(R.id.yv__res_0x7f0aa248);
        this.D = (TextView) findViewById(R.id.s6b);
        this.i = findViewById(R.id.dkl);
        this.F = (TextView) findViewById(R.id.vni);
        this.E = (TextView) findViewById(R.id.vlf);
        this.I = (HSImageView) findViewById(R.id.cjv);
        this.f4441J = (HSImageView) findViewById(R.id.f5h);
        this.K = (FrameLayout) findViewById(R.id.vka);
        this.M = (ConstraintLayout) findViewById(R.id.r_8);
        this.N = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.17oA
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int height;
                C21164317lG c21164317lG = this.a;
                C21157217k7 c21157217k7 = c21164317lG.a;
                ConstraintLayout constraintLayout = c21164317lG.M;
                if (constraintLayout != null) {
                    height = constraintLayout.getHeight();
                } else {
                    height = 0;
                }
                c21157217k7.C = height;
            }
        };
        ViewTreeObserver viewTreeObserver = this.containerView.getViewTreeObserver();
        ViewTreeObserverOnGlobalLayoutListenerC21182317oA viewTreeObserverOnGlobalLayoutListenerC21182317oA = this.N;
        if (viewTreeObserverOnGlobalLayoutListenerC21182317oA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutListener");
            viewTreeObserverOnGlobalLayoutListenerC21182317oA = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC21182317oA);
        ImageUtil.LJ(this.f4441J, LiveCoinConfigUtils.INSTANCE.getCoinIconImage(), 0);
        HSImageView hSImageView = this.y;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS80S0100000_43(this, 117));
        }
        ViewGroup viewGroup2 = this.u;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS80S0100000_43(this, 118));
        }
        ViewGroup viewGroup3 = this.v;
        if (viewGroup3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, new ACListenerS80S0100000_43(this, 119));
        }
        View view = this.i;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS80S0100000_43(this, 120));
        }
        HSImageView hSImageView2 = this.I;
        if (hSImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView2, new ACListenerS80S0100000_43(this, 122));
        }
        View view2 = this.z;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS80S0100000_43(this, 123));
        }
        TextView textView = this.q;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS80S0100000_43(this, 124));
        }
        TextView textView2 = this.r;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS80S0100000_43(this, 125));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Object obj;
        super.onLoad(objArr);
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f1192ea, C633220Olp.LIZ());
        String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f1192ec, C633220Olp.LIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJJIIJ);
        sb.append(strLJJIIJ2);
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(StringBuilderCache.release(sb));
        spannableStringBuilderValueOf.setSpan(new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f062099)), strLJJIIJ.length(), strLJJIIJ.length() + strLJJIIJ2.length(), 18);
        TextView textView = this.s;
        if (textView != null) {
            textView.setText(spannableStringBuilderValueOf);
        }
        TextView textView2 = this.s;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS67S0100000_30(this, 61));
        }
        ReplaySubject replaySubject = this.f.LJJIJIIJI;
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(replaySubject.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 284), 550)), this.e);
        RxUtilKt.LIZIZ(this.a.B.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 307), 542)), this.e);
        wh(10L, true);
        Lg();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("is_first_recharge", String.valueOf(Ig()));
        String str = "0";
        pairArr[1] = TuplesKt.to("is_include_discount_package", "0");
        pairArr[2] = TuplesKt.to("panel_type", LiveAudienceAvatarConfig.DEFAULT);
        if (!((C21165117lO) this.a.f.LJJJIL.c).LJFF()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("is_integration_recharge", obj);
        Map mutableMap = MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.mapOf(pairArr));
        HashMap map = new HashMap();
        C21155417jp.LIZIZ(map, this.a.n, C17QG.class, C1758290vkO.class);
        mutableMap.putAll(map);
        if (((Boolean) this.a.f.LJJII.c).booleanValue()) {
            str = ProfileManager.VERSION;
        }
        mutableMap.put("is_diamond_cache", str);
        mutableMap.putAll(this.a.fl1("livesdk_recharge_show"));
        C21155417jp.LJFF("livesdk_recharge_show", String.valueOf(this.A), "password_free", "", mutableMap, this.h);
        C21066117Pc c21066117Pc = C21066017Pb.LIZ;
        C21066017Pb.LIZ(RechargeTraceStep.STEP_NO_PASSWORD_PANEL_SHOW, mutableMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void th(boolean z) {
        Object next;
        String diamondDesc;
        String desc;
        String preCalcInfo;
        Object obj;
        Object obj2;
        CouponBarInfo couponBarInfo;
        Long lValueOf;
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
            InterfaceC1486810ogW interfaceC1486810ogW = (InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class);
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            RxUtilKt.LJIIJJI(interfaceC1486810ogW.i1(context, new AObjectS123S0000000_30(4)), "RechargeNoPasswordWidget", AFLambdaS402S0000000_43.get$arr$(17));
            return;
        }
        Iterator it = ((Iterable) this.a.f.LJI.c).iterator();
        if (it.hasNext()) {
            next = it.next();
        } else {
            next = null;
        }
        C21165317lQ c21165317lQ = (C21165317lQ) next;
        if (c21165317lQ != null) {
            C21165317lQ c21165317lQLJIIIZ = C21165317lQ.LJIIIZ(c21165317lQ, this.A * 10, false, 1021);
            this.a.g.onNext(Boolean.TRUE);
            C21165117lO c21165117lO = (C21165117lO) this.f.LJJJIL.c;
            HashMap map = new HashMap();
            C21155417jp.LIZIZ(map, this.a.n, C17QG.class);
            map.put("event_module", "customized");
            NoPasswordPayType noPasswordPayType = NoPasswordPayType.NOT_USE_NO_PASSWORD;
            String str = "recharge_panel";
            String str2 = ProfileManager.VERSION;
            if (z) {
                if (this.L && c21165117lO.LJFF()) {
                    ALogger.d("RechargeNoPasswordWidget", "财经免密支付方式");
                    JSONObject jSONObjectLJFF = C21160317kc.LJI(C21163017l3.LIZIZ()).LJFF("recharge_panel");
                    if (jSONObjectLJFF != null) {
                        map.put("caijing_pay_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJFF));
                    }
                    String strLJJJJZI = C21160317kc.LIZIZ(C21163017l3.LIZIZ()).LJJJJZI();
                    if (strLJJJJZI != null) {
                        map.put("sdk_version", strLJJJJZI);
                    }
                    map.put("create_pay_type", ProfileManager.VERSION);
                    map.put("guide_source", NoPasswordGuideSource.PK_ONE_STEP.getValue());
                    map.put("live_pk", ProfileManager.VERSION);
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
                    if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
                        lValueOf = Long.valueOf(value.getRoomId());
                    } else {
                        lValueOf = null;
                    }
                    map.put("roomid", String.valueOf(lValueOf));
                    noPasswordPayType = NoPasswordPayType.USE_ONE_STEP_PAY;
                } else if (c21165117lO.LJ() && (!c21165117lO.LIZLLL().isEmpty())) {
                    ALogger.d("RechargeNoPasswordWidget", "支付宝或抖音免密支付");
                    map.put("create_pay_type", "3");
                    map.put("guide_source", NoPasswordGuideSource.DOUYIN_OR_ZFB.getValue());
                    map.put("pk_pay_method", String.valueOf(this.G));
                    noPasswordPayType = NoPasswordPayType.USE_DY_OR_ZFB_PAY;
                }
                NoPasswordScene noPasswordScene = this.a.x;
                if (noPasswordScene == NoPasswordScene.SCENE_FANS_CLUB_JOIN) {
                    map.put("guide_source", NoPasswordGuideSource.FANS_CLUB_JOIN.getValue());
                } else if (noPasswordScene == NoPasswordScene.SCENE_FANS_CLUB_SEND_GIFT) {
                    map.put("guide_source", NoPasswordGuideSource.FANS_CLUB_SEND_LIGHT_BOARD.getValue());
                }
            }
            map.putAll(this.a.fl1("livesdk_recharge_page_pay_click"));
            IPanelExtraInfo iPanelExtraInfoLIZJ = C21175917n8.LIZJ(c21165317lQLJIIIZ);
            if (iPanelExtraInfoLIZJ == null || (diamondDesc = iPanelExtraInfoLIZJ.getDiamondDesc()) == null) {
                diamondDesc = c21165317lQLJIIIZ.LJ;
            }
            map.put("giving_diamond_badge", diamondDesc);
            if (iPanelExtraInfoLIZJ == null || (couponBarInfo = iPanelExtraInfoLIZJ.getCouponBarInfo()) == null || (desc = couponBarInfo.getDesc()) == null) {
                desc = "";
            }
            map.put("giving_diamond_bar", desc);
            if (iPanelExtraInfoLIZJ == null || (preCalcInfo = iPanelExtraInfoLIZJ.getPreCalcInfo()) == null) {
                preCalcInfo = "";
            }
            map.put("pre_calc_info", preCalcInfo);
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("no_password_pay", obj);
            Context context2 = this.context;
            C21157217k7 c21157217k7 = this.a;
            C21155217jn c21155217jn = c21157217k7.n;
            long jLongValue = ((Number) c21157217k7.f.LIZJ.c).longValue();
            if (!this.L || !z) {
                str = "";
            }
            this.a.cl1().setValue(C21163917lC.LIZ(c21165317lQLJIIIZ, context2, map, c21155217jn, false, 0, false, false, jLongValue, null, noPasswordPayType, str, new JSONObject()));
            HashMap map2 = new HashMap();
            map2.put("is_first_recharge", String.valueOf(Ig()));
            map2.put("given_scores", String.valueOf(c21165317lQLJIIIZ.LIZLLL));
            if (!this.L) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map2.put("is_integration_recharge", obj2);
            if (!z) {
                str2 = "0";
            }
            map2.put("no_password_pay", str2);
            map2.put("deal_badge", this.a.al1(c21165317lQLJIIIZ));
            C21155417jp.LIZIZ(map2, this.a.n, C17QG.class, C21155817jt.class);
            map2.putAll(this.a.fl1("livesdk_recharge_page_pay_click"));
            C21155417jp.LJIIL(String.valueOf(this.A), "password_free", String.valueOf(c21165317lQLJIIIZ.LIZJ), map2, this.a.n);
            C1641770siS.LIZIZ(true, RechargeMonitorService.TTLIVE_CHARGE_PAGE_CLICK, MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.mapOf(TuplesKt.to("event_module", "password_free"), TuplesKt.to("request_page", "live_detail"))), null);
        }
    }

    public final void wh(long j, boolean z) {
        float f;
        if (z) {
            this.a.v = true;
            View view = this.z;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            this.a.v = false;
            View view2 = this.z;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        ViewGroup viewGroup = this.f4443t;
        if (viewGroup != null) {
            if (z) {
                viewGroup.setVisibility(8);
            } else {
                viewGroup.setVisibility(0);
            }
            viewGroup.clearAnimation();
            float height = viewGroup.getHeight();
            AnimationSet animationSet = new AnimationSet(true);
            if (z) {
                f = 0.0f;
            } else {
                f = height;
                height = 0.0f;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, f, height);
            translateAnimation.setDuration(j);
            animationSet.addAnimation(translateAnimation);
            viewGroup.startAnimation(animationSet);
        }
    }
}
