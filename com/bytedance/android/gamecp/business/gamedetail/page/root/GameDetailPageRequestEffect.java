package com.bytedance.android.gamecp.business.gamedetail.page.root;

import X.C0IQF;
import X.C0QPT;
import X.C0X5B;
import X.C11U6;
import X.C12BW;
import X.C1753206n1;
import X.C1759140vll;
import X.C19546011Sl;
import X.C19601211fj;
import X.C19604811gJ;
import X.C19605011gL;
import X.C19619511ig;
import X.C19620711is;
import X.C19622511jA;
import X.C19626811jr;
import X.C19632511km;
import X.C19632911kq;
import X.C19633011kr;
import X.C19633211kt;
import X.C19633811kz;
import X.C19633911l0;
import X.C19634111l2;
import X.C19634211l3;
import X.C19634611l7;
import X.C19635611lH;
import X.C19636011lL;
import X.C19636311lO;
import X.C19636611lR;
import X.C19674411rX;
import X.C19704311wM;
import X.C2422409Ul;
import X.C646030PFm;
import X.C936210aMS;
import X.InterfaceC19606011gV;
import X.InterfaceC19618211iT;
import X.InterfaceC19635711lI;
import X.InterfaceC19636111lM;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.base.network.exception.ApiServerException;
import com.bytedance.android.gamecp.base.network.exception.CustomApiServerException;
import com.bytedance.android.gamecp.business.datachannelmonitorlink.DataChannelMonitorLinkHandler;
import com.bytedance.android.gamecp.business.gamedetail.base.ComponentCriteria;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPageRequestEffect;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestTriggerFrom;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil;
import com.bytedance.android.gamecp.business.gamedetail.page.root.NetUnavailableException;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.common.track.GPCommonFilterName;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.NetworkUtils;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.whiteboxtest.GamecpWhiteBoxTester;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.download.api.utils.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS158S0400000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameDetailPageRequestEffect extends WidgetEffect implements C12BW {
    public static final /* synthetic */ int u = 0;
    public final /* synthetic */ C0X5B d;
    public final Bundle e;
    public C19633011kr f;
    public final Fragment g;
    public long h;
    public View i;
    public Object j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, String> f5478m;
    public final Lazy n;
    public final Lazy o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public Runnable f5479t;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.d.autoDispose(disposable);
    }

    public final String LJII() {
        return (String) this.n.getValue();
    }

    public final void LJIIJJI() {
        Runnable runnable;
        if (this.s <= 0 && (runnable = this.f5479t) != null) {
            UtilityKotlinExtentionsKt.LJI(0L, false, true, new ALambdaS564S0200000_39(this, runnable, 25));
        }
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZIZ() {
        String str;
        this.p = false;
        if (this.f == null) {
            this.f = C19632511km.LIZIZ(this.e);
        }
        LJI();
        boolean zLJ = NetworkUtils.LJ(C936210aMS.LIZ);
        String strLIZ = NetworkUtils.LIZ(NetworkUtils.LIZIZ(C936210aMS.LIZ, NetworkUtils.LIZ));
        FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
        String strLJII = LJII();
        if (zLJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        FMPMonitorTracker.LIZ(fMPMonitorTracker, strLJII, "net_available", str, false, 24);
        FMPMonitorTracker.LIZ(fMPMonitorTracker, LJII(), "net_type", strLIZ, false, 24);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [X.11kl, X.11lM] */
    public final void LJI() {
        String str;
        GameCPLogger.LIZJ("GameOrder-AudienceGameDetailRequest", "getGameDetailPage1");
        final long jUptimeMillis = SystemClock.uptimeMillis();
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJJIFFI(this.i, "dygame_result_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("location", C1753206n1.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("current_page", "live_detail")))), TuplesKt.to("product_type", "promote_detail_request")));
        final C19633011kr c19633011kr = this.f;
        if (c19633011kr != null) {
            final ?? r3 = new InterfaceC19636111lM<Pair<? extends JSONObject, ? extends C19626811jr>>() { // from class: X.11kl
                @Override // X.InterfaceC19636111lM
                public final void LIZIZ(C19632911kq params, Throwable th) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    GameCPLogger.LIZJ("GameOrder-AudienceGameDetailRequest", "getGameDetailPage1 failure");
                    GameDetailPageRequestEffect gameDetailPageRequestEffect = this.LIZ;
                    if (!gameDetailPageRequestEffect.p && th != null) {
                        C19713611xr.LIZ(th);
                        if (th instanceof ApiServerException) {
                            ToastUtil.LIZIZ(((ApiServerException) th).getPrompt(), 0);
                        }
                        if (th instanceof NetUnavailableException) {
                            ToastUtil.LIZ(R.string.__res_0x7f11957e);
                            FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
                            String strLJII = gameDetailPageRequestEffect.LJII();
                            th.getMessage();
                            FMPMonitorTracker.LIZJ(strLJII, true);
                        }
                        gameDetailPageRequestEffect.c.Yk1(C2422409Ul.LIZ(), new C19634411l5(C19713611xr.LIZ(th), C19713611xr.LIZIZ(th)));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("请求失败，");
                        sb.append(C19713611xr.LIZ(th));
                        C1EWE.LIZIZ(3, "GameOrder-AudienceGameDetailRequest", StringBuilderCache.release(sb));
                        if (th instanceof CustomApiServerException) {
                            String xTtLogId = ((CustomApiServerException) th).getXTtLogId();
                            Intrinsics.checkNotNullExpressionValue(xTtLogId, "getXTtLogId(...)");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("logId: ");
                            sb2.append(xTtLogId);
                            C1EWE.LIZIZ(3, "GameOrder-AudienceGameDetailRequest", StringBuilderCache.release(sb2));
                        }
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:82:0x0198  */
                @Override // X.InterfaceC19636111lM
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJFF(X.C19632911kq r27, kotlin.Pair<? extends org.json.JSONObject, ? extends X.C19626811jr> r28) {
                    /*
                        Method dump skipped, instructions count: 744
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19632411kl.LJFF(X.11kq, java.lang.Object):void");
                }
            };
            if (c19633011kr.LIZLLL != null) {
                UtilityKotlinExtentionsKt.LJI(0L, false, true, new ALambdaS564S0200000_39(c19633011kr, (C19633011kr) r3, (InterfaceC19636111lM<Pair<JSONObject, C19626811jr>>) 29));
            }
            C19619511ig c19619511ig = c19633011kr.LIZ;
            if (c19619511ig != null && (str = c19619511ig.LJJIJ) != null) {
                FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), str, "real_net_begin", "real_net_duration", true);
            }
            GameDetailNetRequestImpl gameDetailNetRequestImpl = c19633011kr.LIZIZ;
            if (gameDetailNetRequestImpl != null) {
                gameDetailNetRequestImpl.LIZ(new InterfaceC19636111lM<Pair<? extends JSONObject, ? extends C19626811jr>>() { // from class: X.11ko
                    @Override // X.InterfaceC19636111lM
                    public final void LIZIZ(C19632911kq params, Throwable th) {
                        String str2;
                        Intrinsics.checkNotNullParameter(params, "params");
                        C19633011kr c19633011kr2 = c19633011kr;
                        c19633011kr2.LJ = true;
                        C19619511ig c19619511ig2 = c19633011kr2.LIZ;
                        if (c19619511ig2 != null && (str2 = c19619511ig2.LJJIJ) != null) {
                            FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), str2, "real_net_begin");
                        }
                        r3.LIZIZ(params, th);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC19636111lM
                    public final void LJFF(C19632911kq params, Pair<? extends JSONObject, ? extends C19626811jr> pair) {
                        JSONObject first;
                        String str2;
                        Pair<? extends JSONObject, ? extends C19626811jr> pair2 = pair;
                        Intrinsics.checkNotNullParameter(params, "params");
                        C19633011kr c19633011kr2 = c19633011kr;
                        c19633011kr2.LJ = true;
                        C19619511ig c19619511ig2 = c19633011kr2.LIZ;
                        if (c19619511ig2 != null && (str2 = c19619511ig2.LJJIJ) != null) {
                            FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), str2, "real_net_begin");
                        }
                        r3.LJFF(params, pair2);
                        boolean z = GameDetailPreRequestUtil.LIZ;
                        C19619511ig c19619511ig3 = c19633011kr.LIZ;
                        if (pair2 != null) {
                            first = pair2.getFirst();
                        } else {
                            first = null;
                        }
                        C19633411kv c19633411kv = c19633011kr.LIZLLL;
                        GameDetailPreRequestTriggerFrom from = GameDetailPreRequestTriggerFrom.SELF;
                        Intrinsics.checkNotNullParameter(from, "from");
                        if (GameDetailPreRequestUtil.LJIIIZ && first != null && c19619511ig3 != null && c19619511ig3.LJJIJL) {
                            ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS158S0400000_39(c19619511ig3, first, from, c19633411kv, 2), 31, null);
                        }
                    }
                });
            }
        }
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() throws NumberFormatException {
        String strLIZ;
        String strLIZ2;
        String str;
        String str2;
        InterfaceC19606011gV interfaceC19606011gV;
        String str3;
        this.p = true;
        C19633011kr c19633011kr = this.f;
        if (c19633011kr != null) {
            GameCPLogger.LIZJ("AudienceGameDetailRequest", "dispose");
            GameDetailNetRequestImpl gameDetailNetRequestImpl = c19633011kr.LIZIZ;
            if (gameDetailNetRequestImpl != null) {
                Disposable disposable = gameDetailNetRequestImpl.LIZJ;
                if (disposable != null) {
                    disposable.dispose();
                }
                gameDetailNetRequestImpl.LIZJ = null;
                gameDetailNetRequestImpl.LIZIZ = C19636611lR.LIZ;
                gameDetailNetRequestImpl.LJFF = null;
                gameDetailNetRequestImpl.LJI = null;
                gameDetailNetRequestImpl.LIZLLL = null;
                gameDetailNetRequestImpl.LJ = null;
            }
            GameDetailNetRequestImpl gameDetailNetRequestImpl2 = c19633011kr.LIZJ;
            if (gameDetailNetRequestImpl2 != null) {
                Disposable disposable2 = gameDetailNetRequestImpl2.LIZJ;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                gameDetailNetRequestImpl2.LIZJ = null;
                gameDetailNetRequestImpl2.LIZIZ = C19636611lR.LIZ;
                gameDetailNetRequestImpl2.LJFF = null;
                gameDetailNetRequestImpl2.LJI = null;
                gameDetailNetRequestImpl2.LIZLLL = null;
                gameDetailNetRequestImpl2.LJ = null;
            }
        }
        C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        C19546011Sl c19546011Sl = c19619511ig.LJJLJ;
        if (c19546011Sl != null && (strLIZ = c19546011Sl.LIZ()) != null && strLIZ.length() != 0) {
            HashMap map = new HashMap();
            C19546011Sl c19546011Sl2 = c19619511ig.LJJLJ;
            String str4 = "";
            if (c19546011Sl2 == null || (strLIZ2 = c19546011Sl2.LIZ()) == null) {
                strLIZ2 = "";
            }
            map.put("game_id", strLIZ2);
            int i = c19619511ig.LJIIJ;
            map.put("is_ads", C11U6.LIZJ(i));
            if (c19619511ig.LJIIJJI.length() > 0) {
                str = c19619511ig.LJIIJJI;
            } else {
                String str5 = c19619511ig.LIZLLL;
                if (str5 == null || str5.length() <= 0) {
                    str = "";
                } else {
                    str = c19619511ig.LIZLLL;
                }
            }
            map.put("host_id", str);
            if (i != 0) {
                if (i != 1) {
                    str2 = "";
                    str4 = str2;
                    map.put("content_id", str4);
                    map.put(Scene.SCENE_SERVICE, String.valueOf(i));
                    map.put("req_id", C11U6.LJ(i));
                    map.put("watch_type", "detail_watch");
                    map.put("duration", String.valueOf((SystemClock.uptimeMillis() - 0) / 1000));
                    interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                    if ((interfaceC19606011gV == null && interfaceC19606011gV.hasToolbarShow()) || ((c19619511ig.LJIIJ == 1 && Intrinsics.areEqual(c19619511ig.LJJJJIZL, "video_anchor")) || (c19619511ig.LJIIJ == 0 && HostProxy.getHostService().getHostBusiness().hasToolbarShow()))) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                    }
                    map.put("if_promote_icon", str3);
                    DataChannelMonitorLinkHandler.LJI("douyin_game_content_consume_watch_monitor", map);
                } else {
                    str2 = c19619511ig.LJIIL;
                }
            } else {
                str2 = c19619511ig.LJ;
            }
            if (str2 != null) {
                str4 = str2;
            }
            map.put("content_id", str4);
            map.put(Scene.SCENE_SERVICE, String.valueOf(i));
            map.put("req_id", C11U6.LJ(i));
            map.put("watch_type", "detail_watch");
            map.put("duration", String.valueOf((SystemClock.uptimeMillis() - 0) / 1000));
            interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV == null) {
                str3 = "0";
                map.put("if_promote_icon", str3);
                DataChannelMonitorLinkHandler.LJI("douyin_game_content_consume_watch_monitor", map);
            } else {
                str3 = "0";
                map.put("if_promote_icon", str3);
                DataChannelMonitorLinkHandler.LJI("douyin_game_content_consume_watch_monitor", map);
            }
        }
        this.d.LIZ();
        this.c.al1(C19634111l2.LIZIZ);
        Lazy<GamecpWhiteBoxTester> lazy = GamecpWhiteBoxTester.LIZIZ;
        C19601211fj.LIZ().getClass();
        C19619511ig.LJJZ = null;
        C19619511ig.LJJZZI = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ee A[PHI: r26
      0x01ee: PHI (r26v2 java.lang.String) = (r26v1 java.lang.String), (r26v5 java.lang.String) binds: [B:117:0x01eb, B:91:0x0183] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPageRequestEffect.LJIIJ():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.11lB] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.11lI] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        View view;
        C19605011gL c19605011gL;
        Map<String, String> map;
        String str;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C0QPT) {
            this.c.Yk1(C2422409Ul.LIZ(), C19634611l7.LIZ);
            if (this.f != null) {
                LJI();
                return;
            }
            return;
        }
        final ?? r5 = 0;
        r5 = 0;
        r5 = 0;
        if (action instanceof C19636011lL) {
            if (this.f == null) {
                return;
            }
            final C19636011lL c19636011lL = (C19636011lL) action;
            GameCPLogger.LIZJ("GameOrder-AudienceGameDetailRequest", "getGameDetailPage2");
            try {
                Result.m1866constructorimpl(this.c.useState(C19633211kt.LIZ(), null, new C19636311lO(null, null)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam9", "gaudgapro6detpag4", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LJIIIIZZ(!c19636011lL.LIZIZ, false);
            final C19633011kr c19633011kr = this.f;
            if (c19633011kr == null) {
                return;
            }
            final ?? r2 = new InterfaceC19636111lM<JSONObject>() { // from class: X.11lB
                @Override // X.InterfaceC19636111lM
                public final void LIZIZ(C19632911kq params, Throwable th2) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    GameCPLogger.LIZJ("GameOrder-AudienceGameDetailRequest", "getGameDetailPage2 failure");
                    final GameDetailPageRequestEffect gameDetailPageRequestEffect = this.LIZ;
                    if (!gameDetailPageRequestEffect.p) {
                        gameDetailPageRequestEffect.f5479t = new Runnable() { // from class: X.11l8
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                gameDetailPageRequestEffect.LJIIIZ(Boolean.FALSE, null);
                                gameDetailPageRequestEffect.LJIIIIZZ(false, true);
                            }
                        };
                        gameDetailPageRequestEffect.LJIIJJI();
                    }
                }

                @Override // X.InterfaceC19636111lM
                public final void LJFF(C19632911kq params, JSONObject jSONObject) {
                    int length;
                    String strOptString;
                    JSONObject jSONObjectOptJSONObject;
                    Unit unit;
                    C19636511lQ c19636511lQ;
                    C19659011p3<DetailPageViewItemProps> c19659011p3;
                    Collection collection;
                    final JSONObject jSONObject2 = jSONObject;
                    Intrinsics.checkNotNullParameter(params, "params");
                    GameCPLogger.LIZJ("GameOrder-AudienceGameDetailRequest", "getGameDetailPage2 success");
                    GameDetailPageRequestEffect gameDetailPageRequestEffect = this.LIZ;
                    if (!gameDetailPageRequestEffect.p) {
                        List<C19658011ot> list = c19636011lL.LIZ;
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            String strLIZ = ((C19658011ot) it.next()).LIZ();
                            if (strLIZ != null) {
                                arrayList.add(strLIZ);
                            }
                        }
                        if (jSONObject2 != null) {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            try {
                                InterfaceC19618411iV interfaceC19618411iV = (InterfaceC19618411iV) gameDetailPageRequestEffect.useState(new C19674411rX("col_component_data_list")).getFirst();
                                if (interfaceC19618411iV != null && (c19636511lQ = (C19636511lQ) interfaceC19618411iV.LIZIZ()) != null && (c19659011p3 = c19636511lQ.LIZ) != null && (collection = c19659011p3.LIZ) != null) {
                                    Iterator it2 = collection.iterator();
                                    while (it2.hasNext()) {
                                        linkedHashSet.add(((DetailPageViewItemProps) it2.next()).getId());
                                    }
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.gam2.pag.roo.gam9", "gcol11lid", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            }
                            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                Object next = it3.next();
                                if (!linkedHashSet.contains(next)) {
                                    linkedHashSet2.add(next);
                                }
                            }
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("children");
                            if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
                                IntRange intRangeUntil = RangesKt___RangesKt.until(0, length);
                                ArrayList arrayList2 = new ArrayList();
                                Iterator<Integer> it4 = intRangeUntil.iterator();
                                while (it4.hasNext()) {
                                    int iNextInt = ((IntIterator) it4).nextInt();
                                    if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(iNextInt)) != null) {
                                        strOptString = jSONObjectOptJSONObject.optString("id");
                                    } else {
                                        strOptString = null;
                                    }
                                    arrayList2.add(Boolean.valueOf(TypeIntrinsics.asMutableCollection(linkedHashSet2).remove(strOptString)));
                                }
                            }
                            if (linkedHashSet2.size() == 0) {
                                GameCPLogger.LIZJ("GameOrder-AudienceGameDetailRequest", "getGameDetailPage2 checkResponse success");
                                final GameDetailPageRequestEffect gameDetailPageRequestEffect2 = this.LIZ;
                                gameDetailPageRequestEffect2.f5479t = new Runnable() { // from class: X.11l9
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        gameDetailPageRequestEffect2.LJIIIZ(Boolean.TRUE, jSONObject2);
                                        gameDetailPageRequestEffect2.LJIIIIZZ(false, false);
                                    }
                                };
                                gameDetailPageRequestEffect2.LJIIJJI();
                                return;
                            }
                        }
                        GameCPLogger.LIZJ("GameOrder-AudienceGameDetailRequest", "getGameDetailPage2 checkResponse failure");
                        final GameDetailPageRequestEffect gameDetailPageRequestEffect3 = this.LIZ;
                        gameDetailPageRequestEffect3.f5479t = new Runnable() { // from class: X.11lA
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                gameDetailPageRequestEffect3.LJIIIZ(Boolean.FALSE, null);
                                gameDetailPageRequestEffect3.LJIIIIZZ(false, true);
                            }
                        };
                        gameDetailPageRequestEffect3.LJIIJJI();
                    }
                }
            };
            C19619511ig c19619511ig = c19633011kr.LIZ;
            if (c19619511ig != null && (str = c19619511ig.LJJIJ) != null) {
                FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), str, "custom_page_real_net_begin", "custom_page_real_net_duration", true);
            }
            GameDetailNetRequestImpl gameDetailNetRequestImpl = c19633011kr.LIZJ;
            if (gameDetailNetRequestImpl == null) {
                return;
            }
            gameDetailNetRequestImpl.LIZ(new InterfaceC19636111lM<JSONObject>() { // from class: X.11kp
                @Override // X.InterfaceC19636111lM
                public final void LIZIZ(C19632911kq params, Throwable th2) {
                    String str2;
                    Intrinsics.checkNotNullParameter(params, "params");
                    C19619511ig c19619511ig2 = c19633011kr.LIZ;
                    if (c19619511ig2 != null && (str2 = c19619511ig2.LJJIJ) != null) {
                        FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), str2, "custom_page_real_net_begin");
                    }
                    r2.LIZIZ(params, th2);
                }

                @Override // X.InterfaceC19636111lM
                public final void LJFF(C19632911kq params, JSONObject jSONObject) {
                    String str2;
                    Intrinsics.checkNotNullParameter(params, "params");
                    C19619511ig c19619511ig2 = c19633011kr.LIZ;
                    if (c19619511ig2 != null && (str2 = c19619511ig2.LJJIJ) != null) {
                        FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), str2, "custom_page_real_net_begin");
                    }
                    r2.LJFF(params, jSONObject);
                }
            });
            return;
        }
        if (action instanceof C19633911l0) {
            if (((C19633911l0) action).LIZ) {
                this.s++;
            } else {
                this.s--;
            }
            LJIIJJI();
            return;
        }
        if (action instanceof C19620711is) {
            if (!this.q) {
                return;
            }
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            C0IQF c0iqfLJII = GamecpTracker.LJII(null, C19704311wM.class);
            if ((c0iqfLJII instanceof C19604811gJ) && (c19605011gL = (C19605011gL) c0iqfLJII) != null && (map = c19605011gL.LIZ) != null) {
                r5 = map.get("fragment_hash_code");
            }
            if (TextUtils.isEmpty(r5) || Intrinsics.areEqual((Object) r5, String.valueOf(this.g.hashCode())) || (view = this.i) == null) {
                return;
            }
            GamecpTracker.LJJ(this.j, view, LJ((C19626811jr) C19622511jA.LIZIZ(this.c, C19634111l2.LIZIZ)));
            return;
        }
        if (!(action instanceof C19633811kz)) {
            return;
        }
        final C19633811kz c19633811kz = (C19633811kz) action;
        GameCPLogger.LIZJ("GameOrder-AudienceGameDetailRequest", "开始网络请求评价节点数据");
        ComponentCriteria componentCriteria = new ComponentCriteria();
        componentCriteria.id = "comment_button_v4";
        componentCriteria.size = 1;
        C19635611lH.LIZ(new C19632911kq((C19619511ig) this.k.getValue(), null, componentCriteria, 2), new InterfaceC19635711lI<JSONObject>() { // from class: X.11lG
            @Override // X.InterfaceC19635711lI
            public final void LIZ(C19632911kq params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC19635711lI<JSONObject> interfaceC19635711lI = r5;
                if (interfaceC19635711lI != null) {
                    interfaceC19635711lI.LIZ(params);
                }
            }

            @Override // X.InterfaceC19635711lI
            public final void LIZJ(C19632911kq params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC19635711lI<JSONObject> interfaceC19635711lI = r5;
                if (interfaceC19635711lI != null) {
                    interfaceC19635711lI.LIZJ(params);
                }
            }

            @Override // X.InterfaceC19636111lM
            public final void LIZIZ(C19632911kq params, Throwable th2) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC19635711lI<JSONObject> interfaceC19635711lI = r5;
                if (interfaceC19635711lI != null) {
                    interfaceC19635711lI.LIZIZ(params, th2);
                }
            }

            @Override // X.InterfaceC19635711lI
            public final void LJ(C19632911kq params, String str2) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC19635711lI<JSONObject> interfaceC19635711lI = r5;
                if (interfaceC19635711lI != null) {
                    interfaceC19635711lI.LJ(params, str2);
                }
            }

            @Override // X.InterfaceC19636111lM
            public final void LJFF(C19632911kq params, Object obj) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC19635711lI<JSONObject> interfaceC19635711lI = r5;
                if (interfaceC19635711lI != null) {
                    interfaceC19635711lI.LJFF(params, obj);
                }
            }

            @Override // X.InterfaceC19635711lI
            public final JSONObject LIZLLL(C19632911kq params, Object obj) {
                JSONObject jSONObjectLIZLLL;
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC19635711lI<JSONObject> interfaceC19635711lI = r5;
                if (interfaceC19635711lI == null || (jSONObjectLIZLLL = interfaceC19635711lI.LIZLLL(params, obj)) == null) {
                    return new JSONObject(JSONObjectProtectorUtils.getString(FastJSONObject.anyToJSONObject(obj), "data")).optJSONObject("structure");
                }
                return jSONObjectLIZLLL;
            }
        }).LIZ(new InterfaceC19636111lM<JSONObject>() { // from class: X.11kn
            @Override // X.InterfaceC19636111lM
            public final void LIZIZ(C19632911kq params, Throwable th2) {
                Intrinsics.checkNotNullParameter(params, "params");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("评价节点网络获取失败, error = ");
                sb.append(Log.getStackTraceString(th2));
                GameCPLogger.LIZJ("GameOrder-AudienceGameDetailRequest", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC19636111lM
            public final void LJFF(C19632911kq params, JSONObject jSONObject) throws JSONException {
                JSONObject jSONObjectOptJSONObject;
                Object objCreateFailure;
                JSONObject jSONObject2 = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("评价节点网络获取成功，isPageDestroyed= ");
                sb.append(this.LIZ.p);
                sb.append(", response = ");
                sb.append(jSONObject2);
                GameCPLogger.LIZJ("GameOrder-AudienceGameDetailRequest", StringBuilderCache.release(sb));
                if (!this.LIZ.p && jSONObject2 != null) {
                    JSONObject jSONObject3 = c19633811kz.LIZ;
                    if (jSONObject3 != null) {
                        jSONObjectOptJSONObject = jSONObject3.optJSONObject("style");
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                    jSONObject2.put("style", jSONObjectOptJSONObject);
                    GameDetailPageRequestEffect gameDetailPageRequestEffect = this.LIZ;
                    gameDetailPageRequestEffect.getClass();
                    try {
                        ((Function1) gameDetailPageRequestEffect.useState(new C19674411rX("new_comment_button_state")).getSecond()).invoke(new C1758930vlQ(jSONObject2));
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.gam2.pag.roo.gam9", "updateCommentButtonData", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        GameCPLogger.LIZJ("GameOrder-AudienceGameDetailRequest", "通知更新评价节点失败, error = " + Log.getStackTraceString(thM1869exceptionOrNullimpl));
                    }
                    ToolUtils.copyJson(jSONObject2, C645860PEv.LIZ("comment_button_v4"));
                }
            }
        });
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:354|236|(5:238|378|239|352|240)(1:(0)(1:(3:384|253|(8:279|366|280|290|(1:292)|293|(1:295)|296)(2:257|(5:259|(1:261)(1:264)|376|265|(14:267|(4:368|270|412|268)|411|273|370|278|279|366|280|290|(0)|293|(0)|296)(0))(0)))(0)))|392|246|(3:248|350|249)(0)|384|253|(9:255|279|366|280|290|(0)|293|(0)|296)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x03de, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x043a, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02f3 A[LOOP:2: B:191:0x02ed->B:193:0x02f3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0441 A[Catch: all -> 0x0452, TRY_LEAVE, TryCatch #10 {all -> 0x0452, blocks: (B:278:0x043c, B:279:0x0441), top: B:370:0x043c }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04b4 A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #4 {all -> 0x05ac, blocks: (B:300:0x04b0, B:302:0x04b4), top: B:358:0x04b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x03a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x04b0 A[EXC_TOP_SPLITTER, PHI: r2
      0x04b0: PHI (r2v1 X.11uk) = (r2v0 X.11uk), (r2v4 X.11uk) binds: [B:299:0x04af, B:297:0x04ac] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19694311uk LJ(X.C19626811jr r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPageRequestEffect.LJ(X.11jr):X.11uk");
    }

    public static HashMap LJFF(GPCommonFilterName gPCommonFilterName, HashMap map) {
        HashMap map2 = (HashMap) map.get(gPCommonFilterName);
        if (map2 == null) {
            HashMap map3 = new HashMap();
            map.put(gPCommonFilterName, map3);
            return map3;
        }
        return map2;
    }

    public final void LJIIIIZZ(boolean z, boolean z2) {
        try {
            ((Function1) useState(C19633211kt.LIZ()).getSecond()).invoke(new C19636311lO(Boolean.valueOf(z), Boolean.valueOf(z2)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.pag.roo.gam9", "hloasta", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIIIZ(Boolean bool, JSONObject jSONObject) {
        try {
            ((Function1) useState(new C19674411rX("col_list_page_state")).getSecond()).invoke(new C1759140vll(bool, jSONObject));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam9", "hpagsta", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameDetailPageRequestEffect(Store store, Bundle bundle, C19633011kr c19633011kr, Fragment fragment) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = new C0X5B();
        this.e = bundle;
        this.f = c19633011kr;
        this.g = fragment;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 130));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(122));
        this.f5478m = new LinkedHashMap();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 128));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 129));
    }
}
