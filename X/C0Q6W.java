package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.asset.AssetIdMap;
import com.bytedance.android.livesdk.config.AudioBlackFrameOptConfig;
import com.bytedance.android.livesdk.config.FunctionType2Config;
import com.bytedance.android.livesdk.config.InteractGiftEmojiConfig;
import com.bytedance.android.livesdk.config.InteractGiftScoreLimitConfig;
import com.bytedance.android.livesdk.config.InteractiveSongMvCheckConfig;
import com.bytedance.android.livesdk.config.KtvAudioVolumeAnimConfig;
import com.bytedance.android.livesdk.config.LinkCastSettingConfig;
import com.bytedance.android.livesdk.config.LinkIntegrationGuideSimpleResConfig;
import com.bytedance.android.livesdk.config.LinkPaymentConfig;
import com.bytedance.android.livesdk.config.LiveBlurBgConfig;
import com.bytedance.android.livesdk.config.LiveFastMatchConfig;
import com.bytedance.android.livesdk.config.LiveFastMatchOptV2Config;
import com.bytedance.android.livesdk.config.LiveLinkOptConfig;
import com.bytedance.android.livesdk.config.LiveLinkmicDynamicConfig;
import com.bytedance.android.livesdk.config.LiveLinkmicDynamicIslandLayoutConfig;
import com.bytedance.android.livesdk.config.LiveMatrixInfoPageLynxConfig;
import com.bytedance.android.livesdk.config.LiveSaasAdminLinkmicPlayItemConfig;
import com.bytedance.android.livesdk.config.MultiLinkLayoutConfigLoadStrategy;
import com.bytedance.android.livesdk.config.MultiLinkModularOpenSetting;
import com.bytedance.android.livesdk.config.MuteFallbackConfig;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.PaidLinkmicStartPanelUrl;
import com.bytedance.android.livesdk.config.PlayModeStartPanelUrl;
import com.bytedance.android.livesdk.config.RoomBattleOptionalSwitch;
import com.bytedance.android.livesdk.config.SelfDisciplineLynxConfig;
import com.bytedance.android.livesdk.config.TeamFightLynxConfig;
import com.bytedance.android.livesdk.config.ThenKt;
import com.bytedance.android.livesdk.config.XplayH5MixConfig;
import com.bytedance.android.livesdk.config.XplayH5TestConfig;
import com.bytedance.android.livesdk.config.interact.BarrageGameCleanScreenConfig;
import com.bytedance.android.livesdk.config.link.InteractFrequencyConfig;
import com.bytedance.android.livesdk.model.PKSimpleAtmosphereAnimationUrl;
import com.bytedance.android.livesdk.model.PreInflateConfig;
import com.bytedance.android.livesdk.model.SpatialAudioListenerPositionConfig;
import com.bytedance.android.livesdk.model.SpatialAudioSpeakPositionConfig;
import com.bytedance.android.livesdkapi.model.AVMonitorLogConfig;
import com.bytedance.android.livesdkapi.model.AdventureLynxPanelConfig;
import com.bytedance.android.livesdkapi.model.MultiLinkMatchScreenConfig;
import com.bytedance.android.livesdkapi.model.PlayModeLynxPanelConfig;
import com.bytedance.android.livesdkapi.model.VideoDigitAvatarBgConfig;
import com.bytedance.android.livesdkapi.model.VideoTalkBgDeviceConfig;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.HamletLiveMediaMockConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0Q6W, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q6W {
    public static final ReadOnlyProperty A;
    public static final ReadOnlyProperty A0;
    public static final ReadOnlyProperty A1;
    public static final ReadOnlyProperty A2;
    public static final ReadOnlyProperty A3;
    public static final ReadOnlyProperty A4;
    public static final ReadOnlyProperty B;
    public static final ReadOnlyProperty B0;
    public static final ReadOnlyProperty B1;
    public static final ReadOnlyProperty B2;
    public static final ReadOnlyProperty B3;
    public static final ReadOnlyProperty B4;
    public static final ReadOnlyProperty C;
    public static final ReadOnlyProperty C0;
    public static final ReadOnlyProperty C1;
    public static final ReadOnlyProperty C2;
    public static final ReadOnlyProperty C3;
    public static final ReadOnlyProperty C4;
    public static final ReadOnlyProperty D;
    public static final ReadOnlyProperty D0;
    public static final ReadOnlyProperty D1;
    public static final ReadOnlyProperty D2;
    public static final ReadOnlyProperty D3;
    public static final ReadOnlyProperty D4;
    public static final ReadOnlyProperty E;
    public static final ReadOnlyProperty E0;
    public static final ReadOnlyProperty E1;
    public static final ReadOnlyProperty E2;
    public static final ReadOnlyProperty E3;
    public static final ReadOnlyProperty E4;
    public static final ReadOnlyProperty F;
    public static final ReadOnlyProperty F0;
    public static final ReadOnlyProperty F1;
    public static final ReadOnlyProperty F2;
    public static final ReadOnlyProperty F3;
    public static final ReadOnlyProperty F4;
    public static final ReadOnlyProperty G;
    public static final ReadOnlyProperty G0;
    public static final ReadOnlyProperty G1;
    public static final ReadOnlyProperty G2;
    public static final ReadOnlyProperty G3;
    public static final ReadOnlyProperty H;
    public static final ReadOnlyProperty H0;
    public static final ReadOnlyProperty H1;
    public static final ReadOnlyProperty H2;
    public static final ReadOnlyProperty H3;
    public static final ReadOnlyProperty I;
    public static final ReadOnlyProperty I0;
    public static final ReadOnlyProperty I1;
    public static final ReadOnlyProperty I2;
    public static final ReadOnlyProperty I3;

    /* renamed from: J, reason: collision with root package name */
    public static final ReadOnlyProperty f1997J;
    public static final ReadOnlyProperty J0;
    public static final ReadOnlyProperty J1;
    public static final ReadOnlyProperty J2;
    public static final ReadOnlyProperty J3;
    public static final ReadOnlyProperty K;
    public static final ReadOnlyProperty K0;
    public static final ReadOnlyProperty K1;
    public static final ReadOnlyProperty K2;
    public static final ReadOnlyProperty K3;
    public static final ReadOnlyProperty L;
    public static final ReadOnlyProperty L0;
    public static final ReadOnlyProperty L1;
    public static final ReadOnlyProperty L2;
    public static final ReadOnlyProperty L3;
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;
    public static final ReadOnlyProperty LJII;
    public static final ReadOnlyProperty LJIIIIZZ;
    public static final ReadOnlyProperty LJIIIZ;
    public static final ReadOnlyProperty LJIIJ;
    public static final ReadOnlyProperty LJIIJJI;
    public static final ReadOnlyProperty LJIIL;
    public static final List<String> LJIILIIL;
    public static final ReadOnlyProperty LJIILJJIL;
    public static final ReadOnlyProperty LJIILL;
    public static final ReadOnlyProperty LJIILLIIL;
    public static final ReadOnlyProperty LJIIZILJ;
    public static final ReadOnlyProperty LJIJ;
    public static final ReadOnlyProperty LJIJI;
    public static final ReadOnlyProperty LJIJJ;
    public static final ReadOnlyProperty LJIJJLI;
    public static final ReadOnlyProperty LJIL;
    public static final ReadOnlyProperty LJJ;
    public static final ReadOnlyProperty LJJI;
    public static final ReadOnlyProperty LJJIFFI;
    public static final ReadOnlyProperty LJJII;
    public static final ReadOnlyProperty LJJIII;
    public static final ReadOnlyProperty LJJIIJ;
    public static final ReadOnlyProperty LJJIIJZLJL;
    public static final ReadOnlyProperty LJJIIZ;
    public static final ReadOnlyProperty LJJIIZI;
    public static final ReadOnlyProperty LJJIJ;
    public static final ReadOnlyProperty LJJIJIIJI;
    public static final ReadOnlyProperty LJJIJIIJIL;
    public static final ReadOnlyProperty LJJIJIL;
    public static final ReadOnlyProperty LJJIJL;
    public static final ReadOnlyProperty LJJIJLIJ;
    public static final ReadOnlyProperty LJJIL;
    public static final ReadOnlyProperty LJJIZ;
    public static final ReadOnlyProperty LJJJ;
    public static final ReadOnlyProperty LJJJI;
    public static final ReadOnlyProperty LJJJIL;
    public static final ReadOnlyProperty LJJJJ;
    public static final ReadOnlyProperty LJJJJI;
    public static final ReadOnlyProperty LJJJJIZL;
    public static final ReadOnlyProperty LJJJJJ;
    public static final ReadOnlyProperty LJJJJJL;
    public static final ReadOnlyProperty LJJJJL;
    public static final ReadOnlyProperty LJJJJLI;
    public static final ReadOnlyProperty LJJJJLL;
    public static final ReadOnlyProperty LJJJJZ;
    public static final ReadOnlyProperty LJJJJZI;
    public static final ReadOnlyProperty LJJJLIIL;
    public static final ReadOnlyProperty LJJJLL;
    public static final ReadOnlyProperty LJJJLZIJ;
    public static final ReadOnlyProperty LJJJZ;
    public static final ReadOnlyProperty LJJL;
    public static final ReadOnlyProperty LJJLI;
    public static final ReadOnlyProperty LJJLIIIIJ;
    public static final ReadOnlyProperty LJJLIIIJ;
    public static final ReadOnlyProperty LJJLIIIJILLIZJL;
    public static final ReadOnlyProperty LJJLIIIJJI;
    public static final ReadOnlyProperty LJJLIIIJJIZ;
    public static final ReadOnlyProperty LJJLIIIJL;
    public static final ReadOnlyProperty LJJLIIIJLJLI;
    public static final ReadOnlyProperty LJJLIIIJLLLLLLLZ;
    public static final ReadOnlyProperty LJJLIIJ;
    public static final ReadOnlyProperty LJJLIL;
    public static final ReadOnlyProperty LJJLJ;
    public static final ReadOnlyProperty LJJLJLI;
    public static final ReadOnlyProperty LJJLL;
    public static final ReadOnlyProperty LJJZ;
    public static final ReadOnlyProperty LJJZZI;
    public static final ReadOnlyProperty LJJZZIII;
    public static final ReadOnlyProperty LJL;
    public static final ReadOnlyProperty LJLI;
    public static final ReadOnlyProperty LJLIIIL;
    public static final ReadOnlyProperty LJLIIL;
    public static final ReadOnlyProperty LJLIL;
    public static final ReadOnlyProperty LJLILLLLZI;
    public static final ReadOnlyProperty LJLJI;
    public static final ReadOnlyProperty LJLJJI;
    public static final ReadOnlyProperty LJLJJL;
    public static final ReadOnlyProperty LJLJJLL;
    public static final ReadOnlyProperty LJLJL;
    public static final ReadOnlyProperty LJLJLJ;
    public static final ReadOnlyProperty LJLJLLL;
    public static final ReadOnlyProperty LJLL;
    public static final ReadOnlyProperty LJLLI;
    public static final ReadOnlyProperty LJLLILLLL;
    public static final ReadOnlyProperty LJLLJ;
    public static final ReadOnlyProperty LJLLL;
    public static final ReadOnlyProperty LJLLLL;
    public static final ReadOnlyProperty LJLLLLLL;
    public static final ReadOnlyProperty LJLZ;
    public static final ReadOnlyProperty LJZ;
    public static final ReadOnlyProperty LJZI;
    public static final ReadOnlyProperty LJZL;
    public static final ReadOnlyProperty LL;
    public static final ReadOnlyProperty LLD;
    public static final ReadOnlyProperty LLF;
    public static final ReadOnlyProperty LLFF;
    public static final ReadOnlyProperty LLFFF;
    public static final ReadOnlyProperty LLFII;
    public static final ReadOnlyProperty LLFZ;
    public static final ReadOnlyProperty LLI;
    public static final ReadOnlyProperty LLIFFJFJJ;
    public static final ReadOnlyProperty LLII;
    public static final ReadOnlyProperty LLIIII;
    public static final ReadOnlyProperty LLIIIILZ;
    public static final ReadOnlyProperty LLIIIJ;
    public static final ReadOnlyProperty LLIIIL;
    public static final ReadOnlyProperty LLIIIZ;
    public static final ReadOnlyProperty LLIIJI;
    public static final ReadOnlyProperty LLIIJLIL;
    public static final ReadOnlyProperty LLIIL;
    public static final ReadOnlyProperty LLIILII;
    public static final ReadOnlyProperty LLIILZL;
    public static final ReadOnlyProperty LLIIZ;
    public static final ReadOnlyProperty LLIL;
    public static final ReadOnlyProperty LLILII;
    public static final ReadOnlyProperty LLILIL;
    public static final ReadOnlyProperty LLILL;
    public static final ReadOnlyProperty LLILLIZIL;
    public static final ReadOnlyProperty LLILLJJLI;
    public static final ReadOnlyProperty LLILLL;
    public static final ReadOnlyProperty LLILZ;
    public static final ReadOnlyProperty LLILZIL;
    public static final ReadOnlyProperty LLILZLL;
    public static final ReadOnlyProperty LLIZ;
    public static final ReadOnlyProperty LLIZLLLIL;
    public static final ReadOnlyProperty LLJ;
    public static final ReadOnlyProperty LLJI;
    public static final ReadOnlyProperty LLJIJIL;
    public static final ReadOnlyProperty LLJILJIL;
    public static final ReadOnlyProperty LLJILJILJ;
    public static final ReadOnlyProperty LLJILLL;
    public static final ReadOnlyProperty LLJJ;
    public static final ReadOnlyProperty LLJJI;
    public static final ReadOnlyProperty LLJJIII;
    public static final ReadOnlyProperty LLJJIJI;
    public static final ReadOnlyProperty LLJJIJIIJIL;
    public static final ReadOnlyProperty LLJJIJIL;
    public static final ReadOnlyProperty LLJJJ;
    public static final ReadOnlyProperty LLJJJIL;
    public static final ReadOnlyProperty LLJJJJ;
    public static final ReadOnlyProperty LLJJJJJIL;
    public static final ReadOnlyProperty LLJJJJLIIL;
    public static final ReadOnlyProperty LLJJL;
    public static final ReadOnlyProperty LLJJLIIIJLLLLLLLZ;
    public static final ReadOnlyProperty LLJL;
    public static final ReadOnlyProperty LLJLIL;
    public static final ReadOnlyProperty LLJLILLLLZIIL;
    public static final ReadOnlyProperty LLJLL;
    public static final ReadOnlyProperty LLJLLIL;
    public static final ReadOnlyProperty LLJLLL;
    public static final ReadOnlyProperty LLJZ;
    public static final ReadOnlyProperty LLJZIJLIL;
    public static final ReadOnlyProperty LLL;
    public static final ReadOnlyProperty LLLF;
    public static final ReadOnlyProperty LLLFF;
    public static final ReadOnlyProperty LLLFFI;
    public static final ReadOnlyProperty LLLFZ;
    public static final ReadOnlyProperty LLLI;
    public static final ReadOnlyProperty LLLII;
    public static final ReadOnlyProperty LLLIIII;
    public static final ReadOnlyProperty LLLIIIIL;
    public static final ReadOnlyProperty LLLIIIL;
    public static final ReadOnlyProperty LLLIIL;
    public static final ReadOnlyProperty LLLIILIL;
    public static final ReadOnlyProperty LLLIL;
    public static final ReadOnlyProperty LLLILZ;
    public static final ReadOnlyProperty LLLILZJ;
    public static final ReadOnlyProperty LLLILZLLLI;
    public static final ReadOnlyProperty LLLIZZ;
    public static final ReadOnlyProperty LLLJ;
    public static final ReadOnlyProperty LLLJIL;
    public static final ReadOnlyProperty LLLJL;
    public static final ReadOnlyProperty LLLL;
    public static final ReadOnlyProperty LLLLII;
    public static final ReadOnlyProperty LLLLIIIILLL;
    public static final ReadOnlyProperty LLLLIIL;
    public static final ReadOnlyProperty LLLLIILL;
    public static final ReadOnlyProperty LLLLIILLL;
    public static final ReadOnlyProperty LLLLIL;
    public static final ReadOnlyProperty LLLLILI;
    public static final ReadOnlyProperty LLLLJ;
    public static final ReadOnlyProperty LLLLJI;
    public static final ReadOnlyProperty LLLLL;
    public static final ReadOnlyProperty LLLLLIL;
    public static final ReadOnlyProperty LLLLLILLIL;
    public static final ReadOnlyProperty LLLLLJIL;
    public static final ReadOnlyProperty LLLLLJLJLL;
    public static final ReadOnlyProperty LLLLLL;
    public static final ReadOnlyProperty LLLLLLIL;
    public static final ReadOnlyProperty LLLLLLJ;
    public static final ReadOnlyProperty LLLLLLL;
    public static final ReadOnlyProperty LLLLLLLLL;
    public static final ReadOnlyProperty LLLLLLLLLL;
    public static final ReadOnlyProperty LLLLLLLZIL;
    public static final ReadOnlyProperty LLLLLLZ;
    public static final ReadOnlyProperty LLLLLLZZ;
    public static final ReadOnlyProperty LLLLLZ;
    public static final ReadOnlyProperty LLLLLZIL;
    public static final ReadOnlyProperty LLLLLZL;
    public static final ReadOnlyProperty LLLLZ;
    public static final ReadOnlyProperty LLLLZI;
    public static final ReadOnlyProperty LLLLZIL;
    public static final ReadOnlyProperty LLLLZLL;
    public static final ReadOnlyProperty LLLLZLLIL;
    public static final ReadOnlyProperty LLLLZLLLI;
    public static final ReadOnlyProperty LLLZ;
    public static final ReadOnlyProperty LLLZI;
    public static final ReadOnlyProperty LLLZIIL;
    public static final ReadOnlyProperty LLLZIL;
    public static final ReadOnlyProperty LLLZL;
    public static final ReadOnlyProperty LLLZLL;
    public static final ReadOnlyProperty LLLZLZ;
    public static final ReadOnlyProperty LLLZZ;
    public static final ReadOnlyProperty LLLZZIL;
    public static final ReadOnlyProperty LLZ;
    public static final ReadOnlyProperty LLZIL;
    public static final ReadOnlyProperty LLZILL;
    public static final ReadOnlyProperty LLZL;
    public static final ReadOnlyProperty LLZLI;
    public static final ReadOnlyProperty LLZLL;
    public static final ReadOnlyProperty LLZLLIL;
    public static final ReadOnlyProperty LLZLLLL;
    public static final ReadOnlyProperty LLZZ;
    public static final ReadOnlyProperty LLZZJLIL;
    public static final ReadOnlyProperty LLZZLLIL;
    public static final ReadOnlyProperty LLZZZIL;
    public static final ReadOnlyProperty LLZZZZ;
    public static final ReadOnlyProperty M;
    public static final ReadOnlyProperty M0;
    public static final ReadOnlyProperty M1;
    public static final ReadOnlyProperty M2;
    public static final ReadOnlyProperty M3;
    public static final ReadOnlyProperty N;
    public static final ReadOnlyProperty N0;
    public static final ReadOnlyProperty N1;
    public static final ReadOnlyProperty N2;
    public static final ReadOnlyProperty N3;

    /* renamed from: O, reason: collision with root package name */
    public static final ReadOnlyProperty f1998O;
    public static final ReadOnlyProperty O0;
    public static final ReadOnlyProperty O1;
    public static final ReadOnlyProperty O2;
    public static final ReadOnlyProperty O3;
    public static final ReadOnlyProperty P;
    public static final ReadOnlyProperty P0;
    public static final ReadOnlyProperty P1;
    public static final ReadOnlyProperty P2;
    public static final ReadOnlyProperty P3;
    public static final ReadOnlyProperty Q;
    public static final ReadOnlyProperty Q0;
    public static final ReadOnlyProperty Q1;
    public static final ReadOnlyProperty Q2;
    public static final ReadOnlyProperty Q3;
    public static final ReadOnlyProperty R;
    public static final ReadOnlyProperty R0;
    public static final ReadOnlyProperty R1;
    public static final ReadOnlyProperty R2;
    public static final ReadOnlyProperty R3;
    public static final ReadOnlyProperty S;
    public static final ReadOnlyProperty S0;
    public static final ReadOnlyProperty S1;
    public static final ReadOnlyProperty S2;
    public static final ReadOnlyProperty S3;
    public static final ReadOnlyProperty T;
    public static final ReadOnlyProperty T0;
    public static final ReadOnlyProperty T1;
    public static final ReadOnlyProperty T2;
    public static final ReadOnlyProperty T3;
    public static final ReadOnlyProperty U;
    public static final ReadOnlyProperty U0;
    public static final ReadOnlyProperty U1;
    public static final ReadOnlyProperty U2;
    public static final ReadOnlyProperty U3;
    public static final ReadOnlyProperty V;
    public static final ReadOnlyProperty V0;
    public static final ReadOnlyProperty V1;
    public static final ReadOnlyProperty V2;
    public static final ReadOnlyProperty V3;
    public static final ReadOnlyProperty W;
    public static final ReadOnlyProperty W0;
    public static final ReadOnlyProperty W1;
    public static final List<String> W2;
    public static final ReadOnlyProperty W3;

    /* renamed from: X, reason: collision with root package name */
    public static final ReadOnlyProperty f1999X;
    public static final ReadOnlyProperty X0;
    public static final ReadOnlyProperty X1;
    public static final ReadOnlyProperty X2;
    public static final ReadOnlyProperty X3;

    /* renamed from: Y, reason: collision with root package name */
    public static final ReadOnlyProperty f2000Y;
    public static final ReadOnlyProperty Y0;
    public static final ReadOnlyProperty Y1;
    public static final ReadOnlyProperty Y2;
    public static final ReadOnlyProperty Y3;
    public static final ReadOnlyProperty Z;
    public static final ReadOnlyProperty Z0;
    public static final ReadOnlyProperty Z1;
    public static final ReadOnlyProperty Z2;
    public static final ReadOnlyProperty Z3;
    public static final ReadOnlyProperty a;
    public static final ReadOnlyProperty a0;
    public static final ReadOnlyProperty a1;
    public static final ReadOnlyProperty a2;
    public static final ReadOnlyProperty a3;
    public static final ReadOnlyProperty a4;
    public static final ReadOnlyProperty b;
    public static final ReadOnlyProperty b0;
    public static final ReadOnlyProperty b1;
    public static final ReadOnlyProperty b2;
    public static final ReadOnlyProperty b3;
    public static final ReadOnlyProperty b4;
    public static final ReadOnlyProperty c;
    public static final ReadOnlyProperty c0;
    public static final ReadOnlyProperty c1;
    public static final ReadOnlyProperty c2;
    public static final ReadOnlyProperty c3;
    public static final ReadOnlyProperty c4;
    public static final ReadOnlyProperty d;
    public static final ReadOnlyProperty d0;
    public static final ReadOnlyProperty d1;
    public static final ReadOnlyProperty d2;
    public static final ReadOnlyProperty d3;
    public static final ReadOnlyProperty d4;
    public static final ReadOnlyProperty e;
    public static final ReadOnlyProperty e0;
    public static final ReadOnlyProperty e1;
    public static final ReadOnlyProperty e2;
    public static final ReadOnlyProperty e3;
    public static final ReadOnlyProperty e4;
    public static final ReadOnlyProperty f;
    public static final ReadOnlyProperty f0;
    public static final ReadOnlyProperty f1;
    public static final ReadOnlyProperty f2;
    public static final ReadOnlyProperty f3;
    public static final ReadOnlyProperty f4;
    public static final ReadOnlyProperty g;
    public static final ReadOnlyProperty g0;
    public static final ReadOnlyProperty g1;
    public static final ReadOnlyProperty g2;
    public static final ReadOnlyProperty g3;
    public static final ReadOnlyProperty g4;
    public static final ReadOnlyProperty h;
    public static final ReadOnlyProperty h0;
    public static final ReadOnlyProperty h1;
    public static final ReadOnlyProperty h2;
    public static final ReadOnlyProperty h3;
    public static final ReadOnlyProperty h4;
    public static final ReadOnlyProperty i;
    public static final ReadOnlyProperty i0;
    public static final ReadOnlyProperty i1;
    public static final ReadOnlyProperty i2;
    public static final ReadOnlyProperty i3;
    public static final ReadOnlyProperty i4;
    public static final ReadOnlyProperty j;
    public static final ReadOnlyProperty j0;
    public static final ReadOnlyProperty j1;
    public static final ReadOnlyProperty j2;
    public static final ReadOnlyProperty j3;
    public static final ReadOnlyProperty j4;
    public static final ReadOnlyProperty k;
    public static final ReadOnlyProperty k0;
    public static final ReadOnlyProperty k1;
    public static final ReadOnlyProperty k2;
    public static final ReadOnlyProperty k3;
    public static final ReadOnlyProperty k4;
    public static final ReadOnlyProperty l;
    public static final ReadOnlyProperty l0;
    public static final ReadOnlyProperty l1;
    public static final ReadOnlyProperty l2;
    public static final ReadOnlyProperty l3;
    public static final ReadOnlyProperty l4;

    /* renamed from: m, reason: collision with root package name */
    public static final ReadOnlyProperty f2001m;
    public static final ReadOnlyProperty m0;
    public static final ReadOnlyProperty m1;
    public static final ReadOnlyProperty m2;
    public static final ReadOnlyProperty m3;
    public static final ReadOnlyProperty m4;
    public static final ReadOnlyProperty n;
    public static final ReadOnlyProperty n0;
    public static final ReadOnlyProperty n1;
    public static final ReadOnlyProperty n2;
    public static final ReadOnlyProperty n3;
    public static final ReadOnlyProperty n4;
    public static final ReadOnlyProperty o;
    public static final ReadOnlyProperty o0;
    public static final ReadOnlyProperty o1;
    public static final ReadOnlyProperty o2;
    public static final ReadOnlyProperty o3;
    public static final ReadOnlyProperty o4;
    public static final ReadOnlyProperty p;
    public static final ReadOnlyProperty p0;
    public static final ReadOnlyProperty p1;
    public static final ReadOnlyProperty p2;
    public static final ReadOnlyProperty p3;
    public static final ReadOnlyProperty p4;
    public static final ReadOnlyProperty q;
    public static final ReadOnlyProperty q0;
    public static final ReadOnlyProperty q1;
    public static final ReadOnlyProperty q2;
    public static final ReadOnlyProperty q3;
    public static final ReadOnlyProperty q4;
    public static final ReadOnlyProperty r;
    public static final ReadOnlyProperty r0;
    public static final ReadOnlyProperty r1;
    public static final ReadOnlyProperty r2;
    public static final ReadOnlyProperty r3;
    public static final ReadOnlyProperty r4;
    public static final ReadOnlyProperty s;
    public static final ReadOnlyProperty s0;
    public static final ReadOnlyProperty s1;
    public static final ReadOnlyProperty s2;
    public static final ReadOnlyProperty s3;
    public static final ReadOnlyProperty s4;

    /* renamed from: t, reason: collision with root package name */
    public static final ReadOnlyProperty f2002t;
    public static final ReadOnlyProperty t0;
    public static final ReadOnlyProperty t1;
    public static final ReadOnlyProperty t2;
    public static final ReadOnlyProperty t3;
    public static final ReadOnlyProperty t4;
    public static final ReadOnlyProperty u;
    public static final ReadOnlyProperty u0;
    public static final ReadOnlyProperty u1;
    public static final ReadOnlyProperty u2;
    public static final ReadOnlyProperty u3;
    public static final ReadOnlyProperty u4;
    public static final ReadOnlyProperty v;
    public static final ReadOnlyProperty v0;
    public static final ReadOnlyProperty v1;
    public static final ReadOnlyProperty v2;
    public static final ReadOnlyProperty v3;
    public static final ReadOnlyProperty v4;
    public static final ReadOnlyProperty w;
    public static final ReadOnlyProperty w0;
    public static final ReadOnlyProperty w1;
    public static final ReadOnlyProperty w2;
    public static final ReadOnlyProperty w3;
    public static final ReadOnlyProperty w4;
    public static final ReadOnlyProperty x;
    public static final ReadOnlyProperty x0;
    public static final ReadOnlyProperty x1;
    public static final ReadOnlyProperty x2;
    public static final ReadOnlyProperty x3;
    public static final ReadOnlyProperty x4;
    public static final ReadOnlyProperty y;
    public static final ReadOnlyProperty y0;
    public static final ReadOnlyProperty y1;
    public static final ReadOnlyProperty y2;
    public static final ReadOnlyProperty y3;
    public static final ReadOnlyProperty y4;
    public static final ReadOnlyProperty z;
    public static final ReadOnlyProperty z0;
    public static final ReadOnlyProperty z1;
    public static final ReadOnlyProperty z2;
    public static final ReadOnlyProperty z3;
    public static final ReadOnlyProperty z4;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTILINK_LAYER_ENABLE_NITA_INFLATE", "getLIVE_MULTILINK_LAYER_ENABLE_NITA_INFLATE()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_BASE_COMMON_WINDOW_SUPPORT_VIDEO_POSITION_EXT_INFO", "getMULTI_LINK_BASE_COMMON_WINDOW_SUPPORT_VIDEO_POSITION_EXT_INFO()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_PC_HORIZONTAL_DISABLE_LINKMIC", "getMULTI_LINK_PC_HORIZONTAL_DISABLE_LINKMIC()Z", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_PC_HORIZONTAL_FEED_THEME_GONE", "getMULTI_LINK_PC_HORIZONTAL_FEED_THEME_GONE()Z", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TOOLBAR_BUTTON_DYNAMIC_ENABLE", "getLIVE_TOOLBAR_BUTTON_DYNAMIC_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl5);
        PropertyReference0Impl propertyReference0Impl6 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_BLUETOOTH_PERMISSION", "getMULTI_LINK_BLUETOOTH_PERMISSION()Z", 1);
        Reflection.property0(propertyReference0Impl6);
        PropertyReference0Impl propertyReference0Impl7 = new PropertyReference0Impl(C0Q6W.class, "MULTI_REVENUE_TRACE_LOG_ENABLE", "getMULTI_REVENUE_TRACE_LOG_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl7);
        PropertyReference0Impl propertyReference0Impl8 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_ENTER_ROOM_LOG_EXTRA_PARAMS", "getMULTI_LINK_ENTER_ROOM_LOG_EXTRA_PARAMS()Z", 1);
        Reflection.property0(propertyReference0Impl8);
        PropertyReference0Impl propertyReference0Impl9 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PAID_LINKMIC_INTEGRATION_ENABLE", "getLIVE_PAID_LINKMIC_INTEGRATION_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl9);
        PropertyReference0Impl propertyReference0Impl10 = new PropertyReference0Impl(C0Q6W.class, "KTV_SEI_SAFE_CHECK", "getKTV_SEI_SAFE_CHECK()Z", 1);
        Reflection.property0(propertyReference0Impl10);
        PropertyReference0Impl propertyReference0Impl11 = new PropertyReference0Impl(C0Q6W.class, "LIVE_BLOCK_REAL_NAME_VERIFY_JSB_CALLBACK", "getLIVE_BLOCK_REAL_NAME_VERIFY_JSB_CALLBACK()Z", 1);
        Reflection.property0(propertyReference0Impl11);
        PropertyReference0Impl propertyReference0Impl12 = new PropertyReference0Impl(C0Q6W.class, "LIVE_AUDIO_ANCHOR_SEND_NO_LINK_SEI", "getLIVE_AUDIO_ANCHOR_SEND_NO_LINK_SEI()Z", 1);
        Reflection.property0(propertyReference0Impl12);
        PropertyReference0Impl propertyReference0Impl13 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_ENTER_ROOM_LOG_KEYS", "getMULTI_LINK_ENTER_ROOM_LOG_KEYS()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl13);
        PropertyReference0Impl propertyReference0Impl14 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_PLAY_MODE_CONFIG_THEMED_COMPETITION", "getMULTI_LINK_PLAY_MODE_CONFIG_THEMED_COMPETITION()Z", 1);
        Reflection.property0(propertyReference0Impl14);
        PropertyReference0Impl propertyReference0Impl15 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_PLAY_MODE_CONFIG_SELF_DISCIPLINE", "getMULTI_LINK_PLAY_MODE_CONFIG_SELF_DISCIPLINE()Z", 1);
        Reflection.property0(propertyReference0Impl15);
        PropertyReference0Impl propertyReference0Impl16 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_PLAY_MODE_CONFIG_PAID_LINK", "getMULTI_LINK_PLAY_MODE_CONFIG_PAID_LINK()Z", 1);
        Reflection.property0(propertyReference0Impl16);
        PropertyReference0Impl propertyReference0Impl17 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CHANNEL_LINK_PUBLIC_STREAM_ENABLE", "getLIVE_CHANNEL_LINK_PUBLIC_STREAM_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl17);
        PropertyReference0Impl propertyReference0Impl18 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_SCENE_ENTER_ROOM_LOG", "getLIVE_MULTI_SCENE_ENTER_ROOM_LOG()Z", 1);
        Reflection.property0(propertyReference0Impl18);
        PropertyReference0Impl propertyReference0Impl19 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_ANCHOR_OPT_GROUP", "getINTERACT_ANCHOR_OPT_GROUP()I", 1);
        Reflection.property0(propertyReference0Impl19);
        PropertyReference0Impl propertyReference0Impl20 = new PropertyReference0Impl(C0Q6W.class, "ENABLE_LINK_PLUGIN_PRE_LOAD", "getENABLE_LINK_PLUGIN_PRE_LOAD()I", 1);
        Reflection.property0(propertyReference0Impl20);
        PropertyReference0Impl propertyReference0Impl21 = new PropertyReference0Impl(C0Q6W.class, "KTV_FAST_ENTER_ROOM_ENABLE", "getKTV_FAST_ENTER_ROOM_ENABLE()I", 1);
        Reflection.property0(propertyReference0Impl21);
        PropertyReference0Impl propertyReference0Impl22 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_EMOJI_DISABLE", "getLIVE_INTERACT_EMOJI_DISABLE()Z", 1);
        Reflection.property0(propertyReference0Impl22);
        PropertyReference0Impl propertyReference0Impl23 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TALK_ROOM_SUPPORT_ADMIN_OPERATE", "getLIVE_TALK_ROOM_SUPPORT_ADMIN_OPERATE()Z", 1);
        Reflection.property0(propertyReference0Impl23);
        PropertyReference0Impl propertyReference0Impl24 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_SCENE_ENTER_ROOM_SYNC_TO_FULL_LINK", "getLIVE_MULTI_SCENE_ENTER_ROOM_SYNC_TO_FULL_LINK()Z", 1);
        Reflection.property0(propertyReference0Impl24);
        PropertyReference0Impl propertyReference0Impl25 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_SCENE_PREVIEW_LOG", "getLIVE_MULTI_SCENE_PREVIEW_LOG()Z", 1);
        Reflection.property0(propertyReference0Impl25);
        PropertyReference0Impl propertyReference0Impl26 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_SCENE_PREVIEW_UI_LOG", "getLIVE_MULTI_SCENE_PREVIEW_UI_LOG()Z", 1);
        Reflection.property0(propertyReference0Impl26);
        PropertyReference0Impl propertyReference0Impl27 = new PropertyReference0Impl(C0Q6W.class, "VIDEO_KTV_UPDATE_RTC_PARAM_WHEN_SWITCH_CAMERA", "getVIDEO_KTV_UPDATE_RTC_PARAM_WHEN_SWITCH_CAMERA()Z", 1);
        Reflection.property0(propertyReference0Impl27);
        PropertyReference0Impl propertyReference0Impl28 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_TASK_ENABLE", "getLIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_TASK_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl28);
        PropertyReference0Impl propertyReference0Impl29 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_FPS", "getLIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_FPS()J", 1);
        Reflection.property0(propertyReference0Impl29);
        PropertyReference0Impl propertyReference0Impl30 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_LIVECORE_INTERFACE_REFACTOR", "getMULTI_LINK_LIVECORE_INTERFACE_REFACTOR()Z", 1);
        Reflection.property0(propertyReference0Impl30);
        PropertyReference0Impl propertyReference0Impl31 = new PropertyReference0Impl(C0Q6W.class, "TALK_ROOM_FULLLINK_DISABLE_LIST", "getTALK_ROOM_FULLLINK_DISABLE_LIST()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl31);
        PropertyReference0Impl propertyReference0Impl32 = new PropertyReference0Impl(C0Q6W.class, "TALK_ROOM_FULLLINK_GUEST_FALL_BACK_TO_ALOGGER", "getTALK_ROOM_FULLLINK_GUEST_FALL_BACK_TO_ALOGGER()Z", 1);
        Reflection.property0(propertyReference0Impl32);
        PropertyReference0Impl propertyReference0Impl33 = new PropertyReference0Impl(C0Q6W.class, "TALK_ROOM_FULLLINK_ONLY_ANCHOR_OR_LINK_GUEST", "getTALK_ROOM_FULLLINK_ONLY_ANCHOR_OR_LINK_GUEST()Z", 1);
        Reflection.property0(propertyReference0Impl33);
        PropertyReference0Impl propertyReference0Impl34 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_VOICE_WAVE_ENHANCE_STYLE", "getLIVE_LINKMIC_VOICE_WAVE_ENHANCE_STYLE()I", 1);
        Reflection.property0(propertyReference0Impl34);
        PropertyReference0Impl propertyReference0Impl35 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_BGM_NOT_STOP_SWITCH", "getLIVE_KTV_BGM_NOT_STOP_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl35);
        PropertyReference0Impl propertyReference0Impl36 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LYNX_SCHEMA_GUEST_HONOR_HALL", "getLIVE_LYNX_SCHEMA_GUEST_HONOR_HALL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl36);
        PropertyReference0Impl propertyReference0Impl37 = new PropertyReference0Impl(C0Q6W.class, "LIVE_GOLDEN_MIC_SPONSOR_BG", "getLIVE_GOLDEN_MIC_SPONSOR_BG()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl37);
        PropertyReference0Impl propertyReference0Impl38 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_GUEST_HONOR_ENTRY", "getLIVE_ENABLE_GUEST_HONOR_ENTRY()Z", 1);
        Reflection.property0(propertyReference0Impl38);
        PropertyReference0Impl propertyReference0Impl39 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_CHECK_TOP_ACTIVITY_WHEN_TARGET_PAGE_HIDE", "getINTERACT_CHECK_TOP_ACTIVITY_WHEN_TARGET_PAGE_HIDE()Z", 1);
        Reflection.property0(propertyReference0Impl39);
        PropertyReference0Impl propertyReference0Impl40 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CHAT_CHANNEL_STOP_AUDIO_CAPTURE_AFTER_MUTE", "getLIVE_CHAT_CHANNEL_STOP_AUDIO_CAPTURE_AFTER_MUTE()Z", 1);
        Reflection.property0(propertyReference0Impl40);
        PropertyReference0Impl propertyReference0Impl41 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CHANNEL_LINK_TRACE_UPLOAD_ENABLE", "getLIVE_CHANNEL_LINK_TRACE_UPLOAD_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl41);
        PropertyReference0Impl propertyReference0Impl42 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CHANNEL_LINK_ACTIVITY_PERMISSION_GUARANTOR_ENABLE", "getLIVE_CHANNEL_LINK_ACTIVITY_PERMISSION_GUARANTOR_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl42);
        PropertyReference0Impl propertyReference0Impl43 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VERTICAL_PRE_INFLATE", "getLIVE_VERTICAL_PRE_INFLATE()Lcom/bytedance/android/livesdk/model/PreInflateConfig;", 1);
        Reflection.property0(propertyReference0Impl43);
        PropertyReference0Impl propertyReference0Impl44 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_DISTRIBUTION_ENABLE", "getLIVE_LINKMIC_DISTRIBUTION_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl44);
        PropertyReference0Impl propertyReference0Impl45 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_INTEGRATION_GUIDE_RES", "getLIVE_LINK_INTEGRATION_GUIDE_RES()Lcom/bytedance/android/livesdk/config/LinkIntegrationGuideSimpleResConfig;", 1);
        Reflection.property0(propertyReference0Impl45);
        PropertyReference0Impl propertyReference0Impl46 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_SDK_ENABLE_TEXTURE_BUFFER_POOL", "getLIVE_LINK_SDK_ENABLE_TEXTURE_BUFFER_POOL()Z", 1);
        Reflection.property0(propertyReference0Impl46);
        PropertyReference0Impl propertyReference0Impl47 = new PropertyReference0Impl(C0Q6W.class, "LIVE_DYNAMIC_TOOLBAR_MODIFY_LINKMIC", "getLIVE_DYNAMIC_TOOLBAR_MODIFY_LINKMIC()Z", 1);
        Reflection.property0(propertyReference0Impl47);
        PropertyReference0Impl propertyReference0Impl48 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PAID_LIVE_ENABLE_VIDEO_TALK_ROOM", "getLIVE_PAID_LIVE_ENABLE_VIDEO_TALK_ROOM()Z", 1);
        Reflection.property0(propertyReference0Impl48);
        PropertyReference0Impl propertyReference0Impl49 = new PropertyReference0Impl(C0Q6W.class, "LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO", "getLIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO()F", 1);
        Reflection.property0(propertyReference0Impl49);
        PropertyReference0Impl propertyReference0Impl50 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_SDK_ENABLE_FRAME_BUFFER_POOL", "getLIVE_LINK_SDK_ENABLE_FRAME_BUFFER_POOL()Z", 1);
        Reflection.property0(propertyReference0Impl50);
        PropertyReference0Impl propertyReference0Impl51 = new PropertyReference0Impl(C0Q6W.class, "LIVE_BIG_PARTY_ENABLE_FAST_MATCH", "getLIVE_BIG_PARTY_ENABLE_FAST_MATCH()Z", 1);
        Reflection.property0(propertyReference0Impl51);
        PropertyReference0Impl propertyReference0Impl52 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_LINK_ENABLE_VIDEO_DIGIT_AVATAR", "getLIVE_MULTI_LINK_ENABLE_VIDEO_DIGIT_AVATAR()Z", 1);
        Reflection.property0(propertyReference0Impl52);
        PropertyReference0Impl propertyReference0Impl53 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PK_TO_VIDEO_CAMERA_DYNAMIC_VIDEO_STATE_BUGFIX", "getLIVE_PK_TO_VIDEO_CAMERA_DYNAMIC_VIDEO_STATE_BUGFIX()Z", 1);
        Reflection.property0(propertyReference0Impl53);
        PropertyReference0Impl propertyReference0Impl54 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTIMATE_CHAT_USE_NEW_PANEL", "getLIVE_INTIMATE_CHAT_USE_NEW_PANEL()Z", 1);
        Reflection.property0(propertyReference0Impl54);
        PropertyReference0Impl propertyReference0Impl55 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TALKROOM_FUNCTION_TYPE_BUGFIX_ENABLE", "getLIVE_TALKROOM_FUNCTION_TYPE_BUGFIX_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl55);
        PropertyReference0Impl propertyReference0Impl56 = new PropertyReference0Impl(C0Q6W.class, "LINK_LIST_INTERFACE_OPTIMIZE_ENABLE", "getLINK_LIST_INTERFACE_OPTIMIZE_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl56);
        PropertyReference0Impl propertyReference0Impl57 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_ACTIVITY_PERMISSION_GUARANTOR_ENABLE", "getINTERACT_ACTIVITY_PERMISSION_GUARANTOR_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl57);
        PropertyReference0Impl propertyReference0Impl58 = new PropertyReference0Impl(C0Q6W.class, "RELEASE_AV_PERMISSION_WHEN_CLOSE_NOTIFICATION_ON_BACKGROUND", "getRELEASE_AV_PERMISSION_WHEN_CLOSE_NOTIFICATION_ON_BACKGROUND()Z", 1);
        Reflection.property0(propertyReference0Impl58);
        PropertyReference0Impl propertyReference0Impl59 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_ANCHOR_MUTE_SELF", "getLIVE_ENABLE_ANCHOR_MUTE_SELF()Z", 1);
        Reflection.property0(propertyReference0Impl59);
        PropertyReference0Impl propertyReference0Impl60 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MEMORY_LEAK_FIX_ENABLE", "getLIVE_MEMORY_LEAK_FIX_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl60);
        PropertyReference0Impl propertyReference0Impl61 = new PropertyReference0Impl(C0Q6W.class, "LIVE_FORCE_UNMUTE_WHEN_VIDEO_TALK_FINISH", "getLIVE_FORCE_UNMUTE_WHEN_VIDEO_TALK_FINISH()Z", 1);
        Reflection.property0(propertyReference0Impl61);
        PropertyReference0Impl propertyReference0Impl62 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ANCHOR_START_RTC_UPDATE_OPEN", "getLIVE_ANCHOR_START_RTC_UPDATE_OPEN()Z", 1);
        Reflection.property0(propertyReference0Impl62);
        PropertyReference0Impl propertyReference0Impl63 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TALK_ROOMT_ENABLE_RESTRAT_AUDIO_CAPTURE_WHEN_RESUME", "getLIVE_TALK_ROOMT_ENABLE_RESTRAT_AUDIO_CAPTURE_WHEN_RESUME()Z", 1);
        Reflection.property0(propertyReference0Impl63);
        PropertyReference0Impl propertyReference0Impl64 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ANCHOR_START_RTC_UPDATE_OPEN_VOICE", "getLIVE_ANCHOR_START_RTC_UPDATE_OPEN_VOICE()Z", 1);
        Reflection.property0(propertyReference0Impl64);
        PropertyReference0Impl propertyReference0Impl65 = new PropertyReference0Impl(C0Q6W.class, "LIVE_AUDIO_LINK_INVITE_GUIDE_CONFIG_ANCHOR", "getLIVE_AUDIO_LINK_INVITE_GUIDE_CONFIG_ANCHOR()Lcom/bytedance/android/livesdkapi/model/LinkAudioInviteGuideConfig;", 1);
        Reflection.property0(propertyReference0Impl65);
        PropertyReference0Impl propertyReference0Impl66 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ANCHOR_AUDIO_SWITCH_OPTIMIZE", "getLIVE_ANCHOR_AUDIO_SWITCH_OPTIMIZE()Z", 1);
        Reflection.property0(propertyReference0Impl66);
        PropertyReference0Impl propertyReference0Impl67 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PLAYMODE_ENTRANCE_OPTIMIZE_ENABLE", "getLIVE_PLAYMODE_ENTRANCE_OPTIMIZE_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl67);
        PropertyReference0Impl propertyReference0Impl68 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_PLAYMODE_SELECT_PANEL_SCHEMA", "getLIVE_INTERACT_PLAYMODE_SELECT_PANEL_SCHEMA()Lcom/bytedance/android/livesdk/config/PlayModeStartPanelUrl;", 1);
        Reflection.property0(propertyReference0Impl68);
        PropertyReference0Impl propertyReference0Impl69 = new PropertyReference0Impl(C0Q6W.class, "ANCHOR_DATA_HANDOVER_BY_PK_IS_STOPENGINE", "getANCHOR_DATA_HANDOVER_BY_PK_IS_STOPENGINE()Z", 1);
        Reflection.property0(propertyReference0Impl69);
        PropertyReference0Impl propertyReference0Impl70 = new PropertyReference0Impl(C0Q6W.class, "LIVE_DIGIT_AVATAR_EXPERIENCE_OPTIMIZATION_SWITCH", "getLIVE_DIGIT_AVATAR_EXPERIENCE_OPTIMIZATION_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl70);
        PropertyReference0Impl propertyReference0Impl71 = new PropertyReference0Impl(C0Q6W.class, "LIVE_DIGIT_AVATAR_SLOW_FUNCTION_OPT", "getLIVE_DIGIT_AVATAR_SLOW_FUNCTION_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl71);
        PropertyReference0Impl propertyReference0Impl72 = new PropertyReference0Impl(C0Q6W.class, "LIVE_DIGIT_AVATAR_PUSH_BLACK_FRAME_OPT_SWITCH", "getLIVE_DIGIT_AVATAR_PUSH_BLACK_FRAME_OPT_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl72);
        PropertyReference0Impl propertyReference0Impl73 = new PropertyReference0Impl(C0Q6W.class, "LIVE_DYNAMIC_TOOLBAR_LINKMIC_DOUBLE_CHECK", "getLIVE_DYNAMIC_TOOLBAR_LINKMIC_DOUBLE_CHECK()Z", 1);
        Reflection.property0(propertyReference0Impl73);
        PropertyReference0Impl propertyReference0Impl74 = new PropertyReference0Impl(C0Q6W.class, "LIVE_DIGIT_AVATAR_READY_PUBLISH_STREAM_DELAY_TIME", "getLIVE_DIGIT_AVATAR_READY_PUBLISH_STREAM_DELAY_TIME()J", 1);
        Reflection.property0(propertyReference0Impl74);
        PropertyReference0Impl propertyReference0Impl75 = new PropertyReference0Impl(C0Q6W.class, "LIVE_DOUBLE_C_FULL_SETTING", "getLIVE_DOUBLE_C_FULL_SETTING()Z", 1);
        Reflection.property0(propertyReference0Impl75);
        PropertyReference0Impl propertyReference0Impl76 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_SUPPORTED_FORCE_SERVER_MIX", "getLIVE_LINK_SUPPORTED_FORCE_SERVER_MIX()Z", 1);
        Reflection.property0(propertyReference0Impl76);
        PropertyReference0Impl propertyReference0Impl77 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACTION_ENABLE_RTS_FIX_MIDEA_STATUS", "getLIVE_INTERACTION_ENABLE_RTS_FIX_MIDEA_STATUS()Z", 1);
        Reflection.property0(propertyReference0Impl77);
        PropertyReference0Impl propertyReference0Impl78 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_AUDIO_TEAM_FIGHT_TOOLBAR", "getLIVE_ENABLE_AUDIO_TEAM_FIGHT_TOOLBAR()Z", 1);
        Reflection.property0(propertyReference0Impl78);
        PropertyReference0Impl propertyReference0Impl79 = new PropertyReference0Impl(C0Q6W.class, "ENABLE_GUEST_LINK_AUTO_SILENCE_SETTING", "getENABLE_GUEST_LINK_AUTO_SILENCE_SETTING()Z", 1);
        Reflection.property0(propertyReference0Impl79);
        PropertyReference0Impl propertyReference0Impl80 = new PropertyReference0Impl(C0Q6W.class, "SEND_GIFT_TO_LINKER_SETTING", "getSEND_GIFT_TO_LINKER_SETTING()Lcom/bytedance/android/livesdk/config/SendGiftToLinkerSetting;", 1);
        Reflection.property0(propertyReference0Impl80);
        PropertyReference0Impl propertyReference0Impl81 = new PropertyReference0Impl(C0Q6W.class, "VIDEO_EQUAL_SWITCH_FREQUENCY_CONFIG", "getVIDEO_EQUAL_SWITCH_FREQUENCY_CONFIG()Lcom/bytedance/android/livesdk/config/link/InteractFrequencyConfig;", 1);
        Reflection.property0(propertyReference0Impl81);
        PropertyReference0Impl propertyReference0Impl82 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ANCHOR_APPLY_LIST_USE_WAITING_LIST", "getLIVE_ANCHOR_APPLY_LIST_USE_WAITING_LIST()Z", 1);
        Reflection.property0(propertyReference0Impl82);
        PropertyReference0Impl propertyReference0Impl83 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_TALK_INVITE_FRIENDS_INTERVAL", "getINTERACT_TALK_INVITE_FRIENDS_INTERVAL()I", 1);
        Reflection.property0(propertyReference0Impl83);
        PropertyReference0Impl propertyReference0Impl84 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_SHORT_VIDEO_INVITE_FRIEND_ANCHOR", "getLIVE_ENABLE_SHORT_VIDEO_INVITE_FRIEND_ANCHOR()I", 1);
        Reflection.property0(propertyReference0Impl84);
        PropertyReference0Impl propertyReference0Impl85 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_SHORT_VIDEO_INVITE_FRIEND_AUDIENCE", "getLIVE_ENABLE_SHORT_VIDEO_INVITE_FRIEND_AUDIENCE()I", 1);
        Reflection.property0(propertyReference0Impl85);
        PropertyReference0Impl propertyReference0Impl86 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_ANCHOR_INVITE_FRIENDS", "getLIVE_ENABLE_ANCHOR_INVITE_FRIENDS()Z", 1);
        Reflection.property0(propertyReference0Impl86);
        PropertyReference0Impl propertyReference0Impl87 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_AUDIENCE_INVITE_FRIENDS", "getLIVE_ENABLE_AUDIENCE_INVITE_FRIENDS()Z", 1);
        Reflection.property0(propertyReference0Impl87);
        PropertyReference0Impl propertyReference0Impl88 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_CAMERA_CLIENT_ENABLE", "getLIVE_KTV_CAMERA_CLIENT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl88);
        PropertyReference0Impl propertyReference0Impl89 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_CAMERA_ALL_ENABLE", "getLIVE_KTV_CAMERA_ALL_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl89);
        PropertyReference0Impl propertyReference0Impl90 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_KTV_PERFORMANCE_LIMIT", "getLIVE_VIDEO_KTV_PERFORMANCE_LIMIT()F", 1);
        Reflection.property0(propertyReference0Impl90);
        PropertyReference0Impl propertyReference0Impl91 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_POS_TAG_SCHEME", "getLIVE_LINKMIC_POS_TAG_SCHEME()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl91);
        PropertyReference0Impl propertyReference0Impl92 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_ROOM_VIDEO_PERFORMANCE_LIMIT", "getLIVE_KTV_ROOM_VIDEO_PERFORMANCE_LIMIT()F", 1);
        Reflection.property0(propertyReference0Impl92);
        PropertyReference0Impl propertyReference0Impl93 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TURN_ON_OPT_ENABLE", "getLIVE_TURN_ON_OPT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl93);
        PropertyReference0Impl propertyReference0Impl94 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CORE_DISABLE_LOCAL_RENDER_FRAME", "getLIVE_CORE_DISABLE_LOCAL_RENDER_FRAME()Z", 1);
        Reflection.property0(propertyReference0Impl94);
        PropertyReference0Impl propertyReference0Impl95 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_DEBOUNCE_MIX_STREAM_INTERVAL", "getLIVE_MULTI_DEBOUNCE_MIX_STREAM_INTERVAL()J", 1);
        Reflection.property0(propertyReference0Impl95);
        PropertyReference0Impl propertyReference0Impl96 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_AUDIO_CHAT_ROOM_AUTO_JOIN", "getLIVE_ENABLE_AUDIO_CHAT_ROOM_AUTO_JOIN()Z", 1);
        Reflection.property0(propertyReference0Impl96);
        PropertyReference0Impl propertyReference0Impl97 = new PropertyReference0Impl(C0Q6W.class, "LIVE_OPEN_FIX_VOICE_GUEST_CRASH", "getLIVE_OPEN_FIX_VOICE_GUEST_CRASH()Z", 1);
        Reflection.property0(propertyReference0Impl97);
        PropertyReference0Impl propertyReference0Impl98 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VOICE_CHAT_ROOM_BACKGROUND_RECOVER_ENABLE", "getLIVE_VOICE_CHAT_ROOM_BACKGROUND_RECOVER_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl98);
        PropertyReference0Impl propertyReference0Impl99 = new PropertyReference0Impl(C0Q6W.class, "LIVE_FAST_MATCH_SETTINGS", "getLIVE_FAST_MATCH_SETTINGS()Lcom/bytedance/android/livesdk/config/LiveFastMatchConfig;", 1);
        Reflection.property0(propertyReference0Impl99);
        PropertyReference0Impl propertyReference0Impl100 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ANCHOR_ONLY_JOIN_THROUGH_INVITE_SHOW", "getLIVE_ANCHOR_ONLY_JOIN_THROUGH_INVITE_SHOW()Z", 1);
        Reflection.property0(propertyReference0Impl100);
        PropertyReference0Impl propertyReference0Impl101 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_APPLY_PERMISSION_DIALOG", "getLIVE_ENABLE_APPLY_PERMISSION_DIALOG()Z", 1);
        Reflection.property0(propertyReference0Impl101);
        PropertyReference0Impl propertyReference0Impl102 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SWITCH_GUEST_SEND_GIFT", "getLIVE_SWITCH_GUEST_SEND_GIFT()Z", 1);
        Reflection.property0(propertyReference0Impl102);
        PropertyReference0Impl propertyReference0Impl103 = new PropertyReference0Impl(C0Q6W.class, "LIVE_GUEST_SEND_GIFT_RULE", "getLIVE_GUEST_SEND_GIFT_RULE()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl103);
        PropertyReference0Impl propertyReference0Impl104 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CLEAR_GUEST_VALUE", "getLIVE_CLEAR_GUEST_VALUE()Z", 1);
        Reflection.property0(propertyReference0Impl104);
        PropertyReference0Impl propertyReference0Impl105 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ALLOW_ADMIN_OPERATE_AUDIENCE_FOR_ANCHOR", "getLIVE_ALLOW_ADMIN_OPERATE_AUDIENCE_FOR_ANCHOR()Z", 1);
        Reflection.property0(propertyReference0Impl105);
        PropertyReference0Impl propertyReference0Impl106 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VOICE_CHAT_PRE_ONLINE_SWITCH_ENABLE", "getLIVE_VOICE_CHAT_PRE_ONLINE_SWITCH_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl106);
        PropertyReference0Impl propertyReference0Impl107 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_SETTING_PLAY_PANEL_ENABLE", "getLIVE_KTV_SETTING_PLAY_PANEL_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl107);
        PropertyReference0Impl propertyReference0Impl108 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_ORDER_SING_AUDIO", "getLIVE_MULTI_ORDER_SING_AUDIO()Z", 1);
        Reflection.property0(propertyReference0Impl108);
        PropertyReference0Impl propertyReference0Impl109 = new PropertyReference0Impl(C0Q6W.class, "LIVE_GUEST_BATTLE_DISABLE_DATACENTER_OBSERVE_UI_LAYOUT_CHANGE", "getLIVE_GUEST_BATTLE_DISABLE_DATACENTER_OBSERVE_UI_LAYOUT_CHANGE()Z", 1);
        Reflection.property0(propertyReference0Impl109);
        PropertyReference0Impl propertyReference0Impl110 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTILINK_MODULAR_OPEN_SETTING", "getLIVE_MULTILINK_MODULAR_OPEN_SETTING()Lcom/bytedance/android/livesdk/config/MultiLinkModularOpenSetting;", 1);
        Reflection.property0(propertyReference0Impl110);
        PropertyReference0Impl propertyReference0Impl111 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VOICE_CHAT_AUDIENCE_SHOW_PRE_ONLINE", "getLIVE_VOICE_CHAT_AUDIENCE_SHOW_PRE_ONLINE()Z", 1);
        Reflection.property0(propertyReference0Impl111);
        PropertyReference0Impl propertyReference0Impl112 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_OPT_CONFIG", "getLIVE_LINK_OPT_CONFIG()Lcom/bytedance/android/livesdk/config/LiveLinkOptConfig;", 1);
        Reflection.property0(propertyReference0Impl112);
        PropertyReference0Impl propertyReference0Impl113 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_DYNAMIC_WINDOW", "getLIVE_ENABLE_DYNAMIC_WINDOW()Z", 1);
        Reflection.property0(propertyReference0Impl113);
        PropertyReference0Impl propertyReference0Impl114 = new PropertyReference0Impl(C0Q6W.class, "LINK_PAYMENT_CONFIG", "getLINK_PAYMENT_CONFIG()Lcom/bytedance/android/livesdk/config/LinkPaymentConfig;", 1);
        Reflection.property0(propertyReference0Impl114);
        PropertyReference0Impl propertyReference0Impl115 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_EQUAL_TALK_ROOM", "getLIVE_ENABLE_EQUAL_TALK_ROOM()Z", 1);
        Reflection.property0(propertyReference0Impl115);
        PropertyReference0Impl propertyReference0Impl116 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_COMPONENT_BLOCK_REVERSE_AB", "getLIVE_KTV_COMPONENT_BLOCK_REVERSE_AB()Z", 1);
        Reflection.property0(propertyReference0Impl116);
        PropertyReference0Impl propertyReference0Impl117 = new PropertyReference0Impl(C0Q6W.class, "TEMP_FIX_SHARE_CALLBACK", "getTEMP_FIX_SHARE_CALLBACK()Z", 1);
        Reflection.property0(propertyReference0Impl117);
        PropertyReference0Impl propertyReference0Impl118 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SEPARATE_SUBSCRIBE_BADGE", "getLIVE_SEPARATE_SUBSCRIBE_BADGE()I", 1);
        Reflection.property0(propertyReference0Impl118);
        PropertyReference0Impl propertyReference0Impl119 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_SINGING_RECORD_AB_CONFIG", "getLIVE_KTV_SINGING_RECORD_AB_CONFIG()Z", 1);
        Reflection.property0(propertyReference0Impl119);
        PropertyReference0Impl propertyReference0Impl120 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_TALK_ROOM_ANCHOR_FEEDBACK", "getLIVE_ENABLE_TALK_ROOM_ANCHOR_FEEDBACK()Z", 1);
        Reflection.property0(propertyReference0Impl120);
        PropertyReference0Impl propertyReference0Impl121 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_TALK_ROOM_AUDIENCE_FEEDBACK", "getLIVE_ENABLE_TALK_ROOM_AUDIENCE_FEEDBACK()Z", 1);
        Reflection.property0(propertyReference0Impl121);
        PropertyReference0Impl propertyReference0Impl122 = new PropertyReference0Impl(C0Q6W.class, "VIDEO_ANCHOR_APPLY_REASON_ENABLE", "getVIDEO_ANCHOR_APPLY_REASON_ENABLE()I", 1);
        Reflection.property0(propertyReference0Impl122);
        PropertyReference0Impl propertyReference0Impl123 = new PropertyReference0Impl(C0Q6W.class, "VOICE_ANCHOR_APPLY_REASON_ENABLE", "getVOICE_ANCHOR_APPLY_REASON_ENABLE()I", 1);
        Reflection.property0(propertyReference0Impl123);
        PropertyReference0Impl propertyReference0Impl124 = new PropertyReference0Impl(C0Q6W.class, "VOICE_AUDIENCE_APPLY_REASON_ENABLE", "getVOICE_AUDIENCE_APPLY_REASON_ENABLE()I", 1);
        Reflection.property0(propertyReference0Impl124);
        PropertyReference0Impl propertyReference0Impl125 = new PropertyReference0Impl(C0Q6W.class, "VIDEO_AUDIENCE_APPLY_REASON_ENABLE", "getVIDEO_AUDIENCE_APPLY_REASON_ENABLE()I", 1);
        Reflection.property0(propertyReference0Impl125);
        PropertyReference0Impl propertyReference0Impl126 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ANCHOR_APPLY_SORT_ENABLE", "getLIVE_ANCHOR_APPLY_SORT_ENABLE()I", 1);
        Reflection.property0(propertyReference0Impl126);
        PropertyReference0Impl propertyReference0Impl127 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VOICE_CHAT_ROOM_SHORT_VIDEO_SWITCH_ENABLE", "getLIVE_VOICE_CHAT_ROOM_SHORT_VIDEO_SWITCH_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl127);
        PropertyReference0Impl propertyReference0Impl128 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_ANCHOR_CAMERA_ENABLE", "getLIVE_KTV_ANCHOR_CAMERA_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl128);
        PropertyReference0Impl propertyReference0Impl129 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_OPUS_ENALBE", "getLIVE_KTV_OPUS_ENALBE()Z", 1);
        Reflection.property0(propertyReference0Impl129);
        PropertyReference0Impl propertyReference0Impl130 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_OPUS_ENALBE_LOCAL_TEST", "getLIVE_KTV_OPUS_ENALBE_LOCAL_TEST()Z", 1);
        Reflection.property0(propertyReference0Impl130);
        PropertyReference0Impl propertyReference0Impl131 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_KTV_ENABLE", "getLIVE_VIDEO_KTV_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl131);
        PropertyReference0Impl propertyReference0Impl132 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TALK_ROOM_RANK_USER_SCORE", "getLIVE_TALK_ROOM_RANK_USER_SCORE()Z", 1);
        Reflection.property0(propertyReference0Impl132);
        PropertyReference0Impl propertyReference0Impl133 = new PropertyReference0Impl(C0Q6W.class, "LIVE_WAITING_LIST_USE_EVENT_INFO", "getLIVE_WAITING_LIST_USE_EVENT_INFO()Z", 1);
        Reflection.property0(propertyReference0Impl133);
        PropertyReference0Impl propertyReference0Impl134 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PAID_LINK_ADD_PRICE_FIX_SWITCH", "getLIVE_PAID_LINK_ADD_PRICE_FIX_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl134);
        PropertyReference0Impl propertyReference0Impl135 = new PropertyReference0Impl(C0Q6W.class, "LIVE_AUDIO_RESOLUTION_OPT", "getLIVE_AUDIO_RESOLUTION_OPT()Lcom/bytedance/android/livesdk/config/AudioBlackFrameOptConfig;", 1);
        Reflection.property0(propertyReference0Impl135);
        PropertyReference0Impl propertyReference0Impl136 = new PropertyReference0Impl(C0Q6W.class, "VOICE_CHAT_FASTMATCH_ENABLE", "getVOICE_CHAT_FASTMATCH_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl136);
        PropertyReference0Impl propertyReference0Impl137 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_XPLAY_CLEAN_SCREEN_CONFIG", "getLIVE_INTERACT_XPLAY_CLEAN_SCREEN_CONFIG()Lcom/bytedance/android/livesdk/config/interact/BarrageGameCleanScreenConfig;", 1);
        Reflection.property0(propertyReference0Impl137);
        PropertyReference0Impl propertyReference0Impl138 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_AV_MONITOR_LOG_CONFIG", "getMULTI_LINK_AV_MONITOR_LOG_CONFIG()Lcom/bytedance/android/livesdkapi/model/AVMonitorLogConfig;", 1);
        Reflection.property0(propertyReference0Impl138);
        PropertyReference0Impl propertyReference0Impl139 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TALKROOM_FUNCTION_TYPE_OPTIMIZE", "getLIVE_TALKROOM_FUNCTION_TYPE_OPTIMIZE()Z", 1);
        Reflection.property0(propertyReference0Impl139);
        PropertyReference0Impl propertyReference0Impl140 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PK_KICK_OUT_RESET_AFTER_END_SUCCESS", "getLIVE_PK_KICK_OUT_RESET_AFTER_END_SUCCESS()Z", 1);
        Reflection.property0(propertyReference0Impl140);
        PropertyReference0Impl propertyReference0Impl141 = new PropertyReference0Impl(C0Q6W.class, "LIVE_BIG_PARTY_FAST_MATCH_AND_STRONG_REACH_AUDIO_APPLY", "getLIVE_BIG_PARTY_FAST_MATCH_AND_STRONG_REACH_AUDIO_APPLY()Z", 1);
        Reflection.property0(propertyReference0Impl141);
        PropertyReference0Impl propertyReference0Impl142 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PAID_LIVE_ENABLE_LINKMIC", "getLIVE_PAID_LIVE_ENABLE_LINKMIC()Z", 1);
        Reflection.property0(propertyReference0Impl142);
        PropertyReference0Impl propertyReference0Impl143 = new PropertyReference0Impl(C0Q6W.class, "LIVE_COMMENT_INTERACT_APPLY", "getLIVE_COMMENT_INTERACT_APPLY()Z", 1);
        Reflection.property0(propertyReference0Impl143);
        PropertyReference0Impl propertyReference0Impl144 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PLAYER_SMOOTH_ENTER_ROOM", "getLIVE_PLAYER_SMOOTH_ENTER_ROOM()Lcom/bytedance/android/livesdkapi/model/LivePlayerSmoothEnterRoomConfig;", 1);
        Reflection.property0(propertyReference0Impl144);
        PropertyReference0Impl propertyReference0Impl145 = new PropertyReference0Impl(C0Q6W.class, "FASTMATCH_OPTIMIZE_V2_ENABLE", "getFASTMATCH_OPTIMIZE_V2_ENABLE()Lcom/bytedance/android/livesdk/config/LiveFastMatchOptV2Config;", 1);
        Reflection.property0(propertyReference0Impl145);
        PropertyReference0Impl propertyReference0Impl146 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_USER_INFO_CENTER_ATTACH_REPEAT_FIX", "getLIVE_LINK_USER_INFO_CENTER_ATTACH_REPEAT_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl146);
        PropertyReference0Impl propertyReference0Impl147 = new PropertyReference0Impl(C0Q6W.class, "LiveGiftGLOptimize", "getLiveGiftGLOptimize()Z", 1);
        Reflection.property0(propertyReference0Impl147);
        PropertyReference0Impl propertyReference0Impl148 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_GL_FLYMIC_GIFT", "getINTERACT_GL_FLYMIC_GIFT()Z", 1);
        Reflection.property0(propertyReference0Impl148);
        PropertyReference0Impl propertyReference0Impl149 = new PropertyReference0Impl(C0Q6W.class, "ROOM_BATTLE_OPTIONAL_SWITCH", "getROOM_BATTLE_OPTIONAL_SWITCH()Lcom/bytedance/android/livesdk/config/RoomBattleOptionalSwitch;", 1);
        Reflection.property0(propertyReference0Impl149);
        PropertyReference0Impl propertyReference0Impl150 = new PropertyReference0Impl(C0Q6W.class, "ENABLE_LINK_BEAUTY", "getENABLE_LINK_BEAUTY()Z", 1);
        Reflection.property0(propertyReference0Impl150);
        PropertyReference0Impl propertyReference0Impl151 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_THEME_CONFIG", "getLIVE_VIDEO_THEME_CONFIG()Lcom/bytedance/android/livesdkapi/model/VoiceLiveThemeConfig;", 1);
        Reflection.property0(propertyReference0Impl151);
        PropertyReference0Impl propertyReference0Impl152 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_PLAY_STATUS_NAME", "getLIVE_LINKMIC_PLAY_STATUS_NAME()Ljava/util/Map;", 1);
        Reflection.property0(propertyReference0Impl152);
        PropertyReference0Impl propertyReference0Impl153 = new PropertyReference0Impl(C0Q6W.class, "LINK_ROOM_BATTLE_ENTER_RESULT_ANIM_ENABLE", "getLINK_ROOM_BATTLE_ENTER_RESULT_ANIM_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl153);
        PropertyReference0Impl propertyReference0Impl154 = new PropertyReference0Impl(C0Q6W.class, "ASSET_ANIM_ID_MAP", "getASSET_ANIM_ID_MAP()Lcom/bytedance/android/livesdk/asset/AssetIdMap;", 1);
        Reflection.property0(propertyReference0Impl154);
        PropertyReference0Impl propertyReference0Impl155 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_AUDIENCE_MICDRESS_ENTRY_SWITCH", "getINTERACT_AUDIENCE_MICDRESS_ENTRY_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl155);
        PropertyReference0Impl propertyReference0Impl156 = new PropertyReference0Impl(C0Q6W.class, "AUDIO_EQUAL_ANCHOR_CHANGE_POSITION_ENABLE", "getAUDIO_EQUAL_ANCHOR_CHANGE_POSITION_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl156);
        PropertyReference0Impl propertyReference0Impl157 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_CAN_SHOW_POSITION_NAME_IN_FEED", "getMULTI_LINK_CAN_SHOW_POSITION_NAME_IN_FEED()Z", 1);
        Reflection.property0(propertyReference0Impl157);
        PropertyReference0Impl propertyReference0Impl158 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_AUDIENCE_RTC_RENDER_YUV_OPT", "getMULTI_LINK_AUDIENCE_RTC_RENDER_YUV_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl158);
        PropertyReference0Impl propertyReference0Impl159 = new PropertyReference0Impl(C0Q6W.class, "LIST_USER_VERSION_CONFIG", "getLIST_USER_VERSION_CONFIG()Lcom/bytedance/android/livesdk/config/ListUserVersionConfig;", 1);
        Reflection.property0(propertyReference0Impl159);
        PropertyReference0Impl propertyReference0Impl160 = new PropertyReference0Impl(C0Q6W.class, "LINK_ANIM_VOLUME_OPT", "getLINK_ANIM_VOLUME_OPT()I", 1);
        Reflection.property0(propertyReference0Impl160);
        PropertyReference0Impl propertyReference0Impl161 = new PropertyReference0Impl(C0Q6W.class, "ENABLE_BITMAP_CROP", "getENABLE_BITMAP_CROP()Z", 1);
        Reflection.property0(propertyReference0Impl161);
        PropertyReference0Impl propertyReference0Impl162 = new PropertyReference0Impl(C0Q6W.class, "LINK_DISTRIBUTION_CONFIG", "getLINK_DISTRIBUTION_CONFIG()Ljava/util/Map;", 1);
        Reflection.property0(propertyReference0Impl162);
        PropertyReference0Impl propertyReference0Impl163 = new PropertyReference0Impl(C0Q6W.class, "VIDEO_TALK_AUDIO_STREAM_ENABLE", "getVIDEO_TALK_AUDIO_STREAM_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl163);
        PropertyReference0Impl propertyReference0Impl164 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_DATA_MERGE_SEI_POSITION_DEFAULT_OPT", "getMULTI_LINK_DATA_MERGE_SEI_POSITION_DEFAULT_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl164);
        PropertyReference0Impl propertyReference0Impl165 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_1v8_FIRST_EMPTY_OPT", "getMULTI_LINK_1v8_FIRST_EMPTY_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl165);
        PropertyReference0Impl propertyReference0Impl166 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_HAMLET_AVTAR_FIRST_EMPTY_OPT", "getMULTI_LINK_HAMLET_AVTAR_FIRST_EMPTY_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl166);
        PropertyReference0Impl propertyReference0Impl167 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_BASE_COMMON_WINDOW_LAYER_ANCHOR_MEDIA_TYPE_OPT", "getMULTI_LINK_BASE_COMMON_WINDOW_LAYER_ANCHOR_MEDIA_TYPE_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl167);
        PropertyReference0Impl propertyReference0Impl168 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_BASE_COMMON_WINDOW_UI_LAYOUT_SUPPORT_LIST", "getMULTI_LINK_BASE_COMMON_WINDOW_UI_LAYOUT_SUPPORT_LIST()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl168);
        PropertyReference0Impl propertyReference0Impl169 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_COMMON_WINDOW_LAYOUT_CONFIG_LOAD_STRATEGY", "getMULTI_LINK_COMMON_WINDOW_LAYOUT_CONFIG_LOAD_STRATEGY()Lcom/bytedance/android/livesdk/config/MultiLinkLayoutConfigLoadStrategy;", 1);
        Reflection.property0(propertyReference0Impl169);
        PropertyReference0Impl propertyReference0Impl170 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_BASE_COMMON_WINDOW_FEED_VIEW_DISPLAY_WHEN_GUEST_LIST_READY", "getMULTI_LINK_BASE_COMMON_WINDOW_FEED_VIEW_DISPLAY_WHEN_GUEST_LIST_READY()Z", 1);
        Reflection.property0(propertyReference0Impl170);
        PropertyReference0Impl propertyReference0Impl171 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_MATCH_SCREEN_RIGHT_MARGIN_OPT", "getMULTI_LINK_MATCH_SCREEN_RIGHT_MARGIN_OPT()Lcom/bytedance/android/livesdkapi/model/MultiLinkMatchScreenConfig;", 1);
        Reflection.property0(propertyReference0Impl171);
        PropertyReference0Impl propertyReference0Impl172 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_PREPARE_WAITING_LIST_VIP_BADGE_FIX", "getMULTI_LINK_PREPARE_WAITING_LIST_VIP_BADGE_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl172);
        PropertyReference0Impl propertyReference0Impl173 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_RENDER_WIDGET_ACCESSIBILITY_OPT", "getMULTI_LINK_RENDER_WIDGET_ACCESSIBILITY_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl173);
        PropertyReference0Impl propertyReference0Impl174 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_LYNXVIEW_WINDOW_MANAGER_ENABLE", "getMULTI_LINK_LYNXVIEW_WINDOW_MANAGER_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl174);
        PropertyReference0Impl propertyReference0Impl175 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_SEAT_RECYCLERVIEW_FIXED_SIZE_OPT", "getMULTI_LINK_SEAT_RECYCLERVIEW_FIXED_SIZE_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl175);
        PropertyReference0Impl propertyReference0Impl176 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_ITEM_DIFFER_BUGFIX", "getMULTI_LINK_ITEM_DIFFER_BUGFIX()Z", 1);
        Reflection.property0(propertyReference0Impl176);
        PropertyReference0Impl propertyReference0Impl177 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_ITEM_DIFFER_PAID_LINK_BUGFIX", "getMULTI_LINK_ITEM_DIFFER_PAID_LINK_BUGFIX()Z", 1);
        Reflection.property0(propertyReference0Impl177);
        PropertyReference0Impl propertyReference0Impl178 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_APPLY_LIST_PERMIT_REMOVE_ITEM_OPT", "getMULTI_LINK_APPLY_LIST_PERMIT_REMOVE_ITEM_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl178);
        PropertyReference0Impl propertyReference0Impl179 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_BASE_COMMON_WINDOW_DYNAMIC_TALK_DISABLE_THEME", "getMULTI_LINK_BASE_COMMON_WINDOW_DYNAMIC_TALK_DISABLE_THEME()Z", 1);
        Reflection.property0(propertyReference0Impl179);
        PropertyReference0Impl propertyReference0Impl180 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_LIVE_PLAYER_VIDEO_SIZE_CHANGED_OPT", "getMULTI_LINK_LIVE_PLAYER_VIDEO_SIZE_CHANGED_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl180);
        PropertyReference0Impl propertyReference0Impl181 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_LIVE_PLAYER_LAYOUT_SIZE_CHANGED_OPT", "getMULTI_LINK_LIVE_PLAYER_LAYOUT_SIZE_CHANGED_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl181);
        PropertyReference0Impl propertyReference0Impl182 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_VOICE_CHAT_SEI_UPDATE_LAYOUT", "getMULTI_LINK_VOICE_CHAT_SEI_UPDATE_LAYOUT()Z", 1);
        Reflection.property0(propertyReference0Impl182);
        PropertyReference0Impl propertyReference0Impl183 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_VOICE_CHAT_SWITCH_LAYOUT_FAILED_TO_1v8", "getMULTI_LINK_VOICE_CHAT_SWITCH_LAYOUT_FAILED_TO_1v8()Z", 1);
        Reflection.property0(propertyReference0Impl183);
        PropertyReference0Impl propertyReference0Impl184 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_VOICE_CHAT_SWITH_LAYOUT_CHECK_VALID", "getMULTI_LINK_VOICE_CHAT_SWITH_LAYOUT_CHECK_VALID()Z", 1);
        Reflection.property0(propertyReference0Impl184);
        PropertyReference0Impl propertyReference0Impl185 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_AUDIENCE_PERMISSION_GUARANTOR_ENABLE", "getINTERACT_AUDIENCE_PERMISSION_GUARANTOR_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl185);
        PropertyReference0Impl propertyReference0Impl186 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_BASE_COMMON_WINDOW_ADAPTE_SCREEN_CAST_ENABLE", "getMULTI_LINK_BASE_COMMON_WINDOW_ADAPTE_SCREEN_CAST_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl186);
        PropertyReference0Impl propertyReference0Impl187 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_VOICE_CHAT_FEED_VIEW_ENABLE_DYNAMIC_WIDGET", "getMULTI_LINK_VOICE_CHAT_FEED_VIEW_ENABLE_DYNAMIC_WIDGET()Z", 1);
        Reflection.property0(propertyReference0Impl187);
        PropertyReference0Impl propertyReference0Impl188 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_FEED_VIEW_UNSELECTED_OPT", "getMULTI_LINK_FEED_VIEW_UNSELECTED_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl188);
        PropertyReference0Impl propertyReference0Impl189 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PREVIEW_USE_MULTI_LINK_WIDGET", "getLIVE_PREVIEW_USE_MULTI_LINK_WIDGET()Z", 1);
        Reflection.property0(propertyReference0Impl189);
        PropertyReference0Impl propertyReference0Impl190 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_LINK_PREVIEW_FORCE_LIST_V2_MIC_ROOM", "getLIVE_MULTI_LINK_PREVIEW_FORCE_LIST_V2_MIC_ROOM()Z", 1);
        Reflection.property0(propertyReference0Impl190);
        PropertyReference0Impl propertyReference0Impl191 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PREVIEW_MULTI_LINK_WIDGET_UPDATE_UI_LAYOUT_ENABLE_DELAY", "getLIVE_PREVIEW_MULTI_LINK_WIDGET_UPDATE_UI_LAYOUT_ENABLE_DELAY()Lcom/bytedance/android/livesdkapi/model/com/bytedance/android/livesdk/config/LivePreviewMultiLinkDelayConfig;", 1);
        Reflection.property0(propertyReference0Impl191);
        PropertyReference0Impl propertyReference0Impl192 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PREVIEW_MULTI_LINK_WIDGET_TRY_LOAD_BY_ROOM", "getLIVE_PREVIEW_MULTI_LINK_WIDGET_TRY_LOAD_BY_ROOM()Z", 1);
        Reflection.property0(propertyReference0Impl192);
        PropertyReference0Impl propertyReference0Impl193 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PREVIEW_MULTI_LINK_WIDGET_TRY_LOAD_BY_ROOM_FOR_RADIO", "getLIVE_PREVIEW_MULTI_LINK_WIDGET_TRY_LOAD_BY_ROOM_FOR_RADIO()Z", 1);
        Reflection.property0(propertyReference0Impl193);
        PropertyReference0Impl propertyReference0Impl194 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PREVIEW_LOAD_COMMON_WIDGET_OPT", "getLIVE_PREVIEW_LOAD_COMMON_WIDGET_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl194);
        PropertyReference0Impl propertyReference0Impl195 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_VIDEO_CHAT_FEED_VIEW_ENABLE_DYNAMIC_WIDGET", "getMULTI_LINK_VIDEO_CHAT_FEED_VIEW_ENABLE_DYNAMIC_WIDGET()Z", 1);
        Reflection.property0(propertyReference0Impl195);
        PropertyReference0Impl propertyReference0Impl196 = new PropertyReference0Impl(C0Q6W.class, "GUEST_BATTLE_UPGRADE_SWITCH", "getGUEST_BATTLE_UPGRADE_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl196);
        PropertyReference0Impl propertyReference0Impl197 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ORDER_SING_MV_LOOP_TIME", "getLIVE_ORDER_SING_MV_LOOP_TIME()I", 1);
        Reflection.property0(propertyReference0Impl197);
        PropertyReference0Impl propertyReference0Impl198 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ORDER_SING_MV_CHECK_CONFIG", "getLIVE_ORDER_SING_MV_CHECK_CONFIG()Lcom/bytedance/android/livesdk/config/InteractiveSongMvCheckConfig;", 1);
        Reflection.property0(propertyReference0Impl198);
        PropertyReference0Impl propertyReference0Impl199 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ORDER_SING_MV_ENABLE_SEEK", "getLIVE_ORDER_SING_MV_ENABLE_SEEK()Z", 1);
        Reflection.property0(propertyReference0Impl199);
        PropertyReference0Impl propertyReference0Impl200 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ORDER_SING_MV_MASK_VIEW_DEFAULT_VISIBLE", "getLIVE_ORDER_SING_MV_MASK_VIEW_DEFAULT_VISIBLE()Z", 1);
        Reflection.property0(propertyReference0Impl200);
        PropertyReference0Impl propertyReference0Impl201 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SHAKE_ENABLE_GALILEO", "getLIVE_SHAKE_ENABLE_GALILEO()I", 1);
        Reflection.property0(propertyReference0Impl201);
        PropertyReference0Impl propertyReference0Impl202 = new PropertyReference0Impl(C0Q6W.class, "VIDEO_TALK_REMEMBER_CAMERA", "getVIDEO_TALK_REMEMBER_CAMERA()Z", 1);
        Reflection.property0(propertyReference0Impl202);
        PropertyReference0Impl propertyReference0Impl203 = new PropertyReference0Impl(C0Q6W.class, "LIVE_AUDIENCE_VIDEO_TALK_ROOM_KTV_REFACT_ENABLE", "getLIVE_AUDIENCE_VIDEO_TALK_ROOM_KTV_REFACT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl203);
        PropertyReference0Impl propertyReference0Impl204 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_C_POSITION_CLIENT_SWITCH_OPEN", "getLIVE_VIDEO_C_POSITION_CLIENT_SWITCH_OPEN()Z", 1);
        Reflection.property0(propertyReference0Impl204);
        PropertyReference0Impl propertyReference0Impl205 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VOICE_C_POSITION_CLIENT_SWITCH_OPEN", "getLIVE_VOICE_C_POSITION_CLIENT_SWITCH_OPEN()Z", 1);
        Reflection.property0(propertyReference0Impl205);
        PropertyReference0Impl propertyReference0Impl206 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_AVATAR_PERFORMANCE_LIMIT_GUEST", "getLIVE_VIDEO_AVATAR_PERFORMANCE_LIMIT_GUEST()F", 1);
        Reflection.property0(propertyReference0Impl206);
        PropertyReference0Impl propertyReference0Impl207 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_AVATAR_CLIENT_SWITCH_OPEN", "getLIVE_VIDEO_AVATAR_CLIENT_SWITCH_OPEN()Z", 1);
        Reflection.property0(propertyReference0Impl207);
        PropertyReference0Impl propertyReference0Impl208 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_AVATAR_PERFORMANCE_LIMIT_ANCHOR", "getLIVE_VIDEO_AVATAR_PERFORMANCE_LIMIT_ANCHOR()F", 1);
        Reflection.property0(propertyReference0Impl208);
        PropertyReference0Impl propertyReference0Impl209 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_INTERACT_EMOJI_ENABLE", "getLIVE_LINK_INTERACT_EMOJI_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl209);
        PropertyReference0Impl propertyReference0Impl210 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_LIVE_DIALOG_ACCESS_FIX", "getLIVE_KTV_LIVE_DIALOG_ACCESS_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl210);
        PropertyReference0Impl propertyReference0Impl211 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_ROOM_AVATAR_PERFORMANCE_LIMIT", "getLIVE_KTV_ROOM_AVATAR_PERFORMANCE_LIMIT()F", 1);
        Reflection.property0(propertyReference0Impl211);
        PropertyReference0Impl propertyReference0Impl212 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_USE_NEW_PANEL_FOR_LITE", "getLIVE_INTERACT_USE_NEW_PANEL_FOR_LITE()Z", 1);
        Reflection.property0(propertyReference0Impl212);
        PropertyReference0Impl propertyReference0Impl213 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_TALK_BG_DEVICE_CONFIG", "getLIVE_VIDEO_TALK_BG_DEVICE_CONFIG()Lcom/bytedance/android/livesdkapi/model/VideoTalkBgDeviceConfig;", 1);
        Reflection.property0(propertyReference0Impl213);
        PropertyReference0Impl propertyReference0Impl214 = new PropertyReference0Impl(C0Q6W.class, "VIDEO_TALK_ROOM_STREAM_MIXER_USER_THREAD_LOCAL_MAP", "getVIDEO_TALK_ROOM_STREAM_MIXER_USER_THREAD_LOCAL_MAP()[Ljava/lang/Integer;", 1);
        Reflection.property0(propertyReference0Impl214);
        PropertyReference0Impl propertyReference0Impl215 = new PropertyReference0Impl(C0Q6W.class, "VOICE_CHAT_ROOM_STREAM_MIXER_USER_THREAD_LOCAL_MAP", "getVOICE_CHAT_ROOM_STREAM_MIXER_USER_THREAD_LOCAL_MAP()[Ljava/lang/Integer;", 1);
        Reflection.property0(propertyReference0Impl215);
        PropertyReference0Impl propertyReference0Impl216 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INVITE_GUIDE_ANIM_REPEAT_COUNT", "getLIVE_INVITE_GUIDE_ANIM_REPEAT_COUNT()I", 1);
        Reflection.property0(propertyReference0Impl216);
        PropertyReference0Impl propertyReference0Impl217 = new PropertyReference0Impl(C0Q6W.class, "LINK_MULTI_SEAT_WIDGET_COMPONENT_AUDIO_CLEAR_ANIM", "getLINK_MULTI_SEAT_WIDGET_COMPONENT_AUDIO_CLEAR_ANIM()Z", 1);
        Reflection.property0(propertyReference0Impl217);
        PropertyReference0Impl propertyReference0Impl218 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_VOLUME_ANIM_CONFIG", "getLIVE_KTV_VOLUME_ANIM_CONFIG()Lcom/bytedance/android/livesdk/config/KtvAudioVolumeAnimConfig;", 1);
        Reflection.property0(propertyReference0Impl218);
        PropertyReference0Impl propertyReference0Impl219 = new PropertyReference0Impl(C0Q6W.class, "LIVE_AUDIO_LINK_INVITE_GUIDE_CONFIG_AUDIENCE", "getLIVE_AUDIO_LINK_INVITE_GUIDE_CONFIG_AUDIENCE()Lcom/bytedance/android/livesdkapi/model/LinkAudioInviteGuideConfig;", 1);
        Reflection.property0(propertyReference0Impl219);
        PropertyReference0Impl propertyReference0Impl220 = new PropertyReference0Impl(C0Q6W.class, "LIVE_DIGIT_AVATAR_RECOGNITION_OPEN_CAMERA_ENABLE", "getLIVE_DIGIT_AVATAR_RECOGNITION_OPEN_CAMERA_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl220);
        PropertyReference0Impl propertyReference0Impl221 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_AVATAR_BG_CONFIG", "getLIVE_VIDEO_AVATAR_BG_CONFIG()Lcom/bytedance/android/livesdkapi/model/VideoDigitAvatarBgConfig;", 1);
        Reflection.property0(propertyReference0Impl221);
        PropertyReference0Impl propertyReference0Impl222 = new PropertyReference0Impl(C0Q6W.class, "LIVE_DIGIT_AVATAR_EFFECT_CALLBACK_TIME_OUT", "getLIVE_DIGIT_AVATAR_EFFECT_CALLBACK_TIME_OUT()J", 1);
        Reflection.property0(propertyReference0Impl222);
        PropertyReference0Impl propertyReference0Impl223 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_GUEST_CLEAN_SCREEN_OPTIMIZE", "getLIVE_LINK_GUEST_CLEAN_SCREEN_OPTIMIZE()Z", 1);
        Reflection.property0(propertyReference0Impl223);
        PropertyReference0Impl propertyReference0Impl224 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_AUDIENCE_SWITCH_CAMERA", "getINTERACT_AUDIENCE_SWITCH_CAMERA()Z", 1);
        Reflection.property0(propertyReference0Impl224);
        PropertyReference0Impl propertyReference0Impl225 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PAID_QUEUE_PERMIT_BUTTON_REFRESH_ENABLE", "getLIVE_PAID_QUEUE_PERMIT_BUTTON_REFRESH_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl225);
        PropertyReference0Impl propertyReference0Impl226 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MATRIX_SUPPORT_CUR_APP", "getLIVE_MATRIX_SUPPORT_CUR_APP()Z", 1);
        Reflection.property0(propertyReference0Impl226);
        PropertyReference0Impl propertyReference0Impl227 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_MIX_INVALID_SEI_ENABLE", "getLIVE_VIDEO_MIX_INVALID_SEI_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl227);
        PropertyReference0Impl propertyReference0Impl228 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_CHALLENGE_THEME_ID", "getLIVE_KTV_CHALLENGE_THEME_ID()J", 1);
        Reflection.property0(propertyReference0Impl228);
        PropertyReference0Impl propertyReference0Impl229 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PLAYER_LAYOUT_OPT_V1", "getLIVE_PLAYER_LAYOUT_OPT_V1()Z", 1);
        Reflection.property0(propertyReference0Impl229);
        PropertyReference0Impl propertyReference0Impl230 = new PropertyReference0Impl(C0Q6W.class, "LINK_CAST_SETTING_CONFIG_MAP", "getLINK_CAST_SETTING_CONFIG_MAP()Ljava/util/Map;", 1);
        Reflection.property0(propertyReference0Impl230);
        PropertyReference0Impl propertyReference0Impl231 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_SECURITY_CHECK_ENABLE", "getLIVE_LINK_SECURITY_CHECK_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl231);
        PropertyReference0Impl propertyReference0Impl232 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_SECURITY_CHECK_ONLINE_LIST", "getLIVE_LINK_SECURITY_CHECK_ONLINE_LIST()Z", 1);
        Reflection.property0(propertyReference0Impl232);
        PropertyReference0Impl propertyReference0Impl233 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SOCIAL_MATRIX_PAGE_CONFIG", "getLIVE_SOCIAL_MATRIX_PAGE_CONFIG()Lcom/bytedance/android/livesdk/config/LiveMatrixInfoPageLynxConfig;", 1);
        Reflection.property0(propertyReference0Impl233);
        PropertyReference0Impl propertyReference0Impl234 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_AUDIENCE_USE_NEW_APPLY_PANEL", "getLIVE_INTERACT_AUDIENCE_USE_NEW_APPLY_PANEL()Z", 1);
        Reflection.property0(propertyReference0Impl234);
        PropertyReference0Impl propertyReference0Impl235 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SELF_DISCIPLINE_LIKE_EFFECT_URL", "getLIVE_SELF_DISCIPLINE_LIKE_EFFECT_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl235);
        PropertyReference0Impl propertyReference0Impl236 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_XPLAY_MIX_FRAME_DETECT_DELAY", "getLIVE_INTERACT_XPLAY_MIX_FRAME_DETECT_DELAY()I", 1);
        Reflection.property0(propertyReference0Impl236);
        PropertyReference0Impl propertyReference0Impl237 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_XPLAY_MIX_FRAME_REINIT_ENABLE", "getLIVE_INTERACT_XPLAY_MIX_FRAME_REINIT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl237);
        PropertyReference0Impl propertyReference0Impl238 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_XPLAY_MIX_FRAME_REINIT_COUNT_LIMIT", "getLIVE_INTERACT_XPLAY_MIX_FRAME_REINIT_COUNT_LIMIT()I", 1);
        Reflection.property0(propertyReference0Impl238);
        PropertyReference0Impl propertyReference0Impl239 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_XPLAY_SWITCH_SCENE_DELAY", "getLIVE_INTERACT_XPLAY_SWITCH_SCENE_DELAY()J", 1);
        Reflection.property0(propertyReference0Impl239);
        PropertyReference0Impl propertyReference0Impl240 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_XPLAY_FIRST_PRIORITY_GUEST_UPDATE_GAP_TIME", "getLIVE_INTERACT_XPLAY_FIRST_PRIORITY_GUEST_UPDATE_GAP_TIME()J", 1);
        Reflection.property0(propertyReference0Impl240);
        PropertyReference0Impl propertyReference0Impl241 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_LINK_GAME_DYNAMIC_WINDOW_GUEST_DEFAULT_VISIBLE", "getLIVE_MULTI_LINK_GAME_DYNAMIC_WINDOW_GUEST_DEFAULT_VISIBLE()Z", 1);
        Reflection.property0(propertyReference0Impl241);
        PropertyReference0Impl propertyReference0Impl242 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_LINK_GAME_DYNAMIC_WINDOW_ENABLE_SHOW_DEFAULT_GUEST", "getLIVE_MULTI_LINK_GAME_DYNAMIC_WINDOW_ENABLE_SHOW_DEFAULT_GUEST()Z", 1);
        Reflection.property0(propertyReference0Impl242);
        PropertyReference0Impl propertyReference0Impl243 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_LINK_APPLY_VIDEO_KEEP_CLIENT_INTERCEPT", "getLIVE_MULTI_LINK_APPLY_VIDEO_KEEP_CLIENT_INTERCEPT()Z", 1);
        Reflection.property0(propertyReference0Impl243);
        PropertyReference0Impl propertyReference0Impl244 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_XPLAY_LAYOUT_OPTIMIZE", "getLIVE_INTERACT_XPLAY_LAYOUT_OPTIMIZE()Z", 1);
        Reflection.property0(propertyReference0Impl244);
        PropertyReference0Impl propertyReference0Impl245 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ANCHOR_ENABLE_VIDEO_MOCK_PUSH_STREAM", "getLIVE_ANCHOR_ENABLE_VIDEO_MOCK_PUSH_STREAM()Z", 1);
        Reflection.property0(propertyReference0Impl245);
        PropertyReference0Impl propertyReference0Impl246 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_MIDI_FEEDBACK_PANEL_SHOW_TIME", "getLIVE_KTV_MIDI_FEEDBACK_PANEL_SHOW_TIME()J", 1);
        Reflection.property0(propertyReference0Impl246);
        PropertyReference0Impl propertyReference0Impl247 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CHALLENGE_THEME_ID", "getLIVE_CHALLENGE_THEME_ID()J", 1);
        Reflection.property0(propertyReference0Impl247);
        PropertyReference0Impl propertyReference0Impl248 = new PropertyReference0Impl(C0Q6W.class, "VIDEO_CAMERA_AGORA_OPT_ENABLE", "getVIDEO_CAMERA_AGORA_OPT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl248);
        PropertyReference0Impl propertyReference0Impl249 = new PropertyReference0Impl(C0Q6W.class, "LIVE_DISABLE_RTC_SEI_FOR_MULTI_CHORUS", "getLIVE_DISABLE_RTC_SEI_FOR_MULTI_CHORUS()Z", 1);
        Reflection.property0(propertyReference0Impl249);
        PropertyReference0Impl propertyReference0Impl250 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_RTC_SEI_FOR_VIDEO_TALK_ROOM", "getLIVE_ENABLE_RTC_SEI_FOR_VIDEO_TALK_ROOM()Z", 1);
        Reflection.property0(propertyReference0Impl250);
        PropertyReference0Impl propertyReference0Impl251 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_RTC_SEI_FOR_AUDIO", "getLIVE_ENABLE_RTC_SEI_FOR_AUDIO()Z", 1);
        Reflection.property0(propertyReference0Impl251);
        PropertyReference0Impl propertyReference0Impl252 = new PropertyReference0Impl(C0Q6W.class, "LIVE_RTC_BLACK_FRAME_VIDEO_CAPTURE_DEVICE_CHANGE_POLLING_TIME", "getLIVE_RTC_BLACK_FRAME_VIDEO_CAPTURE_DEVICE_CHANGE_POLLING_TIME()J", 1);
        Reflection.property0(propertyReference0Impl252);
        PropertyReference0Impl propertyReference0Impl253 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_SING_PATH_REPORT", "getLIVE_KTV_SING_PATH_REPORT()Z", 1);
        Reflection.property0(propertyReference0Impl253);
        PropertyReference0Impl propertyReference0Impl254 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_RETRY_COUNT", "getLIVE_KTV_RETRY_COUNT()I", 1);
        Reflection.property0(propertyReference0Impl254);
        PropertyReference0Impl propertyReference0Impl255 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CONTROL_CLIENT_MIX_STREAM_CONFIG", "getLIVE_CONTROL_CLIENT_MIX_STREAM_CONFIG()Z", 1);
        Reflection.property0(propertyReference0Impl255);
        PropertyReference0Impl propertyReference0Impl256 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM", "getLIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM()Z", 1);
        Reflection.property0(propertyReference0Impl256);
        PropertyReference0Impl propertyReference0Impl257 = new PropertyReference0Impl(C0Q6W.class, "VIDEO_TALK_SPATIAL_AUDIO_POSITION_INTERVAL", "getVIDEO_TALK_SPATIAL_AUDIO_POSITION_INTERVAL()I", 1);
        Reflection.property0(propertyReference0Impl257);
        PropertyReference0Impl propertyReference0Impl258 = new PropertyReference0Impl(C0Q6W.class, "VOICE_SPATIAL_AUDIO_POSITION_INTERVAL", "getVOICE_SPATIAL_AUDIO_POSITION_INTERVAL()I", 1);
        Reflection.property0(propertyReference0Impl258);
        PropertyReference0Impl propertyReference0Impl259 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SEI_UPDATE_INTERVAL", "getLIVE_SEI_UPDATE_INTERVAL()J", 1);
        Reflection.property0(propertyReference0Impl259);
        PropertyReference0Impl propertyReference0Impl260 = new PropertyReference0Impl(C0Q6W.class, "LINK_INTERCEPT_DISPOSED_ROOMS", "getLINK_INTERCEPT_DISPOSED_ROOMS()Z", 1);
        Reflection.property0(propertyReference0Impl260);
        PropertyReference0Impl propertyReference0Impl261 = new PropertyReference0Impl(C0Q6W.class, "TALK_ROOM_RTC_SEI_ENABLE", "getTALK_ROOM_RTC_SEI_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl261);
        PropertyReference0Impl propertyReference0Impl262 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INVITE_LINK_MIC_WITHOUT_PAYMENT", "getLIVE_INVITE_LINK_MIC_WITHOUT_PAYMENT()Z", 1);
        Reflection.property0(propertyReference0Impl262);
        PropertyReference0Impl propertyReference0Impl263 = new PropertyReference0Impl(C0Q6W.class, "VOICE_CHAT_ROOM_INTERACT_MODE_ENABLE", "getVOICE_CHAT_ROOM_INTERACT_MODE_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl263);
        PropertyReference0Impl propertyReference0Impl264 = new PropertyReference0Impl(C0Q6W.class, "VOICE_CHAT_ROOM_UPDATE_QUERIER_OPT", "getVOICE_CHAT_ROOM_UPDATE_QUERIER_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl264);
        PropertyReference0Impl propertyReference0Impl265 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_VIDEO_TEAM_FIGHT_TOOLBAR", "getLIVE_ENABLE_VIDEO_TEAM_FIGHT_TOOLBAR()Z", 1);
        Reflection.property0(propertyReference0Impl265);
        PropertyReference0Impl propertyReference0Impl266 = new PropertyReference0Impl(C0Q6W.class, "SEI_DUPLICATE_REMOVE_ENABLE", "getSEI_DUPLICATE_REMOVE_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl266);
        PropertyReference0Impl propertyReference0Impl267 = new PropertyReference0Impl(C0Q6W.class, "ANCHOR_SEI_UPDATE_ENABLE", "getANCHOR_SEI_UPDATE_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl267);
        PropertyReference0Impl propertyReference0Impl268 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_DYNAMIC_CONFIG", "getLIVE_LINKMIC_DYNAMIC_CONFIG()Lcom/bytedance/android/livesdk/config/LiveLinkmicDynamicConfig;", 1);
        Reflection.property0(propertyReference0Impl268);
        PropertyReference0Impl propertyReference0Impl269 = new PropertyReference0Impl(C0Q6W.class, "MULTILINK_USE_NEW_PERMISSION_TIMON", "getMULTILINK_USE_NEW_PERMISSION_TIMON()Z", 1);
        Reflection.property0(propertyReference0Impl269);
        PropertyReference0Impl propertyReference0Impl270 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_DYNAMIC_WIDGET_NOTIFY_WHEN_OBSERVE_REGIST", "getLIVE_LINKMIC_DYNAMIC_WIDGET_NOTIFY_WHEN_OBSERVE_REGIST()Z", 1);
        Reflection.property0(propertyReference0Impl270);
        PropertyReference0Impl propertyReference0Impl271 = new PropertyReference0Impl(C0Q6W.class, "LIVE_STAR_WISH_OPEN_PANEL_SCHEMA", "getLIVE_STAR_WISH_OPEN_PANEL_SCHEMA()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl271);
        PropertyReference0Impl propertyReference0Impl272 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_SDK_VIDEO_FRAME_LOG_FREQUENCY_CONTROL_SIZE", "getLIVE_LINK_SDK_VIDEO_FRAME_LOG_FREQUENCY_CONTROL_SIZE()I", 1);
        Reflection.property0(propertyReference0Impl272);
        PropertyReference0Impl propertyReference0Impl273 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_DEBOUNCE_MIX_STREAM", "getLIVE_MULTI_DEBOUNCE_MIX_STREAM()Z", 1);
        Reflection.property0(propertyReference0Impl273);
        PropertyReference0Impl propertyReference0Impl274 = new PropertyReference0Impl(C0Q6W.class, "LIVE_NEW_AUDIENCE_ZERO_LINKMIC_EMPTY_MIC_SEAT", "getLIVE_NEW_AUDIENCE_ZERO_LINKMIC_EMPTY_MIC_SEAT()Z", 1);
        Reflection.property0(propertyReference0Impl274);
        PropertyReference0Impl propertyReference0Impl275 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PC_LANDSCAPE_CAN_SHOW_EMTPY_MIC_SEAT", "getLIVE_PC_LANDSCAPE_CAN_SHOW_EMTPY_MIC_SEAT()Z", 1);
        Reflection.property0(propertyReference0Impl275);
        PropertyReference0Impl propertyReference0Impl276 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_WAITING_OR_ONLINE_DISABLE_SHAKE_FAST_MATCH", "getLIVE_LINKMIC_WAITING_OR_ONLINE_DISABLE_SHAKE_FAST_MATCH()Z", 1);
        Reflection.property0(propertyReference0Impl276);
        PropertyReference0Impl propertyReference0Impl277 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_DEFAULT_UNSILENCE_DOUBLE_CHECK", "getLIVE_LINKMIC_DEFAULT_UNSILENCE_DOUBLE_CHECK()Z", 1);
        Reflection.property0(propertyReference0Impl277);
        PropertyReference0Impl propertyReference0Impl278 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_MIDI_SENSE_ENHANCE", "getLIVE_KTV_MIDI_SENSE_ENHANCE()I", 1);
        Reflection.property0(propertyReference0Impl278);
        PropertyReference0Impl propertyReference0Impl279 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_COMPONENT_MIDI_SENSE_ENHANCE", "getLIVE_KTV_COMPONENT_MIDI_SENSE_ENHANCE()I", 1);
        Reflection.property0(propertyReference0Impl279);
        PropertyReference0Impl propertyReference0Impl280 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SELF_DISCIPLINE_DISCONNECT_INTERCEPT", "getLIVE_SELF_DISCIPLINE_DISCONNECT_INTERCEPT()Z", 1);
        Reflection.property0(propertyReference0Impl280);
        PropertyReference0Impl propertyReference0Impl281 = new PropertyReference0Impl(C0Q6W.class, "LIVE_NEW_GIFT_SCORE_INTERACT_VIEW", "getLIVE_NEW_GIFT_SCORE_INTERACT_VIEW()Z", 1);
        Reflection.property0(propertyReference0Impl281);
        PropertyReference0Impl propertyReference0Impl282 = new PropertyReference0Impl(C0Q6W.class, "LIVE_QUICK_INTERACT_MAX_QUEUE", "getLIVE_QUICK_INTERACT_MAX_QUEUE()I", 1);
        Reflection.property0(propertyReference0Impl282);
        PropertyReference0Impl propertyReference0Impl283 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTILINK_MICSEAT_FAST_GIFT_AB", "getLIVE_MULTILINK_MICSEAT_FAST_GIFT_AB()I", 1);
        Reflection.property0(propertyReference0Impl283);
        PropertyReference0Impl propertyReference0Impl284 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_LOOP_GIFT_SCORE_ANIMATION", "getLIVE_ENABLE_LOOP_GIFT_SCORE_ANIMATION()Z", 1);
        Reflection.property0(propertyReference0Impl284);
        PropertyReference0Impl propertyReference0Impl285 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SCORE_VIEW_FULL_MIC_BUG_FIX", "getLIVE_SCORE_VIEW_FULL_MIC_BUG_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl285);
        PropertyReference0Impl propertyReference0Impl286 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SCORE_VIEW_EXPEND_SIZE_DP", "getLIVE_SCORE_VIEW_EXPEND_SIZE_DP()I", 1);
        Reflection.property0(propertyReference0Impl286);
        PropertyReference0Impl propertyReference0Impl287 = new PropertyReference0Impl(C0Q6W.class, "LIVE_GUEST_BATTLE_RANK_URL", "getLIVE_GUEST_BATTLE_RANK_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl287);
        PropertyReference0Impl propertyReference0Impl288 = new PropertyReference0Impl(C0Q6W.class, "LINK_GUEST_BATTLE_SUPPORT_SCENE", "getLINK_GUEST_BATTLE_SUPPORT_SCENE()[Ljava/lang/Integer;", 1);
        Reflection.property0(propertyReference0Impl288);
        PropertyReference0Impl propertyReference0Impl289 = new PropertyReference0Impl(C0Q6W.class, "LIVE_FUNCTION_TYPE_2_CONFIG", "getLIVE_FUNCTION_TYPE_2_CONFIG()Lcom/bytedance/android/livesdk/config/FunctionType2Config;", 1);
        Reflection.property0(propertyReference0Impl289);
        PropertyReference0Impl propertyReference0Impl290 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_POST_ONLINE_STATE_SWITCH", "getLIVE_LINKMIC_POST_ONLINE_STATE_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl290);
        PropertyReference0Impl propertyReference0Impl291 = new PropertyReference0Impl(C0Q6W.class, "LIVE_BROADCAST_DESTROY_NEED_LEAVE_AND_REPORT_PING", "getLIVE_BROADCAST_DESTROY_NEED_LEAVE_AND_REPORT_PING()Z", 1);
        Reflection.property0(propertyReference0Impl291);
        PropertyReference0Impl propertyReference0Impl292 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_GUEST_BATTLE_OPEN", "getLIVE_VIDEO_GUEST_BATTLE_OPEN()Z", 1);
        Reflection.property0(propertyReference0Impl292);
        PropertyReference0Impl propertyReference0Impl293 = new PropertyReference0Impl(C0Q6W.class, "LINK_HIGH_SCORE_LIST_OPEN_KSONG_COMPONENT_CONFLIX", "getLINK_HIGH_SCORE_LIST_OPEN_KSONG_COMPONENT_CONFLIX()Z", 1);
        Reflection.property0(propertyReference0Impl293);
        PropertyReference0Impl propertyReference0Impl294 = new PropertyReference0Impl(C0Q6W.class, "LINK_ROOM_FIGHT_SUPPORT_SCENE", "getLINK_ROOM_FIGHT_SUPPORT_SCENE()[Ljava/lang/Integer;", 1);
        Reflection.property0(propertyReference0Impl294);
        PropertyReference0Impl propertyReference0Impl295 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_REVENUE_PLAY_DURATION", "getLIVE_MULTI_REVENUE_PLAY_DURATION()I", 1);
        Reflection.property0(propertyReference0Impl295);
        PropertyReference0Impl propertyReference0Impl296 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_REVENUE_QOE_QOS_MONITOR_ENABLE", "getLIVE_MULTI_REVENUE_QOE_QOS_MONITOR_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl296);
        PropertyReference0Impl propertyReference0Impl297 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ROOM_BATTLE_THEME_LYNX", "getLIVE_ROOM_BATTLE_THEME_LYNX()Lcom/bytedance/android/livesdkapi/model/LinkRoomFightLynxConfig;", 1);
        Reflection.property0(propertyReference0Impl297);
        PropertyReference0Impl propertyReference0Impl298 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_CHARGE_OPT_LYNX", "getLIVE_LINKMIC_CHARGE_OPT_LYNX()Lcom/bytedance/android/livesdk/config/PaidLinkmicStartPanelUrl;", 1);
        Reflection.property0(propertyReference0Impl298);
        PropertyReference0Impl propertyReference0Impl299 = new PropertyReference0Impl(C0Q6W.class, "LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE", "getLIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl299);
        PropertyReference0Impl propertyReference0Impl300 = new PropertyReference0Impl(C0Q6W.class, "LIVE_XPLAY_H5_MIX_CONFIG", "getLIVE_XPLAY_H5_MIX_CONFIG()Ljava/util/Map;", 1);
        Reflection.property0(propertyReference0Impl300);
        PropertyReference0Impl propertyReference0Impl301 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_XPLAY_VIDEO_MIXER_PLANAR_RENDER_ENABLE", "getLIVE_INTERACT_XPLAY_VIDEO_MIXER_PLANAR_RENDER_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl301);
        PropertyReference0Impl propertyReference0Impl302 = new PropertyReference0Impl(C0Q6W.class, "LIVE_XPLAY_H5_TEST_CONFIG", "getLIVE_XPLAY_H5_TEST_CONFIG()Lcom/bytedance/android/livesdk/config/XplayH5TestConfig;", 1);
        Reflection.property0(propertyReference0Impl302);
        PropertyReference0Impl propertyReference0Impl303 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PUSH_STREAM_SIZE_OPT", "getLIVE_PUSH_STREAM_SIZE_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl303);
        PropertyReference0Impl propertyReference0Impl304 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PUSH_STREAM_SIZE_MAP", "getLIVE_PUSH_STREAM_SIZE_MAP()Ljava/util/HashMap;", 1);
        Reflection.property0(propertyReference0Impl304);
        PropertyReference0Impl propertyReference0Impl305 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SPATIAL_AUDIO_SPEAK_POSITION_CONFIG", "getLIVE_SPATIAL_AUDIO_SPEAK_POSITION_CONFIG()Lcom/bytedance/android/livesdk/model/SpatialAudioSpeakPositionConfig;", 1);
        Reflection.property0(propertyReference0Impl305);
        PropertyReference0Impl propertyReference0Impl306 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_LINK_ENABLE_AUDIO_SCENE", "getLIVE_MULTI_LINK_ENABLE_AUDIO_SCENE()Z", 1);
        Reflection.property0(propertyReference0Impl306);
        PropertyReference0Impl propertyReference0Impl307 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SPATIAL_AUDIO_SUPPORT_SCENE_CONFIG", "getLIVE_SPATIAL_AUDIO_SUPPORT_SCENE_CONFIG()Ljava/util/Map;", 1);
        Reflection.property0(propertyReference0Impl307);
        PropertyReference0Impl propertyReference0Impl308 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SPATIAL_AUDIO_LISTENER_POSITION_CONFIG", "getLIVE_SPATIAL_AUDIO_LISTENER_POSITION_CONFIG()Lcom/bytedance/android/livesdk/model/SpatialAudioListenerPositionConfig;", 1);
        Reflection.property0(propertyReference0Impl308);
        PropertyReference0Impl propertyReference0Impl309 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_LINKER_WHEN_BEAUTY_CHANGE_2_AUDIO_ENABLE", "getLIVE_VIDEO_LINKER_WHEN_BEAUTY_CHANGE_2_AUDIO_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl309);
        PropertyReference0Impl propertyReference0Impl310 = new PropertyReference0Impl(C0Q6W.class, "LIVE_BEAUTY_PREVIEW_WITH_INDIVIDUAL_VIEW", "getLIVE_BEAUTY_PREVIEW_WITH_INDIVIDUAL_VIEW()Z", 1);
        Reflection.property0(propertyReference0Impl310);
        PropertyReference0Impl propertyReference0Impl311 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SELF_DISCIPLINE_V2", "getLIVE_SELF_DISCIPLINE_V2()I", 1);
        Reflection.property0(propertyReference0Impl311);
        PropertyReference0Impl propertyReference0Impl312 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SELF_DISCIPLINE_V3", "getLIVE_SELF_DISCIPLINE_V3()I", 1);
        Reflection.property0(propertyReference0Impl312);
        PropertyReference0Impl propertyReference0Impl313 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SELF_DISCIPLINE_NAMA_SWITCH", "getLIVE_SELF_DISCIPLINE_NAMA_SWITCH()I", 1);
        Reflection.property0(propertyReference0Impl313);
        PropertyReference0Impl propertyReference0Impl314 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SELF_DISCIPLINE_MODE_NAME", "getLIVE_SELF_DISCIPLINE_MODE_NAME()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl314);
        PropertyReference0Impl propertyReference0Impl315 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_SELF_DISCIPLINE_CLIENT_SWITCH", "getLIVE_VIDEO_SELF_DISCIPLINE_CLIENT_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl315);
        PropertyReference0Impl propertyReference0Impl316 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SELF_DISCIPLINE_LYNX", "getLIVE_SELF_DISCIPLINE_LYNX()Lcom/bytedance/android/livesdk/config/SelfDisciplineLynxConfig;", 1);
        Reflection.property0(propertyReference0Impl316);
        PropertyReference0Impl propertyReference0Impl317 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_SELF_DISCIPLINE_STACK_MONITOR_ENABLE", "getLIVE_VIDEO_SELF_DISCIPLINE_STACK_MONITOR_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl317);
        PropertyReference0Impl propertyReference0Impl318 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_SELF_DISCIPLINE_AUTO_START", "getLIVE_VIDEO_SELF_DISCIPLINE_AUTO_START()Z", 1);
        Reflection.property0(propertyReference0Impl318);
        PropertyReference0Impl propertyReference0Impl319 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_EMOJI_SOUND_FILTER_ENABLE", "getLIVE_LINK_EMOJI_SOUND_FILTER_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl319);
        PropertyReference0Impl propertyReference0Impl320 = new PropertyReference0Impl(C0Q6W.class, "SOLO_KTV_STREAM_MONITOR_ENABLE", "getSOLO_KTV_STREAM_MONITOR_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl320);
        PropertyReference0Impl propertyReference0Impl321 = new PropertyReference0Impl(C0Q6W.class, "SOLO_KTV_STREAM_MONITOR_INTERVAL", "getSOLO_KTV_STREAM_MONITOR_INTERVAL()J", 1);
        Reflection.property0(propertyReference0Impl321);
        PropertyReference0Impl propertyReference0Impl322 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_USE_FULL_SCREEN_THEME", "getLIVE_KTV_USE_FULL_SCREEN_THEME()J", 1);
        Reflection.property0(propertyReference0Impl322);
        PropertyReference0Impl propertyReference0Impl323 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_EMOJI_SOUND_ENABLE", "getLIVE_LINK_EMOJI_SOUND_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl323);
        PropertyReference0Impl propertyReference0Impl324 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_CAMERA_PREVIEW_ENABLE", "getLIVE_KTV_CAMERA_PREVIEW_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl324);
        PropertyReference0Impl propertyReference0Impl325 = new PropertyReference0Impl(C0Q6W.class, "VOICE_CHAT_ANCHOR_MIC_SEAT_REFRESH", "getVOICE_CHAT_ANCHOR_MIC_SEAT_REFRESH()Z", 1);
        Reflection.property0(propertyReference0Impl325);
        PropertyReference0Impl propertyReference0Impl326 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_LEAVE_LOTTERY_ENABLE", "getLIVE_KTV_LEAVE_LOTTERY_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl326);
        PropertyReference0Impl propertyReference0Impl327 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CHORUS_CLOSE_REFACTOR", "getLIVE_CHORUS_CLOSE_REFACTOR()Z", 1);
        Reflection.property0(propertyReference0Impl327);
        PropertyReference0Impl propertyReference0Impl328 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_CHORUS_GUEST_LINKMIC_ENABLE", "getLIVE_KTV_CHORUS_GUEST_LINKMIC_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl328);
        PropertyReference0Impl propertyReference0Impl329 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_CHORUS_GUEST_LINKMIC_URL", "getLIVE_KTV_CHORUS_GUEST_LINKMIC_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl329);
        PropertyReference0Impl propertyReference0Impl330 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_CHORUS_GUEST_LINKMIC_HEIGHT", "getLIVE_KTV_CHORUS_GUEST_LINKMIC_HEIGHT()I", 1);
        Reflection.property0(propertyReference0Impl330);
        PropertyReference0Impl propertyReference0Impl331 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_FAST_MATCH_API_MAX_REQUEST_COUNT", "getLIVE_LINKMIC_FAST_MATCH_API_MAX_REQUEST_COUNT()J", 1);
        Reflection.property0(propertyReference0Impl331);
        PropertyReference0Impl propertyReference0Impl332 = new PropertyReference0Impl(C0Q6W.class, "LIVE_NEW_KTV_DEFAULT_MV_CONTROL_WAY", "getLIVE_NEW_KTV_DEFAULT_MV_CONTROL_WAY()Z", 1);
        Reflection.property0(propertyReference0Impl332);
        PropertyReference0Impl propertyReference0Impl333 = new PropertyReference0Impl(C0Q6W.class, "LIVE_OPUS_MV_ENTER_ROOM_OPT", "getLIVE_OPUS_MV_ENTER_ROOM_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl333);
        PropertyReference0Impl propertyReference0Impl334 = new PropertyReference0Impl(C0Q6W.class, "LIVE_NEW_KTV_USE_ABR", "getLIVE_NEW_KTV_USE_ABR()Z", 1);
        Reflection.property0(propertyReference0Impl334);
        PropertyReference0Impl propertyReference0Impl335 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_LYRIC_PARSE_REPEAT_FIX", "getLIVE_KTV_LYRIC_PARSE_REPEAT_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl335);
        PropertyReference0Impl propertyReference0Impl336 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_POST_ADD_VIDEO_VIEW", "getLIVE_KTV_POST_ADD_VIDEO_VIEW()Z", 1);
        Reflection.property0(propertyReference0Impl336);
        PropertyReference0Impl propertyReference0Impl337 = new PropertyReference0Impl(C0Q6W.class, "LINK_ENABLE_RESET_MUTE_WHEN_INCONSISTENT", "getLINK_ENABLE_RESET_MUTE_WHEN_INCONSISTENT()Z", 1);
        Reflection.property0(propertyReference0Impl337);
        PropertyReference0Impl propertyReference0Impl338 = new PropertyReference0Impl(C0Q6W.class, "LIVE_AUDIO_ANCHOR_INFO_UPDATE_CONFIG", "getLIVE_AUDIO_ANCHOR_INFO_UPDATE_CONFIG()Z", 1);
        Reflection.property0(propertyReference0Impl338);
        PropertyReference0Impl propertyReference0Impl339 = new PropertyReference0Impl(C0Q6W.class, "LINK_INTERACT_AUDIENCE_OPT_ENABLE", "getLINK_INTERACT_AUDIENCE_OPT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl339);
        PropertyReference0Impl propertyReference0Impl340 = new PropertyReference0Impl(C0Q6W.class, "RTC_ADJUST_AUDIO_ENABLE", "getRTC_ADJUST_AUDIO_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl340);
        PropertyReference0Impl propertyReference0Impl341 = new PropertyReference0Impl(C0Q6W.class, "RTC_GUEST_OPT_VOLUME", "getRTC_GUEST_OPT_VOLUME()I", 1);
        Reflection.property0(propertyReference0Impl341);
        PropertyReference0Impl propertyReference0Impl342 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LYNX_GUEST_RANK_LIST_URL", "getLIVE_LYNX_GUEST_RANK_LIST_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl342);
        PropertyReference0Impl propertyReference0Impl343 = new PropertyReference0Impl(C0Q6W.class, "LINK_MUTE_FALLBACK_CONFIG", "getLINK_MUTE_FALLBACK_CONFIG()Lcom/bytedance/android/livesdk/config/MuteFallbackConfig;", 1);
        Reflection.property0(propertyReference0Impl343);
        PropertyReference0Impl propertyReference0Impl344 = new PropertyReference0Impl(C0Q6W.class, "LINK_INTERACT_EMOJI_PANEL_SINGLE_ROW", "getLINK_INTERACT_EMOJI_PANEL_SINGLE_ROW()Z", 1);
        Reflection.property0(propertyReference0Impl344);
        PropertyReference0Impl propertyReference0Impl345 = new PropertyReference0Impl(C0Q6W.class, "MULTI_ANCHOR_LEAVE_MSG_CONSUME_OPT_ENABLE", "getMULTI_ANCHOR_LEAVE_MSG_CONSUME_OPT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl345);
        PropertyReference0Impl propertyReference0Impl346 = new PropertyReference0Impl(C0Q6W.class, "MULTI_ANCHOR_CACHE_LIST_OPT_ENABLE", "getMULTI_ANCHOR_CACHE_LIST_OPT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl346);
        PropertyReference0Impl propertyReference0Impl347 = new PropertyReference0Impl(C0Q6W.class, "LINK_CHAT_MATCH_COUNT", "getLINK_CHAT_MATCH_COUNT()J", 1);
        Reflection.property0(propertyReference0Impl347);
        PropertyReference0Impl propertyReference0Impl348 = new PropertyReference0Impl(C0Q6W.class, "VIDEO_FRIEND_OPEN_PAIR_DURATION", "getVIDEO_FRIEND_OPEN_PAIR_DURATION()J", 1);
        Reflection.property0(propertyReference0Impl348);
        PropertyReference0Impl propertyReference0Impl349 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LYNX_QUICK_INTERACT_LIST_URL", "getLIVE_LYNX_QUICK_INTERACT_LIST_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl349);
        PropertyReference0Impl propertyReference0Impl350 = new PropertyReference0Impl(C0Q6W.class, "ENABLE_LIVE_INTERACT", "getENABLE_LIVE_INTERACT()Z", 1);
        Reflection.property0(propertyReference0Impl350);
        PropertyReference0Impl propertyReference0Impl351 = new PropertyReference0Impl(C0Q6W.class, "LIVE_AUDIENCE_OPEN_PANEL", "getLIVE_AUDIENCE_OPEN_PANEL()Z", 1);
        Reflection.property0(propertyReference0Impl351);
        PropertyReference0Impl propertyReference0Impl352 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LIST_SETTING_MSG_SUPPORT_WRDS", "getLIVE_LIST_SETTING_MSG_SUPPORT_WRDS()Z", 1);
        Reflection.property0(propertyReference0Impl352);
        PropertyReference0Impl propertyReference0Impl353 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_BEHAVIOR_CLICK_GAP_TIME", "getLIVE_INTERACT_BEHAVIOR_CLICK_GAP_TIME()I", 1);
        Reflection.property0(propertyReference0Impl353);
        PropertyReference0Impl propertyReference0Impl354 = new PropertyReference0Impl(C0Q6W.class, "LIVE_REST_DYNAMIC_FROM_AUDIENCE", "getLIVE_REST_DYNAMIC_FROM_AUDIENCE()Z", 1);
        Reflection.property0(propertyReference0Impl354);
        PropertyReference0Impl propertyReference0Impl355 = new PropertyReference0Impl(C0Q6W.class, "VS_ROOM_ENABLE_TALKROOM", "getVS_ROOM_ENABLE_TALKROOM()Z", 1);
        Reflection.property0(propertyReference0Impl355);
        PropertyReference0Impl propertyReference0Impl356 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_DISABLE_BIGEVENT", "getLIVE_LINKMIC_DISABLE_BIGEVENT()Z", 1);
        Reflection.property0(propertyReference0Impl356);
        PropertyReference0Impl propertyReference0Impl357 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TALK_ROOM_LOTTIE_ANIM_OPTIMIZE", "getLIVE_TALK_ROOM_LOTTIE_ANIM_OPTIMIZE()Lcom/bytedance/android/livesdk/config/WebpOptimizeConfig;", 1);
        Reflection.property0(propertyReference0Impl357);
        PropertyReference0Impl propertyReference0Impl358 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKER_BEAUTY_DIALOG_ENABLE_AUDIO_APPLY", "getLIVE_LINKER_BEAUTY_DIALOG_ENABLE_AUDIO_APPLY()Z", 1);
        Reflection.property0(propertyReference0Impl358);
        PropertyReference0Impl propertyReference0Impl359 = new PropertyReference0Impl(C0Q6W.class, "LIVE_GIFT_FRESCO_OPT", "getLIVE_GIFT_FRESCO_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl359);
        PropertyReference0Impl propertyReference0Impl360 = new PropertyReference0Impl(C0Q6W.class, "LIVE_AUDIO_LIVE_WEBP", "getLIVE_AUDIO_LIVE_WEBP()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl360);
        PropertyReference0Impl propertyReference0Impl361 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PLAY_MODE_LYNX_PANEL", "getLIVE_PLAY_MODE_LYNX_PANEL()Lcom/bytedance/android/livesdkapi/model/PlayModeLynxPanelConfig;", 1);
        Reflection.property0(propertyReference0Impl361);
        PropertyReference0Impl propertyReference0Impl362 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PAID_LINK_OPTIMIZE_GUEST_EXPERIMENT_OPEN", "getLIVE_PAID_LINK_OPTIMIZE_GUEST_EXPERIMENT_OPEN()Z", 1);
        Reflection.property0(propertyReference0Impl362);
        PropertyReference0Impl propertyReference0Impl363 = new PropertyReference0Impl(C0Q6W.class, "LIVE_USE_NEW_TOOLBAR_ICON", "getLIVE_USE_NEW_TOOLBAR_ICON()Z", 1);
        Reflection.property0(propertyReference0Impl363);
        PropertyReference0Impl propertyReference0Impl364 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ADVENTURE_LYNX_PANEL", "getLIVE_ADVENTURE_LYNX_PANEL()Lcom/bytedance/android/livesdkapi/model/AdventureLynxPanelConfig;", 1);
        Reflection.property0(propertyReference0Impl364);
        PropertyReference0Impl propertyReference0Impl365 = new PropertyReference0Impl(C0Q6W.class, "LIVE_GUEST_LINK_SETTING_CONFIG", "getLIVE_GUEST_LINK_SETTING_CONFIG()Lcom/bytedance/android/livesdkapi/model/GuestLinkSettingConfig;", 1);
        Reflection.property0(propertyReference0Impl365);
        PropertyReference0Impl propertyReference0Impl366 = new PropertyReference0Impl(C0Q6W.class, "LIVE_GUEST_LINK_APPLY_AGAIN_WITH_DOUBLE_CHECK", "getLIVE_GUEST_LINK_APPLY_AGAIN_WITH_DOUBLE_CHECK()Z", 1);
        Reflection.property0(propertyReference0Impl366);
        PropertyReference0Impl propertyReference0Impl367 = new PropertyReference0Impl(C0Q6W.class, "LIVE_THEMED_COMPETITION_RESOURCE_URL_CONFIG_SETTING_KEY", "getLIVE_THEMED_COMPETITION_RESOURCE_URL_CONFIG_SETTING_KEY()Lcom/bytedance/android/livesdkapi/model/LiveThemedCompetitionResourceUrlConfig;", 1);
        Reflection.property0(propertyReference0Impl367);
        PropertyReference0Impl propertyReference0Impl368 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_ROOM_FIGHT_FORCE_SERVER_MIX", "getLIVE_LINK_ROOM_FIGHT_FORCE_SERVER_MIX()Z", 1);
        Reflection.property0(propertyReference0Impl368);
        PropertyReference0Impl propertyReference0Impl369 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TALK_ROOM_FEED_VIEW_SUPPORT_TAG", "getLIVE_TALK_ROOM_FEED_VIEW_SUPPORT_TAG()Z", 1);
        Reflection.property0(propertyReference0Impl369);
        PropertyReference0Impl propertyReference0Impl370 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_INTERACT_GIFT_EMOJI_SETTINGS", "getLIVE_MULTI_INTERACT_GIFT_EMOJI_SETTINGS()Lcom/bytedance/android/livesdk/config/InteractGiftEmojiConfig;", 1);
        Reflection.property0(propertyReference0Impl370);
        PropertyReference0Impl propertyReference0Impl371 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_API_LIST_USER_ENABLE", "getLIVE_INTERACT_API_LIST_USER_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl371);
        PropertyReference0Impl propertyReference0Impl372 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_INTERACT_ACTIVITY_ENTRY", "getLIVE_ENABLE_INTERACT_ACTIVITY_ENTRY()Z", 1);
        Reflection.property0(propertyReference0Impl372);
        PropertyReference0Impl propertyReference0Impl373 = new PropertyReference0Impl(C0Q6W.class, "LIVE_BASE_POPUP_MANAGER_ENABLE", "getLIVE_BASE_POPUP_MANAGER_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl373);
        PropertyReference0Impl propertyReference0Impl374 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_ANCHOR_LABEL_DISPATCH", "getLIVE_INTERACT_ANCHOR_LABEL_DISPATCH()Z", 1);
        Reflection.property0(propertyReference0Impl374);
        PropertyReference0Impl propertyReference0Impl375 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_COMPONENT_OPT_SWITCH", "getLIVE_KTV_COMPONENT_OPT_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl375);
        PropertyReference0Impl propertyReference0Impl376 = new PropertyReference0Impl(C0Q6W.class, "LIVE_AUDIO_SUBTITLE_SEI_CHECK", "getLIVE_AUDIO_SUBTITLE_SEI_CHECK()Z", 1);
        Reflection.property0(propertyReference0Impl376);
        PropertyReference0Impl propertyReference0Impl377 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LYNX_PAYFORLINK_APPLY_PAYINFO_REQUEST", "getLIVE_LYNX_PAYFORLINK_APPLY_PAYINFO_REQUEST()Z", 1);
        Reflection.property0(propertyReference0Impl377);
        PropertyReference0Impl propertyReference0Impl378 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_FLOAT_LAYOUT_EMPTY_STYLE", "getLIVE_LINK_FLOAT_LAYOUT_EMPTY_STYLE()I", 1);
        Reflection.property0(propertyReference0Impl378);
        PropertyReference0Impl propertyReference0Impl379 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_EQUAL_C_POSITION_SHOW_TYPE", "getLIVE_VIDEO_EQUAL_C_POSITION_SHOW_TYPE()I", 1);
        Reflection.property0(propertyReference0Impl379);
        PropertyReference0Impl propertyReference0Impl380 = new PropertyReference0Impl(C0Q6W.class, "LIVE_FLYMIC_RANDOM_PROBABILITY_DELIVERY_ENABLE", "getLIVE_FLYMIC_RANDOM_PROBABILITY_DELIVERY_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl380);
        PropertyReference0Impl propertyReference0Impl381 = new PropertyReference0Impl(C0Q6W.class, "TALK_ROOM_ENABLE_CHANGE_POSITION", "getTALK_ROOM_ENABLE_CHANGE_POSITION()Z", 1);
        Reflection.property0(propertyReference0Impl381);
        PropertyReference0Impl propertyReference0Impl382 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ANCHOR_NEW_TOOLBAR_UI_OPT", "getLIVE_ANCHOR_NEW_TOOLBAR_UI_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl382);
        PropertyReference0Impl propertyReference0Impl383 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_SEAT_ANIM_UPDATE", "getLIVE_KTV_SEAT_ANIM_UPDATE()Z", 1);
        Reflection.property0(propertyReference0Impl383);
        PropertyReference0Impl propertyReference0Impl384 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_MV_PLAYER_SCALETYPE_TOGGLE", "getLIVE_KTV_MV_PLAYER_SCALETYPE_TOGGLE()Z", 1);
        Reflection.property0(propertyReference0Impl384);
        PropertyReference0Impl propertyReference0Impl385 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_TALK_USE_STATIC_BACKGROUND", "getLIVE_VIDEO_TALK_USE_STATIC_BACKGROUND()Z", 1);
        Reflection.property0(propertyReference0Impl385);
        PropertyReference0Impl propertyReference0Impl386 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CORE_SINGLE_VIEW_MODE_SWITCH", "getLIVE_CORE_SINGLE_VIEW_MODE_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl386);
        PropertyReference0Impl propertyReference0Impl387 = new PropertyReference0Impl(C0Q6W.class, "VOICE_ROOM_LIVE_CORE_SINGLE_VIEW_MODE_SWITCH", "getVOICE_ROOM_LIVE_CORE_SINGLE_VIEW_MODE_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl387);
        PropertyReference0Impl propertyReference0Impl388 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CORE_SET_LISTENER_OPT_ENABLE", "getLIVE_CORE_SET_LISTENER_OPT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl388);
        PropertyReference0Impl propertyReference0Impl389 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CORE_SINGLE_VIEW_MODE_FOR_ANCHOR_STREAM_SWITCH_ENABLE", "getLIVE_CORE_SINGLE_VIEW_MODE_FOR_ANCHOR_STREAM_SWITCH_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl389);
        PropertyReference0Impl propertyReference0Impl390 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CORE_SINGLE_VIEW_MODE_TEST_COLOR_SWITCH", "getLIVE_CORE_SINGLE_VIEW_MODE_TEST_COLOR_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl390);
        PropertyReference0Impl propertyReference0Impl391 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CORE_SURFACE_VIEW_FORCE_MATCH_PARENT", "getLIVE_CORE_SURFACE_VIEW_FORCE_MATCH_PARENT()Z", 1);
        Reflection.property0(propertyReference0Impl391);
        PropertyReference0Impl propertyReference0Impl392 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CORE_PLANAR_RENDER_MODE_SWITCH", "getLIVE_CORE_PLANAR_RENDER_MODE_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl392);
        PropertyReference0Impl propertyReference0Impl393 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CHANNEL_LINK_DEBUG_VIEW_SWITCH", "getLIVE_CHANNEL_LINK_DEBUG_VIEW_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl393);
        PropertyReference0Impl propertyReference0Impl394 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ROOM_BATTLE_ENABLE_RTC_MCU", "getLIVE_ROOM_BATTLE_ENABLE_RTC_MCU()Z", 1);
        Reflection.property0(propertyReference0Impl394);
        PropertyReference0Impl propertyReference0Impl395 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_MULTI_AUDIO_MCU_ENABLE", "getLIVE_LINKMIC_MULTI_AUDIO_MCU_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl395);
        PropertyReference0Impl propertyReference0Impl396 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MCU_TEST_FALL_BACK", "getLIVE_MCU_TEST_FALL_BACK()Z", 1);
        Reflection.property0(propertyReference0Impl396);
        PropertyReference0Impl propertyReference0Impl397 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MCU_PLAY_FAILED_RETRY_TIMES", "getLIVE_MCU_PLAY_FAILED_RETRY_TIMES()I", 1);
        Reflection.property0(propertyReference0Impl397);
        PropertyReference0Impl propertyReference0Impl398 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MCU_FALLBACK_PROTECT_TIME", "getLIVE_MCU_FALLBACK_PROTECT_TIME()I", 1);
        Reflection.property0(propertyReference0Impl398);
        PropertyReference0Impl propertyReference0Impl399 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_PUB_STREAM_SUCCEED_CODES", "getLIVE_MULTI_PUB_STREAM_SUCCEED_CODES()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl399);
        PropertyReference0Impl propertyReference0Impl400 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_PUB_STREAM_FALL_BACK_PROTECT", "getLIVE_MULTI_PUB_STREAM_FALL_BACK_PROTECT()Z", 1);
        Reflection.property0(propertyReference0Impl400);
        PropertyReference0Impl propertyReference0Impl401 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_AUDIO_PUB_STREAM_SUCCEED_CODES", "getLIVE_MULTI_AUDIO_PUB_STREAM_SUCCEED_CODES()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl401);
        PropertyReference0Impl propertyReference0Impl402 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_AUDIO_PUB_STREAM_FALL_BACK_PROTECT", "getLIVE_MULTI_AUDIO_PUB_STREAM_FALL_BACK_PROTECT()Z", 1);
        Reflection.property0(propertyReference0Impl402);
        PropertyReference0Impl propertyReference0Impl403 = new PropertyReference0Impl(C0Q6W.class, "LIVE_QUICK_INTERACT_ENABLE", "getLIVE_QUICK_INTERACT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl403);
        PropertyReference0Impl propertyReference0Impl404 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ANCHOR_APM_MONITOR_V2", "getLIVE_ANCHOR_APM_MONITOR_V2()Z", 1);
        Reflection.property0(propertyReference0Impl404);
        PropertyReference0Impl propertyReference0Impl405 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_COMMENT_STYLE_NEW", "getLIVE_VIDEO_COMMENT_STYLE_NEW()Z", 1);
        Reflection.property0(propertyReference0Impl405);
        PropertyReference0Impl propertyReference0Impl406 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_JSON_OPERATION_TRANS_TO_IO", "getLIVE_LINK_JSON_OPERATION_TRANS_TO_IO()Z", 1);
        Reflection.property0(propertyReference0Impl406);
        PropertyReference0Impl propertyReference0Impl407 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_SHOW_LINK_RESULT_DIALOG", "getLIVE_ENABLE_SHOW_LINK_RESULT_DIALOG()Z", 1);
        Reflection.property0(propertyReference0Impl407);
        PropertyReference0Impl propertyReference0Impl408 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VOICE_CHAT_ROOM_SUPPORT_KTV_ROOM", "getLIVE_VOICE_CHAT_ROOM_SUPPORT_KTV_ROOM()Z", 1);
        Reflection.property0(propertyReference0Impl408);
        PropertyReference0Impl propertyReference0Impl409 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SAFE_CREATE_LIVE_CORE_CLIENT", "getLIVE_SAFE_CREATE_LIVE_CORE_CLIENT()Z", 1);
        Reflection.property0(propertyReference0Impl409);
        PropertyReference0Impl propertyReference0Impl410 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ACQUAINTANCE_ENABLE_LIVE_CORE_STATUS_REPORT", "getLIVE_ACQUAINTANCE_ENABLE_LIVE_CORE_STATUS_REPORT()Z", 1);
        Reflection.property0(propertyReference0Impl410);
        PropertyReference0Impl propertyReference0Impl411 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_INTERACT_GUEST_SETTING", "getLIVE_ENABLE_INTERACT_GUEST_SETTING()Z", 1);
        Reflection.property0(propertyReference0Impl411);
        PropertyReference0Impl propertyReference0Impl412 = new PropertyReference0Impl(C0Q6W.class, "LIVE_BLOCK_CODE_OPT", "getLIVE_BLOCK_CODE_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl412);
        PropertyReference0Impl propertyReference0Impl413 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_ANCHOR_DIGIT_AVATAR_ENABLE", "getLIVE_KTV_ANCHOR_DIGIT_AVATAR_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl413);
        PropertyReference0Impl propertyReference0Impl414 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_GUEST_DIGIT_AVATAR_ENABLE", "getLIVE_KTV_GUEST_DIGIT_AVATAR_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl414);
        PropertyReference0Impl propertyReference0Impl415 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_ANCHOR_DIGIT_AVATAR_ENABLE", "getLIVE_VIDEO_ANCHOR_DIGIT_AVATAR_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl415);
        PropertyReference0Impl propertyReference0Impl416 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_ANCHOR_C_POSITION_ENABLE", "getLIVE_VIDEO_ANCHOR_C_POSITION_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl416);
        PropertyReference0Impl propertyReference0Impl417 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_MULTI_ENLARGE_RELIST_ENABLE", "getLIVE_LINK_MULTI_ENLARGE_RELIST_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl417);
        PropertyReference0Impl propertyReference0Impl418 = new PropertyReference0Impl(C0Q6W.class, "LIVE_HAMLET_AVATAR_LIP_SYNC_MODEL_URL", "getLIVE_HAMLET_AVATAR_LIP_SYNC_MODEL_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl418);
        PropertyReference0Impl propertyReference0Impl419 = new PropertyReference0Impl(C0Q6W.class, "LIVE_HAMLET_STREAM_CONFIG", "getLIVE_HAMLET_STREAM_CONFIG()Lcom/bytedance/android/livesdkapi/model/com/bytedance/android/livesdk/config/HamletLiveMediaMockConfig;", 1);
        Reflection.property0(propertyReference0Impl419);
        PropertyReference0Impl propertyReference0Impl420 = new PropertyReference0Impl(C0Q6W.class, "LIVE_RADIO_WIDGET_CHECK_SHOW_PLAYER", "getLIVE_RADIO_WIDGET_CHECK_SHOW_PLAYER()Z", 1);
        Reflection.property0(propertyReference0Impl420);
        PropertyReference0Impl propertyReference0Impl421 = new PropertyReference0Impl(C0Q6W.class, "LIVE_HAMLET_AVATAR_FIX_LINK_MIC_POSITION", "getLIVE_HAMLET_AVATAR_FIX_LINK_MIC_POSITION()Z", 1);
        Reflection.property0(propertyReference0Impl421);
        PropertyReference0Impl propertyReference0Impl422 = new PropertyReference0Impl(C0Q6W.class, "LIVE_HAMLET_BUSINESS_CONFIG", "getLIVE_HAMLET_BUSINESS_CONFIG()Lcom/bytedance/android/livesdkapi/model/com/bytedance/android/livesdk/config/HamletBusinessConfig;", 1);
        Reflection.property0(propertyReference0Impl422);
        PropertyReference0Impl propertyReference0Impl423 = new PropertyReference0Impl(C0Q6W.class, "LIVE_HAMLET_AVATAR_MONITOR_ENABLE", "getLIVE_HAMLET_AVATAR_MONITOR_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl423);
        PropertyReference0Impl propertyReference0Impl424 = new PropertyReference0Impl(C0Q6W.class, "LIVE_HAMLET_EXTERNAL_RENDER_CONFIG", "getLIVE_HAMLET_EXTERNAL_RENDER_CONFIG()Lcom/bytedance/android/livesdkapi/model/com/bytedance/android/livesdk/config/HamletExternalRenderConfig;", 1);
        Reflection.property0(propertyReference0Impl424);
        PropertyReference0Impl propertyReference0Impl425 = new PropertyReference0Impl(C0Q6W.class, "LIVE_HAMLET_AVATAR_GUIDE_WEBP_URL", "getLIVE_HAMLET_AVATAR_GUIDE_WEBP_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl425);
        PropertyReference0Impl propertyReference0Impl426 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LIP_SYNC_CUSTOM_DOWNLOAD_ENABLE", "getLIVE_LIP_SYNC_CUSTOM_DOWNLOAD_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl426);
        PropertyReference0Impl propertyReference0Impl427 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_MULTI_ENLARGE_ENABLE", "getLIVE_LINK_MULTI_ENLARGE_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl427);
        PropertyReference0Impl propertyReference0Impl428 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_MULTI_ENLARGE_FLOAT_WINDOW_ENABLE", "getLIVE_LINK_MULTI_ENLARGE_FLOAT_WINDOW_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl428);
        PropertyReference0Impl propertyReference0Impl429 = new PropertyReference0Impl(C0Q6W.class, "LIVE_AUDIO_SUBTITLE_UI_WIDGET_DOUBLE_CHECK", "getLIVE_AUDIO_SUBTITLE_UI_WIDGET_DOUBLE_CHECK()Z", 1);
        Reflection.property0(propertyReference0Impl429);
        PropertyReference0Impl propertyReference0Impl430 = new PropertyReference0Impl(C0Q6W.class, "LIVE_AUDIO_CHAT_STAGE_ENLARGE_GUEST_OPT", "getLIVE_AUDIO_CHAT_STAGE_ENLARGE_GUEST_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl430);
        PropertyReference0Impl propertyReference0Impl431 = new PropertyReference0Impl(C0Q6W.class, "LIVE_AUDIO_CHAT_STAGE_ENTER_ROOM_OPT", "getLIVE_AUDIO_CHAT_STAGE_ENTER_ROOM_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl431);
        PropertyReference0Impl propertyReference0Impl432 = new PropertyReference0Impl(C0Q6W.class, "LIVE_GUEST_BATTLE_ANCHOR_EFFECT_ENABLE", "getLIVE_GUEST_BATTLE_ANCHOR_EFFECT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl432);
        PropertyReference0Impl propertyReference0Impl433 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_USER_RECEIVE_FRIEND_ONLINE_GUIDE", "getLIVE_ENABLE_USER_RECEIVE_FRIEND_ONLINE_GUIDE()Z", 1);
        Reflection.property0(propertyReference0Impl433);
        PropertyReference0Impl propertyReference0Impl434 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_USER_INVITE_PATH_ADJUST", "getLIVE_ENABLE_USER_INVITE_PATH_ADJUST()Z", 1);
        Reflection.property0(propertyReference0Impl434);
        PropertyReference0Impl propertyReference0Impl435 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_LIST_USE_CONTENT", "getLIVE_LINK_LIST_USE_CONTENT()Z", 1);
        Reflection.property0(propertyReference0Impl435);
        PropertyReference0Impl propertyReference0Impl436 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_RTC_MIX_PIC_SEI_VER_BLOCK_LIST", "getLIVE_INTERACT_RTC_MIX_PIC_SEI_VER_BLOCK_LIST()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl436);
        PropertyReference0Impl propertyReference0Impl437 = new PropertyReference0Impl(C0Q6W.class, "LIVE_POSITION_NAME_LEAK_FIX", "getLIVE_POSITION_NAME_LEAK_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl437);
        PropertyReference0Impl propertyReference0Impl438 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ANONYMOUS_PAID_LINK_MIC", "getLIVE_ANONYMOUS_PAID_LINK_MIC()Z", 1);
        Reflection.property0(propertyReference0Impl438);
        PropertyReference0Impl propertyReference0Impl439 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SUPPORT_NEW_APPLY_PANEL", "getLIVE_SUPPORT_NEW_APPLY_PANEL()I", 1);
        Reflection.property0(propertyReference0Impl439);
        PropertyReference0Impl propertyReference0Impl440 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VIDEO_TALK_SCREEN_ADAPT", "getLIVE_VIDEO_TALK_SCREEN_ADAPT()Z", 1);
        Reflection.property0(propertyReference0Impl440);
        PropertyReference0Impl propertyReference0Impl441 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_LINKMIC_APPLY_FLOAT_WINDOW", "getLIVE_ENABLE_LINKMIC_APPLY_FLOAT_WINDOW()Z", 1);
        Reflection.property0(propertyReference0Impl441);
        PropertyReference0Impl propertyReference0Impl442 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_LINKMIC_ONLINE_FLOAT_WINDOW", "getLIVE_ENABLE_LINKMIC_ONLINE_FLOAT_WINDOW()Z", 1);
        Reflection.property0(propertyReference0Impl442);
        PropertyReference0Impl propertyReference0Impl443 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_ONLINE_FLOAT_WINDOW_HIDE_WHEN_BACKGROUND", "getLIVE_LINKMIC_ONLINE_FLOAT_WINDOW_HIDE_WHEN_BACKGROUND()Z", 1);
        Reflection.property0(propertyReference0Impl443);
        PropertyReference0Impl propertyReference0Impl444 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_LINKMIC_ONLINE_FLOAT_WINDOW_QUICK_CLOSE", "getLIVE_ENABLE_LINKMIC_ONLINE_FLOAT_WINDOW_QUICK_CLOSE()Z", 1);
        Reflection.property0(propertyReference0Impl444);
        PropertyReference0Impl propertyReference0Impl445 = new PropertyReference0Impl(C0Q6W.class, "LIVE_FIRST_DISCOUNT_VIEW_ANIM_INTERVAL_TIME", "getLIVE_FIRST_DISCOUNT_VIEW_ANIM_INTERVAL_TIME()J", 1);
        Reflection.property0(propertyReference0Impl445);
        PropertyReference0Impl propertyReference0Impl446 = new PropertyReference0Impl(C0Q6W.class, "ENABLE_SCENE_LIVE_FLOAT_WINDOW_PLAY", "getENABLE_SCENE_LIVE_FLOAT_WINDOW_PLAY()Z", 1);
        Reflection.property0(propertyReference0Impl446);
        PropertyReference0Impl propertyReference0Impl447 = new PropertyReference0Impl(C0Q6W.class, "LIVE_GUEST_BATTLE_HIDE_HEARTBROKEN", "getLIVE_GUEST_BATTLE_HIDE_HEARTBROKEN()I", 1);
        Reflection.property0(propertyReference0Impl447);
        PropertyReference0Impl propertyReference0Impl448 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ICON_PANEL_REFACT", "getLIVE_ICON_PANEL_REFACT()Z", 1);
        Reflection.property0(propertyReference0Impl448);
        PropertyReference0Impl propertyReference0Impl449 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_CAST_SUPPORT_MINI_APP", "getLIVE_LINK_CAST_SUPPORT_MINI_APP()Z", 1);
        Reflection.property0(propertyReference0Impl449);
        PropertyReference0Impl propertyReference0Impl450 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ADVENTURE_CALL_DELAY", "getLIVE_ADVENTURE_CALL_DELAY()J", 1);
        Reflection.property0(propertyReference0Impl450);
        PropertyReference0Impl propertyReference0Impl451 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CROSS_LINK_BASE_FEAT_SWITCH", "getLIVE_CROSS_LINK_BASE_FEAT_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl451);
        PropertyReference0Impl propertyReference0Impl452 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_AMAZ_GIFT_BAN", "getLIVE_INTERACT_AMAZ_GIFT_BAN()Z", 1);
        Reflection.property0(propertyReference0Impl452);
        PropertyReference0Impl propertyReference0Impl453 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_GIFT_SCORE_LIMITS", "getLIVE_INTERACT_GIFT_SCORE_LIMITS()Lcom/bytedance/android/livesdk/config/InteractGiftScoreLimitConfig;", 1);
        Reflection.property0(propertyReference0Impl453);
        PropertyReference0Impl propertyReference0Impl454 = new PropertyReference0Impl(C0Q6W.class, "LIVE_FLYMIC_INTERACT_SWITCH", "getLIVE_FLYMIC_INTERACT_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl454);
        PropertyReference0Impl propertyReference0Impl455 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PK_SIMPLE_ATMOSPHERE_ANIMATION_URLS", "getLIVE_PK_SIMPLE_ATMOSPHERE_ANIMATION_URLS()Lcom/bytedance/android/livesdk/model/PKSimpleAtmosphereAnimationUrl;", 1);
        Reflection.property0(propertyReference0Impl455);
        PropertyReference0Impl propertyReference0Impl456 = new PropertyReference0Impl(C0Q6W.class, "LIVE_THEMED_COMPETITION_SCHEMA_CONFIG_SETTING_KEY", "getLIVE_THEMED_COMPETITION_SCHEMA_CONFIG_SETTING_KEY()Lcom/bytedance/android/livesdkapi/model/LiveThemedCompetitionSchemaConfig;", 1);
        Reflection.property0(propertyReference0Impl456);
        PropertyReference0Impl propertyReference0Impl457 = new PropertyReference0Impl(C0Q6W.class, "LIVE_BLUR_BG_OPT", "getLIVE_BLUR_BG_OPT()Lcom/bytedance/android/livesdk/config/LiveBlurBgConfig;", 1);
        Reflection.property0(propertyReference0Impl457);
        PropertyReference0Impl propertyReference0Impl458 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ROOM_CALL_LINK_GUIDE_URL", "getLIVE_ROOM_CALL_LINK_GUIDE_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl458);
        PropertyReference0Impl propertyReference0Impl459 = new PropertyReference0Impl(C0Q6W.class, "LIVE_RADIO_DARK_MASK_OPT", "getLIVE_RADIO_DARK_MASK_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl459);
        PropertyReference0Impl propertyReference0Impl460 = new PropertyReference0Impl(C0Q6W.class, "LIVE_RADIO_ANCHOR_INFO_VISIBILITY_OPT", "getLIVE_RADIO_ANCHOR_INFO_VISIBILITY_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl460);
        PropertyReference0Impl propertyReference0Impl461 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VOICE_ROOM_LINK_MIC_SCENE_LIST", "getLIVE_VOICE_ROOM_LINK_MIC_SCENE_LIST()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl461);
        PropertyReference0Impl propertyReference0Impl462 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_ONLINE_FLOAT_WINDOW_DISMISS_ADD_RESET_LINKER_STATE_PARAMS", "getLIVE_LINKMIC_ONLINE_FLOAT_WINDOW_DISMISS_ADD_RESET_LINKER_STATE_PARAMS()Z", 1);
        Reflection.property0(propertyReference0Impl462);
        PropertyReference0Impl propertyReference0Impl463 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TEAM_FIGHT_OPEN_PANEL_LYNX", "getLIVE_TEAM_FIGHT_OPEN_PANEL_LYNX()Lcom/bytedance/android/livesdk/config/TeamFightLynxConfig;", 1);
        Reflection.property0(propertyReference0Impl463);
        PropertyReference0Impl propertyReference0Impl464 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TEAM_FIGHT_MANAGER_PANEL_LYNX", "getLIVE_TEAM_FIGHT_MANAGER_PANEL_LYNX()Lcom/bytedance/android/livesdk/config/TeamFightLynxConfig;", 1);
        Reflection.property0(propertyReference0Impl464);
        PropertyReference0Impl propertyReference0Impl465 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_SONG_START_PANEL", "getLIVE_INTERACT_SONG_START_PANEL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl465);
        PropertyReference0Impl propertyReference0Impl466 = new PropertyReference0Impl(C0Q6W.class, "LIVE_INTERACT_SONG_SELECT_SONG", "getLIVE_INTERACT_SONG_SELECT_SONG()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl466);
        PropertyReference0Impl propertyReference0Impl467 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_AUDIO_PERMISSION_TASK_DELAY", "getMULTI_LINK_AUDIO_PERMISSION_TASK_DELAY()J", 1);
        Reflection.property0(propertyReference0Impl467);
        PropertyReference0Impl propertyReference0Impl468 = new PropertyReference0Impl(C0Q6W.class, "LINK_VIDEO_SELF_PREVIEW_ENABLE", "getLINK_VIDEO_SELF_PREVIEW_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl468);
        PropertyReference0Impl propertyReference0Impl469 = new PropertyReference0Impl(C0Q6W.class, "LINK_VOICE_SELF_PREVIEW_ENABLE", "getLINK_VOICE_SELF_PREVIEW_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl469);
        PropertyReference0Impl propertyReference0Impl470 = new PropertyReference0Impl(C0Q6W.class, "VIDEO_TALK_MARGIN_TOP", "getVIDEO_TALK_MARGIN_TOP()I", 1);
        Reflection.property0(propertyReference0Impl470);
        PropertyReference0Impl propertyReference0Impl471 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PLAYMODE_SWITCH_TO_VOICE_CHAT_ROOM_FORBID_SELECT_THEME", "getLIVE_PLAYMODE_SWITCH_TO_VOICE_CHAT_ROOM_FORBID_SELECT_THEME()Z", 1);
        Reflection.property0(propertyReference0Impl471);
        PropertyReference0Impl propertyReference0Impl472 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VOICE_CHAT_ROOM_SWITCH_SCENE_SELECT_THEME_BALCK_LIST", "getLIVE_VOICE_CHAT_ROOM_SWITCH_SCENE_SELECT_THEME_BALCK_LIST()[Ljava/lang/Integer;", 1);
        Reflection.property0(propertyReference0Impl472);
        PropertyReference0Impl propertyReference0Impl473 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_LIVE_THEME_CONFIG", "getLIVE_KTV_LIVE_THEME_CONFIG()Lcom/bytedance/android/livesdkapi/model/VoiceLiveThemeConfig;", 1);
        Reflection.property0(propertyReference0Impl473);
        PropertyReference0Impl propertyReference0Impl474 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PAID_LINK_MIC_COUNT_DOWN_ENABLE", "getLIVE_PAID_LINK_MIC_COUNT_DOWN_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl474);
        PropertyReference0Impl propertyReference0Impl475 = new PropertyReference0Impl(C0Q6W.class, "LIVE_DOUBLE_INTERACT_SHOW_SWITCH_SCENE_BUTTON", "getLIVE_DOUBLE_INTERACT_SHOW_SWITCH_SCENE_BUTTON()Z", 1);
        Reflection.property0(propertyReference0Impl475);
        PropertyReference0Impl propertyReference0Impl476 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_DYNAMIC_ISLAND_LAYOUT_CONFIG", "getLIVE_LINKMIC_DYNAMIC_ISLAND_LAYOUT_CONFIG()Lcom/bytedance/android/livesdk/config/LiveLinkmicDynamicIslandLayoutConfig;", 1);
        Reflection.property0(propertyReference0Impl476);
        PropertyReference0Impl propertyReference0Impl477 = new PropertyReference0Impl(C0Q6W.class, "DIGG_TAP_MAX_INTERVAL", "getDIGG_TAP_MAX_INTERVAL()J", 1);
        Reflection.property0(propertyReference0Impl477);
        PropertyReference0Impl propertyReference0Impl478 = new PropertyReference0Impl(C0Q6W.class, "LINK_MULTI_SEAT_WIDGET_RANDOM_EMOJI_ENABLE", "getLINK_MULTI_SEAT_WIDGET_RANDOM_EMOJI_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl478);
        PropertyReference0Impl propertyReference0Impl479 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_VIDEO_MISS_FIX", "getLIVE_KTV_VIDEO_MISS_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl479);
        PropertyReference0Impl propertyReference0Impl480 = new PropertyReference0Impl(C0Q6W.class, "LIVE_XPLAY_PAUSE_OR_RESUME_GAME_SWITCH", "getLIVE_XPLAY_PAUSE_OR_RESUME_GAME_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl480);
        PropertyReference0Impl propertyReference0Impl481 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ENABLE_BLACK_FRAME_WHEN_PREVIEW_WITH_RTC_PUBLIC", "getLIVE_ENABLE_BLACK_FRAME_WHEN_PREVIEW_WITH_RTC_PUBLIC()Z", 1);
        Reflection.property0(propertyReference0Impl481);
        PropertyReference0Impl propertyReference0Impl482 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_REVENUE_GIFT_MONITOR_ENABLE", "getLIVE_MULTI_REVENUE_GIFT_MONITOR_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl482);
        PropertyReference0Impl propertyReference0Impl483 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VOICE_CHAT_ENTER_BACKGROUND_MUTE_FIX", "getLIVE_VOICE_CHAT_ENTER_BACKGROUND_MUTE_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl483);
        PropertyReference0Impl propertyReference0Impl484 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ROOM_BATTLE_VIDEO_REMOTE_MUTE_FALLBACK", "getLIVE_ROOM_BATTLE_VIDEO_REMOTE_MUTE_FALLBACK()Z", 1);
        Reflection.property0(propertyReference0Impl484);
        PropertyReference0Impl propertyReference0Impl485 = new PropertyReference0Impl(C0Q6W.class, "LIVE_ROOM_BATTLE_VOICE_WAVE_MIX_FIX", "getLIVE_ROOM_BATTLE_VOICE_WAVE_MIX_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl485);
        PropertyReference0Impl propertyReference0Impl486 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VOICE_CHAT_ENTER_INFO_CLEAR_FIX", "getLIVE_VOICE_CHAT_ENTER_INFO_CLEAR_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl486);
        PropertyReference0Impl propertyReference0Impl487 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SAAS_INTERCEPT_ORDER_SONG", "getLIVE_SAAS_INTERCEPT_ORDER_SONG()Z", 1);
        Reflection.property0(propertyReference0Impl487);
        PropertyReference0Impl propertyReference0Impl488 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SAAS_ADMIN_LINKMIC_PLAY_ITEM_CONFIG", "getLIVE_SAAS_ADMIN_LINKMIC_PLAY_ITEM_CONFIG()Lcom/bytedance/android/livesdk/config/LiveSaasAdminLinkmicPlayItemConfig;", 1);
        Reflection.property0(propertyReference0Impl488);
        PropertyReference0Impl propertyReference0Impl489 = new PropertyReference0Impl(C0Q6W.class, "LIVE_SAAS_ROOM_FIGHT_PUBLIC_STREAM_SWITCH_TO_SINGLE_VIEW", "getLIVE_SAAS_ROOM_FIGHT_PUBLIC_STREAM_SWITCH_TO_SINGLE_VIEW()Z", 1);
        Reflection.property0(propertyReference0Impl489);
        PropertyReference0Impl propertyReference0Impl490 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_RESULT_LEAVE_PAGE_V2_ENABLE", "getLIVE_LINKMIC_RESULT_LEAVE_PAGE_V2_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl490);
        PropertyReference0Impl propertyReference0Impl491 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINKMIC_RESULT_LEAVE_PAGE_V2_CONFIG", "getLIVE_LINKMIC_RESULT_LEAVE_PAGE_V2_CONFIG()Ljava/util/Map;", 1);
        Reflection.property0(propertyReference0Impl491);
        PropertyReference0Impl propertyReference0Impl492 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_FEED_VIEW_PLAYER_FLUTTER_OPT", "getMULTI_LINK_FEED_VIEW_PLAYER_FLUTTER_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl492);
        PropertyReference0Impl propertyReference0Impl493 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_FRAGMENT_PERMISSION_GUARANTOR_CHECK_CONTENT", "getINTERACT_FRAGMENT_PERMISSION_GUARANTOR_CHECK_CONTENT()[Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl493);
        PropertyReference0Impl propertyReference0Impl494 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT", "getINTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT()[Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl494);
        PropertyReference0Impl propertyReference0Impl495 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT_COMMON", "getINTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT_COMMON()[Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl495);
        PropertyReference0Impl propertyReference0Impl496 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_ACTIVITY_PERMISSION_GUARANTOR_LIVE_CONTAINER", "getINTERACT_ACTIVITY_PERMISSION_GUARANTOR_LIVE_CONTAINER()[Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl496);
        PropertyReference0Impl propertyReference0Impl497 = new PropertyReference0Impl(C0Q6W.class, "MULTI_LINK_FEED_VIEW_OFFSET_OPT", "getMULTI_LINK_FEED_VIEW_OFFSET_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl497);
        PropertyReference0Impl propertyReference0Impl498 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_LINK_PLAYMODE_WIDGET_LOAD_FIX", "getLIVE_MULTI_LINK_PLAYMODE_WIDGET_LOAD_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl498);
        PropertyReference0Impl propertyReference0Impl499 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_LINK_DYNAMIC_SERVICE_LOAD_FIX", "getLIVE_MULTI_LINK_DYNAMIC_SERVICE_LOAD_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl499);
        PropertyReference0Impl propertyReference0Impl500 = new PropertyReference0Impl(C0Q6W.class, "LIVE_LINK_ROOM_FIGHT_SUPPORT_WRDS", "getLIVE_LINK_ROOM_FIGHT_SUPPORT_WRDS()Z", 1);
        Reflection.property0(propertyReference0Impl500);
        PropertyReference0Impl propertyReference0Impl501 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_FOR_API", "getLIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_FOR_API()Z", 1);
        Reflection.property0(propertyReference0Impl501);
        PropertyReference0Impl propertyReference0Impl502 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_FOR_MSG", "getLIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_FOR_MSG()Z", 1);
        Reflection.property0(propertyReference0Impl502);
        PropertyReference0Impl propertyReference0Impl503 = new PropertyReference0Impl(C0Q6W.class, "LIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_TIMEOUT_MS", "getLIVE_TALK_ROOM_SUPPORT_ROOM_DATA_SYNC_TIMEOUT_MS()J", 1);
        Reflection.property0(propertyReference0Impl503);
        PropertyReference0Impl propertyReference0Impl504 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PC_LANDSCAPE_LINKMIC_ENABLE", "getLIVE_PC_LANDSCAPE_LINKMIC_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl504);
        PropertyReference0Impl propertyReference0Impl505 = new PropertyReference0Impl(C0Q6W.class, "LINK_CHECK_ENABLE", "getLINK_CHECK_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl505);
        PropertyReference0Impl propertyReference0Impl506 = new PropertyReference0Impl(C0Q6W.class, "LINK_CHECK_INTERVAL", "getLINK_CHECK_INTERVAL()I", 1);
        Reflection.property0(propertyReference0Impl506);
        PropertyReference0Impl propertyReference0Impl507 = new PropertyReference0Impl(C0Q6W.class, "LINK_CHECK_LIST_OPT_ENABLE", "getLINK_CHECK_LIST_OPT_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl507);
        PropertyReference0Impl propertyReference0Impl508 = new PropertyReference0Impl(C0Q6W.class, "LINK_MONITOR_EVNET_BLACK_LIST", "getLINK_MONITOR_EVNET_BLACK_LIST()Ljava/util/List;", 1);
        Reflection.property0(propertyReference0Impl508);
        PropertyReference0Impl propertyReference0Impl509 = new PropertyReference0Impl(C0Q6W.class, "INTERACT_SEI_UID_DISABLE", "getINTERACT_SEI_UID_DISABLE()Z", 1);
        Reflection.property0(propertyReference0Impl509);
        PropertyReference0Impl propertyReference0Impl510 = new PropertyReference0Impl(C0Q6W.class, "LINK_SEI_UID_SHRINK", "getLINK_SEI_UID_SHRINK()Z", 1);
        Reflection.property0(propertyReference0Impl510);
        PropertyReference0Impl propertyReference0Impl511 = new PropertyReference0Impl(C0Q6W.class, "AUDIO_TALK_STATE_SEI", "getAUDIO_TALK_STATE_SEI()Z", 1);
        Reflection.property0(propertyReference0Impl511);
        PropertyReference0Impl propertyReference0Impl512 = new PropertyReference0Impl(C0Q6W.class, "MULTI_ANCHOR_BACKUP_STREAM_DISABLE", "getMULTI_ANCHOR_BACKUP_STREAM_DISABLE()Z", 1);
        Reflection.property0(propertyReference0Impl512);
        PropertyReference0Impl propertyReference0Impl513 = new PropertyReference0Impl(C0Q6W.class, "VIDEO_TALK_POS_SEI_ENABLE", "getVIDEO_TALK_POS_SEI_ENABLE()Z", 1);
        Reflection.property0(propertyReference0Impl513);
        PropertyReference0Impl propertyReference0Impl514 = new PropertyReference0Impl(C0Q6W.class, "LIVE_CHANNEL_LINK_REMOTE_DEFAULT_VOLUME", "getLIVE_CHANNEL_LINK_REMOTE_DEFAULT_VOLUME()I", 1);
        Reflection.property0(propertyReference0Impl514);
        PropertyReference0Impl propertyReference0Impl515 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PK_END_ENABLE_STREAM_MIXER_ANCHOR_SELF", "getLIVE_PK_END_ENABLE_STREAM_MIXER_ANCHOR_SELF()Z", 1);
        Reflection.property0(propertyReference0Impl515);
        PropertyReference0Impl propertyReference0Impl516 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_LINK_UPDATE_ONLINE_LIST_BACKGROUND_STATUS_IGNORE_FROM", "getLIVE_MULTI_LINK_UPDATE_ONLINE_LIST_BACKGROUND_STATUS_IGNORE_FROM()Z", 1);
        Reflection.property0(propertyReference0Impl516);
        PropertyReference0Impl propertyReference0Impl517 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PK_AUDIENCE_PAID_LINK_ANONYMOUS_AVATAR_FIX", "getLIVE_PK_AUDIENCE_PAID_LINK_ANONYMOUS_AVATAR_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl517);
        PropertyReference0Impl propertyReference0Impl518 = new PropertyReference0Impl(C0Q6W.class, "LIVE_PREVIEW_ENTER_ROOM_SMOOTH", "getLIVE_PREVIEW_ENTER_ROOM_SMOOTH()I", 1);
        Reflection.property0(propertyReference0Impl518);
        PropertyReference0Impl propertyReference0Impl519 = new PropertyReference0Impl(C0Q6W.class, "LIVE_KTV_ROOM_SINGER_LYRICS_FREQUENT", "getLIVE_KTV_ROOM_SINGER_LYRICS_FREQUENT()I", 1);
        Reflection.property0(propertyReference0Impl519);
        PropertyReference0Impl propertyReference0Impl520 = new PropertyReference0Impl(C0Q6W.class, "LIVE_VICE_SINGER_SHOW_SECOND_LINE_LYRIC_FALL_BACK", "getLIVE_VICE_SINGER_SHOW_SECOND_LINE_LYRIC_FALL_BACK()Z", 1);
        Reflection.property0(propertyReference0Impl520);
        PropertyReference0Impl propertyReference0Impl521 = new PropertyReference0Impl(C0Q6W.class, "LIVE_DIGIT_AVATAR_MUTE_VIDEO_STREAM_PROC_SWITCH", "getLIVE_DIGIT_AVATAR_MUTE_VIDEO_STREAM_PROC_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl521);
        PropertyReference0Impl propertyReference0Impl522 = new PropertyReference0Impl(C0Q6W.class, "LIVE_HAMLET_STREAM_CONFIG_V2", "getLIVE_HAMLET_STREAM_CONFIG_V2()Lcom/bytedance/android/livesdkapi/model/com/bytedance/android/livesdk/config/HamletLiveMediaMockConfig;", 1);
        Reflection.property0(propertyReference0Impl522);
        PropertyReference0Impl propertyReference0Impl523 = new PropertyReference0Impl(C0Q6W.class, "LIVE_MULTI_LINK_INTERACTIVE_SONG_WIDGET_OPT", "getLIVE_MULTI_LINK_INTERACTIVE_SONG_WIDGET_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl523);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5, propertyReference0Impl6, propertyReference0Impl7, propertyReference0Impl8, propertyReference0Impl9, propertyReference0Impl10, propertyReference0Impl11, propertyReference0Impl12, propertyReference0Impl13, propertyReference0Impl14, propertyReference0Impl15, propertyReference0Impl16, propertyReference0Impl17, propertyReference0Impl18, propertyReference0Impl19, propertyReference0Impl20, propertyReference0Impl21, propertyReference0Impl22, propertyReference0Impl23, propertyReference0Impl24, propertyReference0Impl25, propertyReference0Impl26, propertyReference0Impl27, propertyReference0Impl28, propertyReference0Impl29, propertyReference0Impl30, propertyReference0Impl31, propertyReference0Impl32, propertyReference0Impl33, propertyReference0Impl34, propertyReference0Impl35, propertyReference0Impl36, propertyReference0Impl37, propertyReference0Impl38, propertyReference0Impl39, propertyReference0Impl40, propertyReference0Impl41, propertyReference0Impl42, propertyReference0Impl43, propertyReference0Impl44, propertyReference0Impl45, propertyReference0Impl46, propertyReference0Impl47, propertyReference0Impl48, propertyReference0Impl49, propertyReference0Impl50, propertyReference0Impl51, propertyReference0Impl52, propertyReference0Impl53, propertyReference0Impl54, propertyReference0Impl55, propertyReference0Impl56, propertyReference0Impl57, propertyReference0Impl58, propertyReference0Impl59, propertyReference0Impl60, propertyReference0Impl61, propertyReference0Impl62, propertyReference0Impl63, propertyReference0Impl64, propertyReference0Impl65, propertyReference0Impl66, propertyReference0Impl67, propertyReference0Impl68, propertyReference0Impl69, propertyReference0Impl70, propertyReference0Impl71, propertyReference0Impl72, propertyReference0Impl73, propertyReference0Impl74, propertyReference0Impl75, propertyReference0Impl76, propertyReference0Impl77, propertyReference0Impl78, propertyReference0Impl79, propertyReference0Impl80, propertyReference0Impl81, propertyReference0Impl82, propertyReference0Impl83, propertyReference0Impl84, propertyReference0Impl85, propertyReference0Impl86, propertyReference0Impl87, propertyReference0Impl88, propertyReference0Impl89, propertyReference0Impl90, propertyReference0Impl91, propertyReference0Impl92, propertyReference0Impl93, propertyReference0Impl94, propertyReference0Impl95, propertyReference0Impl96, propertyReference0Impl97, propertyReference0Impl98, propertyReference0Impl99, propertyReference0Impl100, propertyReference0Impl101, propertyReference0Impl102, propertyReference0Impl103, propertyReference0Impl104, propertyReference0Impl105, propertyReference0Impl106, propertyReference0Impl107, propertyReference0Impl108, propertyReference0Impl109, propertyReference0Impl110, propertyReference0Impl111, propertyReference0Impl112, propertyReference0Impl113, propertyReference0Impl114, propertyReference0Impl115, propertyReference0Impl116, propertyReference0Impl117, propertyReference0Impl118, propertyReference0Impl119, propertyReference0Impl120, propertyReference0Impl121, propertyReference0Impl122, propertyReference0Impl123, propertyReference0Impl124, propertyReference0Impl125, propertyReference0Impl126, propertyReference0Impl127, propertyReference0Impl128, propertyReference0Impl129, propertyReference0Impl130, propertyReference0Impl131, propertyReference0Impl132, propertyReference0Impl133, propertyReference0Impl134, propertyReference0Impl135, propertyReference0Impl136, propertyReference0Impl137, propertyReference0Impl138, propertyReference0Impl139, propertyReference0Impl140, propertyReference0Impl141, propertyReference0Impl142, propertyReference0Impl143, propertyReference0Impl144, propertyReference0Impl145, propertyReference0Impl146, propertyReference0Impl147, propertyReference0Impl148, propertyReference0Impl149, propertyReference0Impl150, propertyReference0Impl151, propertyReference0Impl152, propertyReference0Impl153, propertyReference0Impl154, propertyReference0Impl155, propertyReference0Impl156, propertyReference0Impl157, propertyReference0Impl158, propertyReference0Impl159, propertyReference0Impl160, propertyReference0Impl161, propertyReference0Impl162, propertyReference0Impl163, propertyReference0Impl164, propertyReference0Impl165, propertyReference0Impl166, propertyReference0Impl167, propertyReference0Impl168, propertyReference0Impl169, propertyReference0Impl170, propertyReference0Impl171, propertyReference0Impl172, propertyReference0Impl173, propertyReference0Impl174, propertyReference0Impl175, propertyReference0Impl176, propertyReference0Impl177, propertyReference0Impl178, propertyReference0Impl179, propertyReference0Impl180, propertyReference0Impl181, propertyReference0Impl182, propertyReference0Impl183, propertyReference0Impl184, propertyReference0Impl185, propertyReference0Impl186, propertyReference0Impl187, propertyReference0Impl188, propertyReference0Impl189, propertyReference0Impl190, propertyReference0Impl191, propertyReference0Impl192, propertyReference0Impl193, propertyReference0Impl194, propertyReference0Impl195, propertyReference0Impl196, propertyReference0Impl197, propertyReference0Impl198, propertyReference0Impl199, propertyReference0Impl200, propertyReference0Impl201, propertyReference0Impl202, propertyReference0Impl203, propertyReference0Impl204, propertyReference0Impl205, propertyReference0Impl206, propertyReference0Impl207, propertyReference0Impl208, propertyReference0Impl209, propertyReference0Impl210, propertyReference0Impl211, propertyReference0Impl212, propertyReference0Impl213, propertyReference0Impl214, propertyReference0Impl215, propertyReference0Impl216, propertyReference0Impl217, propertyReference0Impl218, propertyReference0Impl219, propertyReference0Impl220, propertyReference0Impl221, propertyReference0Impl222, propertyReference0Impl223, propertyReference0Impl224, propertyReference0Impl225, propertyReference0Impl226, propertyReference0Impl227, propertyReference0Impl228, propertyReference0Impl229, propertyReference0Impl230, propertyReference0Impl231, propertyReference0Impl232, propertyReference0Impl233, propertyReference0Impl234, propertyReference0Impl235, propertyReference0Impl236, propertyReference0Impl237, propertyReference0Impl238, propertyReference0Impl239, propertyReference0Impl240, propertyReference0Impl241, propertyReference0Impl242, propertyReference0Impl243, propertyReference0Impl244, propertyReference0Impl245, propertyReference0Impl246, propertyReference0Impl247, propertyReference0Impl248, propertyReference0Impl249, propertyReference0Impl250, propertyReference0Impl251, propertyReference0Impl252, propertyReference0Impl253, propertyReference0Impl254, propertyReference0Impl255, propertyReference0Impl256, propertyReference0Impl257, propertyReference0Impl258, propertyReference0Impl259, propertyReference0Impl260, propertyReference0Impl261, propertyReference0Impl262, propertyReference0Impl263, propertyReference0Impl264, propertyReference0Impl265, propertyReference0Impl266, propertyReference0Impl267, propertyReference0Impl268, propertyReference0Impl269, propertyReference0Impl270, propertyReference0Impl271, propertyReference0Impl272, propertyReference0Impl273, propertyReference0Impl274, propertyReference0Impl275, propertyReference0Impl276, propertyReference0Impl277, propertyReference0Impl278, propertyReference0Impl279, propertyReference0Impl280, propertyReference0Impl281, propertyReference0Impl282, propertyReference0Impl283, propertyReference0Impl284, propertyReference0Impl285, propertyReference0Impl286, propertyReference0Impl287, propertyReference0Impl288, propertyReference0Impl289, propertyReference0Impl290, propertyReference0Impl291, propertyReference0Impl292, propertyReference0Impl293, propertyReference0Impl294, propertyReference0Impl295, propertyReference0Impl296, propertyReference0Impl297, propertyReference0Impl298, propertyReference0Impl299, propertyReference0Impl300, propertyReference0Impl301, propertyReference0Impl302, propertyReference0Impl303, propertyReference0Impl304, propertyReference0Impl305, propertyReference0Impl306, propertyReference0Impl307, propertyReference0Impl308, propertyReference0Impl309, propertyReference0Impl310, propertyReference0Impl311, propertyReference0Impl312, propertyReference0Impl313, propertyReference0Impl314, propertyReference0Impl315, propertyReference0Impl316, propertyReference0Impl317, propertyReference0Impl318, propertyReference0Impl319, propertyReference0Impl320, propertyReference0Impl321, propertyReference0Impl322, propertyReference0Impl323, propertyReference0Impl324, propertyReference0Impl325, propertyReference0Impl326, propertyReference0Impl327, propertyReference0Impl328, propertyReference0Impl329, propertyReference0Impl330, propertyReference0Impl331, propertyReference0Impl332, propertyReference0Impl333, propertyReference0Impl334, propertyReference0Impl335, propertyReference0Impl336, propertyReference0Impl337, propertyReference0Impl338, propertyReference0Impl339, propertyReference0Impl340, propertyReference0Impl341, propertyReference0Impl342, propertyReference0Impl343, propertyReference0Impl344, propertyReference0Impl345, propertyReference0Impl346, propertyReference0Impl347, propertyReference0Impl348, propertyReference0Impl349, propertyReference0Impl350, propertyReference0Impl351, propertyReference0Impl352, propertyReference0Impl353, propertyReference0Impl354, propertyReference0Impl355, propertyReference0Impl356, propertyReference0Impl357, propertyReference0Impl358, propertyReference0Impl359, propertyReference0Impl360, propertyReference0Impl361, propertyReference0Impl362, propertyReference0Impl363, propertyReference0Impl364, propertyReference0Impl365, propertyReference0Impl366, propertyReference0Impl367, propertyReference0Impl368, propertyReference0Impl369, propertyReference0Impl370, propertyReference0Impl371, propertyReference0Impl372, propertyReference0Impl373, propertyReference0Impl374, propertyReference0Impl375, propertyReference0Impl376, propertyReference0Impl377, propertyReference0Impl378, propertyReference0Impl379, propertyReference0Impl380, propertyReference0Impl381, propertyReference0Impl382, propertyReference0Impl383, propertyReference0Impl384, propertyReference0Impl385, propertyReference0Impl386, propertyReference0Impl387, propertyReference0Impl388, propertyReference0Impl389, propertyReference0Impl390, propertyReference0Impl391, propertyReference0Impl392, propertyReference0Impl393, propertyReference0Impl394, propertyReference0Impl395, propertyReference0Impl396, propertyReference0Impl397, propertyReference0Impl398, propertyReference0Impl399, propertyReference0Impl400, propertyReference0Impl401, propertyReference0Impl402, propertyReference0Impl403, propertyReference0Impl404, propertyReference0Impl405, propertyReference0Impl406, propertyReference0Impl407, propertyReference0Impl408, propertyReference0Impl409, propertyReference0Impl410, propertyReference0Impl411, propertyReference0Impl412, propertyReference0Impl413, propertyReference0Impl414, propertyReference0Impl415, propertyReference0Impl416, propertyReference0Impl417, propertyReference0Impl418, propertyReference0Impl419, propertyReference0Impl420, propertyReference0Impl421, propertyReference0Impl422, propertyReference0Impl423, propertyReference0Impl424, propertyReference0Impl425, propertyReference0Impl426, propertyReference0Impl427, propertyReference0Impl428, propertyReference0Impl429, propertyReference0Impl430, propertyReference0Impl431, propertyReference0Impl432, propertyReference0Impl433, propertyReference0Impl434, propertyReference0Impl435, propertyReference0Impl436, propertyReference0Impl437, propertyReference0Impl438, propertyReference0Impl439, propertyReference0Impl440, propertyReference0Impl441, propertyReference0Impl442, propertyReference0Impl443, propertyReference0Impl444, propertyReference0Impl445, propertyReference0Impl446, propertyReference0Impl447, propertyReference0Impl448, propertyReference0Impl449, propertyReference0Impl450, propertyReference0Impl451, propertyReference0Impl452, propertyReference0Impl453, propertyReference0Impl454, propertyReference0Impl455, propertyReference0Impl456, propertyReference0Impl457, propertyReference0Impl458, propertyReference0Impl459, propertyReference0Impl460, propertyReference0Impl461, propertyReference0Impl462, propertyReference0Impl463, propertyReference0Impl464, propertyReference0Impl465, propertyReference0Impl466, propertyReference0Impl467, propertyReference0Impl468, propertyReference0Impl469, propertyReference0Impl470, propertyReference0Impl471, propertyReference0Impl472, propertyReference0Impl473, propertyReference0Impl474, propertyReference0Impl475, propertyReference0Impl476, propertyReference0Impl477, propertyReference0Impl478, propertyReference0Impl479, propertyReference0Impl480, propertyReference0Impl481, propertyReference0Impl482, propertyReference0Impl483, propertyReference0Impl484, propertyReference0Impl485, propertyReference0Impl486, propertyReference0Impl487, propertyReference0Impl488, propertyReference0Impl489, propertyReference0Impl490, propertyReference0Impl491, propertyReference0Impl492, propertyReference0Impl493, propertyReference0Impl494, propertyReference0Impl495, propertyReference0Impl496, propertyReference0Impl497, propertyReference0Impl498, propertyReference0Impl499, propertyReference0Impl500, propertyReference0Impl501, propertyReference0Impl502, propertyReference0Impl503, propertyReference0Impl504, propertyReference0Impl505, propertyReference0Impl506, propertyReference0Impl507, propertyReference0Impl508, propertyReference0Impl509, propertyReference0Impl510, propertyReference0Impl511, propertyReference0Impl512, propertyReference0Impl513, propertyReference0Impl514, propertyReference0Impl515, propertyReference0Impl516, propertyReference0Impl517, propertyReference0Impl518, propertyReference0Impl519, propertyReference0Impl520, propertyReference0Impl521, propertyReference0Impl522, propertyReference0Impl523};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.TRUE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_multilink_layer_enable_nita_inflate", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZIZ(), c0q60.LIZ(), c0q60.LIZJ(), c0q60.LIZLLL(), kPropertyArr[0]);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("102", "103", "104", "105", "106", "107", "108", "5", "11", "12", "3", "43", "112", "15");
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        C0Q60 c0q602 = new C0Q60("multi_link_base_common_window_support_video_position_ext_info", listMutableListOf, TypesJVMKt.getJavaType(Reflection.mutableCollectionType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class))))), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZIZ(), c0q602.LIZ(), c0q602.LIZJ(), c0q602.LIZLLL(), kPropertyArr[1]);
        Boolean bool2 = Boolean.FALSE;
        C0Q60 c0q603 = new C0Q60("multi_link_pc_horizontal_disable_linkmic", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZIZ(), c0q603.LIZ(), c0q603.LIZJ(), c0q603.LIZLLL(), kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("multi_link_pc_horizontal_feed_theme_gone", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZIZ(), c0q604.LIZ(), c0q604.LIZJ(), c0q604.LIZLLL(), kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_toolbar_button_dynamic_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), true);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZIZ(), c0q605.LIZ(), c0q605.LIZJ(), c0q605.LIZLLL(), kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("multi_link_bluetooth_permission", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q606.LIZIZ(), c0q606.LIZ(), c0q606.LIZJ(), c0q606.LIZLLL(), kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("multi_revenue_trace_log_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q607.LIZIZ(), c0q607.LIZ(), c0q607.LIZJ(), c0q607.LIZLLL(), kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("multi_link_enter_room_log_extra_params", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZIZ(), c0q608.LIZ(), c0q608.LIZJ(), c0q608.LIZLLL(), kPropertyArr[7]);
        C0Q60 c0q609 = new C0Q60("live_paid_linkmic_integration_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q609.LIZIZ(), c0q609.LIZ(), c0q609.LIZJ(), c0q609.LIZLLL(), kPropertyArr[8]);
        C0Q60 c0q6010 = new C0Q60("ktv_sei_safe_check", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIJ = UltraSettingsManager.LIZ().LIZ(c0q6010.LIZIZ(), c0q6010.LIZ(), c0q6010.LIZJ(), c0q6010.LIZLLL(), kPropertyArr[9]);
        C0Q60 c0q6011 = new C0Q60("live_block_real_name_verify_jsb_callback", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIJJI = UltraSettingsManager.LIZ().LIZ(c0q6011.LIZIZ(), c0q6011.LIZ(), c0q6011.LIZJ(), c0q6011.LIZLLL(), kPropertyArr[10]);
        C0Q60 c0q6012 = new C0Q60("live_audio_anchor_send_no_link_sei", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIL = UltraSettingsManager.LIZ().LIZ(c0q6012.LIZIZ(), c0q6012.LIZ(), c0q6012.LIZJ(), c0q6012.LIZLLL(), kPropertyArr[11]);
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"type", "start_enter_room", "start_request_feed", "end_request_feed", "start_request_room", "end_request_room", "start_setup", "end_setup", "room_container_build", "play_container_build", "play_container_end", "start_pull_stream", "first_frame", "playing", "stream_start", "stream_sdk_dns_analysis_end", "end_p0_widget_load", "duration_param_build", "duration_feed_request", "duration_start_page", "duration_page_init", "duration_room_container_build", "duration_play_container_build", "duration_wait_playing"});
        LJIILIIL = listListOf;
        C0Q60 c0q6013 = new C0Q60("multi_link_enter_room_log_keys", listListOf, TypesJVMKt.getJavaType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class)))), false);
        LJIILJJIL = UltraSettingsManager.LIZ().LIZ(c0q6013.LIZIZ(), c0q6013.LIZ(), c0q6013.LIZJ(), c0q6013.LIZLLL(), kPropertyArr[12]);
        C0Q60 c0q6014 = new C0Q60("multi_link_play_mode_config_themed_competition", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIILL = UltraSettingsManager.LIZ().LIZ(c0q6014.LIZIZ(), c0q6014.LIZ(), c0q6014.LIZJ(), c0q6014.LIZLLL(), kPropertyArr[13]);
        C0Q60 c0q6015 = new C0Q60("multi_link_play_mode_config_self_discipline", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIILLIIL = UltraSettingsManager.LIZ().LIZ(c0q6015.LIZIZ(), c0q6015.LIZ(), c0q6015.LIZJ(), c0q6015.LIZLLL(), kPropertyArr[14]);
        C0Q60 c0q6016 = new C0Q60("multi_link_play_mode_config_paid_link", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIZILJ = UltraSettingsManager.LIZ().LIZ(c0q6016.LIZIZ(), c0q6016.LIZ(), c0q6016.LIZJ(), c0q6016.LIZLLL(), kPropertyArr[15]);
        C0Q60 c0q6017 = new C0Q60("live_chat_channel_public_stream_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIJ = UltraSettingsManager.LIZ().LIZ(c0q6017.LIZIZ(), c0q6017.LIZ(), c0q6017.LIZJ(), c0q6017.LIZLLL(), kPropertyArr[16]);
        C0Q60 c0q6018 = new C0Q60("live_multi_scene_enter_room_log", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIJI = UltraSettingsManager.LIZ().LIZ(c0q6018.LIZIZ(), c0q6018.LIZ(), c0q6018.LIZJ(), c0q6018.LIZLLL(), kPropertyArr[17]);
        Class cls2 = Integer.TYPE;
        C0Q60 c0q6019 = new C0Q60("live_enable_anchor_chat_opt_group", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIJJ = UltraSettingsManager.LIZ().LIZ(c0q6019.LIZIZ(), c0q6019.LIZ(), c0q6019.LIZJ(), c0q6019.LIZLLL(), kPropertyArr[18]);
        C0Q60 c0q6020 = new C0Q60("enable_link_plugin_pre_load", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIJJLI = UltraSettingsManager.LIZ().LIZ(c0q6020.LIZIZ(), c0q6020.LIZ(), c0q6020.LIZJ(), c0q6020.LIZLLL(), kPropertyArr[19]);
        C0Q60 c0q6021 = new C0Q60("ktv_fast_enter_room_enable", 1, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJIL = UltraSettingsManager.LIZ().LIZ(c0q6021.LIZIZ(), c0q6021.LIZ(), c0q6021.LIZJ(), c0q6021.LIZLLL(), kPropertyArr[20]);
        C0Q60 c0q6022 = new C0Q60("live_interact_emoji_disable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJ = UltraSettingsManager.LIZ().LIZ(c0q6022.LIZIZ(), c0q6022.LIZ(), c0q6022.LIZJ(), c0q6022.LIZLLL(), kPropertyArr[21]);
        C0Q60 c0q6023 = new C0Q60("live_talk_room_support_admin_operate", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJI = UltraSettingsManager.LIZ().LIZ(c0q6023.LIZIZ(), c0q6023.LIZ(), c0q6023.LIZJ(), c0q6023.LIZLLL(), kPropertyArr[22]);
        C0Q60 c0q6024 = new C0Q60("live_multi_scene_enter_room_sync_to_full_link", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJIFFI = UltraSettingsManager.LIZ().LIZ(c0q6024.LIZIZ(), c0q6024.LIZ(), c0q6024.LIZJ(), c0q6024.LIZLLL(), kPropertyArr[23]);
        C0Q60 c0q6025 = new C0Q60("live_multi_scene_preview_log", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJII = UltraSettingsManager.LIZ().LIZ(c0q6025.LIZIZ(), c0q6025.LIZ(), c0q6025.LIZJ(), c0q6025.LIZLLL(), kPropertyArr[24]);
        C0Q60 c0q6026 = new C0Q60("live_multi_scene_preview_ui_log", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJIII = UltraSettingsManager.LIZ().LIZ(c0q6026.LIZIZ(), c0q6026.LIZ(), c0q6026.LIZJ(), c0q6026.LIZLLL(), kPropertyArr[25]);
        C0Q60 c0q6027 = new C0Q60("video_ktv_update_rtc_param_when_switch_camera", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJIIJ = UltraSettingsManager.LIZ().LIZ(c0q6027.LIZIZ(), c0q6027.LIZ(), c0q6027.LIZJ(), c0q6027.LIZLLL(), kPropertyArr[26]);
        C0Q60 c0q6028 = new C0Q60("live_core_single_view_mode_trigger_task_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJIIJZLJL = UltraSettingsManager.LIZ().LIZ(c0q6028.LIZIZ(), c0q6028.LIZ(), c0q6028.LIZJ(), c0q6028.LIZLLL(), kPropertyArr[27]);
        Class cls3 = Long.TYPE;
        C0Q60 c0q6029 = new C0Q60("live_core_single_view_mode_trigger_fps", 15L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        LJJIIZ = UltraSettingsManager.LIZ().LIZ(c0q6029.LIZIZ(), c0q6029.LIZ(), c0q6029.LIZJ(), c0q6029.LIZLLL(), kPropertyArr[28]);
        C0Q60 c0q6030 = new C0Q60("multi_link_livecore_interface_refactor", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJIIZI = UltraSettingsManager.LIZ().LIZ(c0q6030.LIZIZ(), c0q6030.LIZ(), c0q6030.LIZJ(), c0q6030.LIZLLL(), kPropertyArr[29]);
        C0Q60 c0q6031 = new C0Q60("talk_room_fulllink_disable_list", new ArrayList(), TypesJVMKt.getJavaType(Reflection.mutableCollectionType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class))))), false);
        LJJIJ = UltraSettingsManager.LIZ().LIZ(c0q6031.LIZIZ(), c0q6031.LIZ(), c0q6031.LIZJ(), c0q6031.LIZLLL(), kPropertyArr[30]);
        C0Q60 c0q6032 = new C0Q60("talk_room_fulllink_guest_fall_back_to_alogger", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJIJIIJI = UltraSettingsManager.LIZ().LIZ(c0q6032.LIZIZ(), c0q6032.LIZ(), c0q6032.LIZJ(), c0q6032.LIZLLL(), kPropertyArr[31]);
        C0Q60 c0q6033 = new C0Q60("talk_room_fulllink_only_anchor_or_link_guest", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJIJIIJIL = UltraSettingsManager.LIZ().LIZ(c0q6033.LIZIZ(), c0q6033.LIZ(), c0q6033.LIZJ(), c0q6033.LIZLLL(), kPropertyArr[32]);
        C0Q60 c0q6034 = new C0Q60("live_linkmic_voice_wave_enhance_style", 2, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJJIJIL = UltraSettingsManager.LIZ().LIZ(c0q6034.LIZIZ(), c0q6034.LIZ(), c0q6034.LIZJ(), c0q6034.LIZLLL(), kPropertyArr[33]);
        C0Q60 c0q6035 = new C0Q60("live_ktv_bgm_not_stop_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJIJL = UltraSettingsManager.LIZ().LIZ(c0q6035.LIZIZ(), c0q6035.LIZ(), c0q6035.LIZJ(), c0q6035.LIZLLL(), kPropertyArr[34]);
        C0Q60 c0q6036 = new C0Q60("live_lynx_schema_guest_honor_hall", "sslocal://webcast_lynxview?gravity=bottom&type=popup&load_taro=0&rate_height=480&lynx_thread=2&url=https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/revenue_guest_honor_douyin/pages/guest_honor_hall/template.js%3FinitialProps%3D%255B%2522current_user%2522%252C%2522current_room%2522%252C%2522linkmic%2522%255D", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJJIJLIJ = UltraSettingsManager.LIZ().LIZ(c0q6036.LIZIZ(), c0q6036.LIZ(), c0q6036.LIZJ(), c0q6036.LIZLLL(), kPropertyArr[35]);
        C0Q60 c0q6037 = new C0Q60("live_golden_mic_sponsor_bg", "#E5F9C745", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJJIL = UltraSettingsManager.LIZ().LIZ(c0q6037.LIZIZ(), c0q6037.LIZ(), c0q6037.LIZJ(), c0q6037.LIZLLL(), kPropertyArr[36]);
        C0Q60 c0q6038 = new C0Q60("live_enable_guest_honor_entry", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJIZ = UltraSettingsManager.LIZ().LIZ(c0q6038.LIZIZ(), c0q6038.LIZ(), c0q6038.LIZJ(), c0q6038.LIZLLL(), kPropertyArr[37]);
        C0Q60 c0q6039 = new C0Q60("interact_check_top_activity_when_target_page_hide", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJ = UltraSettingsManager.LIZ().LIZ(c0q6039.LIZIZ(), c0q6039.LIZ(), c0q6039.LIZJ(), c0q6039.LIZLLL(), kPropertyArr[38]);
        C0Q60 c0q6040 = new C0Q60("live_chat_channel_stop_audio_capture_after_mute", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJI = UltraSettingsManager.LIZ().LIZ(c0q6040.LIZIZ(), c0q6040.LIZ(), c0q6040.LIZJ(), c0q6040.LIZLLL(), kPropertyArr[39]);
        C0Q60 c0q6041 = new C0Q60("live_chat_channel_enable_audio_trace_upload", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJIL = UltraSettingsManager.LIZ().LIZ(c0q6041.LIZIZ(), c0q6041.LIZ(), c0q6041.LIZJ(), c0q6041.LIZLLL(), kPropertyArr[40]);
        C0Q60 c0q6042 = new C0Q60("live_chat_channel_activity_permisstion_guarantor_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJJ = UltraSettingsManager.LIZ().LIZ(c0q6042.LIZIZ(), c0q6042.LIZ(), c0q6042.LIZJ(), c0q6042.LIZLLL(), kPropertyArr[41]);
        C0Q60 c0q6043 = new C0Q60("live_vertical_pre_inflate", new PreInflateConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(PreInflateConfig.class)), false);
        LJJJJI = UltraSettingsManager.LIZ().LIZ(c0q6043.LIZIZ(), c0q6043.LIZ(), c0q6043.LIZJ(), c0q6043.LIZLLL(), kPropertyArr[42]);
        boolean z5 = LiveFlavorUtils.isDouyin;
        C0Q60 c0q6044 = new C0Q60("live_linkmic_weak_distribution_enabled", OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z5 || LiveFlavorUtils.isDylite), bool), bool2), TypesJVMKt.getJavaType(Reflection.typeOf(cls)), true);
        LJJJJIZL = UltraSettingsManager.LIZ().LIZ(c0q6044.LIZIZ(), c0q6044.LIZ(), c0q6044.LIZJ(), c0q6044.LIZLLL(), kPropertyArr[43]);
        C0Q60 c0q6045 = new C0Q60("live_link_integration_guide_res", new LinkIntegrationGuideSimpleResConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(LinkIntegrationGuideSimpleResConfig.class)), false);
        LJJJJJ = UltraSettingsManager.LIZ().LIZ(c0q6045.LIZIZ(), c0q6045.LIZ(), c0q6045.LIZJ(), c0q6045.LIZLLL(), kPropertyArr[44]);
        C0Q60 c0q6046 = new C0Q60("live_link_sdk_enable_texture_buffer_pool", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJJJL = UltraSettingsManager.LIZ().LIZ(c0q6046.LIZIZ(), c0q6046.LIZ(), c0q6046.LIZJ(), c0q6046.LIZLLL(), kPropertyArr[45]);
        C0Q60 c0q6047 = new C0Q60("live_dynamic_toolbar_modify_linkmic", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJJL = UltraSettingsManager.LIZ().LIZ(c0q6047.LIZIZ(), c0q6047.LIZ(), c0q6047.LIZJ(), c0q6047.LIZLLL(), kPropertyArr[46]);
        C0Q60 c0q6048 = new C0Q60("live_paid_live_enable_video_talk_room", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJJLI = UltraSettingsManager.LIZ().LIZ(c0q6048.LIZIZ(), c0q6048.LIZ(), c0q6048.LIZJ(), c0q6048.LIZLLL(), kPropertyArr[47]);
        Float fValueOf = Float.valueOf(0.2019f);
        Class cls4 = Float.TYPE;
        C0Q60 c0q6049 = new C0Q60("live_equal_talk_room_top_margin_ratio", fValueOf, TypesJVMKt.getJavaType(Reflection.typeOf(cls4)), false);
        LJJJJLL = UltraSettingsManager.LIZ().LIZ(c0q6049.LIZIZ(), c0q6049.LIZ(), c0q6049.LIZJ(), c0q6049.LIZLLL(), kPropertyArr[48]);
        C0Q60 c0q6050 = new C0Q60("live_link_sdk_enable_frame_buffer_pool", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJJZ = UltraSettingsManager.LIZ().LIZ(c0q6050.LIZIZ(), c0q6050.LIZ(), c0q6050.LIZJ(), c0q6050.LIZLLL(), kPropertyArr[49]);
        C0Q60 c0q6051 = new C0Q60("live_big_party_enable_fast_match", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJJZI = UltraSettingsManager.LIZ().LIZ(c0q6051.LIZIZ(), c0q6051.LIZ(), c0q6051.LIZJ(), c0q6051.LIZLLL(), kPropertyArr[50]);
        C0Q60 c0q6052 = new C0Q60("live_multi_link_enable_video_digit_avatar", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJLIIL = UltraSettingsManager.LIZ().LIZ(c0q6052.LIZIZ(), c0q6052.LIZ(), c0q6052.LIZJ(), c0q6052.LIZLLL(), kPropertyArr[51]);
        C0Q60 c0q6053 = new C0Q60("live_pk_to_video_camera_dynamic_video_state_bugifx", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJLL = UltraSettingsManager.LIZ().LIZ(c0q6053.LIZIZ(), c0q6053.LIZ(), c0q6053.LIZJ(), c0q6053.LIZLLL(), kPropertyArr[52]);
        C0Q60 c0q6054 = new C0Q60("live_intimate_chat_use_new_panel", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJLZIJ = UltraSettingsManager.LIZ().LIZ(c0q6054.LIZIZ(), c0q6054.LIZ(), c0q6054.LIZJ(), c0q6054.LIZLLL(), kPropertyArr[53]);
        C0Q60 c0q6055 = new C0Q60("live_talkroom_function_type_bugfix_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJJZ = UltraSettingsManager.LIZ().LIZ(c0q6055.LIZIZ(), c0q6055.LIZ(), c0q6055.LIZJ(), c0q6055.LIZLLL(), kPropertyArr[54]);
        C0Q60 c0q6056 = new C0Q60("link_list_interact_optimize_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJL = UltraSettingsManager.LIZ().LIZ(c0q6056.LIZIZ(), c0q6056.LIZ(), c0q6056.LIZJ(), c0q6056.LIZLLL(), kPropertyArr[55]);
        C0Q60 c0q6057 = new C0Q60("interact_permission_guarantor_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJLI = UltraSettingsManager.LIZ().LIZ(c0q6057.LIZIZ(), c0q6057.LIZ(), c0q6057.LIZJ(), c0q6057.LIZLLL(), kPropertyArr[56]);
        C0Q60 c0q6058 = new C0Q60("release_av_permission_when_close_notification_on_background", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJLIIIIJ = UltraSettingsManager.LIZ().LIZ(c0q6058.LIZIZ(), c0q6058.LIZ(), c0q6058.LIZJ(), c0q6058.LIZLLL(), kPropertyArr[57]);
        C0Q60 c0q6059 = new C0Q60("live_enable_anchor_mute_self", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJLIIIJ = UltraSettingsManager.LIZ().LIZ(c0q6059.LIZIZ(), c0q6059.LIZ(), c0q6059.LIZJ(), c0q6059.LIZLLL(), kPropertyArr[58]);
        C0Q60 c0q6060 = new C0Q60("live_memory_leak_fix_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJLIIIJILLIZJL = UltraSettingsManager.LIZ().LIZ(c0q6060.LIZIZ(), c0q6060.LIZ(), c0q6060.LIZJ(), c0q6060.LIZLLL(), kPropertyArr[59]);
        C0Q60 c0q6061 = new C0Q60("live_force_unmute_when_video_talk_finish", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJLIIIJJI = UltraSettingsManager.LIZ().LIZ(c0q6061.LIZIZ(), c0q6061.LIZ(), c0q6061.LIZJ(), c0q6061.LIZLLL(), kPropertyArr[60]);
        C0Q60 c0q6062 = new C0Q60("live_anchor_start_rtc_update_open", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJLIIIJJIZ = UltraSettingsManager.LIZ().LIZ(c0q6062.LIZIZ(), c0q6062.LIZ(), c0q6062.LIZJ(), c0q6062.LIZLLL(), kPropertyArr[61]);
        C0Q60 c0q6063 = new C0Q60("live_talk_roomt_enable_restrat_audio_capture_when_resume", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJLIIIJL = UltraSettingsManager.LIZ().LIZ(c0q6063.LIZIZ(), c0q6063.LIZ(), c0q6063.LIZJ(), c0q6063.LIZLLL(), kPropertyArr[62]);
        C0Q60 c0q6064 = new C0Q60("live_anchor_start_rtc_update_open_voice", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJLIIIJLJLI = UltraSettingsManager.LIZ().LIZ(c0q6064.LIZIZ(), c0q6064.LIZ(), c0q6064.LIZJ(), c0q6064.LIZLLL(), kPropertyArr[63]);
        C0Q60 c0q6065 = new C0Q60("live_interact_invitation_guide_config_anchor", new C0CDO(1, 5), TypesJVMKt.getJavaType(Reflection.typeOf(C0CDO.class)), false);
        LJJLIIIJLLLLLLLZ = UltraSettingsManager.LIZ().LIZ(c0q6065.LIZIZ(), c0q6065.LIZ(), c0q6065.LIZJ(), c0q6065.LIZLLL(), kPropertyArr[64]);
        C0Q60 c0q6066 = new C0Q60("live_anchor_audio_switch_optimize", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJLIIJ = UltraSettingsManager.LIZ().LIZ(c0q6066.LIZIZ(), c0q6066.LIZ(), c0q6066.LIZJ(), c0q6066.LIZLLL(), kPropertyArr[65]);
        C0Q60 c0q6067 = new C0Q60("live_playmode_entrance_optimize_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJLIL = UltraSettingsManager.LIZ().LIZ(c0q6067.LIZIZ(), c0q6067.LIZ(), c0q6067.LIZJ(), c0q6067.LIZLLL(), kPropertyArr[66]);
        C0Q60 c0q6068 = new C0Q60("live_interact_playmode_select_panel_schema", new PlayModeStartPanelUrl(), TypesJVMKt.getJavaType(Reflection.typeOf(PlayModeStartPanelUrl.class)), false);
        LJJLJ = UltraSettingsManager.LIZ().LIZ(c0q6068.LIZIZ(), c0q6068.LIZ(), c0q6068.LIZJ(), c0q6068.LIZLLL(), kPropertyArr[67]);
        C0Q60 c0q6069 = new C0Q60("anchor_data_handover_by_pk_is_stopengine", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJLJLI = UltraSettingsManager.LIZ().LIZ(c0q6069.LIZIZ(), c0q6069.LIZ(), c0q6069.LIZJ(), c0q6069.LIZLLL(), kPropertyArr[68]);
        C0Q60 c0q6070 = new C0Q60("live_digit_avatar_experience_optimization_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJLL = UltraSettingsManager.LIZ().LIZ(c0q6070.LIZIZ(), c0q6070.LIZ(), c0q6070.LIZJ(), c0q6070.LIZLLL(), kPropertyArr[69]);
        C0Q60 c0q6071 = new C0Q60("live_digit_avatar_slow_function_opt", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJZ = UltraSettingsManager.LIZ().LIZ(c0q6071.LIZIZ(), c0q6071.LIZ(), c0q6071.LIZJ(), c0q6071.LIZLLL(), kPropertyArr[70]);
        C0Q60 c0q6072 = new C0Q60("live_digit_avatar_push_black_frame_opt_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJZZI = UltraSettingsManager.LIZ().LIZ(c0q6072.LIZIZ(), c0q6072.LIZ(), c0q6072.LIZJ(), c0q6072.LIZLLL(), kPropertyArr[71]);
        C0Q60 c0q6073 = new C0Q60("live_dynamic_toolbar_linkmic_double_check", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJJZZIII = UltraSettingsManager.LIZ().LIZ(c0q6073.LIZIZ(), c0q6073.LIZ(), c0q6073.LIZJ(), c0q6073.LIZLLL(), kPropertyArr[72]);
        C0Q60 c0q6074 = new C0Q60("live_digit_avatar_ready_publish_stream_delay_time", 100L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        LJL = UltraSettingsManager.LIZ().LIZ(c0q6074.LIZIZ(), c0q6074.LIZ(), c0q6074.LIZJ(), c0q6074.LIZLLL(), kPropertyArr[73]);
        C0Q60 c0q6075 = new C0Q60("video_equal_1v8fix_switch", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJLI = UltraSettingsManager.LIZ().LIZ(c0q6075.LIZIZ(), c0q6075.LIZ(), c0q6075.LIZJ(), c0q6075.LIZLLL(), kPropertyArr[74]);
        C0Q60 c0q6076 = new C0Q60("live_link_supported_force_server_mix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJLIIIL = UltraSettingsManager.LIZ().LIZ(c0q6076.LIZIZ(), c0q6076.LIZ(), c0q6076.LIZJ(), c0q6076.LIZLLL(), kPropertyArr[75]);
        C0Q60 c0q6077 = new C0Q60("live_interaction_enable_rts_fix_media_status", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJLIIL = UltraSettingsManager.LIZ().LIZ(c0q6077.LIZIZ(), c0q6077.LIZ(), c0q6077.LIZJ(), c0q6077.LIZLLL(), kPropertyArr[76]);
        C0Q60 c0q6078 = new C0Q60("live_enable_team_fight_audio_toolbar", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJLIL = UltraSettingsManager.LIZ().LIZ(c0q6078.LIZIZ(), c0q6078.LIZ(), c0q6078.LIZJ(), c0q6078.LIZLLL(), kPropertyArr[77]);
        C0Q60 c0q6079 = new C0Q60("enable_guest_link_auto_silence_setting", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJLILLLLZI = UltraSettingsManager.LIZ().LIZ(c0q6079.LIZIZ(), c0q6079.LIZ(), c0q6079.LIZJ(), c0q6079.LIZLLL(), kPropertyArr[78]);
        C0Q60 c0q6080 = new C0Q60("send_gift_to_linker_setting", new C285560B1b(), TypesJVMKt.getJavaType(Reflection.typeOf(C285560B1b.class)), false);
        LJLJI = UltraSettingsManager.LIZ().LIZ(c0q6080.LIZIZ(), c0q6080.LIZ(), c0q6080.LIZJ(), c0q6080.LIZLLL(), kPropertyArr[79]);
        C0Q60 c0q6081 = new C0Q60("video_equal_switch_frequncy_config", new InteractFrequencyConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(InteractFrequencyConfig.class)), false);
        LJLJJI = UltraSettingsManager.LIZ().LIZ(c0q6081.LIZIZ(), c0q6081.LIZ(), c0q6081.LIZJ(), c0q6081.LIZLLL(), kPropertyArr[80]);
        C0Q60 c0q6082 = new C0Q60("live_anchor_apply_list_use_waiting_list", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJLJJL = UltraSettingsManager.LIZ().LIZ(c0q6082.LIZIZ(), c0q6082.LIZ(), c0q6082.LIZJ(), c0q6082.LIZLLL(), kPropertyArr[81]);
        C0Q60 c0q6083 = new C0Q60("interact_talk_invite_friends_interval", 300, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJLJJLL = UltraSettingsManager.LIZ().LIZ(c0q6083.LIZIZ(), c0q6083.LIZ(), c0q6083.LIZJ(), c0q6083.LIZLLL(), kPropertyArr[82]);
        C0Q60 c0q6084 = new C0Q60("live_share_video_invitation_sensing_enabled_anchor", 1, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJLJL = UltraSettingsManager.LIZ().LIZ(c0q6084.LIZIZ(), c0q6084.LIZ(), c0q6084.LIZJ(), c0q6084.LIZLLL(), kPropertyArr[83]);
        C0Q60 c0q6085 = new C0Q60("live_share_video_invitation_sensing_enabled_audience", 1, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJLJLJ = UltraSettingsManager.LIZ().LIZ(c0q6085.LIZIZ(), c0q6085.LIZ(), c0q6085.LIZJ(), c0q6085.LIZLLL(), kPropertyArr[84]);
        C0Q60 c0q6086 = new C0Q60("live_enable_anchor_invite_friends", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJLJLLL = UltraSettingsManager.LIZ().LIZ(c0q6086.LIZIZ(), c0q6086.LIZ(), c0q6086.LIZJ(), c0q6086.LIZLLL(), kPropertyArr[85]);
        C0Q60 c0q6087 = new C0Q60("live_enable_audience_invite_friends", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJLL = UltraSettingsManager.LIZ().LIZ(c0q6087.LIZIZ(), c0q6087.LIZ(), c0q6087.LIZJ(), c0q6087.LIZLLL(), kPropertyArr[86]);
        C0Q60 c0q6088 = new C0Q60("live_ktv_camera_client_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJLLI = UltraSettingsManager.LIZ().LIZ(c0q6088.LIZIZ(), c0q6088.LIZ(), c0q6088.LIZJ(), c0q6088.LIZLLL(), kPropertyArr[87]);
        C0Q60 c0q6089 = new C0Q60("ktv_audience_enable_open_camera", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJLLILLLL = UltraSettingsManager.LIZ().LIZ(c0q6089.LIZIZ(), c0q6089.LIZ(), c0q6089.LIZJ(), c0q6089.LIZLLL(), kPropertyArr[88]);
        C0Q60 c0q6090 = new C0Q60("live_video_ktv_performance_limit", Float.valueOf(7.09f), TypesJVMKt.getJavaType(Reflection.typeOf(cls4)), false);
        LJLLJ = UltraSettingsManager.LIZ().LIZ(c0q6090.LIZIZ(), c0q6090.LIZ(), c0q6090.LIZJ(), c0q6090.LIZLLL(), kPropertyArr[89]);
        C0Q60 c0q6091 = new C0Q60("ktv_tag_scheme", "sslocal://webcast_lynxview?mask_alpha=0.5&type=popup&gravity=bottom&hide_loading=0&show_error=1&radius=12&url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Flynx%2Fsocial_help_page_common_douyin%2Fpages%2Findex%2Ftemplate.js%3Fintro_type%3D21%26initialProps%3D%255B%2522current_user%2522%252C%2522current_room%2522%252C%2522linkmic%2522%255D", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LJLLL = UltraSettingsManager.LIZ().LIZ(c0q6091.LIZIZ(), c0q6091.LIZ(), c0q6091.LIZJ(), c0q6091.LIZLLL(), kPropertyArr[90]);
        C0Q60 c0q6092 = new C0Q60("live_ktv_room_video_performance_limit", Float.valueOf(7.09f), TypesJVMKt.getJavaType(Reflection.typeOf(cls4)), false);
        LJLLLL = UltraSettingsManager.LIZ().LIZ(c0q6092.LIZIZ(), c0q6092.LIZ(), c0q6092.LIZJ(), c0q6092.LIZLLL(), kPropertyArr[91]);
        C0Q60 c0q6093 = new C0Q60("live_turn_on_opt_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJLLLLLL = UltraSettingsManager.LIZ().LIZ(c0q6093.LIZIZ(), c0q6093.LIZ(), c0q6093.LIZJ(), c0q6093.LIZLLL(), kPropertyArr[92]);
        C0Q60 c0q6094 = new C0Q60("live_core_opt_disable_local_render_frame", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJLZ = UltraSettingsManager.LIZ().LIZ(c0q6094.LIZIZ(), c0q6094.LIZ(), c0q6094.LIZJ(), c0q6094.LIZLLL(), kPropertyArr[93]);
        C0Q60 c0q6095 = new C0Q60("live_multi_debounce_mix_stream_interval", 300L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        LJZ = UltraSettingsManager.LIZ().LIZ(c0q6095.LIZIZ(), c0q6095.LIZ(), c0q6095.LIZJ(), c0q6095.LIZLLL(), kPropertyArr[94]);
        C0Q60 c0q6096 = new C0Q60("live_enable_audio_chat_room_auto_join", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJZI = UltraSettingsManager.LIZ().LIZ(c0q6096.LIZIZ(), c0q6096.LIZ(), c0q6096.LIZJ(), c0q6096.LIZLLL(), kPropertyArr[95]);
        C0Q60 c0q6097 = new C0Q60("live_open_fix_voice_guest_crash", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJZL = UltraSettingsManager.LIZ().LIZ(c0q6097.LIZIZ(), c0q6097.LIZ(), c0q6097.LIZJ(), c0q6097.LIZLLL(), kPropertyArr[96]);
        C0Q60 c0q6098 = new C0Q60("live_voice_chat_room_background_recover_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LL = UltraSettingsManager.LIZ().LIZ(c0q6098.LIZIZ(), c0q6098.LIZ(), c0q6098.LIZJ(), c0q6098.LIZLLL(), kPropertyArr[97]);
        C0Q60 c0q6099 = new C0Q60("live_fast_match_settings", new LiveFastMatchConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(LiveFastMatchConfig.class)), false);
        LLD = UltraSettingsManager.LIZ().LIZ(c0q6099.LIZIZ(), c0q6099.LIZ(), c0q6099.LIZJ(), c0q6099.LIZLLL(), kPropertyArr[98]);
        C0Q60 c0q60100 = new C0Q60("live_anchor_only_join_through_invite_show", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLF = UltraSettingsManager.LIZ().LIZ(c0q60100.LIZIZ(), c0q60100.LIZ(), c0q60100.LIZJ(), c0q60100.LIZLLL(), kPropertyArr[99]);
        C0Q60 c0q60101 = new C0Q60("live_enable_apply_permission_dialog", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLFF = UltraSettingsManager.LIZ().LIZ(c0q60101.LIZIZ(), c0q60101.LIZ(), c0q60101.LIZJ(), c0q60101.LIZLLL(), kPropertyArr[100]);
        C0Q60 c0q60102 = new C0Q60("live_switch_guest_send_gift", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLFFF = UltraSettingsManager.LIZ().LIZ(c0q60102.LIZIZ(), c0q60102.LIZ(), c0q60102.LIZJ(), c0q60102.LIZLLL(), kPropertyArr[101]);
        C0Q60 c0q60103 = new C0Q60("live_guest_send_gift_rule", "", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LLFII = UltraSettingsManager.LIZ().LIZ(c0q60103.LIZIZ(), c0q60103.LIZ(), c0q60103.LIZJ(), c0q60103.LIZLLL(), kPropertyArr[102]);
        C0Q60 c0q60104 = new C0Q60("live_interact_keep_gift_value_after_leave_mic", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLFZ = UltraSettingsManager.LIZ().LIZ(c0q60104.LIZIZ(), c0q60104.LIZ(), c0q60104.LIZJ(), c0q60104.LIZLLL(), kPropertyArr[103]);
        C0Q60 c0q60105 = new C0Q60("live_allow_admin_operate_audience", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLI = UltraSettingsManager.LIZ().LIZ(c0q60105.LIZIZ(), c0q60105.LIZ(), c0q60105.LIZJ(), c0q60105.LIZLLL(), kPropertyArr[104]);
        C0Q60 c0q60106 = new C0Q60("live_multi_audio_anchor_show_audience_onSeat", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLIFFJFJJ = UltraSettingsManager.LIZ().LIZ(c0q60106.LIZIZ(), c0q60106.LIZ(), c0q60106.LIZJ(), c0q60106.LIZLLL(), kPropertyArr[105]);
        C0Q60 c0q60107 = new C0Q60("live_ktv_setting_play_panel_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLII = UltraSettingsManager.LIZ().LIZ(c0q60107.LIZIZ(), c0q60107.LIZ(), c0q60107.LIZJ(), c0q60107.LIZLLL(), kPropertyArr[106]);
        C0Q60 c0q60108 = new C0Q60("live_multi_order_sing_audio_entrance_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLIIII = UltraSettingsManager.LIZ().LIZ(c0q60108.LIZIZ(), c0q60108.LIZ(), c0q60108.LIZJ(), c0q60108.LIZLLL(), kPropertyArr[107]);
        C0Q60 c0q60109 = new C0Q60("live_guest_battle_disable_datacenter_observe_ui_layout_change", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLIIIILZ = UltraSettingsManager.LIZ().LIZ(c0q60109.LIZIZ(), c0q60109.LIZ(), c0q60109.LIZJ(), c0q60109.LIZLLL(), kPropertyArr[108]);
        C0Q60 c0q60110 = new C0Q60("live_multilink_modular_open_setting", new MultiLinkModularOpenSetting(), TypesJVMKt.getJavaType(Reflection.typeOf(MultiLinkModularOpenSetting.class)), false);
        LLIIIJ = UltraSettingsManager.LIZ().LIZ(c0q60110.LIZIZ(), c0q60110.LIZ(), c0q60110.LIZJ(), c0q60110.LIZLLL(), kPropertyArr[109]);
        C0Q60 c0q60111 = new C0Q60("live_multi_audio_audience_see_audience_onSeat", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLIIIL = UltraSettingsManager.LIZ().LIZ(c0q60111.LIZIZ(), c0q60111.LIZ(), c0q60111.LIZJ(), c0q60111.LIZLLL(), kPropertyArr[110]);
        C0Q60 c0q60112 = new C0Q60("live_link_opt_config", new LiveLinkOptConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(LiveLinkOptConfig.class)), false);
        LLIIIZ = UltraSettingsManager.LIZ().LIZ(c0q60112.LIZIZ(), c0q60112.LIZ(), c0q60112.LIZJ(), c0q60112.LIZLLL(), kPropertyArr[111]);
        C0Q60 c0q60113 = new C0Q60("live_enable_dynamic_window", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLIIJI = UltraSettingsManager.LIZ().LIZ(c0q60113.LIZIZ(), c0q60113.LIZ(), c0q60113.LIZJ(), c0q60113.LIZLLL(), kPropertyArr[112]);
        C0Q60 c0q60114 = new C0Q60("live_linkmic_paid_config", LinkPaymentConfig.LIZ(), TypesJVMKt.getJavaType(Reflection.platformType(Reflection.typeOf(LinkPaymentConfig.class), Reflection.nullableTypeOf(LinkPaymentConfig.class))), false);
        LLIIJLIL = UltraSettingsManager.LIZ().LIZ(c0q60114.LIZIZ(), c0q60114.LIZ(), c0q60114.LIZJ(), c0q60114.LIZLLL(), kPropertyArr[113]);
        C0Q60 c0q60115 = new C0Q60("live_enable_equal_talk_room", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLIIL = UltraSettingsManager.LIZ().LIZ(c0q60115.LIZIZ(), c0q60115.LIZ(), c0q60115.LIZJ(), c0q60115.LIZLLL(), kPropertyArr[114]);
        C0Q60 c0q60116 = new C0Q60("live_ktv_component_block_reverse_ab", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLIILII = UltraSettingsManager.LIZ().LIZ(c0q60116.LIZIZ(), c0q60116.LIZ(), c0q60116.LIZJ(), c0q60116.LIZLLL(), kPropertyArr[115]);
        C0Q60 c0q60117 = new C0Q60("live_2990_share_callback", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLIILZL = UltraSettingsManager.LIZ().LIZ(c0q60117.LIZIZ(), c0q60117.LIZ(), c0q60117.LIZJ(), c0q60117.LIZLLL(), kPropertyArr[116]);
        C0Q60 c0q60118 = new C0Q60("separate_linkmic_subscribe_icon", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LLIIZ = UltraSettingsManager.LIZ().LIZ(c0q60118.LIZIZ(), c0q60118.LIZ(), c0q60118.LIZJ(), c0q60118.LIZLLL(), kPropertyArr[117]);
        C0Q60 c0q60119 = new C0Q60("live_ktv_singing_record_ab_config", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLIL = UltraSettingsManager.LIZ().LIZ(c0q60119.LIZIZ(), c0q60119.LIZ(), c0q60119.LIZJ(), c0q60119.LIZLLL(), kPropertyArr[118]);
        C0Q60 c0q60120 = new C0Q60("live_enable_anchor_feedback_in_chat_room", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLILII = UltraSettingsManager.LIZ().LIZ(c0q60120.LIZIZ(), c0q60120.LIZ(), c0q60120.LIZJ(), c0q60120.LIZLLL(), kPropertyArr[119]);
        C0Q60 c0q60121 = new C0Q60("live_enable_audience_feedback_in_chat_room", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLILIL = UltraSettingsManager.LIZ().LIZ(c0q60121.LIZIZ(), c0q60121.LIZ(), c0q60121.LIZJ(), c0q60121.LIZLLL(), kPropertyArr[120]);
        C0Q60 c0q60122 = new C0Q60("video_anchor_apply_reason_enable", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LLILL = UltraSettingsManager.LIZ().LIZ(c0q60122.LIZIZ(), c0q60122.LIZ(), c0q60122.LIZJ(), c0q60122.LIZLLL(), kPropertyArr[121]);
        C0Q60 c0q60123 = new C0Q60("voice_anchor_apply_reason_enable", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LLILLIZIL = UltraSettingsManager.LIZ().LIZ(c0q60123.LIZIZ(), c0q60123.LIZ(), c0q60123.LIZJ(), c0q60123.LIZLLL(), kPropertyArr[122]);
        C0Q60 c0q60124 = new C0Q60("voice_audience_apply_reason_enable", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LLILLJJLI = UltraSettingsManager.LIZ().LIZ(c0q60124.LIZIZ(), c0q60124.LIZ(), c0q60124.LIZJ(), c0q60124.LIZLLL(), kPropertyArr[123]);
        C0Q60 c0q60125 = new C0Q60("video_audience_apply_reason_enable", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LLILLL = UltraSettingsManager.LIZ().LIZ(c0q60125.LIZIZ(), c0q60125.LIZ(), c0q60125.LIZJ(), c0q60125.LIZLLL(), kPropertyArr[124]);
        C0Q60 c0q60126 = new C0Q60("live_interaction_anchor_waiting_list_sort_enable", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LLILZ = UltraSettingsManager.LIZ().LIZ(c0q60126.LIZIZ(), c0q60126.LIZ(), c0q60126.LIZJ(), c0q60126.LIZLLL(), kPropertyArr[125]);
        C0Q60 c0q60127 = new C0Q60("live_voice_chat_room_short_video_switch_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLILZIL = UltraSettingsManager.LIZ().LIZ(c0q60127.LIZIZ(), c0q60127.LIZ(), c0q60127.LIZJ(), c0q60127.LIZLLL(), kPropertyArr[126]);
        C0Q60 c0q60128 = new C0Q60("ktv_enable_open_camera", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLILZLL = UltraSettingsManager.LIZ().LIZ(c0q60128.LIZIZ(), c0q60128.LIZ(), c0q60128.LIZJ(), c0q60128.LIZLLL(), kPropertyArr[127]);
        C0Q60 c0q60129 = new C0Q60("live_ktv_opus_enalbe", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLIZ = UltraSettingsManager.LIZ().LIZ(c0q60129.LIZIZ(), c0q60129.LIZ(), c0q60129.LIZJ(), c0q60129.LIZLLL(), kPropertyArr[128]);
        C0Q60 c0q60130 = new C0Q60("live_ktv_opus_enalbe_local_test", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLIZLLLIL = UltraSettingsManager.LIZ().LIZ(c0q60130.LIZIZ(), c0q60130.LIZ(), c0q60130.LIZJ(), c0q60130.LIZLLL(), kPropertyArr[129]);
        C0Q60 c0q60131 = new C0Q60("live_video_ktv_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJ = UltraSettingsManager.LIZ().LIZ(c0q60131.LIZIZ(), c0q60131.LIZ(), c0q60131.LIZJ(), c0q60131.LIZLLL(), kPropertyArr[130]);
        C0Q60 c0q60132 = new C0Q60("live_talk_room_rank_user_score", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJI = UltraSettingsManager.LIZ().LIZ(c0q60132.LIZIZ(), c0q60132.LIZ(), c0q60132.LIZJ(), c0q60132.LIZLLL(), kPropertyArr[131]);
        C0Q60 c0q60133 = new C0Q60("live_waiting_list_use_event_info", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJIJIL = UltraSettingsManager.LIZ().LIZ(c0q60133.LIZIZ(), c0q60133.LIZ(), c0q60133.LIZJ(), c0q60133.LIZLLL(), kPropertyArr[132]);
        C0Q60 c0q60134 = new C0Q60("live_paid_link_add_price_fix_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJILJIL = UltraSettingsManager.LIZ().LIZ(c0q60134.LIZIZ(), c0q60134.LIZ(), c0q60134.LIZJ(), c0q60134.LIZLLL(), kPropertyArr[133]);
        C0Q60 c0q60135 = new C0Q60("live_audio_resolution_opt", new AudioBlackFrameOptConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(AudioBlackFrameOptConfig.class)), false);
        LLJILJILJ = UltraSettingsManager.LIZ().LIZ(c0q60135.LIZIZ(), c0q60135.LIZ(), c0q60135.LIZJ(), c0q60135.LIZLLL(), kPropertyArr[134]);
        C0Q60 c0q60136 = new C0Q60("audience_interact_enable_fast_match", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJILLL = UltraSettingsManager.LIZ().LIZ(c0q60136.LIZIZ(), c0q60136.LIZ(), c0q60136.LIZJ(), c0q60136.LIZLLL(), kPropertyArr[135]);
        C0Q60 c0q60137 = new C0Q60("live_interact_xplay_clean_screen_config", new BarrageGameCleanScreenConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(BarrageGameCleanScreenConfig.class)), false);
        LLJJ = UltraSettingsManager.LIZ().LIZ(c0q60137.LIZIZ(), c0q60137.LIZ(), c0q60137.LIZJ(), c0q60137.LIZLLL(), kPropertyArr[136]);
        C0Q60 c0q60138 = new C0Q60("multi_link_av_monitor_log_config", new AVMonitorLogConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(AVMonitorLogConfig.class)), false);
        LLJJI = UltraSettingsManager.LIZ().LIZ(c0q60138.LIZIZ(), c0q60138.LIZ(), c0q60138.LIZJ(), c0q60138.LIZLLL(), kPropertyArr[137]);
        C0Q60 c0q60139 = new C0Q60("live_talkroom_function_type_optimize", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJJIII = UltraSettingsManager.LIZ().LIZ(c0q60139.LIZIZ(), c0q60139.LIZ(), c0q60139.LIZJ(), c0q60139.LIZLLL(), kPropertyArr[138]);
        C0Q60 c0q60140 = new C0Q60("live_pk_kick_out_reset_after_end_success", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJJIJI = UltraSettingsManager.LIZ().LIZ(c0q60140.LIZIZ(), c0q60140.LIZ(), c0q60140.LIZJ(), c0q60140.LIZLLL(), kPropertyArr[139]);
        C0Q60 c0q60141 = new C0Q60("live_big_party_fast_match_and_strong_reach_audio_apply", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJJIJIIJIL = UltraSettingsManager.LIZ().LIZ(c0q60141.LIZIZ(), c0q60141.LIZ(), c0q60141.LIZJ(), c0q60141.LIZLLL(), kPropertyArr[140]);
        C0Q60 c0q60142 = new C0Q60("live_paid_live_enable_linkmic", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJJIJIL = UltraSettingsManager.LIZ().LIZ(c0q60142.LIZIZ(), c0q60142.LIZ(), c0q60142.LIZJ(), c0q60142.LIZLLL(), kPropertyArr[141]);
        C0Q60 c0q60143 = new C0Q60("live_comment_interact_apply", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJJJ = UltraSettingsManager.LIZ().LIZ(c0q60143.LIZIZ(), c0q60143.LIZ(), c0q60143.LIZJ(), c0q60143.LIZLLL(), kPropertyArr[142]);
        C0Q60 c0q60144 = new C0Q60("live_player_smooth_enter_room", new C666240Pxz(), TypesJVMKt.getJavaType(Reflection.typeOf(C666240Pxz.class)), false);
        LLJJJIL = UltraSettingsManager.LIZ().LIZ(c0q60144.LIZIZ(), c0q60144.LIZ(), c0q60144.LIZJ(), c0q60144.LIZLLL(), kPropertyArr[143]);
        C0Q60 c0q60145 = new C0Q60("fast_match_optimize_v2_enable", new LiveFastMatchOptV2Config(), TypesJVMKt.getJavaType(Reflection.typeOf(LiveFastMatchOptV2Config.class)), false);
        LLJJJJ = UltraSettingsManager.LIZ().LIZ(c0q60145.LIZIZ(), c0q60145.LIZ(), c0q60145.LIZJ(), c0q60145.LIZLLL(), kPropertyArr[144]);
        C0Q60 c0q60146 = new C0Q60("live_link_user_info_center_attach_repeat_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJJJJJIL = UltraSettingsManager.LIZ().LIZ(c0q60146.LIZIZ(), c0q60146.LIZ(), c0q60146.LIZJ(), c0q60146.LIZLLL(), kPropertyArr[145]);
        C0Q60 c0q60147 = new C0Q60("live_gift_gl_optimize", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJJJJLIIL = UltraSettingsManager.LIZ().LIZ(c0q60147.LIZIZ(), c0q60147.LIZ(), c0q60147.LIZJ(), c0q60147.LIZLLL(), kPropertyArr[146]);
        C0Q60 c0q60148 = new C0Q60("interact_gl_flymic_gift", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJJL = UltraSettingsManager.LIZ().LIZ(c0q60148.LIZIZ(), c0q60148.LIZ(), c0q60148.LIZJ(), c0q60148.LIZLLL(), kPropertyArr[147]);
        C0Q60 c0q60149 = new C0Q60("live_room_battle_optional_switch", new RoomBattleOptionalSwitch(), TypesJVMKt.getJavaType(Reflection.typeOf(RoomBattleOptionalSwitch.class)), false);
        LLJJLIIIJLLLLLLLZ = UltraSettingsManager.LIZ().LIZ(c0q60149.LIZIZ(), c0q60149.LIZ(), c0q60149.LIZJ(), c0q60149.LIZLLL(), kPropertyArr[148]);
        C0Q60 c0q60150 = new C0Q60("enable_link_beauty", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJL = UltraSettingsManager.LIZ().LIZ(c0q60150.LIZIZ(), c0q60150.LIZ(), c0q60150.LIZJ(), c0q60150.LIZLLL(), kPropertyArr[149]);
        C0Q60 c0q60151 = new C0Q60("live_video_support_theme_replace", new C669180Q6n(1, 1), TypesJVMKt.getJavaType(Reflection.typeOf(C669180Q6n.class)), false);
        LLJLIL = UltraSettingsManager.LIZ().LIZ(c0q60151.LIZIZ(), c0q60151.LIZ(), c0q60151.LIZJ(), c0q60151.LIZLLL(), kPropertyArr[150]);
        C0Q60 c0q60152 = new C0Q60("live_linkmic_play_status_name", new LinkedHashMap(), TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))))), false);
        LLJLILLLLZIIL = UltraSettingsManager.LIZ().LIZ(c0q60152.LIZIZ(), c0q60152.LIZ(), c0q60152.LIZJ(), c0q60152.LIZLLL(), kPropertyArr[151]);
        C0Q60 c0q60153 = new C0Q60("link_room_battle_enter_result_anim_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJLL = UltraSettingsManager.LIZ().LIZ(c0q60153.LIZIZ(), c0q60153.LIZ(), c0q60153.LIZJ(), c0q60153.LIZLLL(), kPropertyArr[152]);
        C0Q60 c0q60154 = new C0Q60("webcast_asset_anim_id_map", new AssetIdMap(), TypesJVMKt.getJavaType(Reflection.typeOf(AssetIdMap.class)), false);
        LLJLLIL = UltraSettingsManager.LIZ().LIZ(c0q60154.LIZIZ(), c0q60154.LIZ(), c0q60154.LIZJ(), c0q60154.LIZLLL(), kPropertyArr[153]);
        C0Q60 c0q60155 = new C0Q60("live_interact_audience_micdress_entry_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJLLL = UltraSettingsManager.LIZ().LIZ(c0q60155.LIZIZ(), c0q60155.LIZ(), c0q60155.LIZJ(), c0q60155.LIZLLL(), kPropertyArr[154]);
        C0Q60 c0q60156 = new C0Q60("audio_equal_anchor_change_position_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJZ = UltraSettingsManager.LIZ().LIZ(c0q60156.LIZIZ(), c0q60156.LIZ(), c0q60156.LIZJ(), c0q60156.LIZLLL(), kPropertyArr[155]);
        C0Q60 c0q60157 = new C0Q60("multi_link_can_show_position_name_in_feed", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLJZIJLIL = UltraSettingsManager.LIZ().LIZ(c0q60157.LIZIZ(), c0q60157.LIZ(), c0q60157.LIZJ(), c0q60157.LIZLLL(), kPropertyArr[156]);
        C0Q60 c0q60158 = new C0Q60("multi_link_audience_rtc_render_yuv_opt", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLL = UltraSettingsManager.LIZ().LIZ(c0q60158.LIZIZ(), c0q60158.LIZ(), c0q60158.LIZJ(), c0q60158.LIZLLL(), kPropertyArr[157]);
        C0Q60 c0q60159 = new C0Q60("list_user_version_config", new C0AZA(), TypesJVMKt.getJavaType(Reflection.typeOf(C0AZA.class)), false);
        LLLF = UltraSettingsManager.LIZ().LIZ(c0q60159.LIZIZ(), c0q60159.LIZ(), c0q60159.LIZJ(), c0q60159.LIZLLL(), kPropertyArr[158]);
        C0Q60 c0q60160 = new C0Q60("live_interact_linkmic_sound_animation_mode", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LLLFF = UltraSettingsManager.LIZ().LIZ(c0q60160.LIZIZ(), c0q60160.LIZ(), c0q60160.LIZJ(), c0q60160.LIZLLL(), kPropertyArr[159]);
        C0Q60 c0q60161 = new C0Q60("enable_bitmap_crop", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLFFI = UltraSettingsManager.LIZ().LIZ(c0q60161.LIZIZ(), c0q60161.LIZ(), c0q60161.LIZJ(), c0q60161.LIZLLL(), kPropertyArr[160]);
        C0Q60 c0q60162 = new C0Q60("live_linkmic_weak_distribution_config", new LinkedHashMap(), TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))), true);
        LLLFZ = UltraSettingsManager.LIZ().LIZ(c0q60162.LIZIZ(), c0q60162.LIZ(), c0q60162.LIZJ(), c0q60162.LIZLLL(), kPropertyArr[161]);
        C0Q60 c0q60163 = new C0Q60("video_talk_audio_stream_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLI = UltraSettingsManager.LIZ().LIZ(c0q60163.LIZIZ(), c0q60163.LIZ(), c0q60163.LIZJ(), c0q60163.LIZLLL(), kPropertyArr[162]);
        C0Q60 c0q60164 = new C0Q60("multi_link_data_merge_sei_position_default_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLII = UltraSettingsManager.LIZ().LIZ(c0q60164.LIZIZ(), c0q60164.LIZ(), c0q60164.LIZJ(), c0q60164.LIZLLL(), kPropertyArr[163]);
        C0Q60 c0q60165 = new C0Q60("multi_link_1v8_first_empty_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLIIII = UltraSettingsManager.LIZ().LIZ(c0q60165.LIZIZ(), c0q60165.LIZ(), c0q60165.LIZJ(), c0q60165.LIZLLL(), kPropertyArr[164]);
        C0Q60 c0q60166 = new C0Q60("multi_link_hamlet_avtar_first_empty_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLIIIIL = UltraSettingsManager.LIZ().LIZ(c0q60166.LIZIZ(), c0q60166.LIZ(), c0q60166.LIZJ(), c0q60166.LIZLLL(), kPropertyArr[165]);
        C0Q60 c0q60167 = new C0Q60("multi_link_base_common_window_layer_anchor_media_type_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLIIIL = UltraSettingsManager.LIZ().LIZ(c0q60167.LIZIZ(), c0q60167.LIZ(), c0q60167.LIZJ(), c0q60167.LIZLLL(), kPropertyArr[166]);
        C0Q60 c0q60168 = new C0Q60("multi_link_base_common_window_ui_layout_support_list", CollectionsKt__CollectionsKt.mutableListOf("11", "12", "3", "4", "5", "13", "14", ProfileManager.VERSION, "6", "7", GeckoXAdapter.DEFAULT_BUCKET_ID, "51", "56", "57", "58", "102", "103", "104", "105", "106", "107", "108", "109", "110", "111", "112", "2", "21", "22", "43", "15", "16", "26", "27", "28", "29", "30"), TypesJVMKt.getJavaType(Reflection.mutableCollectionType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class))))), false);
        LLLIIL = UltraSettingsManager.LIZ().LIZ(c0q60168.LIZIZ(), c0q60168.LIZ(), c0q60168.LIZJ(), c0q60168.LIZLLL(), kPropertyArr[167]);
        C0Q60 c0q60169 = new C0Q60("multi_link_common_window_layout_config_load_strategy", new MultiLinkLayoutConfigLoadStrategy(), TypesJVMKt.getJavaType(Reflection.typeOf(MultiLinkLayoutConfigLoadStrategy.class)), false);
        LLLIILIL = UltraSettingsManager.LIZ().LIZ(c0q60169.LIZIZ(), c0q60169.LIZ(), c0q60169.LIZJ(), c0q60169.LIZLLL(), kPropertyArr[168]);
        C0Q60 c0q60170 = new C0Q60("multi_link_base_common_window_feed_view_display_when_guest_list_ready", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLIL = UltraSettingsManager.LIZ().LIZ(c0q60170.LIZIZ(), c0q60170.LIZ(), c0q60170.LIZJ(), c0q60170.LIZLLL(), kPropertyArr[169]);
        C0Q60 c0q60171 = new C0Q60("multi_link_match_screen_right_margin_opt", new MultiLinkMatchScreenConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(MultiLinkMatchScreenConfig.class)), false);
        LLLILZ = UltraSettingsManager.LIZ().LIZ(c0q60171.LIZIZ(), c0q60171.LIZ(), c0q60171.LIZJ(), c0q60171.LIZLLL(), kPropertyArr[170]);
        C0Q60 c0q60172 = new C0Q60("multi_link_prepare_waiting_list_vip_badge_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLILZJ = UltraSettingsManager.LIZ().LIZ(c0q60172.LIZIZ(), c0q60172.LIZ(), c0q60172.LIZJ(), c0q60172.LIZLLL(), kPropertyArr[171]);
        C0Q60 c0q60173 = new C0Q60("multi_link_render_widget_accessibility_opt", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLILZLLLI = UltraSettingsManager.LIZ().LIZ(c0q60173.LIZIZ(), c0q60173.LIZ(), c0q60173.LIZJ(), c0q60173.LIZLLL(), kPropertyArr[172]);
        C0Q60 c0q60174 = new C0Q60("multi_link_lynxview_window_manager_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLIZZ = UltraSettingsManager.LIZ().LIZ(c0q60174.LIZIZ(), c0q60174.LIZ(), c0q60174.LIZJ(), c0q60174.LIZLLL(), kPropertyArr[173]);
        C0Q60 c0q60175 = new C0Q60("multi_link_seat_recyclerview_fixed_size_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLJ = UltraSettingsManager.LIZ().LIZ(c0q60175.LIZIZ(), c0q60175.LIZ(), c0q60175.LIZJ(), c0q60175.LIZLLL(), kPropertyArr[174]);
        C0Q60 c0q60176 = new C0Q60("multi_link_seat_item_differ_bugfix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLJIL = UltraSettingsManager.LIZ().LIZ(c0q60176.LIZIZ(), c0q60176.LIZ(), c0q60176.LIZJ(), c0q60176.LIZLLL(), kPropertyArr[175]);
        C0Q60 c0q60177 = new C0Q60("multi_link_seat_item_differ_paid_link_bugfix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLJL = UltraSettingsManager.LIZ().LIZ(c0q60177.LIZIZ(), c0q60177.LIZ(), c0q60177.LIZJ(), c0q60177.LIZLLL(), kPropertyArr[176]);
        C0Q60 c0q60178 = new C0Q60("multi_link_apply_list_permit_remove_item_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLL = UltraSettingsManager.LIZ().LIZ(c0q60178.LIZIZ(), c0q60178.LIZ(), c0q60178.LIZJ(), c0q60178.LIZLLL(), kPropertyArr[177]);
        C0Q60 c0q60179 = new C0Q60("multi_link_base_common_window_dynamic_talk_disable_theme", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLII = UltraSettingsManager.LIZ().LIZ(c0q60179.LIZIZ(), c0q60179.LIZ(), c0q60179.LIZJ(), c0q60179.LIZLLL(), kPropertyArr[178]);
        C0Q60 c0q60180 = new C0Q60("multi_link_live_player_video_size_changed_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLIIIILLL = UltraSettingsManager.LIZ().LIZ(c0q60180.LIZIZ(), c0q60180.LIZ(), c0q60180.LIZJ(), c0q60180.LIZLLL(), kPropertyArr[179]);
        C0Q60 c0q60181 = new C0Q60("multi_link_live_player_layout_size_changed_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLIIL = UltraSettingsManager.LIZ().LIZ(c0q60181.LIZIZ(), c0q60181.LIZ(), c0q60181.LIZJ(), c0q60181.LIZLLL(), kPropertyArr[180]);
        C0Q60 c0q60182 = new C0Q60("multi_link_voice_chat_sei_update_layout", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLIILL = UltraSettingsManager.LIZ().LIZ(c0q60182.LIZIZ(), c0q60182.LIZ(), c0q60182.LIZJ(), c0q60182.LIZLLL(), kPropertyArr[181]);
        C0Q60 c0q60183 = new C0Q60("multi_link_voice_chat_switch_layout_failed_to_1v8", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLIILLL = UltraSettingsManager.LIZ().LIZ(c0q60183.LIZIZ(), c0q60183.LIZ(), c0q60183.LIZJ(), c0q60183.LIZLLL(), kPropertyArr[182]);
        C0Q60 c0q60184 = new C0Q60("multi_link_voice_chat_switch_layout_check_valid", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLIL = UltraSettingsManager.LIZ().LIZ(c0q60184.LIZIZ(), c0q60184.LIZ(), c0q60184.LIZJ(), c0q60184.LIZLLL(), kPropertyArr[183]);
        C0Q60 c0q60185 = new C0Q60("interact_audience_permission_guarantor_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLILI = UltraSettingsManager.LIZ().LIZ(c0q60185.LIZIZ(), c0q60185.LIZ(), c0q60185.LIZJ(), c0q60185.LIZLLL(), kPropertyArr[184]);
        C0Q60 c0q60186 = new C0Q60("multi_link_base_common_window_adapte_screen_cast_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLJ = UltraSettingsManager.LIZ().LIZ(c0q60186.LIZIZ(), c0q60186.LIZ(), c0q60186.LIZJ(), c0q60186.LIZLLL(), kPropertyArr[185]);
        C0Q60 c0q60187 = new C0Q60("multi_link_voice_chat_feed_view_enable_dynamic_widget", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLJI = UltraSettingsManager.LIZ().LIZ(c0q60187.LIZIZ(), c0q60187.LIZ(), c0q60187.LIZJ(), c0q60187.LIZLLL(), kPropertyArr[186]);
        C0Q60 c0q60188 = new C0Q60("multi_link_feed_view_unselected_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLL = UltraSettingsManager.LIZ().LIZ(c0q60188.LIZIZ(), c0q60188.LIZ(), c0q60188.LIZJ(), c0q60188.LIZLLL(), kPropertyArr[187]);
        C0Q60 c0q60189 = new C0Q60("live_preview_use_multi_link_widget", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLLIL = UltraSettingsManager.LIZ().LIZ(c0q60189.LIZIZ(), c0q60189.LIZ(), c0q60189.LIZJ(), c0q60189.LIZLLL(), kPropertyArr[188]);
        C0Q60 c0q60190 = new C0Q60("live_multi_link_preview_force_list_v2_mic_room", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLLILLIL = UltraSettingsManager.LIZ().LIZ(c0q60190.LIZIZ(), c0q60190.LIZ(), c0q60190.LIZJ(), c0q60190.LIZLLL(), kPropertyArr[189]);
        C0Q60 c0q60191 = new C0Q60("live_preview_multi_link_update_ui_layout_enable_delay", new C669190Q6o(), TypesJVMKt.getJavaType(Reflection.typeOf(C669190Q6o.class)), false);
        LLLLLJIL = UltraSettingsManager.LIZ().LIZ(c0q60191.LIZIZ(), c0q60191.LIZ(), c0q60191.LIZJ(), c0q60191.LIZLLL(), kPropertyArr[190]);
        C0Q60 c0q60192 = new C0Q60("live_preview_multi_link_widget_try_load_by_room", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLLJLJLL = UltraSettingsManager.LIZ().LIZ(c0q60192.LIZIZ(), c0q60192.LIZ(), c0q60192.LIZJ(), c0q60192.LIZLLL(), kPropertyArr[191]);
        C0Q60 c0q60193 = new C0Q60("live_preview_multi_link_widget_try_load_by_room_for_radio", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLLL = UltraSettingsManager.LIZ().LIZ(c0q60193.LIZIZ(), c0q60193.LIZ(), c0q60193.LIZJ(), c0q60193.LIZLLL(), kPropertyArr[192]);
        C0Q60 c0q60194 = new C0Q60("live_preview_load_common_widget_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLLLIL = UltraSettingsManager.LIZ().LIZ(c0q60194.LIZIZ(), c0q60194.LIZ(), c0q60194.LIZJ(), c0q60194.LIZLLL(), kPropertyArr[193]);
        C0Q60 c0q60195 = new C0Q60("multi_link_video_chat_feed_view_enable_dynamic_widget", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLLLJ = UltraSettingsManager.LIZ().LIZ(c0q60195.LIZIZ(), c0q60195.LIZ(), c0q60195.LIZJ(), c0q60195.LIZLLL(), kPropertyArr[194]);
        C0Q60 c0q60196 = new C0Q60("live_guest_battle_upgrade_switch", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLLLL = UltraSettingsManager.LIZ().LIZ(c0q60196.LIZIZ(), c0q60196.LIZ(), c0q60196.LIZJ(), c0q60196.LIZLLL(), kPropertyArr[195]);
        C0Q60 c0q60197 = new C0Q60("live_order_sing_mv_loop_time", 1200, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LLLLLLLLL = UltraSettingsManager.LIZ().LIZ(c0q60197.LIZIZ(), c0q60197.LIZ(), c0q60197.LIZJ(), c0q60197.LIZLLL(), kPropertyArr[196]);
        C0Q60 c0q60198 = new C0Q60("live_order_sing_mv_check_config", new InteractiveSongMvCheckConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(InteractiveSongMvCheckConfig.class)), false);
        LLLLLLLLLL = UltraSettingsManager.LIZ().LIZ(c0q60198.LIZIZ(), c0q60198.LIZ(), c0q60198.LIZJ(), c0q60198.LIZLLL(), kPropertyArr[197]);
        C0Q60 c0q60199 = new C0Q60("live_order_sing_mv_enable_seek", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLLLLZIL = UltraSettingsManager.LIZ().LIZ(c0q60199.LIZIZ(), c0q60199.LIZ(), c0q60199.LIZJ(), c0q60199.LIZLLL(), kPropertyArr[198]);
        C0Q60 c0q60200 = new C0Q60("live_order_sing_mv_mask_view_default_visible", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLLLZ = UltraSettingsManager.LIZ().LIZ(c0q60200.LIZIZ(), c0q60200.LIZ(), c0q60200.LIZJ(), c0q60200.LIZLLL(), kPropertyArr[199]);
        C0Q60 c0q60201 = new C0Q60("live_shake_enable_galileo", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LLLLLLZZ = UltraSettingsManager.LIZ().LIZ(c0q60201.LIZIZ(), c0q60201.LIZ(), c0q60201.LIZJ(), c0q60201.LIZLLL(), kPropertyArr[200]);
        C0Q60 c0q60202 = new C0Q60("big_party_remember_camera", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLLZ = UltraSettingsManager.LIZ().LIZ(c0q60202.LIZIZ(), c0q60202.LIZ(), c0q60202.LIZJ(), c0q60202.LIZLLL(), kPropertyArr[201]);
        C0Q60 c0q60203 = new C0Q60("live_audience_video_talk_room_ktv_refact_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLLZIL = UltraSettingsManager.LIZ().LIZ(c0q60203.LIZIZ(), c0q60203.LIZ(), c0q60203.LIZJ(), c0q60203.LIZLLL(), kPropertyArr[202]);
        C0Q60 c0q60204 = new C0Q60("live_video_c_position_client_switch_open", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLLZL = UltraSettingsManager.LIZ().LIZ(c0q60204.LIZIZ(), c0q60204.LIZ(), c0q60204.LIZJ(), c0q60204.LIZLLL(), kPropertyArr[203]);
        C0Q60 c0q60205 = new C0Q60("live_voice_c_position_client_switch_open", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLZ = UltraSettingsManager.LIZ().LIZ(c0q60205.LIZIZ(), c0q60205.LIZ(), c0q60205.LIZJ(), c0q60205.LIZLLL(), kPropertyArr[204]);
        C0Q60 c0q60206 = new C0Q60("live_video_avatar_performance_limit_guest", Float.valueOf(5.5f), TypesJVMKt.getJavaType(Reflection.typeOf(cls4)), false);
        LLLLZI = UltraSettingsManager.LIZ().LIZ(c0q60206.LIZIZ(), c0q60206.LIZ(), c0q60206.LIZJ(), c0q60206.LIZLLL(), kPropertyArr[205]);
        C0Q60 c0q60207 = new C0Q60("live_video_avatar_client_switch_open", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLZIL = UltraSettingsManager.LIZ().LIZ(c0q60207.LIZIZ(), c0q60207.LIZ(), c0q60207.LIZJ(), c0q60207.LIZLLL(), kPropertyArr[206]);
        C0Q60 c0q60208 = new C0Q60("live_video_avatar_performance_limit_anchor", Float.valueOf(7.49f), TypesJVMKt.getJavaType(Reflection.typeOf(cls4)), false);
        LLLLZLL = UltraSettingsManager.LIZ().LIZ(c0q60208.LIZIZ(), c0q60208.LIZ(), c0q60208.LIZJ(), c0q60208.LIZLLL(), kPropertyArr[207]);
        C0Q60 c0q60209 = new C0Q60("live_enable_interact_emoji", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLZLLIL = UltraSettingsManager.LIZ().LIZ(c0q60209.LIZIZ(), c0q60209.LIZ(), c0q60209.LIZJ(), c0q60209.LIZLLL(), kPropertyArr[208]);
        C0Q60 c0q60210 = new C0Q60("live_ktv_live_dialog_access_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLLZLLLI = UltraSettingsManager.LIZ().LIZ(c0q60210.LIZIZ(), c0q60210.LIZ(), c0q60210.LIZJ(), c0q60210.LIZLLL(), kPropertyArr[209]);
        C0Q60 c0q60211 = new C0Q60("live_ktv_room_avatar_performance_limit", Float.valueOf(7.58f), TypesJVMKt.getJavaType(Reflection.typeOf(cls4)), false);
        LLLZ = UltraSettingsManager.LIZ().LIZ(c0q60211.LIZIZ(), c0q60211.LIZ(), c0q60211.LIZJ(), c0q60211.LIZLLL(), kPropertyArr[210]);
        C0Q60 c0q60212 = new C0Q60("live_interact_use_new_panel_for_lite", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLZI = UltraSettingsManager.LIZ().LIZ(c0q60212.LIZIZ(), c0q60212.LIZ(), c0q60212.LIZJ(), c0q60212.LIZLLL(), kPropertyArr[211]);
        C0Q60 c0q60213 = new C0Q60("live_video_talk_bg_device_config", VideoTalkBgDeviceConfig.Companion.defaultConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(VideoTalkBgDeviceConfig.class)), false);
        LLLZIIL = UltraSettingsManager.LIZ().LIZ(c0q60213.LIZIZ(), c0q60213.LIZ(), c0q60213.LIZJ(), c0q60213.LIZLLL(), kPropertyArr[212]);
        C0Q60 c0q60214 = new C0Q60("video_talk_room_stream_mixer_user_thread_local_map", new Integer[]{16}, TypesJVMKt.getJavaType(Reflection.typeOf(Integer[].class, companion.invariant(Reflection.typeOf(cls2)))), false);
        LLLZIL = UltraSettingsManager.LIZ().LIZ(c0q60214.LIZIZ(), c0q60214.LIZ(), c0q60214.LIZJ(), c0q60214.LIZLLL(), kPropertyArr[213]);
        C0Q60 c0q60215 = new C0Q60("voice_chat_room_stream_mixer_user_thread_local_map", new Integer[]{16}, TypesJVMKt.getJavaType(Reflection.typeOf(Integer[].class, companion.invariant(Reflection.typeOf(cls2)))), false);
        LLLZL = UltraSettingsManager.LIZ().LIZ(c0q60215.LIZIZ(), c0q60215.LIZ(), c0q60215.LIZJ(), c0q60215.LIZLLL(), kPropertyArr[214]);
        C0Q60 c0q60216 = new C0Q60("live_interact_invitation_guide_anim_repeat_count", 10, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LLLZLL = UltraSettingsManager.LIZ().LIZ(c0q60216.LIZIZ(), c0q60216.LIZ(), c0q60216.LIZJ(), c0q60216.LIZLLL(), kPropertyArr[215]);
        C0Q60 c0q60217 = new C0Q60("link_multi_seat_widget_component_audio_clear_anim", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLLZLZ = UltraSettingsManager.LIZ().LIZ(c0q60217.LIZIZ(), c0q60217.LIZ(), c0q60217.LIZJ(), c0q60217.LIZLLL(), kPropertyArr[216]);
        C0Q60 c0q60218 = new C0Q60("live_interact_ktv_bigparty_sound_animation_config", new KtvAudioVolumeAnimConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(KtvAudioVolumeAnimConfig.class)), false);
        LLLZZ = UltraSettingsManager.LIZ().LIZ(c0q60218.LIZIZ(), c0q60218.LIZ(), c0q60218.LIZJ(), c0q60218.LIZLLL(), kPropertyArr[217]);
        C0Q60 c0q60219 = new C0Q60("live_interact_invitation_guide_config_audience", new C0CDO(1, 60), TypesJVMKt.getJavaType(Reflection.typeOf(C0CDO.class)), false);
        LLLZZIL = UltraSettingsManager.LIZ().LIZ(c0q60219.LIZIZ(), c0q60219.LIZ(), c0q60219.LIZJ(), c0q60219.LIZLLL(), kPropertyArr[218]);
        C0Q60 c0q60220 = new C0Q60("live_digit_avatar_recognition_open_camera_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLZ = UltraSettingsManager.LIZ().LIZ(c0q60220.LIZIZ(), c0q60220.LIZ(), c0q60220.LIZJ(), c0q60220.LIZLLL(), kPropertyArr[219]);
        C0Q60 c0q60221 = new C0Q60("live_video_avatar_bg_config", VideoDigitAvatarBgConfig.Companion.defaultInstance(), TypesJVMKt.getJavaType(Reflection.typeOf(VideoDigitAvatarBgConfig.class)), false);
        LLZIL = UltraSettingsManager.LIZ().LIZ(c0q60221.LIZIZ(), c0q60221.LIZ(), c0q60221.LIZJ(), c0q60221.LIZLLL(), kPropertyArr[220]);
        C0Q60 c0q60222 = new C0Q60("live_digit_avatar_effect_callback_time_out", 20L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        LLZILL = UltraSettingsManager.LIZ().LIZ(c0q60222.LIZIZ(), c0q60222.LIZ(), c0q60222.LIZJ(), c0q60222.LIZLLL(), kPropertyArr[221]);
        C0Q60 c0q60223 = new C0Q60("ttlive_link_guest_clean_optimize", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLZL = UltraSettingsManager.LIZ().LIZ(c0q60223.LIZIZ(), c0q60223.LIZ(), c0q60223.LIZJ(), c0q60223.LIZLLL(), kPropertyArr[222]);
        C0Q60 c0q60224 = new C0Q60("live_intimatechat_switch_camera_supported", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLZLI = UltraSettingsManager.LIZ().LIZ(c0q60224.LIZIZ(), c0q60224.LIZ(), c0q60224.LIZJ(), c0q60224.LIZLLL(), kPropertyArr[223]);
        C0Q60 c0q60225 = new C0Q60("live_paid_queue_permit_button_refresh_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLZLL = UltraSettingsManager.LIZ().LIZ(c0q60225.LIZIZ(), c0q60225.LIZ(), c0q60225.LIZJ(), c0q60225.LIZLLL(), kPropertyArr[224]);
        C0Q60 c0q60226 = new C0Q60("live_matrix_support_cur_app", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLZLLIL = UltraSettingsManager.LIZ().LIZ(c0q60226.LIZIZ(), c0q60226.LIZ(), c0q60226.LIZJ(), c0q60226.LIZLLL(), kPropertyArr[225]);
        C0Q60 c0q60227 = new C0Q60("live_video_mix_invalid_sei_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLZLLLL = UltraSettingsManager.LIZ().LIZ(c0q60227.LIZIZ(), c0q60227.LIZ(), c0q60227.LIZJ(), c0q60227.LIZLLL(), kPropertyArr[226]);
        C0Q60 c0q60228 = new C0Q60("live_ktv_challenge_theme_id", 7023316097705759780L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        LLZZ = UltraSettingsManager.LIZ().LIZ(c0q60228.LIZIZ(), c0q60228.LIZ(), c0q60228.LIZJ(), c0q60228.LIZLLL(), kPropertyArr[227]);
        C0Q60 c0q60229 = new C0Q60("live_player_layout_opt_v1", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLZZJLIL = UltraSettingsManager.LIZ().LIZ(c0q60229.LIZIZ(), c0q60229.LIZ(), c0q60229.LIZJ(), c0q60229.LIZLLL(), kPropertyArr[228]);
        C0Q60 c0q60230 = new C0Q60("interact_open_container_cast_config", new LinkedHashMap(), TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(LinkCastSettingConfig.class)))))), false);
        LLZZLLIL = UltraSettingsManager.LIZ().LIZ(c0q60230.LIZIZ(), c0q60230.LIZ(), c0q60230.LIZJ(), c0q60230.LIZLLL(), kPropertyArr[229]);
        C0Q60 c0q60231 = new C0Q60("live_link_security_check_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLZZZIL = UltraSettingsManager.LIZ().LIZ(c0q60231.LIZIZ(), c0q60231.LIZ(), c0q60231.LIZJ(), c0q60231.LIZLLL(), kPropertyArr[230]);
        C0Q60 c0q60232 = new C0Q60("live_link_security_check_online_list", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LLZZZZ = UltraSettingsManager.LIZ().LIZ(c0q60232.LIZIZ(), c0q60232.LIZ(), c0q60232.LIZJ(), c0q60232.LIZLLL(), kPropertyArr[231]);
        C0Q60 c0q60233 = new C0Q60("live_social_matrix_page", new LiveMatrixInfoPageLynxConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(LiveMatrixInfoPageLynxConfig.class)), false);
        a = UltraSettingsManager.LIZ().LIZ(c0q60233.LIZIZ(), c0q60233.LIZ(), c0q60233.LIZJ(), c0q60233.LIZLLL(), kPropertyArr[232]);
        C0Q60 c0q60234 = new C0Q60("live_interact_audience_use_new_apply_panel", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        b = UltraSettingsManager.LIZ().LIZ(c0q60234.LIZIZ(), c0q60234.LIZ(), c0q60234.LIZJ(), c0q60234.LIZLLL(), kPropertyArr[233]);
        C0Q60 c0q60235 = new C0Q60("live_self_discipline_like_effect_url", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/self_discipline_like_effect.webp", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        c = UltraSettingsManager.LIZ().LIZ(c0q60235.LIZIZ(), c0q60235.LIZ(), c0q60235.LIZJ(), c0q60235.LIZLLL(), kPropertyArr[234]);
        C0Q60 c0q60236 = new C0Q60("live_interact_xplay_mix_frame_detect_delay", 3000, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        d = UltraSettingsManager.LIZ().LIZ(c0q60236.LIZIZ(), c0q60236.LIZ(), c0q60236.LIZJ(), c0q60236.LIZLLL(), kPropertyArr[235]);
        C0Q60 c0q60237 = new C0Q60("live_interact_xplay_mix_frame_reinit_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        e = UltraSettingsManager.LIZ().LIZ(c0q60237.LIZIZ(), c0q60237.LIZ(), c0q60237.LIZJ(), c0q60237.LIZLLL(), kPropertyArr[236]);
        C0Q60 c0q60238 = new C0Q60("live_interact_xplay_mix_frame_reinit_count_limit", 3, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        f = UltraSettingsManager.LIZ().LIZ(c0q60238.LIZIZ(), c0q60238.LIZ(), c0q60238.LIZJ(), c0q60238.LIZLLL(), kPropertyArr[237]);
        C0Q60 c0q60239 = new C0Q60("live_interact_xplay_switch_scene_delay", 500L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        g = UltraSettingsManager.LIZ().LIZ(c0q60239.LIZIZ(), c0q60239.LIZ(), c0q60239.LIZJ(), c0q60239.LIZLLL(), kPropertyArr[238]);
        C0Q60 c0q60240 = new C0Q60("live_interact_xplay_first_priority_guest_update_gap_time", 2000L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        h = UltraSettingsManager.LIZ().LIZ(c0q60240.LIZIZ(), c0q60240.LIZ(), c0q60240.LIZJ(), c0q60240.LIZLLL(), kPropertyArr[239]);
        C0Q60 c0q60241 = new C0Q60("live_multilink_game_dynamic_window_guest_default_visible", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        i = UltraSettingsManager.LIZ().LIZ(c0q60241.LIZIZ(), c0q60241.LIZ(), c0q60241.LIZJ(), c0q60241.LIZLLL(), kPropertyArr[240]);
        C0Q60 c0q60242 = new C0Q60("live_multilink_game_dynamic_window_enable_show_default_guest", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        j = UltraSettingsManager.LIZ().LIZ(c0q60242.LIZIZ(), c0q60242.LIZ(), c0q60242.LIZJ(), c0q60242.LIZLLL(), kPropertyArr[241]);
        C0Q60 c0q60243 = new C0Q60("live_multilink_apply_video_keep_client_intercept", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        k = UltraSettingsManager.LIZ().LIZ(c0q60243.LIZIZ(), c0q60243.LIZ(), c0q60243.LIZJ(), c0q60243.LIZLLL(), kPropertyArr[242]);
        C0Q60 c0q60244 = new C0Q60("live_interact_xplay_layout_optimize", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        l = UltraSettingsManager.LIZ().LIZ(c0q60244.LIZIZ(), c0q60244.LIZ(), c0q60244.LIZJ(), c0q60244.LIZLLL(), kPropertyArr[243]);
        C0Q60 c0q60245 = new C0Q60("live_anchor_enable_video_mock_push_stream", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        f2001m = UltraSettingsManager.LIZ().LIZ(c0q60245.LIZIZ(), c0q60245.LIZ(), c0q60245.LIZJ(), c0q60245.LIZLLL(), kPropertyArr[244]);
        C0Q60 c0q60246 = new C0Q60("live_ktv_midi_feedback_panel_show_time", Long.valueOf(PageSessionHandleDelay.DEFAULT), TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        n = UltraSettingsManager.LIZ().LIZ(c0q60246.LIZIZ(), c0q60246.LIZ(), c0q60246.LIZJ(), c0q60246.LIZLLL(), kPropertyArr[245]);
        C0Q60 c0q60247 = new C0Q60("live_challenge_theme_id", 7023316097705759780L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        o = UltraSettingsManager.LIZ().LIZ(c0q60247.LIZIZ(), c0q60247.LIZ(), c0q60247.LIZJ(), c0q60247.LIZLLL(), kPropertyArr[246]);
        C0Q60 c0q60248 = new C0Q60("video_camera_agoro_opt_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        p = UltraSettingsManager.LIZ().LIZ(c0q60248.LIZIZ(), c0q60248.LIZ(), c0q60248.LIZJ(), c0q60248.LIZLLL(), kPropertyArr[247]);
        C0Q60 c0q60249 = new C0Q60("live_disable_rtc_sei_for_multi_chorus", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        q = UltraSettingsManager.LIZ().LIZ(c0q60249.LIZIZ(), c0q60249.LIZ(), c0q60249.LIZJ(), c0q60249.LIZLLL(), kPropertyArr[248]);
        C0Q60 c0q60250 = new C0Q60("live_enable_rtc_sei_for_video_talk_room", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        r = UltraSettingsManager.LIZ().LIZ(c0q60250.LIZIZ(), c0q60250.LIZ(), c0q60250.LIZJ(), c0q60250.LIZLLL(), kPropertyArr[249]);
        C0Q60 c0q60251 = new C0Q60("live_enable_rtc_sei_for_audio", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        s = UltraSettingsManager.LIZ().LIZ(c0q60251.LIZIZ(), c0q60251.LIZ(), c0q60251.LIZJ(), c0q60251.LIZLLL(), kPropertyArr[250]);
        C0Q60 c0q60252 = new C0Q60("live_rtc_black_frame_video_capture_device_change_polling_time", 5L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        f2002t = UltraSettingsManager.LIZ().LIZ(c0q60252.LIZIZ(), c0q60252.LIZ(), c0q60252.LIZJ(), c0q60252.LIZLLL(), kPropertyArr[251]);
        C0Q60 c0q60253 = new C0Q60("live_ktv_sing_path_report", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        u = UltraSettingsManager.LIZ().LIZ(c0q60253.LIZIZ(), c0q60253.LIZ(), c0q60253.LIZJ(), c0q60253.LIZLLL(), kPropertyArr[252]);
        C0Q60 c0q60254 = new C0Q60("live_ktv_retry_delay", 3, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        v = UltraSettingsManager.LIZ().LIZ(c0q60254.LIZIZ(), c0q60254.LIZ(), c0q60254.LIZJ(), c0q60254.LIZLLL(), kPropertyArr[253]);
        C0Q60 c0q60255 = new C0Q60("live_client_mix_stream", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        w = UltraSettingsManager.LIZ().LIZ(c0q60255.LIZIZ(), c0q60255.LIZ(), c0q60255.LIZJ(), c0q60255.LIZLLL(), kPropertyArr[254]);
        C0Q60 c0q60256 = new C0Q60("live_enable_control_client_mix_stream", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        x = UltraSettingsManager.LIZ().LIZ(c0q60256.LIZIZ(), c0q60256.LIZ(), c0q60256.LIZJ(), c0q60256.LIZLLL(), kPropertyArr[255]);
        C0Q60 c0q60257 = new C0Q60("video_talk_spatial_audio_position_interval", 100, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        y = UltraSettingsManager.LIZ().LIZ(c0q60257.LIZIZ(), c0q60257.LIZ(), c0q60257.LIZJ(), c0q60257.LIZLLL(), kPropertyArr[256]);
        C0Q60 c0q60258 = new C0Q60("voice_spatial_audio_position_interval", 100, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        z = UltraSettingsManager.LIZ().LIZ(c0q60258.LIZIZ(), c0q60258.LIZ(), c0q60258.LIZJ(), c0q60258.LIZLLL(), kPropertyArr[257]);
        C0Q60 c0q60259 = new C0Q60("live_sei_update_interval", 500L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        A = UltraSettingsManager.LIZ().LIZ(c0q60259.LIZIZ(), c0q60259.LIZ(), c0q60259.LIZJ(), c0q60259.LIZLLL(), kPropertyArr[258]);
        C0Q60 c0q60260 = new C0Q60("link_intercept_disposed_rooms", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        B = UltraSettingsManager.LIZ().LIZ(c0q60260.LIZIZ(), c0q60260.LIZ(), c0q60260.LIZJ(), c0q60260.LIZLLL(), kPropertyArr[259]);
        C0Q60 c0q60261 = new C0Q60("talk_room_rtc_sei_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        C = UltraSettingsManager.LIZ().LIZ(c0q60261.LIZIZ(), c0q60261.LIZ(), c0q60261.LIZJ(), c0q60261.LIZLLL(), kPropertyArr[260]);
        C0Q60 c0q60262 = new C0Q60("live_invite_link_mic_without_payment", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        D = UltraSettingsManager.LIZ().LIZ(c0q60262.LIZIZ(), c0q60262.LIZ(), c0q60262.LIZJ(), c0q60262.LIZLLL(), kPropertyArr[261]);
        C0Q60 c0q60263 = new C0Q60("voice_chat_room_interact_mode_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        E = UltraSettingsManager.LIZ().LIZ(c0q60263.LIZIZ(), c0q60263.LIZ(), c0q60263.LIZJ(), c0q60263.LIZLLL(), kPropertyArr[262]);
        C0Q60 c0q60264 = new C0Q60("voice_chat_room_update_querier_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        F = UltraSettingsManager.LIZ().LIZ(c0q60264.LIZIZ(), c0q60264.LIZ(), c0q60264.LIZJ(), c0q60264.LIZLLL(), kPropertyArr[263]);
        C0Q60 c0q60265 = new C0Q60("live_enable_team_fight_video_toolbar", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        G = UltraSettingsManager.LIZ().LIZ(c0q60265.LIZIZ(), c0q60265.LIZ(), c0q60265.LIZJ(), c0q60265.LIZLLL(), kPropertyArr[264]);
        C0Q60 c0q60266 = new C0Q60("sei_duplicate_removal_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        H = UltraSettingsManager.LIZ().LIZ(c0q60266.LIZIZ(), c0q60266.LIZ(), c0q60266.LIZJ(), c0q60266.LIZLLL(), kPropertyArr[265]);
        C0Q60 c0q60267 = new C0Q60("anchor_pk_update_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        I = UltraSettingsManager.LIZ().LIZ(c0q60267.LIZIZ(), c0q60267.LIZ(), c0q60267.LIZJ(), c0q60267.LIZLLL(), kPropertyArr[266]);
        C0Q60 c0q60268 = new C0Q60("live_linkmic_dynamic_config", new LiveLinkmicDynamicConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(LiveLinkmicDynamicConfig.class)), false);
        f1997J = UltraSettingsManager.LIZ().LIZ(c0q60268.LIZIZ(), c0q60268.LIZ(), c0q60268.LIZJ(), c0q60268.LIZLLL(), kPropertyArr[267]);
        C0Q60 c0q60269 = new C0Q60("multilink_use_new_permission_timon", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        K = UltraSettingsManager.LIZ().LIZ(c0q60269.LIZIZ(), c0q60269.LIZ(), c0q60269.LIZJ(), c0q60269.LIZLLL(), kPropertyArr[268]);
        C0Q60 c0q60270 = new C0Q60("live_linkmic_dynamic_widget_notify_when_observe_regist", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        L = UltraSettingsManager.LIZ().LIZ(c0q60270.LIZIZ(), c0q60270.LIZ(), c0q60270.LIZJ(), c0q60270.LIZLLL(), kPropertyArr[269]);
        C0Q60 c0q60271 = new C0Q60("star_wish_open_panel_schema", "sslocal://webcast_lynxview?type=popup&gravity=bottom&height=454&radius=20&disable_input_scroll=1&url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fdynamic_star_wish_lynx_douyin%2Fpages%2Fstar_wish_open_panel%2Ftemplate.js%3Fbusiness_type%3DstarWish", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        M = UltraSettingsManager.LIZ().LIZ(c0q60271.LIZIZ(), c0q60271.LIZ(), c0q60271.LIZJ(), c0q60271.LIZLLL(), kPropertyArr[270]);
        C0Q60 c0q60272 = new C0Q60("live_link_sdk_video_frame_log_frequency_control_size", 10, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        N = UltraSettingsManager.LIZ().LIZ(c0q60272.LIZIZ(), c0q60272.LIZ(), c0q60272.LIZJ(), c0q60272.LIZLLL(), kPropertyArr[271]);
        C0Q60 c0q60273 = new C0Q60("live_multi_debounce_mix_stream", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        f1998O = UltraSettingsManager.LIZ().LIZ(c0q60273.LIZIZ(), c0q60273.LIZ(), c0q60273.LIZJ(), c0q60273.LIZLLL(), kPropertyArr[272]);
        C0Q60 c0q60274 = new C0Q60("live_new_audience_zero_linkmic_empty_mic_seat", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        P = UltraSettingsManager.LIZ().LIZ(c0q60274.LIZIZ(), c0q60274.LIZ(), c0q60274.LIZJ(), c0q60274.LIZLLL(), kPropertyArr[273]);
        C0Q60 c0q60275 = new C0Q60("live_pc_landscape_can_show_empty_mic_seat", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        Q = UltraSettingsManager.LIZ().LIZ(c0q60275.LIZIZ(), c0q60275.LIZ(), c0q60275.LIZJ(), c0q60275.LIZLLL(), kPropertyArr[274]);
        C0Q60 c0q60276 = new C0Q60("live_linkmic_waiting_or_online_disable_shake_fast_match", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        R = UltraSettingsManager.LIZ().LIZ(c0q60276.LIZIZ(), c0q60276.LIZ(), c0q60276.LIZJ(), c0q60276.LIZLLL(), kPropertyArr[275]);
        C0Q60 c0q60277 = new C0Q60("live_linkmic_default_unsilence_double_check", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        S = UltraSettingsManager.LIZ().LIZ(c0q60277.LIZIZ(), c0q60277.LIZ(), c0q60277.LIZJ(), c0q60277.LIZLLL(), kPropertyArr[276]);
        C0Q60 c0q60278 = new C0Q60("live_ktv_midi_sense_enhance", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        T = UltraSettingsManager.LIZ().LIZ(c0q60278.LIZIZ(), c0q60278.LIZ(), c0q60278.LIZJ(), c0q60278.LIZLLL(), kPropertyArr[277]);
        C0Q60 c0q60279 = new C0Q60("live_ktv_component_midi_sense_enhance", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        U = UltraSettingsManager.LIZ().LIZ(c0q60279.LIZIZ(), c0q60279.LIZ(), c0q60279.LIZJ(), c0q60279.LIZLLL(), kPropertyArr[278]);
        C0Q60 c0q60280 = new C0Q60("live_self_discipline_disconnect_intercept", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        V = UltraSettingsManager.LIZ().LIZ(c0q60280.LIZIZ(), c0q60280.LIZ(), c0q60280.LIZJ(), c0q60280.LIZLLL(), kPropertyArr[279]);
        C0Q60 c0q60281 = new C0Q60("live_new_gift_score_interact_view", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        W = UltraSettingsManager.LIZ().LIZ(c0q60281.LIZIZ(), c0q60281.LIZ(), c0q60281.LIZJ(), c0q60281.LIZLLL(), kPropertyArr[280]);
        C0Q60 c0q60282 = new C0Q60("live_quick_interact_max_queue", 150, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        f1999X = UltraSettingsManager.LIZ().LIZ(c0q60282.LIZIZ(), c0q60282.LIZ(), c0q60282.LIZJ(), c0q60282.LIZLLL(), kPropertyArr[281]);
        C0Q60 c0q60283 = new C0Q60("live_multilink_micseat_fast_gift_ab", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        f2000Y = UltraSettingsManager.LIZ().LIZ(c0q60283.LIZIZ(), c0q60283.LIZ(), c0q60283.LIZJ(), c0q60283.LIZLLL(), kPropertyArr[282]);
        C0Q60 c0q60284 = new C0Q60("live_enable_loop_gift_score_animation", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        Z = UltraSettingsManager.LIZ().LIZ(c0q60284.LIZIZ(), c0q60284.LIZ(), c0q60284.LIZJ(), c0q60284.LIZLLL(), kPropertyArr[283]);
        C0Q60 c0q60285 = new C0Q60("live_score_view_full_mic_bug_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        a0 = UltraSettingsManager.LIZ().LIZ(c0q60285.LIZIZ(), c0q60285.LIZ(), c0q60285.LIZJ(), c0q60285.LIZLLL(), kPropertyArr[284]);
        C0Q60 c0q60286 = new C0Q60("live_score_view_expend_size_dp", 4, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        b0 = UltraSettingsManager.LIZ().LIZ(c0q60286.LIZIZ(), c0q60286.LIZ(), c0q60286.LIZJ(), c0q60286.LIZLLL(), kPropertyArr[285]);
        C0Q60 c0q60287 = new C0Q60("live_guest_battle_rank_url", "", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        c0 = UltraSettingsManager.LIZ().LIZ(c0q60287.LIZIZ(), c0q60287.LIZ(), c0q60287.LIZJ(), c0q60287.LIZLLL(), kPropertyArr[286]);
        C0Q60 c0q60288 = new C0Q60("link_guest_battle_support_scene", new Integer[]{5, 8, 12}, TypesJVMKt.getJavaType(Reflection.typeOf(Integer[].class, companion.invariant(Reflection.typeOf(cls2)))), false);
        d0 = UltraSettingsManager.LIZ().LIZ(c0q60288.LIZIZ(), c0q60288.LIZ(), c0q60288.LIZJ(), c0q60288.LIZLLL(), kPropertyArr[287]);
        C0Q60 c0q60289 = new C0Q60("live_interact_function_type_settings", C312370C6e.LIZ(), TypesJVMKt.getJavaType(Reflection.typeOf(FunctionType2Config.class)), false);
        e0 = UltraSettingsManager.LIZ().LIZ(c0q60289.LIZIZ(), c0q60289.LIZ(), c0q60289.LIZJ(), c0q60289.LIZLLL(), kPropertyArr[288]);
        C0Q60 c0q60290 = new C0Q60("live_linkmic_post_online_state_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        f0 = UltraSettingsManager.LIZ().LIZ(c0q60290.LIZIZ(), c0q60290.LIZ(), c0q60290.LIZJ(), c0q60290.LIZLLL(), kPropertyArr[289]);
        C0Q60 c0q60291 = new C0Q60("live_broadcast_destroy_need_leave_and_report_ping", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        g0 = UltraSettingsManager.LIZ().LIZ(c0q60291.LIZIZ(), c0q60291.LIZ(), c0q60291.LIZJ(), c0q60291.LIZLLL(), kPropertyArr[290]);
        C0Q60 c0q60292 = new C0Q60("live_video_guest_battle_open", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        h0 = UltraSettingsManager.LIZ().LIZ(c0q60292.LIZIZ(), c0q60292.LIZ(), c0q60292.LIZJ(), c0q60292.LIZLLL(), kPropertyArr[291]);
        C0Q60 c0q60293 = new C0Q60("link_high_score_list_open_ksong_component_conflix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        i0 = UltraSettingsManager.LIZ().LIZ(c0q60293.LIZIZ(), c0q60293.LIZ(), c0q60293.LIZJ(), c0q60293.LIZLLL(), kPropertyArr[292]);
        C0Q60 c0q60294 = new C0Q60("link_room_battle_support_scene", new Integer[]{5, 8, 12, 16}, TypesJVMKt.getJavaType(Reflection.typeOf(Integer[].class, companion.invariant(Reflection.typeOf(cls2)))), false);
        j0 = UltraSettingsManager.LIZ().LIZ(c0q60294.LIZIZ(), c0q60294.LIZ(), c0q60294.LIZJ(), c0q60294.LIZLLL(), kPropertyArr[293]);
        C0Q60 c0q60295 = new C0Q60("live_multi_revenue_play_duration", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        k0 = UltraSettingsManager.LIZ().LIZ(c0q60295.LIZIZ(), c0q60295.LIZ(), c0q60295.LIZJ(), c0q60295.LIZLLL(), kPropertyArr[294]);
        C0Q60 c0q60296 = new C0Q60("live_multi_revenue_qoe_qos_monitor_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        l0 = UltraSettingsManager.LIZ().LIZ(c0q60296.LIZIZ(), c0q60296.LIZ(), c0q60296.LIZJ(), c0q60296.LIZLLL(), kPropertyArr[295]);
        C0Q60 c0q60297 = new C0Q60("live_room_battle_theme_Lynx", new C669170Q6m("sslocal://webcast_lynxview?business_type=team_fight_score_bar&url=", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_play_mode_douyin/pages/team_fight_score_bar/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D&business_type=guest_battle_panel&team_fight_type=2"), TypesJVMKt.getJavaType(Reflection.typeOf(C669170Q6m.class)), false);
        m0 = UltraSettingsManager.LIZ().LIZ(c0q60297.LIZIZ(), c0q60297.LIZ(), c0q60297.LIZJ(), c0q60297.LIZLLL(), kPropertyArr[296]);
        C0Q60 c0q60298 = new C0Q60("live_linkmic_charge_opt_lynx", new PaidLinkmicStartPanelUrl(), TypesJVMKt.getJavaType(Reflection.typeOf(PaidLinkmicStartPanelUrl.class)), false);
        n0 = UltraSettingsManager.LIZ().LIZ(c0q60298.LIZIZ(), c0q60298.LIZ(), c0q60298.LIZJ(), c0q60298.LIZLLL(), kPropertyArr[297]);
        C0Q60 c0q60299 = new C0Q60("live_image_picker_permission_check_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        o0 = UltraSettingsManager.LIZ().LIZ(c0q60299.LIZIZ(), c0q60299.LIZ(), c0q60299.LIZJ(), c0q60299.LIZLLL(), kPropertyArr[298]);
        C0Q60 c0q60300 = new C0Q60("live_interact_xplay_mix_config", C671530QFo.LIZ(), TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(cls2)), companion.invariant(Reflection.typeOf(XplayH5MixConfig.class)))), false);
        p0 = UltraSettingsManager.LIZ().LIZ(c0q60300.LIZIZ(), c0q60300.LIZ(), c0q60300.LIZJ(), c0q60300.LIZLLL(), kPropertyArr[299]);
        C0Q60 c0q60301 = new C0Q60("live_interact_xplay_videomixer_planarrender_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        q0 = UltraSettingsManager.LIZ().LIZ(c0q60301.LIZIZ(), c0q60301.LIZ(), c0q60301.LIZJ(), c0q60301.LIZLLL(), kPropertyArr[300]);
        C0Q60 c0q60302 = new C0Q60("live_xplay_h5_test_config", new XplayH5TestConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(XplayH5TestConfig.class)), false);
        r0 = UltraSettingsManager.LIZ().LIZ(c0q60302.LIZIZ(), c0q60302.LIZ(), c0q60302.LIZJ(), c0q60302.LIZLLL(), kPropertyArr[301]);
        C0Q60 c0q60303 = new C0Q60("live_push_stream_size_opt", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), true);
        s0 = UltraSettingsManager.LIZ().LIZ(c0q60303.LIZIZ(), c0q60303.LIZ(), c0q60303.LIZJ(), c0q60303.LIZLLL(), kPropertyArr[302]);
        C0Q60 c0q60304 = new C0Q60("live_push_stream_size_map", MapsKt__MapsKt.hashMapOf(TuplesKt.to("1920", "1088"), TuplesKt.to("1280", "720"), TuplesKt.to("960", "544"), TuplesKt.to("864", "480")), TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))), false);
        t0 = UltraSettingsManager.LIZ().LIZ(c0q60304.LIZIZ(), c0q60304.LIZ(), c0q60304.LIZJ(), c0q60304.LIZLLL(), kPropertyArr[303]);
        C0Q60 c0q60305 = new C0Q60("live_spatial_audio_speak_position_config", new SpatialAudioSpeakPositionConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(SpatialAudioSpeakPositionConfig.class)), false);
        u0 = UltraSettingsManager.LIZ().LIZ(c0q60305.LIZIZ(), c0q60305.LIZ(), c0q60305.LIZJ(), c0q60305.LIZLLL(), kPropertyArr[304]);
        C0Q60 c0q60306 = new C0Q60("live_multi_link_enable_audio_scene", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        v0 = UltraSettingsManager.LIZ().LIZ(c0q60306.LIZIZ(), c0q60306.LIZ(), c0q60306.LIZJ(), c0q60306.LIZLLL(), kPropertyArr[305]);
        C0Q60 c0q60307 = new C0Q60("live_spatial_audio_enable_config", new LinkedHashMap(), TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(Double.TYPE)))), false);
        w0 = UltraSettingsManager.LIZ().LIZ(c0q60307.LIZIZ(), c0q60307.LIZ(), c0q60307.LIZJ(), c0q60307.LIZLLL(), kPropertyArr[306]);
        C0Q60 c0q60308 = new C0Q60("live_spatial_audio_listener_position_config", new SpatialAudioListenerPositionConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(SpatialAudioListenerPositionConfig.class)), false);
        x0 = UltraSettingsManager.LIZ().LIZ(c0q60308.LIZIZ(), c0q60308.LIZ(), c0q60308.LIZJ(), c0q60308.LIZLLL(), kPropertyArr[307]);
        C0Q60 c0q60309 = new C0Q60("live_video_linker_when_beauty_change_2_audio", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        y0 = UltraSettingsManager.LIZ().LIZ(c0q60309.LIZIZ(), c0q60309.LIZ(), c0q60309.LIZJ(), c0q60309.LIZLLL(), kPropertyArr[308]);
        C0Q60 c0q60310 = new C0Q60("live_beauty_preview_with_individual_view", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        z0 = UltraSettingsManager.LIZ().LIZ(c0q60310.LIZIZ(), c0q60310.LIZ(), c0q60310.LIZJ(), c0q60310.LIZLLL(), kPropertyArr[309]);
        C0Q60 c0q60311 = new C0Q60("live_self_discipline_v2", 1, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        A0 = UltraSettingsManager.LIZ().LIZ(c0q60311.LIZIZ(), c0q60311.LIZ(), c0q60311.LIZJ(), c0q60311.LIZLLL(), kPropertyArr[310]);
        C0Q60 c0q60312 = new C0Q60("live_self_discipline_v3", 1, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        B0 = UltraSettingsManager.LIZ().LIZ(c0q60312.LIZIZ(), c0q60312.LIZ(), c0q60312.LIZJ(), c0q60312.LIZLLL(), kPropertyArr[311]);
        C0Q60 c0q60313 = new C0Q60("live_self_discipline_name_switch", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        C0 = UltraSettingsManager.LIZ().LIZ(c0q60313.LIZIZ(), c0q60313.LIZ(), c0q60313.LIZJ(), c0q60313.LIZLLL(), kPropertyArr[312]);
        C0Q60 c0q60314 = new C0Q60("live_self_discipiline_mode_name", "自律模式", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        D0 = UltraSettingsManager.LIZ().LIZ(c0q60314.LIZIZ(), c0q60314.LIZ(), c0q60314.LIZJ(), c0q60314.LIZLLL(), kPropertyArr[313]);
        C0Q60 c0q60315 = new C0Q60("live_video_self_discipline_client_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        E0 = UltraSettingsManager.LIZ().LIZ(c0q60315.LIZIZ(), c0q60315.LIZ(), c0q60315.LIZJ(), c0q60315.LIZLLL(), kPropertyArr[314]);
        C0Q60 c0q60316 = new C0Q60("live_attention_room_lynx", new SelfDisciplineLynxConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(SelfDisciplineLynxConfig.class)), false);
        F0 = UltraSettingsManager.LIZ().LIZ(c0q60316.LIZIZ(), c0q60316.LIZ(), c0q60316.LIZJ(), c0q60316.LIZLLL(), kPropertyArr[315]);
        C0Q60 c0q60317 = new C0Q60("live_video_self_discipline_stack_monitor_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        G0 = UltraSettingsManager.LIZ().LIZ(c0q60317.LIZIZ(), c0q60317.LIZ(), c0q60317.LIZJ(), c0q60317.LIZLLL(), kPropertyArr[316]);
        C0Q60 c0q60318 = new C0Q60("live_video_self_discipline_auto_start", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        H0 = UltraSettingsManager.LIZ().LIZ(c0q60318.LIZIZ(), c0q60318.LIZ(), c0q60318.LIZJ(), c0q60318.LIZLLL(), kPropertyArr[317]);
        C0Q60 c0q60319 = new C0Q60("live_link_emoji_sound_filter_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        I0 = UltraSettingsManager.LIZ().LIZ(c0q60319.LIZIZ(), c0q60319.LIZ(), c0q60319.LIZJ(), c0q60319.LIZLLL(), kPropertyArr[318]);
        C0Q60 c0q60320 = new C0Q60("solo_ktv_stream_monitor_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        J0 = UltraSettingsManager.LIZ().LIZ(c0q60320.LIZIZ(), c0q60320.LIZ(), c0q60320.LIZJ(), c0q60320.LIZLLL(), kPropertyArr[319]);
        C0Q60 c0q60321 = new C0Q60("solo_ktv_stream_monitor_interval", 5000L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        K0 = UltraSettingsManager.LIZ().LIZ(c0q60321.LIZIZ(), c0q60321.LIZ(), c0q60321.LIZJ(), c0q60321.LIZLLL(), kPropertyArr[320]);
        C0Q60 c0q60322 = new C0Q60("live_ktv_use_full_screen_theme", 7208838511833715772L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        L0 = UltraSettingsManager.LIZ().LIZ(c0q60322.LIZIZ(), c0q60322.LIZ(), c0q60322.LIZJ(), c0q60322.LIZLLL(), kPropertyArr[321]);
        C0Q60 c0q60323 = new C0Q60("live_enable_emoji_sound", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        M0 = UltraSettingsManager.LIZ().LIZ(c0q60323.LIZIZ(), c0q60323.LIZ(), c0q60323.LIZJ(), c0q60323.LIZLLL(), kPropertyArr[322]);
        C0Q60 c0q60324 = new C0Q60("ktv_video_preview_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        N0 = UltraSettingsManager.LIZ().LIZ(c0q60324.LIZIZ(), c0q60324.LIZ(), c0q60324.LIZJ(), c0q60324.LIZLLL(), kPropertyArr[323]);
        C0Q60 c0q60325 = new C0Q60("voice_chat_anchor_mic_seat_refresh", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        O0 = UltraSettingsManager.LIZ().LIZ(c0q60325.LIZIZ(), c0q60325.LIZ(), c0q60325.LIZJ(), c0q60325.LIZLLL(), kPropertyArr[324]);
        C0Q60 c0q60326 = new C0Q60("live_ktv_leave_lottery_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        P0 = UltraSettingsManager.LIZ().LIZ(c0q60326.LIZIZ(), c0q60326.LIZ(), c0q60326.LIZJ(), c0q60326.LIZLLL(), kPropertyArr[325]);
        C0Q60 c0q60327 = new C0Q60("live_chorus_close_refactor", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        Q0 = UltraSettingsManager.LIZ().LIZ(c0q60327.LIZIZ(), c0q60327.LIZ(), c0q60327.LIZJ(), c0q60327.LIZLLL(), kPropertyArr[326]);
        C0Q60 c0q60328 = new C0Q60("live_ktv_chorus_guest_linkmic_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        R0 = UltraSettingsManager.LIZ().LIZ(c0q60328.LIZIZ(), c0q60328.LIZ(), c0q60328.LIZJ(), c0q60328.LIZLLL(), kPropertyArr[327]);
        C0Q60 c0q60329 = new C0Q60("live_ktv_chorus_guest_linkmic_url", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/real_time_chorus_lynx_douyin/pages/realtime_chorus_mic_seat/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        S0 = UltraSettingsManager.LIZ().LIZ(c0q60329.LIZIZ(), c0q60329.LIZ(), c0q60329.LIZJ(), c0q60329.LIZLLL(), kPropertyArr[328]);
        C0Q60 c0q60330 = new C0Q60("live_ktv_chorus_guest_linkmic_height", 20, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        T0 = UltraSettingsManager.LIZ().LIZ(c0q60330.LIZIZ(), c0q60330.LIZ(), c0q60330.LIZJ(), c0q60330.LIZLLL(), kPropertyArr[329]);
        C0Q60 c0q60331 = new C0Q60("live_linkmic_fast_match_api_max_request_count", 10L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        U0 = UltraSettingsManager.LIZ().LIZ(c0q60331.LIZIZ(), c0q60331.LIZ(), c0q60331.LIZJ(), c0q60331.LIZLLL(), kPropertyArr[330]);
        C0Q60 c0q60332 = new C0Q60("live_new_ktv_default_mv_control_way", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        V0 = UltraSettingsManager.LIZ().LIZ(c0q60332.LIZIZ(), c0q60332.LIZ(), c0q60332.LIZJ(), c0q60332.LIZLLL(), kPropertyArr[331]);
        C0Q60 c0q60333 = new C0Q60("live_opus_mv_enter_room_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        W0 = UltraSettingsManager.LIZ().LIZ(c0q60333.LIZIZ(), c0q60333.LIZ(), c0q60333.LIZJ(), c0q60333.LIZLLL(), kPropertyArr[332]);
        C0Q60 c0q60334 = new C0Q60("LIVE_NEW_KTV_USE_ABR", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        X0 = UltraSettingsManager.LIZ().LIZ(c0q60334.LIZIZ(), c0q60334.LIZ(), c0q60334.LIZJ(), c0q60334.LIZLLL(), kPropertyArr[333]);
        C0Q60 c0q60335 = new C0Q60("live_ktv_lyric_parse_repeat_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        Y0 = UltraSettingsManager.LIZ().LIZ(c0q60335.LIZIZ(), c0q60335.LIZ(), c0q60335.LIZJ(), c0q60335.LIZLLL(), kPropertyArr[334]);
        C0Q60 c0q60336 = new C0Q60("live_ktv_post_add_video_view", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        Z0 = UltraSettingsManager.LIZ().LIZ(c0q60336.LIZIZ(), c0q60336.LIZ(), c0q60336.LIZJ(), c0q60336.LIZLLL(), kPropertyArr[335]);
        C0Q60 c0q60337 = new C0Q60("link_enable_reset_mute_when_inconsistent", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        a1 = UltraSettingsManager.LIZ().LIZ(c0q60337.LIZIZ(), c0q60337.LIZ(), c0q60337.LIZJ(), c0q60337.LIZLLL(), kPropertyArr[336]);
        C0Q60 c0q60338 = new C0Q60("live_audio_anchor_info_update_config", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        b1 = UltraSettingsManager.LIZ().LIZ(c0q60338.LIZIZ(), c0q60338.LIZ(), c0q60338.LIZJ(), c0q60338.LIZLLL(), kPropertyArr[337]);
        C0Q60 c0q60339 = new C0Q60("link_interact_audience_opt_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        c1 = UltraSettingsManager.LIZ().LIZ(c0q60339.LIZIZ(), c0q60339.LIZ(), c0q60339.LIZJ(), c0q60339.LIZLLL(), kPropertyArr[338]);
        C0Q60 c0q60340 = new C0Q60("rtc_adjust_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        d1 = UltraSettingsManager.LIZ().LIZ(c0q60340.LIZIZ(), c0q60340.LIZ(), c0q60340.LIZJ(), c0q60340.LIZLLL(), kPropertyArr[339]);
        C0Q60 c0q60341 = new C0Q60("rtc_guest_opt_volume", 30, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        e1 = UltraSettingsManager.LIZ().LIZ(c0q60341.LIZIZ(), c0q60341.LIZ(), c0q60341.LIZJ(), c0q60341.LIZLLL(), kPropertyArr[340]);
        C0Q60 c0q60342 = new C0Q60("live_guest_contribute_list_url", OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z5), "sslocal://webcast_lynxview?url=https%3A%2F%2Flf3-webcast.bytetos.com%2Fobj%2Fwebcast-new%2Fies%2Flive%2Fwebcast_native_lynx_douyin%2Fpages%2Flinkmic%2Fcontributionlist%2Ftemplate.js%3FinitialProps%3D%255B%2522current_room%2522%252C%2522current_user%2522%252C%2522linkmic%2522%252C%2522setting%253Alive_disable_show_avatar%253Alive_guest_battle_list_rule%253Alive_guest_send_gift_rule%2522%255D&gravity=bottom&type=popup&load_taro=0&rate_height=480"), OtherwiseKt.otherwise(ThenKt.then(bool2, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf3-webcast.bytetos.com%2Fobj%2Fwebcast-new%2Fies%2Flive%2Fwebcast_native_lynx_huoshan%2Fpages%2Flinkmic%2Fcontributionlist%2Ftemplate.js%3FinitialProps%3D%255B%2522current_room%2522%252C%2522current_user%2522%252C%2522linkmic%2522%252C%2522setting%253Alive_disable_show_avatar%253Alive_guest_battle_list_rule%253Alive_guest_send_gift_rule%2522%255D&gravity=bottom&type=popup&load_taro=0&rate_height=480"), "")), TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        f1 = UltraSettingsManager.LIZ().LIZ(c0q60342.LIZIZ(), c0q60342.LIZ(), c0q60342.LIZJ(), c0q60342.LIZLLL(), kPropertyArr[341]);
        C0Q60 c0q60343 = new C0Q60("link_mute_fallback_config", new MuteFallbackConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(MuteFallbackConfig.class)), false);
        g1 = UltraSettingsManager.LIZ().LIZ(c0q60343.LIZIZ(), c0q60343.LIZ(), c0q60343.LIZJ(), c0q60343.LIZLLL(), kPropertyArr[342]);
        C0Q60 c0q60344 = new C0Q60("link_interact_emoji_panel_single_row", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        h1 = UltraSettingsManager.LIZ().LIZ(c0q60344.LIZIZ(), c0q60344.LIZ(), c0q60344.LIZJ(), c0q60344.LIZLLL(), kPropertyArr[343]);
        C0Q60 c0q60345 = new C0Q60("multi_anchor_leave_msg_opt_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        i1 = UltraSettingsManager.LIZ().LIZ(c0q60345.LIZIZ(), c0q60345.LIZ(), c0q60345.LIZJ(), c0q60345.LIZLLL(), kPropertyArr[344]);
        C0Q60 c0q60346 = new C0Q60("multi_anchor_cache_list_opt_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        j1 = UltraSettingsManager.LIZ().LIZ(c0q60346.LIZIZ(), c0q60346.LIZ(), c0q60346.LIZJ(), c0q60346.LIZLLL(), kPropertyArr[345]);
        C0Q60 c0q60347 = new C0Q60("audience_interact_match_api_max_request_count", 3600L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        k1 = UltraSettingsManager.LIZ().LIZ(c0q60347.LIZIZ(), c0q60347.LIZ(), c0q60347.LIZJ(), c0q60347.LIZLLL(), kPropertyArr[346]);
        C0Q60 c0q60348 = new C0Q60("video_friend_open_pair_duration", 900000L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        l1 = UltraSettingsManager.LIZ().LIZ(c0q60348.LIZIZ(), c0q60348.LIZ(), c0q60348.LIZJ(), c0q60348.LIZLLL(), kPropertyArr[347]);
        C0Q60 c0q60349 = new C0Q60("live_quick_thank_choose_panel_url", OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z5), "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_douyin%2Fpages%2Flinkmic%2Fquickinteract%2Ftemplate.js%3FinitialProps%3D%5B%22linkmic%22%2C%22setting%3Alive_guest_teamfight_list_rule%22%5D&gravity=bottom&type=popup"), "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_huoshan%2Fpages%2Flinkmic%2Fquickinteract%2Ftemplate.js%3FinitialProps%3D%5B%22linkmic%22%2C%22setting%3Alive_guest_teamfight_list_rule%22%5D&gravity=bottom&type=popup"), TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        m1 = UltraSettingsManager.LIZ().LIZ(c0q60349.LIZIZ(), c0q60349.LIZ(), c0q60349.LIZJ(), c0q60349.LIZLLL(), kPropertyArr[348]);
        C0Q60 c0q60350 = new C0Q60("enable_live_interact", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        n1 = UltraSettingsManager.LIZ().LIZ(c0q60350.LIZIZ(), c0q60350.LIZ(), c0q60350.LIZJ(), c0q60350.LIZLLL(), kPropertyArr[349]);
        C0Q60 c0q60351 = new C0Q60("live_audience_open_panel", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        o1 = UltraSettingsManager.LIZ().LIZ(c0q60351.LIZIZ(), c0q60351.LIZ(), c0q60351.LIZJ(), c0q60351.LIZLLL(), kPropertyArr[350]);
        C0Q60 c0q60352 = new C0Q60("linkmic_list_and_get_settings_using_wrds", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        p1 = UltraSettingsManager.LIZ().LIZ(c0q60352.LIZIZ(), c0q60352.LIZ(), c0q60352.LIZJ(), c0q60352.LIZLLL(), kPropertyArr[351]);
        C0Q60 c0q60353 = new C0Q60("live_interact_behavior_click_gap_time", 1000, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        q1 = UltraSettingsManager.LIZ().LIZ(c0q60353.LIZIZ(), c0q60353.LIZ(), c0q60353.LIZJ(), c0q60353.LIZLLL(), kPropertyArr[352]);
        C0Q60 c0q60354 = new C0Q60("live_reset_dynamic_from_audience", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), true);
        r1 = UltraSettingsManager.LIZ().LIZ(c0q60354.LIZIZ(), c0q60354.LIZ(), c0q60354.LIZJ(), c0q60354.LIZLLL(), kPropertyArr[353]);
        C0Q60 c0q60355 = new C0Q60("vs_room_enable_talkroom", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        s1 = UltraSettingsManager.LIZ().LIZ(c0q60355.LIZIZ(), c0q60355.LIZ(), c0q60355.LIZJ(), c0q60355.LIZLLL(), kPropertyArr[354]);
        C0Q60 c0q60356 = new C0Q60("live_linkmic_disable_bigevent", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        t1 = UltraSettingsManager.LIZ().LIZ(c0q60356.LIZIZ(), c0q60356.LIZ(), c0q60356.LIZJ(), c0q60356.LIZLLL(), kPropertyArr[355]);
        C0Q60 c0q60357 = new C0Q60("live_talk_room_toolbar_icon_optimize", new C0C67(), TypesJVMKt.getJavaType(Reflection.typeOf(C0C67.class)), false);
        u1 = UltraSettingsManager.LIZ().LIZ(c0q60357.LIZIZ(), c0q60357.LIZ(), c0q60357.LIZJ(), c0q60357.LIZLLL(), kPropertyArr[356]);
        C0Q60 c0q60358 = new C0Q60("live_linker_beauty_dialog_enable_audio_apply", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        v1 = UltraSettingsManager.LIZ().LIZ(c0q60358.LIZIZ(), c0q60358.LIZ(), c0q60358.LIZJ(), c0q60358.LIZLLL(), kPropertyArr[357]);
        C0Q60 c0q60359 = new C0Q60("live_gift_fresco_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        w1 = UltraSettingsManager.LIZ().LIZ(c0q60359.LIZIZ(), c0q60359.LIZ(), c0q60359.LIZJ(), c0q60359.LIZLLL(), kPropertyArr[358]);
        C0Q60 c0q60360 = new C0Q60("live_audio_live_webp", OtherwiseKt.otherwise(ThenKt.then(bool2, "https://p3-webcast.huoshanimg.com/img/webcast/audio_bg_default_normal_avatar.webp~tplv-obj.image"), OtherwiseKt.otherwise(ThenKt.then(bool2, "https://p3-webcast.bdxiguaimg.com/img/webcast/audio_bg_default_normal_avatar.webp~tplv-obj.image"), OtherwiseKt.otherwise(ThenKt.then(bool2, "https://p3-webcast.toutiaoimg.com/img/webcast/audio_bg_default_normal_avatar.webp~tplv-obj.image"), OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z5 || LiveFlavorUtils.isDylite), "https://p3-webcast.douyinpic.com/img/webcast/audio_bg_default_normal_avatar.webp~tplv-obj.image"), "https://p3-webcast.douyinpic.com/img/webcast/audio_bg_default_normal_avatar.webp~tplv-obj.image")))), TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        x1 = UltraSettingsManager.LIZ().LIZ(c0q60360.LIZIZ(), c0q60360.LIZ(), c0q60360.LIZJ(), c0q60360.LIZLLL(), kPropertyArr[359]);
        C0Q60 c0q60361 = new C0Q60("playmode_lynx_trans_fitst", C303440BoB.LIZ(), TypesJVMKt.getJavaType(Reflection.typeOf(PlayModeLynxPanelConfig.class)), false);
        y1 = UltraSettingsManager.LIZ().LIZ(c0q60361.LIZIZ(), c0q60361.LIZ(), c0q60361.LIZJ(), c0q60361.LIZLLL(), kPropertyArr[360]);
        C0Q60 c0q60362 = new C0Q60("live_paid_link_optimize_guest_experiment_open", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        z1 = UltraSettingsManager.LIZ().LIZ(c0q60362.LIZIZ(), c0q60362.LIZ(), c0q60362.LIZJ(), c0q60362.LIZLLL(), kPropertyArr[361]);
        C0Q60 c0q60363 = new C0Q60("live_use_new_toolbar_icon", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        A1 = UltraSettingsManager.LIZ().LIZ(c0q60363.LIZIZ(), c0q60363.LIZ(), c0q60363.LIZJ(), c0q60363.LIZLLL(), kPropertyArr[362]);
        C0Q60 c0q60364 = new C0Q60("live_adventure_lynx_setting", AdventureLynxPanelConfig.Companion.defaultConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(AdventureLynxPanelConfig.class)), false);
        B1 = UltraSettingsManager.LIZ().LIZ(c0q60364.LIZIZ(), c0q60364.LIZ(), c0q60364.LIZJ(), c0q60364.LIZLLL(), kPropertyArr[363]);
        C0Q60 c0q60365 = new C0Q60("live_guest_link_setting_config", C0BP8.LIZ(), TypesJVMKt.getJavaType(Reflection.typeOf(C0BUZ.class)), false);
        C1 = UltraSettingsManager.LIZ().LIZ(c0q60365.LIZIZ(), c0q60365.LIZ(), c0q60365.LIZJ(), c0q60365.LIZLLL(), kPropertyArr[364]);
        C0Q60 c0q60366 = new C0Q60("live_guest_link_reapply_double_check", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        D1 = UltraSettingsManager.LIZ().LIZ(c0q60366.LIZIZ(), c0q60366.LIZ(), c0q60366.LIZJ(), c0q60366.LIZLLL(), kPropertyArr[365]);
        C0Q60 c0q60367 = new C0Q60("live_interaction_competition_graphic_resource_url_list", new C309760ByN(), TypesJVMKt.getJavaType(Reflection.typeOf(C309760ByN.class)), false);
        E1 = UltraSettingsManager.LIZ().LIZ(c0q60367.LIZIZ(), c0q60367.LIZ(), c0q60367.LIZJ(), c0q60367.LIZLLL(), kPropertyArr[366]);
        C0Q60 c0q60368 = new C0Q60("live_link_room_fight_force_server_mix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        F1 = UltraSettingsManager.LIZ().LIZ(c0q60368.LIZIZ(), c0q60368.LIZ(), c0q60368.LIZJ(), c0q60368.LIZLLL(), kPropertyArr[367]);
        C0Q60 c0q60369 = new C0Q60("live_interact_preview_show_seatLabels", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        G1 = UltraSettingsManager.LIZ().LIZ(c0q60369.LIZIZ(), c0q60369.LIZ(), c0q60369.LIZJ(), c0q60369.LIZLLL(), kPropertyArr[368]);
        ArrayList arrayList = new ArrayList();
        arrayList.add(8);
        arrayList.add(12);
        arrayList.add(5);
        arrayList.add(16);
        arrayList.add(9);
        C0Q60 c0q60370 = new C0Q60("live_interact_gift_emoji_settings", new InteractGiftEmojiConfig(arrayList, 200L), TypesJVMKt.getJavaType(Reflection.typeOf(InteractGiftEmojiConfig.class)), false);
        H1 = UltraSettingsManager.LIZ().LIZ(c0q60370.LIZIZ(), c0q60370.LIZ(), c0q60370.LIZJ(), c0q60370.LIZLLL(), kPropertyArr[369]);
        C0Q60 c0q60371 = new C0Q60("live_interact_api_list_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        I1 = UltraSettingsManager.LIZ().LIZ(c0q60371.LIZIZ(), c0q60371.LIZ(), c0q60371.LIZJ(), c0q60371.LIZLLL(), kPropertyArr[370]);
        C0Q60 c0q60372 = new C0Q60("live_enable_interact_activity_entry", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        J1 = UltraSettingsManager.LIZ().LIZ(c0q60372.LIZIZ(), c0q60372.LIZ(), c0q60372.LIZJ(), c0q60372.LIZLLL(), kPropertyArr[371]);
        C0Q60 c0q60373 = new C0Q60("live_base_popup_manager_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        K1 = UltraSettingsManager.LIZ().LIZ(c0q60373.LIZIZ(), c0q60373.LIZ(), c0q60373.LIZJ(), c0q60373.LIZLLL(), kPropertyArr[372]);
        C0Q60 c0q60374 = new C0Q60("live_interact_anchor_label_dispatch", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        L1 = UltraSettingsManager.LIZ().LIZ(c0q60374.LIZIZ(), c0q60374.LIZ(), c0q60374.LIZJ(), c0q60374.LIZLLL(), kPropertyArr[373]);
        C0Q60 c0q60375 = new C0Q60("live_ktv_comp_opt_switch", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        M1 = UltraSettingsManager.LIZ().LIZ(c0q60375.LIZIZ(), c0q60375.LIZ(), c0q60375.LIZJ(), c0q60375.LIZLLL(), kPropertyArr[374]);
        C0Q60 c0q60376 = new C0Q60("live_audio_subtitle_sei_check", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        N1 = UltraSettingsManager.LIZ().LIZ(c0q60376.LIZIZ(), c0q60376.LIZ(), c0q60376.LIZJ(), c0q60376.LIZLLL(), kPropertyArr[375]);
        C0Q60 c0q60377 = new C0Q60("live_lynx_payforlink_apply_payinfo_request", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        O1 = UltraSettingsManager.LIZ().LIZ(c0q60377.LIZIZ(), c0q60377.LIZ(), c0q60377.LIZJ(), c0q60377.LIZLLL(), kPropertyArr[376]);
        C0Q60 c0q60378 = new C0Q60("live_link_float_layout_empty_style", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        P1 = UltraSettingsManager.LIZ().LIZ(c0q60378.LIZIZ(), c0q60378.LIZ(), c0q60378.LIZJ(), c0q60378.LIZLLL(), kPropertyArr[377]);
        C0Q60 c0q60379 = new C0Q60("linkmic_video_equal_enlarge_full", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        Q1 = UltraSettingsManager.LIZ().LIZ(c0q60379.LIZIZ(), c0q60379.LIZ(), c0q60379.LIZJ(), c0q60379.LIZLLL(), kPropertyArr[378]);
        C0Q60 c0q60380 = new C0Q60("live_flymic_random_probability_delivery_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        R1 = UltraSettingsManager.LIZ().LIZ(c0q60380.LIZIZ(), c0q60380.LIZ(), c0q60380.LIZJ(), c0q60380.LIZLLL(), kPropertyArr[379]);
        C0Q60 c0q60381 = new C0Q60("chat_room_enable_change_position", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        S1 = UltraSettingsManager.LIZ().LIZ(c0q60381.LIZIZ(), c0q60381.LIZ(), c0q60381.LIZJ(), c0q60381.LIZLLL(), kPropertyArr[380]);
        C0Q60 c0q60382 = new C0Q60("enable_anchor_show_toolbar_name", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        T1 = UltraSettingsManager.LIZ().LIZ(c0q60382.LIZIZ(), c0q60382.LIZ(), c0q60382.LIZJ(), c0q60382.LIZLLL(), kPropertyArr[381]);
        C0Q60 c0q60383 = new C0Q60("live_ktv_seat_anim_update", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        U1 = UltraSettingsManager.LIZ().LIZ(c0q60383.LIZIZ(), c0q60383.LIZ(), c0q60383.LIZJ(), c0q60383.LIZLLL(), kPropertyArr[382]);
        C0Q60 c0q60384 = new C0Q60("live_ktv_mv_player_scaletype_toggle", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        V1 = UltraSettingsManager.LIZ().LIZ(c0q60384.LIZIZ(), c0q60384.LIZ(), c0q60384.LIZJ(), c0q60384.LIZLLL(), kPropertyArr[383]);
        C0Q60 c0q60385 = new C0Q60("live_video_talk_use_static_background", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        W1 = UltraSettingsManager.LIZ().LIZ(c0q60385.LIZIZ(), c0q60385.LIZ(), c0q60385.LIZJ(), c0q60385.LIZLLL(), kPropertyArr[384]);
        C0Q60 c0q60386 = new C0Q60("live_core_single_view_mode_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        X1 = UltraSettingsManager.LIZ().LIZ(c0q60386.LIZIZ(), c0q60386.LIZ(), c0q60386.LIZJ(), c0q60386.LIZLLL(), kPropertyArr[385]);
        C0Q60 c0q60387 = new C0Q60("voice_room_live_core_single_view_mode_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        Y1 = UltraSettingsManager.LIZ().LIZ(c0q60387.LIZIZ(), c0q60387.LIZ(), c0q60387.LIZJ(), c0q60387.LIZLLL(), kPropertyArr[386]);
        C0Q60 c0q60388 = new C0Q60("live_core_set_listener_opt_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        Z1 = UltraSettingsManager.LIZ().LIZ(c0q60388.LIZIZ(), c0q60388.LIZ(), c0q60388.LIZJ(), c0q60388.LIZLLL(), kPropertyArr[387]);
        C0Q60 c0q60389 = new C0Q60("live_core_single_view_mode_for_anchor_stream_switch_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        a2 = UltraSettingsManager.LIZ().LIZ(c0q60389.LIZIZ(), c0q60389.LIZ(), c0q60389.LIZJ(), c0q60389.LIZLLL(), kPropertyArr[388]);
        C0Q60 c0q60390 = new C0Q60("live_core_single_view_mode_test_color_switch", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        b2 = UltraSettingsManager.LIZ().LIZ(c0q60390.LIZIZ(), c0q60390.LIZ(), c0q60390.LIZJ(), c0q60390.LIZLLL(), kPropertyArr[389]);
        C0Q60 c0q60391 = new C0Q60("live_core_surface_view_force_match_parent", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        c2 = UltraSettingsManager.LIZ().LIZ(c0q60391.LIZIZ(), c0q60391.LIZ(), c0q60391.LIZJ(), c0q60391.LIZLLL(), kPropertyArr[390]);
        C0Q60 c0q60392 = new C0Q60("live_core_planar_render_mode_switch", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        d2 = UltraSettingsManager.LIZ().LIZ(c0q60392.LIZIZ(), c0q60392.LIZ(), c0q60392.LIZJ(), c0q60392.LIZLLL(), kPropertyArr[391]);
        C0Q60 c0q60393 = new C0Q60("live_chat_channel_link_debug_view_switch", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        e2 = UltraSettingsManager.LIZ().LIZ(c0q60393.LIZIZ(), c0q60393.LIZ(), c0q60393.LIZJ(), c0q60393.LIZLLL(), kPropertyArr[392]);
        C0Q60 c0q60394 = new C0Q60("live_room_battle_enable_rtc_mcu", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        f2 = UltraSettingsManager.LIZ().LIZ(c0q60394.LIZIZ(), c0q60394.LIZ(), c0q60394.LIZJ(), c0q60394.LIZLLL(), kPropertyArr[393]);
        C0Q60 c0q60395 = new C0Q60("live_linkmic_multi_audio_mcu_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        g2 = UltraSettingsManager.LIZ().LIZ(c0q60395.LIZIZ(), c0q60395.LIZ(), c0q60395.LIZJ(), c0q60395.LIZLLL(), kPropertyArr[394]);
        C0Q60 c0q60396 = new C0Q60("live_mcu_test_fall_back", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        h2 = UltraSettingsManager.LIZ().LIZ(c0q60396.LIZIZ(), c0q60396.LIZ(), c0q60396.LIZJ(), c0q60396.LIZLLL(), kPropertyArr[395]);
        C0Q60 c0q60397 = new C0Q60("live_mcu_play_failed_retry_times", 2, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        i2 = UltraSettingsManager.LIZ().LIZ(c0q60397.LIZIZ(), c0q60397.LIZ(), c0q60397.LIZJ(), c0q60397.LIZLLL(), kPropertyArr[396]);
        C0Q60 c0q60398 = new C0Q60("live_mcu_fallback_protect_time", 3, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        j2 = UltraSettingsManager.LIZ().LIZ(c0q60398.LIZIZ(), c0q60398.LIZ(), c0q60398.LIZJ(), c0q60398.LIZLLL(), kPropertyArr[397]);
        C0Q60 c0q60399 = new C0Q60("live_multi_pub_stream_succeed_codes", CollectionsKt__CollectionsKt.mutableListOf("0", ProfileManager.VERSION, "2"), TypesJVMKt.getJavaType(Reflection.mutableCollectionType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class))))), false);
        k2 = UltraSettingsManager.LIZ().LIZ(c0q60399.LIZIZ(), c0q60399.LIZ(), c0q60399.LIZJ(), c0q60399.LIZLLL(), kPropertyArr[398]);
        C0Q60 c0q60400 = new C0Q60("live_multi_pub_stream_fall_back_protect", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        l2 = UltraSettingsManager.LIZ().LIZ(c0q60400.LIZIZ(), c0q60400.LIZ(), c0q60400.LIZJ(), c0q60400.LIZLLL(), kPropertyArr[399]);
        C0Q60 c0q60401 = new C0Q60("live_multi_audio_pub_stream_succeed_codes", CollectionsKt__CollectionsKt.mutableListOf(0, 1300), TypesJVMKt.getJavaType(Reflection.mutableCollectionType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(cls2))))), false);
        m2 = UltraSettingsManager.LIZ().LIZ(c0q60401.LIZIZ(), c0q60401.LIZ(), c0q60401.LIZJ(), c0q60401.LIZLLL(), kPropertyArr[400]);
        C0Q60 c0q60402 = new C0Q60("live_multi_audio_pub_stream_fall_back_protect", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        n2 = UltraSettingsManager.LIZ().LIZ(c0q60402.LIZIZ(), c0q60402.LIZ(), c0q60402.LIZJ(), c0q60402.LIZLLL(), kPropertyArr[401]);
        C0Q60 c0q60403 = new C0Q60("live_quick_interact_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        o2 = UltraSettingsManager.LIZ().LIZ(c0q60403.LIZIZ(), c0q60403.LIZ(), c0q60403.LIZJ(), c0q60403.LIZLLL(), kPropertyArr[402]);
        C0Q60 c0q60404 = new C0Q60("enable_anchor_perf_remind", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        p2 = UltraSettingsManager.LIZ().LIZ(c0q60404.LIZIZ(), c0q60404.LIZ(), c0q60404.LIZJ(), c0q60404.LIZLLL(), kPropertyArr[403]);
        C0Q60 c0q60405 = new C0Q60("live_video_comment_send_style_new", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        q2 = UltraSettingsManager.LIZ().LIZ(c0q60405.LIZIZ(), c0q60405.LIZ(), c0q60405.LIZJ(), c0q60405.LIZLLL(), kPropertyArr[404]);
        C0Q60 c0q60406 = new C0Q60("live_link_json_operation_trans_to_io", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        r2 = UltraSettingsManager.LIZ().LIZ(c0q60406.LIZIZ(), c0q60406.LIZ(), c0q60406.LIZJ(), c0q60406.LIZLLL(), kPropertyArr[405]);
        C0Q60 c0q60407 = new C0Q60("linkmic_activity_position_leave_page", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        s2 = UltraSettingsManager.LIZ().LIZ(c0q60407.LIZIZ(), c0q60407.LIZ(), c0q60407.LIZJ(), c0q60407.LIZLLL(), kPropertyArr[406]);
        C0Q60 c0q60408 = new C0Q60("live_voice_chat_room_support_ktv_room", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        t2 = UltraSettingsManager.LIZ().LIZ(c0q60408.LIZIZ(), c0q60408.LIZ(), c0q60408.LIZJ(), c0q60408.LIZLLL(), kPropertyArr[407]);
        C0Q60 c0q60409 = new C0Q60("live_safe_create_live_core_client", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        u2 = UltraSettingsManager.LIZ().LIZ(c0q60409.LIZIZ(), c0q60409.LIZ(), c0q60409.LIZJ(), c0q60409.LIZLLL(), kPropertyArr[408]);
        C0Q60 c0q60410 = new C0Q60("live_acquaintance_live_core_status_report", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        v2 = UltraSettingsManager.LIZ().LIZ(c0q60410.LIZIZ(), c0q60410.LIZ(), c0q60410.LIZJ(), c0q60410.LIZLLL(), kPropertyArr[409]);
        C0Q60 c0q60411 = new C0Q60("live_enable_interact_guest_setting", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        w2 = UltraSettingsManager.LIZ().LIZ(c0q60411.LIZIZ(), c0q60411.LIZ(), c0q60411.LIZJ(), c0q60411.LIZLLL(), kPropertyArr[410]);
        C0Q60 c0q60412 = new C0Q60("live_block_code_opt", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        x2 = UltraSettingsManager.LIZ().LIZ(c0q60412.LIZIZ(), c0q60412.LIZ(), c0q60412.LIZJ(), c0q60412.LIZLLL(), kPropertyArr[411]);
        C0Q60 c0q60413 = new C0Q60("live_multi_ktv_avatar_enabled_anchor", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        y2 = UltraSettingsManager.LIZ().LIZ(c0q60413.LIZIZ(), c0q60413.LIZ(), c0q60413.LIZJ(), c0q60413.LIZLLL(), kPropertyArr[412]);
        C0Q60 c0q60414 = new C0Q60("live_multi_ktv_avatar_enabled_audience", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        z2 = UltraSettingsManager.LIZ().LIZ(c0q60414.LIZIZ(), c0q60414.LIZ(), c0q60414.LIZJ(), c0q60414.LIZLLL(), kPropertyArr[413]);
        C0Q60 c0q60415 = new C0Q60("live_video_talk_avatar_enabled_anchor", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        A2 = UltraSettingsManager.LIZ().LIZ(c0q60415.LIZIZ(), c0q60415.LIZ(), c0q60415.LIZJ(), c0q60415.LIZLLL(), kPropertyArr[414]);
        C0Q60 c0q60416 = new C0Q60("live_video_talk_anchor_c_position_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        B2 = UltraSettingsManager.LIZ().LIZ(c0q60416.LIZIZ(), c0q60416.LIZ(), c0q60416.LIZJ(), c0q60416.LIZLLL(), kPropertyArr[415]);
        C0Q60 c0q60417 = new C0Q60("live_link_multi_enlarge_relist_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        C2 = UltraSettingsManager.LIZ().LIZ(c0q60417.LIZIZ(), c0q60417.LIZ(), c0q60417.LIZJ(), c0q60417.LIZLLL(), kPropertyArr[416]);
        C0Q60 c0q60418 = new C0Q60("live_hamlet_avatar_lip_sync_model_url", "https://p1-webcast.douyinpic.com/obj/live-android/lip_sync_v1.0_size0.model", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        D2 = UltraSettingsManager.LIZ().LIZ(c0q60418.LIZIZ(), c0q60418.LIZ(), c0q60418.LIZJ(), c0q60418.LIZLLL(), kPropertyArr[417]);
        C0Q60 c0q60419 = new C0Q60("live_hamlet_avatar_stream_config", new HamletLiveMediaMockConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(HamletLiveMediaMockConfig.class)), false);
        E2 = UltraSettingsManager.LIZ().LIZ(c0q60419.LIZIZ(), c0q60419.LIZ(), c0q60419.LIZJ(), c0q60419.LIZLLL(), kPropertyArr[418]);
        C0Q60 c0q60420 = new C0Q60("live_radio_widget_check_show_player", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        F2 = UltraSettingsManager.LIZ().LIZ(c0q60420.LIZIZ(), c0q60420.LIZ(), c0q60420.LIZJ(), c0q60420.LIZLLL(), kPropertyArr[419]);
        C0Q60 c0q60421 = new C0Q60("live_hamlet_avatar_fix_link_mic_position", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        G2 = UltraSettingsManager.LIZ().LIZ(c0q60421.LIZIZ(), c0q60421.LIZ(), c0q60421.LIZJ(), c0q60421.LIZLLL(), kPropertyArr[420]);
        C0Q60 c0q60422 = new C0Q60("live_hamlet_avatar_business_config", new C0PN9(), TypesJVMKt.getJavaType(Reflection.typeOf(C0PN9.class)), false);
        H2 = UltraSettingsManager.LIZ().LIZ(c0q60422.LIZIZ(), c0q60422.LIZ(), c0q60422.LIZJ(), c0q60422.LIZLLL(), kPropertyArr[421]);
        C0Q60 c0q60423 = new C0Q60("live_hamlet_avatar_monitor_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        I2 = UltraSettingsManager.LIZ().LIZ(c0q60423.LIZIZ(), c0q60423.LIZ(), c0q60423.LIZJ(), c0q60423.LIZLLL(), kPropertyArr[422]);
        C0Q60 c0q60424 = new C0Q60("live_hamlet_external_render_config", new C647840PMl(), TypesJVMKt.getJavaType(Reflection.typeOf(C647840PMl.class)), false);
        J2 = UltraSettingsManager.LIZ().LIZ(c0q60424.LIZIZ(), c0q60424.LIZ(), c0q60424.LIZJ(), c0q60424.LIZLLL(), kPropertyArr[423]);
        C0Q60 c0q60425 = new C0Q60("live_hamlet_avatar_guide_webp_url", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_hamlet_avatar_guide_v4.webp", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        K2 = UltraSettingsManager.LIZ().LIZ(c0q60425.LIZIZ(), c0q60425.LIZ(), c0q60425.LIZJ(), c0q60425.LIZLLL(), kPropertyArr[424]);
        C0Q60 c0q60426 = new C0Q60("live_lip_sync_custom_download_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        L2 = UltraSettingsManager.LIZ().LIZ(c0q60426.LIZIZ(), c0q60426.LIZ(), c0q60426.LIZJ(), c0q60426.LIZLLL(), kPropertyArr[425]);
        C0Q60 c0q60427 = new C0Q60("live_link_multi_enlarge_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        M2 = UltraSettingsManager.LIZ().LIZ(c0q60427.LIZIZ(), c0q60427.LIZ(), c0q60427.LIZJ(), c0q60427.LIZLLL(), kPropertyArr[426]);
        C0Q60 c0q60428 = new C0Q60("live_link_multi_enlarge_float_window_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        N2 = UltraSettingsManager.LIZ().LIZ(c0q60428.LIZIZ(), c0q60428.LIZ(), c0q60428.LIZJ(), c0q60428.LIZLLL(), kPropertyArr[427]);
        C0Q60 c0q60429 = new C0Q60("live_audio_subtitle_ui_widget_double_check", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        O2 = UltraSettingsManager.LIZ().LIZ(c0q60429.LIZIZ(), c0q60429.LIZ(), c0q60429.LIZJ(), c0q60429.LIZLLL(), kPropertyArr[428]);
        C0Q60 c0q60430 = new C0Q60("live_audio_chat_stage_enlarge_guest_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        P2 = UltraSettingsManager.LIZ().LIZ(c0q60430.LIZIZ(), c0q60430.LIZ(), c0q60430.LIZJ(), c0q60430.LIZLLL(), kPropertyArr[429]);
        C0Q60 c0q60431 = new C0Q60("live_audio_chat_stage_enter_room_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        Q2 = UltraSettingsManager.LIZ().LIZ(c0q60431.LIZIZ(), c0q60431.LIZ(), c0q60431.LIZJ(), c0q60431.LIZLLL(), kPropertyArr[430]);
        C0Q60 c0q60432 = new C0Q60("live_guest_battle_anchor_effect_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        R2 = UltraSettingsManager.LIZ().LIZ(c0q60432.LIZIZ(), c0q60432.LIZ(), c0q60432.LIZJ(), c0q60432.LIZLLL(), kPropertyArr[431]);
        C0Q60 c0q60433 = new C0Q60("live_enable_user_receive_friend_online_guide", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        S2 = UltraSettingsManager.LIZ().LIZ(c0q60433.LIZIZ(), c0q60433.LIZ(), c0q60433.LIZJ(), c0q60433.LIZLLL(), kPropertyArr[432]);
        C0Q60 c0q60434 = new C0Q60("live_enable_user_invite_path_adjust", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        T2 = UltraSettingsManager.LIZ().LIZ(c0q60434.LIZIZ(), c0q60434.LIZ(), c0q60434.LIZJ(), c0q60434.LIZLLL(), kPropertyArr[433]);
        C0Q60 c0q60435 = new C0Q60("live_link_list_use_content", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        U2 = UltraSettingsManager.LIZ().LIZ(c0q60435.LIZIZ(), c0q60435.LIZ(), c0q60435.LIZJ(), c0q60435.LIZLLL(), kPropertyArr[434]);
        C0Q60 c0q60436 = new C0Q60("live_interact_rtc_mix_pic_sei_ver_block_list", new ArrayList(), TypesJVMKt.getJavaType(Reflection.mutableCollectionType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class))))), false);
        ReadOnlyProperty readOnlyPropertyLIZ = UltraSettingsManager.LIZ().LIZ(c0q60436.LIZIZ(), c0q60436.LIZ(), c0q60436.LIZJ(), c0q60436.LIZLLL(), kPropertyArr[435]);
        V2 = readOnlyPropertyLIZ;
        W2 = (List) readOnlyPropertyLIZ.getValue(null, kPropertyArr[435]);
        C0Q60 c0q60437 = new C0Q60("live_position_name_leak_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        X2 = UltraSettingsManager.LIZ().LIZ(c0q60437.LIZIZ(), c0q60437.LIZ(), c0q60437.LIZJ(), c0q60437.LIZLLL(), kPropertyArr[436]);
        C0Q60 c0q60438 = new C0Q60("live_anonymous_paid_link_mic", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        Y2 = UltraSettingsManager.LIZ().LIZ(c0q60438.LIZIZ(), c0q60438.LIZ(), c0q60438.LIZJ(), c0q60438.LIZLLL(), kPropertyArr[437]);
        C0Q60 c0q60439 = new C0Q60("live_interaction_audience_waiting_list_show", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        Z2 = UltraSettingsManager.LIZ().LIZ(c0q60439.LIZIZ(), c0q60439.LIZ(), c0q60439.LIZJ(), c0q60439.LIZLLL(), kPropertyArr[438]);
        C0Q60 c0q60440 = new C0Q60("live_video_talk_screen_adapt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        a3 = UltraSettingsManager.LIZ().LIZ(c0q60440.LIZIZ(), c0q60440.LIZ(), c0q60440.LIZJ(), c0q60440.LIZLLL(), kPropertyArr[439]);
        C0Q60 c0q60441 = new C0Q60("live_enable_linkmic_apply_float_window", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        b3 = UltraSettingsManager.LIZ().LIZ(c0q60441.LIZIZ(), c0q60441.LIZ(), c0q60441.LIZJ(), c0q60441.LIZLLL(), kPropertyArr[440]);
        C0Q60 c0q60442 = new C0Q60("live_interact_enable_linkmic_small_win", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        c3 = UltraSettingsManager.LIZ().LIZ(c0q60442.LIZIZ(), c0q60442.LIZ(), c0q60442.LIZJ(), c0q60442.LIZLLL(), kPropertyArr[441]);
        C0Q60 c0q60443 = new C0Q60("live_linkmic_online_float_window_hide_when_background", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        d3 = UltraSettingsManager.LIZ().LIZ(c0q60443.LIZIZ(), c0q60443.LIZ(), c0q60443.LIZJ(), c0q60443.LIZLLL(), kPropertyArr[442]);
        C0Q60 c0q60444 = new C0Q60("live_interact_small_win_close_button_abTest", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        e3 = UltraSettingsManager.LIZ().LIZ(c0q60444.LIZIZ(), c0q60444.LIZ(), c0q60444.LIZJ(), c0q60444.LIZLLL(), kPropertyArr[443]);
        C0Q60 c0q60445 = new C0Q60("live_first_discount_view_anim_interval_time", 60L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        f3 = UltraSettingsManager.LIZ().LIZ(c0q60445.LIZIZ(), c0q60445.LIZ(), c0q60445.LIZJ(), c0q60445.LIZLLL(), kPropertyArr[444]);
        C0Q60 c0q60446 = new C0Q60("enable_scene_live_float_window_play", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        g3 = UltraSettingsManager.LIZ().LIZ(c0q60446.LIZIZ(), c0q60446.LIZ(), c0q60446.LIZJ(), c0q60446.LIZLLL(), kPropertyArr[445]);
        C0Q60 c0q60447 = new C0Q60("live_guest_battle_hide_heartbroken", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        h3 = UltraSettingsManager.LIZ().LIZ(c0q60447.LIZIZ(), c0q60447.LIZ(), c0q60447.LIZJ(), c0q60447.LIZLLL(), kPropertyArr[446]);
        C0Q60 c0q60448 = new C0Q60("live_icon_panel_refact", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        i3 = UltraSettingsManager.LIZ().LIZ(c0q60448.LIZIZ(), c0q60448.LIZ(), c0q60448.LIZJ(), c0q60448.LIZLLL(), kPropertyArr[447]);
        C0Q60 c0q60449 = new C0Q60("live_enable_video_chat_room_cast_native_app", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        j3 = UltraSettingsManager.LIZ().LIZ(c0q60449.LIZIZ(), c0q60449.LIZ(), c0q60449.LIZJ(), c0q60449.LIZLLL(), kPropertyArr[448]);
        C0Q60 c0q60450 = new C0Q60("live_adventure_call_delay", 1000L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        k3 = UltraSettingsManager.LIZ().LIZ(c0q60450.LIZIZ(), c0q60450.LIZ(), c0q60450.LIZJ(), c0q60450.LIZLLL(), kPropertyArr[449]);
        C0Q60 c0q60451 = new C0Q60("live_cross_link_base_feat", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        l3 = UltraSettingsManager.LIZ().LIZ(c0q60451.LIZIZ(), c0q60451.LIZ(), c0q60451.LIZJ(), c0q60451.LIZLLL(), kPropertyArr[450]);
        C0Q60 c0q60452 = new C0Q60("live_interact_amaz_gift_ban", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        m3 = UltraSettingsManager.LIZ().LIZ(c0q60452.LIZIZ(), c0q60452.LIZ(), c0q60452.LIZJ(), c0q60452.LIZLLL(), kPropertyArr[451]);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        arrayList2.add(12);
        arrayList2.add(5);
        arrayList2.add(16);
        arrayList2.add(9);
        C0Q60 c0q60453 = new C0Q60("live_interact_gift_score_limits", new InteractGiftScoreLimitConfig(arrayList2), TypesJVMKt.getJavaType(Reflection.typeOf(InteractGiftScoreLimitConfig.class)), false);
        n3 = UltraSettingsManager.LIZ().LIZ(c0q60453.LIZIZ(), c0q60453.LIZ(), c0q60453.LIZJ(), c0q60453.LIZLLL(), kPropertyArr[452]);
        C0Q60 c0q60454 = new C0Q60("live_flymic_interact_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        o3 = UltraSettingsManager.LIZ().LIZ(c0q60454.LIZIZ(), c0q60454.LIZ(), c0q60454.LIZJ(), c0q60454.LIZLLL(), kPropertyArr[453]);
        C0Q60 c0q60455 = new C0Q60("live_pk_simple_atmosphere_animation_urls_v2", new PKSimpleAtmosphereAnimationUrl(), TypesJVMKt.getJavaType(Reflection.typeOf(PKSimpleAtmosphereAnimationUrl.class)), false);
        p3 = UltraSettingsManager.LIZ().LIZ(c0q60455.LIZIZ(), c0q60455.LIZ(), c0q60455.LIZJ(), c0q60455.LIZLLL(), kPropertyArr[454]);
        C0Q60 c0q60456 = new C0Q60("live_themed_competition", new C307160BuB(), TypesJVMKt.getJavaType(Reflection.typeOf(C307160BuB.class)), false);
        q3 = UltraSettingsManager.LIZ().LIZ(c0q60456.LIZIZ(), c0q60456.LIZ(), c0q60456.LIZJ(), c0q60456.LIZLLL(), kPropertyArr[455]);
        C0Q60 c0q60457 = new C0Q60("live_blur_bg_opt", new LiveBlurBgConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(LiveBlurBgConfig.class)), false);
        r3 = UltraSettingsManager.LIZ().LIZ(c0q60457.LIZIZ(), c0q60457.LIZ(), c0q60457.LIZJ(), c0q60457.LIZLLL(), kPropertyArr[456]);
        C0Q60 c0q60458 = new C0Q60("live_room_call_link_guide_url", OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(z5), "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/icon_call_link_douyin_v3.webp"), OtherwiseKt.otherwise(ThenKt.then(bool2, "https://lf3-webcastcdn-tos.huoshanstatic.com/obj/live-android/icon_call_link_hs_v3.webp"), "")), TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        s3 = UltraSettingsManager.LIZ().LIZ(c0q60458.LIZIZ(), c0q60458.LIZ(), c0q60458.LIZJ(), c0q60458.LIZLLL(), kPropertyArr[457]);
        C0Q60 c0q60459 = new C0Q60("radio_dark_mask_opt", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        t3 = UltraSettingsManager.LIZ().LIZ(c0q60459.LIZIZ(), c0q60459.LIZ(), c0q60459.LIZJ(), c0q60459.LIZLLL(), kPropertyArr[458]);
        C0Q60 c0q60460 = new C0Q60("live_radio_anchor_info_visibility_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        u3 = UltraSettingsManager.LIZ().LIZ(c0q60460.LIZIZ(), c0q60460.LIZ(), c0q60460.LIZJ(), c0q60460.LIZLLL(), kPropertyArr[459]);
        C0Q60 c0q60461 = new C0Q60("live_voice_room_link_mic_scene_list", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"5", GeckoXAdapter.DEFAULT_BUCKET_ID, "16"}), TypesJVMKt.getJavaType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class)))), false);
        v3 = UltraSettingsManager.LIZ().LIZ(c0q60461.LIZIZ(), c0q60461.LIZ(), c0q60461.LIZJ(), c0q60461.LIZLLL(), kPropertyArr[460]);
        C0Q60 c0q60462 = new C0Q60("live_linkmic_online_float_window_dismiss_add_reset_linker_state_params", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        w3 = UltraSettingsManager.LIZ().LIZ(c0q60462.LIZIZ(), c0q60462.LIZ(), c0q60462.LIZJ(), c0q60462.LIZLLL(), kPropertyArr[461]);
        C0Q60 c0q60463 = new C0Q60("live_team_fight_open_panel_lynx", new TeamFightLynxConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(TeamFightLynxConfig.class)), false);
        x3 = UltraSettingsManager.LIZ().LIZ(c0q60463.LIZIZ(), c0q60463.LIZ(), c0q60463.LIZJ(), c0q60463.LIZLLL(), kPropertyArr[462]);
        C0Q60 c0q60464 = new C0Q60("live_team_fight_manager_panel_lynx", new TeamFightLynxConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(TeamFightLynxConfig.class)), false);
        y3 = UltraSettingsManager.LIZ().LIZ(c0q60464.LIZIZ(), c0q60464.LIZ(), c0q60464.LIZJ(), c0q60464.LIZLLL(), kPropertyArr[463]);
        C0Q60 c0q60465 = new C0Q60("live_multi_order_sing_launch_panel_url", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fsocial_ktv_lynx_douyin%2Fpages%2Fmulti_order_song_launch%2Ftemplate.js&gravity=bottom&type=popup", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        z3 = UltraSettingsManager.LIZ().LIZ(c0q60465.LIZIZ(), c0q60465.LIZ(), c0q60465.LIZJ(), c0q60465.LIZLLL(), kPropertyArr[464]);
        C0Q60 c0q60466 = new C0Q60("live_multi_order_sing_order_panel_schema", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fsocial_ktv_lynx_douyin%2Fpages%2Finteractive%2Ftemplate.js&gravity=bottom&type=popup", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        A3 = UltraSettingsManager.LIZ().LIZ(c0q60466.LIZIZ(), c0q60466.LIZ(), c0q60466.LIZJ(), c0q60466.LIZLLL(), kPropertyArr[465]);
        C0Q60 c0q60467 = new C0Q60("multi_link_audio_permission_task_delay", 1000L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        B3 = UltraSettingsManager.LIZ().LIZ(c0q60467.LIZIZ(), c0q60467.LIZ(), c0q60467.LIZJ(), c0q60467.LIZLLL(), kPropertyArr[466]);
        C0Q60 c0q60468 = new C0Q60("live_video_room_self_guide_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        C3 = UltraSettingsManager.LIZ().LIZ(c0q60468.LIZIZ(), c0q60468.LIZ(), c0q60468.LIZJ(), c0q60468.LIZLLL(), kPropertyArr[467]);
        C0Q60 c0q60469 = new C0Q60("live_interact_self_guide_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        D3 = UltraSettingsManager.LIZ().LIZ(c0q60469.LIZIZ(), c0q60469.LIZ(), c0q60469.LIZJ(), c0q60469.LIZLLL(), kPropertyArr[468]);
        C0Q60 c0q60470 = new C0Q60("video_talk_margin_top", 140, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        E3 = UltraSettingsManager.LIZ().LIZ(c0q60470.LIZIZ(), c0q60470.LIZ(), c0q60470.LIZJ(), c0q60470.LIZLLL(), kPropertyArr[469]);
        C0Q60 c0q60471 = new C0Q60("live_playmode_switch_to_voice_chat_room_forbid_select_theme", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        F3 = UltraSettingsManager.LIZ().LIZ(c0q60471.LIZIZ(), c0q60471.LIZ(), c0q60471.LIZJ(), c0q60471.LIZLLL(), kPropertyArr[470]);
        C0Q60 c0q60472 = new C0Q60("live_voice_chat_room_switch_scene_select_theme_balck_list", new Integer[]{24, 51}, TypesJVMKt.getJavaType(Reflection.typeOf(Integer[].class, companion.invariant(Reflection.typeOf(cls2)))), false);
        G3 = UltraSettingsManager.LIZ().LIZ(c0q60472.LIZIZ(), c0q60472.LIZ(), c0q60472.LIZJ(), c0q60472.LIZLLL(), kPropertyArr[471]);
        C0Q60 c0q60473 = new C0Q60("live_ktv_support_theme_replace", new C669180Q6n(0, 0), TypesJVMKt.getJavaType(Reflection.typeOf(C669180Q6n.class)), false);
        H3 = UltraSettingsManager.LIZ().LIZ(c0q60473.LIZIZ(), c0q60473.LIZ(), c0q60473.LIZJ(), c0q60473.LIZLLL(), kPropertyArr[472]);
        C0Q60 c0q60474 = new C0Q60("live_paid_link_mic_count_down_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        I3 = UltraSettingsManager.LIZ().LIZ(c0q60474.LIZIZ(), c0q60474.LIZ(), c0q60474.LIZJ(), c0q60474.LIZLLL(), kPropertyArr[473]);
        C0Q60 c0q60475 = new C0Q60("live_double_interact_show_switch_scene_button", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        J3 = UltraSettingsManager.LIZ().LIZ(c0q60475.LIZIZ(), c0q60475.LIZ(), c0q60475.LIZJ(), c0q60475.LIZLLL(), kPropertyArr[474]);
        C0Q60 c0q60476 = new C0Q60("live_linkmic_dynamic_island_layout_config", new LiveLinkmicDynamicIslandLayoutConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(LiveLinkmicDynamicIslandLayoutConfig.class)), false);
        K3 = UltraSettingsManager.LIZ().LIZ(c0q60476.LIZIZ(), c0q60476.LIZ(), c0q60476.LIZJ(), c0q60476.LIZLLL(), kPropertyArr[475]);
        C0Q60 c0q60477 = new C0Q60("digg_tap_map_interval", 700L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        L3 = UltraSettingsManager.LIZ().LIZ(c0q60477.LIZIZ(), c0q60477.LIZ(), c0q60477.LIZJ(), c0q60477.LIZLLL(), kPropertyArr[476]);
        C0Q60 c0q60478 = new C0Q60("link_multi_seat_widget_random_emoji_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        M3 = UltraSettingsManager.LIZ().LIZ(c0q60478.LIZIZ(), c0q60478.LIZ(), c0q60478.LIZJ(), c0q60478.LIZLLL(), kPropertyArr[477]);
        C0Q60 c0q60479 = new C0Q60("live_ktv_video_miss_fix", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        N3 = UltraSettingsManager.LIZ().LIZ(c0q60479.LIZIZ(), c0q60479.LIZ(), c0q60479.LIZJ(), c0q60479.LIZLLL(), kPropertyArr[478]);
        C0Q60 c0q60480 = new C0Q60("live_xplay_pause_or_resume_game_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        O3 = UltraSettingsManager.LIZ().LIZ(c0q60480.LIZIZ(), c0q60480.LIZ(), c0q60480.LIZJ(), c0q60480.LIZLLL(), kPropertyArr[479]);
        C0Q60 c0q60481 = new C0Q60("live_enable_black_frame_when_preview_with_rtc_public", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        P3 = UltraSettingsManager.LIZ().LIZ(c0q60481.LIZIZ(), c0q60481.LIZ(), c0q60481.LIZJ(), c0q60481.LIZLLL(), kPropertyArr[480]);
        C0Q60 c0q60482 = new C0Q60("live_multi_revenue_gift_monitor_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        Q3 = UltraSettingsManager.LIZ().LIZ(c0q60482.LIZIZ(), c0q60482.LIZ(), c0q60482.LIZJ(), c0q60482.LIZLLL(), kPropertyArr[481]);
        C0Q60 c0q60483 = new C0Q60("live_voice_chat_enter_background_mute_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        R3 = UltraSettingsManager.LIZ().LIZ(c0q60483.LIZIZ(), c0q60483.LIZ(), c0q60483.LIZJ(), c0q60483.LIZLLL(), kPropertyArr[482]);
        C0Q60 c0q60484 = new C0Q60("live_room_battle_video_remote_mute_fallback", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        S3 = UltraSettingsManager.LIZ().LIZ(c0q60484.LIZIZ(), c0q60484.LIZ(), c0q60484.LIZJ(), c0q60484.LIZLLL(), kPropertyArr[483]);
        C0Q60 c0q60485 = new C0Q60("live_room_battle_voice_wave_mix_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        T3 = UltraSettingsManager.LIZ().LIZ(c0q60485.LIZIZ(), c0q60485.LIZ(), c0q60485.LIZJ(), c0q60485.LIZLLL(), kPropertyArr[484]);
        C0Q60 c0q60486 = new C0Q60("live_voice_chat_enter_info_clear_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        U3 = UltraSettingsManager.LIZ().LIZ(c0q60486.LIZIZ(), c0q60486.LIZ(), c0q60486.LIZJ(), c0q60486.LIZLLL(), kPropertyArr[485]);
        C0Q60 c0q60487 = new C0Q60("live_saas_intercept_order_song", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        V3 = UltraSettingsManager.LIZ().LIZ(c0q60487.LIZIZ(), c0q60487.LIZ(), c0q60487.LIZJ(), c0q60487.LIZLLL(), kPropertyArr[486]);
        C0Q60 c0q60488 = new C0Q60("live_saas_admin_linkmic_play_item_config", new LiveSaasAdminLinkmicPlayItemConfig(false, ""), TypesJVMKt.getJavaType(Reflection.typeOf(LiveSaasAdminLinkmicPlayItemConfig.class)), false);
        W3 = UltraSettingsManager.LIZ().LIZ(c0q60488.LIZIZ(), c0q60488.LIZ(), c0q60488.LIZJ(), c0q60488.LIZLLL(), kPropertyArr[487]);
        C0Q60 c0q60489 = new C0Q60("live_saas_room_fight_public_stream_switch_to_single_view", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        X3 = UltraSettingsManager.LIZ().LIZ(c0q60489.LIZIZ(), c0q60489.LIZ(), c0q60489.LIZJ(), c0q60489.LIZLLL(), kPropertyArr[488]);
        C0Q60 c0q60490 = new C0Q60("live_linkmic_leave_page_v2_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        Y3 = UltraSettingsManager.LIZ().LIZ(c0q60490.LIZIZ(), c0q60490.LIZ(), c0q60490.LIZJ(), c0q60490.LIZLLL(), kPropertyArr[489]);
        C0Q60 c0q60491 = new C0Q60("live_linkmic_leave_page_v2_config", new LinkedHashMap(), TypesJVMKt.getJavaType(Reflection.mutableCollectionType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class))))), false);
        Z3 = UltraSettingsManager.LIZ().LIZ(c0q60491.LIZIZ(), c0q60491.LIZ(), c0q60491.LIZJ(), c0q60491.LIZLLL(), kPropertyArr[490]);
        C0Q60 c0q60492 = new C0Q60("multi_link_feed_view_player_flutter_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        a4 = UltraSettingsManager.LIZ().LIZ(c0q60492.LIZIZ(), c0q60492.LIZ(), c0q60492.LIZJ(), c0q60492.LIZLLL(), kPropertyArr[491]);
        C0Q60 c0q60493 = new C0Q60("interact_fragment_permission_guarantor_check_content", new String[]{"HalfChatDialogFragment", "half_chat_dialog_fragment", "CropFragment", "GuestLinkMainPageDialogForAudience"}, TypesJVMKt.getJavaType(Reflection.typeOf(String[].class, companion.invariant(Reflection.typeOf(String.class)))), false);
        b4 = UltraSettingsManager.LIZ().LIZ(c0q60493.LIZIZ(), c0q60493.LIZ(), c0q60493.LIZJ(), c0q60493.LIZLLL(), kPropertyArr[492]);
        C0Q60 c0q60494 = new C0Q60("interact_permission_guarantor_check_content", new String[]{"MainActivity", "DeepLinkHandlerActivity", "VideoRecordNewActivity", "TransDeepLinkHandlerActivity"}, TypesJVMKt.getJavaType(Reflection.typeOf(String[].class, companion.invariant(Reflection.typeOf(String.class)))), false);
        c4 = UltraSettingsManager.LIZ().LIZ(c0q60494.LIZIZ(), c0q60494.LIZ(), c0q60494.LIZJ(), c0q60494.LIZLLL(), kPropertyArr[493]);
        C0Q60 c0q60495 = new C0Q60("interact_permission_guarantor_check_content_common", new String[]{"VideoRecordNewActivity"}, TypesJVMKt.getJavaType(Reflection.typeOf(String[].class, companion.invariant(Reflection.typeOf(String.class)))), false);
        d4 = UltraSettingsManager.LIZ().LIZ(c0q60495.LIZIZ(), c0q60495.LIZ(), c0q60495.LIZJ(), c0q60495.LIZLLL(), kPropertyArr[494]);
        C0Q60 c0q60496 = new C0Q60("interact_activity_permission_guarantor_live_container", new String[]{"DetailActivity"}, TypesJVMKt.getJavaType(Reflection.typeOf(String[].class, companion.invariant(Reflection.typeOf(String.class)))), false);
        e4 = UltraSettingsManager.LIZ().LIZ(c0q60496.LIZIZ(), c0q60496.LIZ(), c0q60496.LIZJ(), c0q60496.LIZLLL(), kPropertyArr[495]);
        C0Q60 c0q60497 = new C0Q60("multi_link_feed_view_offset_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        f4 = UltraSettingsManager.LIZ().LIZ(c0q60497.LIZIZ(), c0q60497.LIZ(), c0q60497.LIZJ(), c0q60497.LIZLLL(), kPropertyArr[496]);
        C0Q60 c0q60498 = new C0Q60("live_multi_link_playmode_widget_load_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        g4 = UltraSettingsManager.LIZ().LIZ(c0q60498.LIZIZ(), c0q60498.LIZ(), c0q60498.LIZJ(), c0q60498.LIZLLL(), kPropertyArr[497]);
        C0Q60 c0q60499 = new C0Q60("live_multi_link_dynamic_service_load_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        h4 = UltraSettingsManager.LIZ().LIZ(c0q60499.LIZIZ(), c0q60499.LIZ(), c0q60499.LIZJ(), c0q60499.LIZLLL(), kPropertyArr[498]);
        C0Q60 c0q60500 = new C0Q60("live_link_room_fight_support_wrds", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        i4 = UltraSettingsManager.LIZ().LIZ(c0q60500.LIZIZ(), c0q60500.LIZ(), c0q60500.LIZJ(), c0q60500.LIZLLL(), kPropertyArr[499]);
        C0Q60 c0q60501 = new C0Q60("live_talk_room_support_room_data_sync_for_api", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        j4 = UltraSettingsManager.LIZ().LIZ(c0q60501.LIZIZ(), c0q60501.LIZ(), c0q60501.LIZJ(), c0q60501.LIZLLL(), kPropertyArr[500]);
        C0Q60 c0q60502 = new C0Q60("live_talk_room_support_room_data_sync_for_msg", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        k4 = UltraSettingsManager.LIZ().LIZ(c0q60502.LIZIZ(), c0q60502.LIZ(), c0q60502.LIZJ(), c0q60502.LIZLLL(), kPropertyArr[501]);
        C0Q60 c0q60503 = new C0Q60("live_talk_room_support_room_data_sync_timeout_ms", 1000L, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)), false);
        l4 = UltraSettingsManager.LIZ().LIZ(c0q60503.LIZIZ(), c0q60503.LIZ(), c0q60503.LIZJ(), c0q60503.LIZLLL(), kPropertyArr[502]);
        C0Q60 c0q60504 = new C0Q60("live_pc_landscape_linkmic_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        m4 = UltraSettingsManager.LIZ().LIZ(c0q60504.LIZIZ(), c0q60504.LIZ(), c0q60504.LIZJ(), c0q60504.LIZLLL(), kPropertyArr[503]);
        C0Q60 c0q60505 = new C0Q60("live_check_linker_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        n4 = UltraSettingsManager.LIZ().LIZ(c0q60505.LIZIZ(), c0q60505.LIZ(), c0q60505.LIZJ(), c0q60505.LIZLLL(), kPropertyArr[504]);
        C0Q60 c0q60506 = new C0Q60("live_check_linker_interval", 20, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        o4 = UltraSettingsManager.LIZ().LIZ(c0q60506.LIZIZ(), c0q60506.LIZ(), c0q60506.LIZJ(), c0q60506.LIZLLL(), kPropertyArr[505]);
        C0Q60 c0q60507 = new C0Q60("live_check_linker_list_opt_enable", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        p4 = UltraSettingsManager.LIZ().LIZ(c0q60507.LIZIZ(), c0q60507.LIZ(), c0q60507.LIZJ(), c0q60507.LIZLLL(), kPropertyArr[506]);
        C0Q60 c0q60508 = new C0Q60("link_monitor_event_black_list", new ArrayList(), TypesJVMKt.getJavaType(Reflection.mutableCollectionType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class))))), false);
        q4 = UltraSettingsManager.LIZ().LIZ(c0q60508.LIZIZ(), c0q60508.LIZ(), c0q60508.LIZJ(), c0q60508.LIZLLL(), kPropertyArr[507]);
        C0Q60 c0q60509 = new C0Q60("interact_sei_uid_disabled", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        r4 = UltraSettingsManager.LIZ().LIZ(c0q60509.LIZIZ(), c0q60509.LIZ(), c0q60509.LIZJ(), c0q60509.LIZLLL(), kPropertyArr[508]);
        C0Q60 c0q60510 = new C0Q60("live_chatroom_sei_fields_simplify_uid", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        s4 = UltraSettingsManager.LIZ().LIZ(c0q60510.LIZIZ(), c0q60510.LIZ(), c0q60510.LIZJ(), c0q60510.LIZLLL(), kPropertyArr[509]);
        C0Q60 c0q60511 = new C0Q60("live_interact_multi_speaking_type_sei", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        t4 = UltraSettingsManager.LIZ().LIZ(c0q60511.LIZIZ(), c0q60511.LIZ(), c0q60511.LIZJ(), c0q60511.LIZLLL(), kPropertyArr[510]);
        C0Q60 c0q60512 = new C0Q60("live_multi_linker_backup_stream_disable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        u4 = UltraSettingsManager.LIZ().LIZ(c0q60512.LIZIZ(), c0q60512.LIZ(), c0q60512.LIZJ(), c0q60512.LIZLLL(), kPropertyArr[511]);
        C0Q60 c0q60513 = new C0Q60("video_talk_pos_sei_enable", bool2, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        v4 = UltraSettingsManager.LIZ().LIZ(c0q60513.LIZIZ(), c0q60513.LIZ(), c0q60513.LIZJ(), c0q60513.LIZLLL(), kPropertyArr[512]);
        C0Q60 c0q60514 = new C0Q60("live_chat_channel_audio_playback_default_volume", 25, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        w4 = UltraSettingsManager.LIZ().LIZ(c0q60514.LIZIZ(), c0q60514.LIZ(), c0q60514.LIZJ(), c0q60514.LIZLLL(), kPropertyArr[513]);
        C0Q60 c0q60515 = new C0Q60("live_pk_end_enable_stream_mixer_anchor_self", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        x4 = UltraSettingsManager.LIZ().LIZ(c0q60515.LIZIZ(), c0q60515.LIZ(), c0q60515.LIZJ(), c0q60515.LIZLLL(), kPropertyArr[514]);
        C0Q60 c0q60516 = new C0Q60("live_multi_link_update_online_list_background_status_ignore_from", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        y4 = UltraSettingsManager.LIZ().LIZ(c0q60516.LIZIZ(), c0q60516.LIZ(), c0q60516.LIZJ(), c0q60516.LIZLLL(), kPropertyArr[515]);
        C0Q60 c0q60517 = new C0Q60("live_pk_audience_paid_link_anonymous_avatar_fix", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        z4 = UltraSettingsManager.LIZ().LIZ(c0q60517.LIZIZ(), c0q60517.LIZ(), c0q60517.LIZJ(), c0q60517.LIZLLL(), kPropertyArr[516]);
        C0Q60 c0q60518 = new C0Q60("live_preview_enter_room_smooth_value", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        A4 = UltraSettingsManager.LIZ().LIZ(c0q60518.LIZIZ(), c0q60518.LIZ(), c0q60518.LIZJ(), c0q60518.LIZLLL(), kPropertyArr[517]);
        C0Q60 c0q60519 = new C0Q60("live_ktv_room_singer_lyrics_frequent", 55, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        B4 = UltraSettingsManager.LIZ().LIZ(c0q60519.LIZIZ(), c0q60519.LIZ(), c0q60519.LIZJ(), c0q60519.LIZLLL(), kPropertyArr[518]);
        C0Q60 c0q60520 = new C0Q60("live_vice_singer_show_second_line_lyric_fall_back", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        C4 = UltraSettingsManager.LIZ().LIZ(c0q60520.LIZIZ(), c0q60520.LIZ(), c0q60520.LIZJ(), c0q60520.LIZLLL(), kPropertyArr[519]);
        C0Q60 c0q60521 = new C0Q60("live_digit_avatar_mute_video_stream_proc_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        D4 = UltraSettingsManager.LIZ().LIZ(c0q60521.LIZIZ(), c0q60521.LIZ(), c0q60521.LIZJ(), c0q60521.LIZLLL(), kPropertyArr[520]);
        C0Q60 c0q60522 = new C0Q60("live_hamlet_avatar_stream_config_v2", new HamletLiveMediaMockConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(HamletLiveMediaMockConfig.class)), false);
        E4 = UltraSettingsManager.LIZ().LIZ(c0q60522.LIZIZ(), c0q60522.LIZ(), c0q60522.LIZJ(), c0q60522.LIZLLL(), kPropertyArr[521]);
        C0Q60 c0q60523 = new C0Q60("live_multi_link_interactive_song_widget_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        F4 = UltraSettingsManager.LIZ().LIZ(c0q60523.LIZIZ(), c0q60523.LIZ(), c0q60523.LIZJ(), c0q60523.LIZLLL(), kPropertyArr[522]);
    }

    public static final AssetIdMap LIZIZ() {
        return (AssetIdMap) LLJLLIL.getValue(null, LIZ[153]);
    }

    public static final LiveFastMatchOptV2Config LJ() {
        return (LiveFastMatchOptV2Config) LLJJJJ.getValue(null, LIZ[144]);
    }

    public static final LinkPaymentConfig LJIILIIL() {
        return (LinkPaymentConfig) LLIIJLIL.getValue(null, LIZ[113]);
    }

    public static final C0AZA LJIILJJIL() {
        return (C0AZA) LLLF.getValue(null, LIZ[158]);
    }

    public static final AdventureLynxPanelConfig LJIILL() {
        return (AdventureLynxPanelConfig) B1.getValue(null, LIZ[363]);
    }

    public static final String LJIJJ() {
        return (String) x1.getValue(null, LIZ[359]);
    }

    public static final C0BUZ LJJIL() {
        return (C0BUZ) C1.getValue(null, LIZ[364]);
    }

    public static final String LJJIZ() {
        return (String) LLFII.getValue(null, LIZ[102]);
    }

    public static final C0PN9 LJJJ() {
        return (C0PN9) H2.getValue(null, LIZ[421]);
    }

    public static final C647840PMl LJJJI() {
        return (C647840PMl) J2.getValue(null, LIZ[423]);
    }

    public static final HamletLiveMediaMockConfig LJJJIL() {
        return (HamletLiveMediaMockConfig) E2.getValue(null, LIZ[418]);
    }

    public static final HamletLiveMediaMockConfig LJJJJ() {
        return (HamletLiveMediaMockConfig) E4.getValue(null, LIZ[521]);
    }

    public static final PlayModeStartPanelUrl LJJJJL() {
        return (PlayModeStartPanelUrl) LJJLJ.getValue(null, LIZ[67]);
    }

    public static final C669180Q6n LJJJZ() {
        return (C669180Q6n) H3.getValue(null, LIZ[472]);
    }

    public static final KtvAudioVolumeAnimConfig LJJLIIIJ() {
        return (KtvAudioVolumeAnimConfig) LLLZZ.getValue(null, LIZ[217]);
    }

    public static final LiveLinkmicDynamicConfig LJJLIIIJJIZ() {
        return (LiveLinkmicDynamicConfig) f1997J.getValue(null, LIZ[267]);
    }

    public static final LinkIntegrationGuideSimpleResConfig LJJLIIJ() {
        return (LinkIntegrationGuideSimpleResConfig) LJJJJJ.getValue(null, LIZ[44]);
    }

    public static final LiveLinkOptConfig LJJLJ() {
        return (LiveLinkOptConfig) LLIIIZ.getValue(null, LIZ[111]);
    }

    public static final InteractiveSongMvCheckConfig LJLIIIL() {
        return (InteractiveSongMvCheckConfig) LLLLLLLLLL.getValue(null, LIZ[197]);
    }

    public static final C666240Pxz LJLJJI() {
        return (C666240Pxz) LLJJJIL.getValue(null, LIZ[143]);
    }

    public static final SelfDisciplineLynxConfig LJLJL() {
        return (SelfDisciplineLynxConfig) F0.getValue(null, LIZ[315]);
    }

    public static final C0C67 LJLL() {
        return (C0C67) u1.getValue(null, LIZ[356]);
    }

    public static final C309760ByN LJLLILLLL() {
        return (C309760ByN) E1.getValue(null, LIZ[366]);
    }

    public static final XplayH5TestConfig LLFF() {
        return (XplayH5TestConfig) r0.getValue(null, LIZ[301]);
    }

    public static final AVMonitorLogConfig LLFZ() {
        return (AVMonitorLogConfig) LLJJI.getValue(null, LIZ[137]);
    }

    public static final MultiLinkLayoutConfigLoadStrategy LLII() {
        return (MultiLinkLayoutConfigLoadStrategy) LLLIILIL.getValue(null, LIZ[168]);
    }

    public static final C285560B1b LLIILII() {
        return (C285560B1b) LJLJI.getValue(null, LIZ[79]);
    }

    public static final boolean LIZ() {
        return ((Boolean) LJJLJLI.getValue(null, LIZ[68])).booleanValue();
    }

    public static final boolean LIZJ() {
        return ((Boolean) LLJZ.getValue(null, LIZ[155])).booleanValue();
    }

    public static final int LIZLLL() {
        return ((Number) LJIJJLI.getValue(null, LIZ[19])).intValue();
    }

    public static final boolean LJFF() {
        return ((Boolean) LJJLI.getValue(null, LIZ[56])).booleanValue();
    }

    public static final boolean LJI() {
        return ((Boolean) LLLLILI.getValue(null, LIZ[184])).booleanValue();
    }

    public static final boolean LJII() {
        return ((Boolean) LJJJ.getValue(null, LIZ[38])).booleanValue();
    }

    public static final boolean LJIIIIZZ() {
        return ((Boolean) LLJJL.getValue(null, LIZ[147])).booleanValue();
    }

    public static final int LJIIIZ() {
        return ((Number) LJLJJLL.getValue(null, LIZ[82])).intValue();
    }

    public static final int LJIIJ() {
        return ((Number) LJIL.getValue(null, LIZ[20])).intValue();
    }

    public static final boolean LJIIJJI() {
        return ((Boolean) c1.getValue(null, LIZ[338])).booleanValue();
    }

    public static final boolean LJIIL() {
        return ((Boolean) LJJL.getValue(null, LIZ[55])).booleanValue();
    }

    public static final boolean LJIILLIIL() {
        return ((Boolean) LLI.getValue(null, LIZ[104])).booleanValue();
    }

    public static final boolean LJIIZILJ() {
        return ((Boolean) LJLJJL.getValue(null, LIZ[81])).booleanValue();
    }

    public static final int LJIJ() {
        return ((Number) LLILZ.getValue(null, LIZ[125])).intValue();
    }

    public static final boolean LJIJI() {
        return ((Boolean) T1.getValue(null, LIZ[381])).booleanValue();
    }

    public static final boolean LJIJJLI() {
        return ((Boolean) N1.getValue(null, LIZ[375])).booleanValue();
    }

    public static final boolean LJIL() {
        return ((Boolean) LJJJJZI.getValue(null, LIZ[50])).booleanValue();
    }

    public static final int LJJ() {
        return ((Number) w4.getValue(null, LIZ[513])).intValue();
    }

    public static final boolean LJJI() {
        return ((Boolean) LJJJI.getValue(null, LIZ[39])).booleanValue();
    }

    public static final boolean LJJIFFI() {
        return ((Boolean) w.getValue(null, LIZ[254])).booleanValue();
    }

    public static final boolean LJJII() {
        return ((Boolean) LJJLL.getValue(null, LIZ[69])).booleanValue();
    }

    public static final boolean LJJIII() {
        return ((Boolean) LLZ.getValue(null, LIZ[219])).booleanValue();
    }

    public static final boolean LJJIIJ() {
        return ((Boolean) LJJZZIII.getValue(null, LIZ[72])).booleanValue();
    }

    public static final boolean LJJIIJZLJL() {
        return ((Boolean) LJJJJL.getValue(null, LIZ[46])).booleanValue();
    }

    public static final boolean LJJIIZ() {
        return ((Boolean) LJLJLLL.getValue(null, LIZ[85])).booleanValue();
    }

    public static final boolean LJJIIZI() {
        return ((Boolean) LJJLIIIJ.getValue(null, LIZ[58])).booleanValue();
    }

    public static final boolean LJJIJ() {
        return ((Boolean) LLFF.getValue(null, LIZ[100])).booleanValue();
    }

    public static final boolean LJJIJIIJI() {
        return ((Boolean) LJZI.getValue(null, LIZ[95])).booleanValue();
    }

    public static final boolean LJJIJIIJIL() {
        return ((Boolean) LJLIL.getValue(null, LIZ[77])).booleanValue();
    }

    public static final boolean LJJIJIL() {
        return ((Boolean) x.getValue(null, LIZ[255])).booleanValue();
    }

    public static final boolean LJJIJL() {
        return ((Boolean) J1.getValue(null, LIZ[371])).booleanValue();
    }

    public static final boolean LJJIJLIJ() {
        return ((Boolean) w1.getValue(null, LIZ[358])).booleanValue();
    }

    public static final boolean LJJJJI() {
        return ((Boolean) i3.getValue(null, LIZ[447])).booleanValue();
    }

    public static final boolean LJJJJIZL() {
        return ((Boolean) LJLIIL.getValue(null, LIZ[76])).booleanValue();
    }

    public static final boolean LJJJJJ() {
        return ((Boolean) L1.getValue(null, LIZ[373])).booleanValue();
    }

    public static final boolean LJJJJJL() {
        return ((Boolean) I1.getValue(null, LIZ[370])).booleanValue();
    }

    public static final long LJJJJLI() {
        return ((Number) g.getValue(null, LIZ[238])).longValue();
    }

    public static final boolean LJJJJLL() {
        return ((Boolean) LJJJLZIJ.getValue(null, LIZ[53])).booleanValue();
    }

    public static final int LJJJJZ() {
        return ((Number) LLLZLL.getValue(null, LIZ[215])).intValue();
    }

    public static final boolean LJJJJZI() {
        return ((Boolean) LJJIJL.getValue(null, LIZ[34])).booleanValue();
    }

    public static final boolean LJJJLIIL() {
        return ((Boolean) R0.getValue(null, LIZ[327])).booleanValue();
    }

    public static final boolean LJJJLL() {
        return ((Boolean) LLIILII.getValue(null, LIZ[115])).booleanValue();
    }

    public static final int LJJJLZIJ() {
        return ((Number) U.getValue(null, LIZ[278])).intValue();
    }

    public static final long LJJL() {
        return ((Number) n.getValue(null, LIZ[245])).longValue();
    }

    public static final boolean LJJLI() {
        return ((Boolean) LLIL.getValue(null, LIZ[118])).booleanValue();
    }

    public static final long LJJLIIIIJ() {
        return ((Number) L0.getValue(null, LIZ[321])).longValue();
    }

    public static final boolean LJJLIIIJILLIZJL() {
        return ((Boolean) v1.getValue(null, LIZ[357])).booleanValue();
    }

    public static final boolean LJJLIIIJJI() {
        return ((Boolean) t1.getValue(null, LIZ[355])).booleanValue();
    }

    public static final boolean LJJLIIIJL() {
        return ((Boolean) d3.getValue(null, LIZ[442])).booleanValue();
    }

    public static final int LJJLIIIJLJLI() {
        return ((Number) P1.getValue(null, LIZ[377])).intValue();
    }

    public static final boolean LJJLIIIJLLLLLLLZ() {
        return ((Boolean) LLZL.getValue(null, LIZ[222])).booleanValue();
    }

    public static final boolean LJJLIL() {
        return ((Boolean) U2.getValue(null, LIZ[434])).booleanValue();
    }

    public static final boolean LJJLJLI() {
        return ((Boolean) LJLIIIL.getValue(null, LIZ[75])).booleanValue();
    }

    public static final boolean LJJLL() {
        return ((Boolean) p1.getValue(null, LIZ[351])).booleanValue();
    }

    public static final boolean LJJZ() {
        return ((Boolean) O1.getValue(null, LIZ[376])).booleanValue();
    }

    public static final boolean LJJZZI() {
        return ((Boolean) LJJLIIIJILLIZJL.getValue(null, LIZ[59])).booleanValue();
    }

    public static final boolean LJJZZIII() {
        return ((Boolean) h4.getValue(null, LIZ[498])).booleanValue();
    }

    public static final boolean LJL() {
        return ((Boolean) v0.getValue(null, LIZ[305])).booleanValue();
    }

    public static final boolean LJLI() {
        return ((Boolean) LJZL.getValue(null, LIZ[96])).booleanValue();
    }

    public static final boolean LJLIIL() {
        return ((Boolean) LLLLLLZ.getValue(null, LIZ[199])).booleanValue();
    }

    public static final boolean LJLIL() {
        return ((Boolean) z1.getValue(null, LIZ[361])).booleanValue();
    }

    public static final boolean LJLILLLLZI() {
        return ((Boolean) LLJJIJIL.getValue(null, LIZ[141])).booleanValue();
    }

    public static final boolean LJLJI() {
        return ((Boolean) LJJJJLI.getValue(null, LIZ[47])).booleanValue();
    }

    public static final boolean LJLJJL() {
        return ((Boolean) LJJLIL.getValue(null, LIZ[66])).booleanValue();
    }

    public static final boolean LJLJJLL() {
        return ((Boolean) t3.getValue(null, LIZ[458])).booleanValue();
    }

    public static final boolean LJLJLJ() {
        return ((Boolean) LLFFF.getValue(null, LIZ[101])).booleanValue();
    }

    public static final boolean LJLJLLL() {
        return ((Boolean) LLJJIII.getValue(null, LIZ[138])).booleanValue();
    }

    public static final boolean LJLLI() {
        return ((Boolean) LJJI.getValue(null, LIZ[22])).booleanValue();
    }

    public static final boolean LJLLJ() {
        return ((Boolean) LJLLLLLL.getValue(null, LIZ[92])).booleanValue();
    }

    public static final boolean LJLLL() {
        return ((Boolean) A2.getValue(null, LIZ[414])).booleanValue();
    }

    public static final float LJLLLL() {
        return ((Number) LLLLZLL.getValue(null, LIZ[207])).floatValue();
    }

    public static final float LJLLLLLL() {
        return ((Number) LLLLZI.getValue(null, LIZ[205])).floatValue();
    }

    public static final boolean LJLZ() {
        return ((Boolean) LLJ.getValue(null, LIZ[130])).booleanValue();
    }

    public static final float LJZ() {
        return ((Number) LJLLJ.getValue(null, LIZ[89])).floatValue();
    }

    public static final boolean LJZI() {
        return ((Boolean) LLIIIL.getValue(null, LIZ[110])).booleanValue();
    }

    public static final boolean LJZL() {
        return ((Boolean) R3.getValue(null, LIZ[482])).booleanValue();
    }

    public static final boolean LL() {
        return ((Boolean) LLIFFJFJJ.getValue(null, LIZ[105])).booleanValue();
    }

    public static final boolean LLD() {
        return ((Boolean) LLILZIL.getValue(null, LIZ[126])).booleanValue();
    }

    public static final boolean LLF() {
        return ((Boolean) LLJIJIL.getValue(null, LIZ[132])).booleanValue();
    }

    public static final boolean LLFFF() {
        return ((Boolean) LLJJJJLIIL.getValue(null, LIZ[146])).booleanValue();
    }

    public static final boolean LLFII() {
        return ((Boolean) LLL.getValue(null, LIZ[157])).booleanValue();
    }

    public static final boolean LLI() {
        return ((Boolean) LLLIL.getValue(null, LIZ[169])).booleanValue();
    }

    public static final boolean LLIFFJFJJ() {
        return ((Boolean) LJI.getValue(null, LIZ[5])).booleanValue();
    }

    public static final boolean LLIIII() {
        return ((Boolean) f4.getValue(null, LIZ[496])).booleanValue();
    }

    public static final boolean LLIIIILZ() {
        return ((Boolean) LLLJIL.getValue(null, LIZ[175])).booleanValue();
    }

    public static final boolean LLIIIJ() {
        return ((Boolean) LLLLIIL.getValue(null, LIZ[180])).booleanValue();
    }

    public static final boolean LLIIIL() {
        return ((Boolean) LLLLIIIILLL.getValue(null, LIZ[179])).booleanValue();
    }

    public static final boolean LLIIIZ() {
        return ((Boolean) LLLLLLJ.getValue(null, LIZ[194])).booleanValue();
    }

    public static final boolean LLIIJI() {
        return ((Boolean) LLLLJI.getValue(null, LIZ[186])).booleanValue();
    }

    public static final boolean LLIIJLIL() {
        return ((Boolean) LLLLIILLL.getValue(null, LIZ[182])).booleanValue();
    }

    public static final boolean LLIIL() {
        return ((Boolean) LJJLIIIIJ.getValue(null, LIZ[57])).booleanValue();
    }

    public static final int LLIILZL() {
        return ((Number) y.getValue(null, LIZ[256])).intValue();
    }

    public static final boolean LLIIZ() {
        return ((Boolean) LLJILLL.getValue(null, LIZ[135])).booleanValue();
    }

    public static final int LLIL() {
        return ((Number) z.getValue(null, LIZ[257])).intValue();
    }
}
