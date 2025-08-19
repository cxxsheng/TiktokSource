package com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment;

import X.AnonymousClass1701;
import X.AnonymousClass1754;
import X.AnonymousClass1762;
import X.AnonymousClass1774;
import X.C040J;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1438100nPx;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C1546310qEU;
import X.C15979067i;
import X.C1621630sBy;
import X.C170A;
import X.C1752906my;
import X.C176F;
import X.C176N;
import X.C176P;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C20877716g8;
import X.C20878916gK;
import X.C20901916k2;
import X.C20936016pX;
import X.C20939316q4;
import X.C21000716zy;
import X.C210164175z;
import X.C210166176b;
import X.C210167176c;
import X.C210168176d;
import X.C210175176k;
import X.C210226178j;
import X.C21142717hm;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1616790s4A;
import X.InterfaceC20867216eR;
import X.InterfaceC20872216fF;
import X.InterfaceC20887716hk;
import X.InterfaceC20899716jg;
import X.InterfaceC20938316pu;
import X.InterfaceC20941316qO;
import X.InterfaceC210131174s;
import X.InterfaceC210136174x;
import X.InterfaceC210194177d;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS27S1000000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnchorInteractContainerFragment extends AnonymousClass1754<AnonymousClass1762<?>> implements C040J {
    public static final /* synthetic */ int P = 0;
    public Disposable A;
    public final CompositeDisposable F;
    public AnonymousClass1774 G;
    public String H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public ViewGroup f6088J;
    public boolean K;
    public C17MI L;
    public final boolean M;
    public final C210168176d N;

    /* renamed from: O, reason: collision with root package name */
    public final C210167176c f6089O;
    public IRoom h;
    public int j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f6090m;
    public View n;
    public DataCenter o;
    public C176P p;
    public C176P q;
    public C176N r;

    /* renamed from: t, reason: collision with root package name */
    public Integer f6091t;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public Map<Integer, View> f = new LinkedHashMap();
    public String g = "";
    public int s = 2;
    public final C210164175z u = new C210164175z(C20901916k2.LJIIJ(), "pk_invite");
    public final C210164175z v = new C210164175z(C20901916k2.LJIIJ(), "link_invite");
    public String B = "";
    public String C = "";
    public String D = "";
    public String E = "";

    static {
        new Companion();
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/multianchor/dialog/fragment/AnchorInteractContainerFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorInteractContainerFragment";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        return "";
    }

    @Override // X.AnonymousClass1754
    public final Boolean CV() {
        return Boolean.FALSE;
    }

    @Override // X.AnonymousClass1754
    public final ViewGroup BV() {
        View view = this.k;
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.A;
        if (disposable != null) {
            disposable.dispose();
        }
        this.A = null;
        C17MI c17mi = this.L;
        if (c17mi != null) {
            c17mi.dispose();
        }
        this.F.dispose();
    }

    public final boolean JV() {
        boolean z;
        boolean z2;
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        IRoom iRoom = this.h;
        if (iRoom != null && iRoom.isLiveTypeAudio()) {
            z = true;
        } else {
            z = false;
        }
        IRoom iRoom2 = this.h;
        if (iRoom2 != null && (sceneTypeInfo = iRoom2.getSceneTypeInfo()) != null && sceneTypeInfo.isLandscapeVerticalRoom() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((!C21000716zy.LIZ.LIZJ() && z) || z2) {
            return true;
        }
        return false;
    }

    @Override // X.C040J
    public final boolean LJLLI() {
        C176P c176p;
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.zyd);
        if ((viewPager == null || viewPager.getCurrentItem() != 0) && !GV() && ((c176p = this.p) == null || c176p.xV(false))) {
            return true;
        }
        return false;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C1438100nPx c1438100nPx;
        super.onDestroyView();
        AnonymousClass1774 anonymousClass1774 = this.G;
        if (anonymousClass1774 != null && (c1438100nPx = anonymousClass1774.LIZIZ) != null) {
            Intrinsics.checkNotNull(c1438100nPx);
            c1438100nPx.LIZLLL();
            anonymousClass1774.LIZIZ = null;
        }
        InterfaceC20899716jg perfManager = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager();
        if (perfManager != null) {
            perfManager.LJII();
        }
        ((InterfaceC210131174s) C1486680ogJ.LIZ(InterfaceC210131174s.class)).checkRecoverForNative("anchor_invite_panel", "dismiss");
        ((LinkedHashMap) this.f).clear();
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        if (AnonymousClass1701.LIZ.LJIIIIZZ().getEnable()) {
            return C1752906my.LIZLLL(C1621630sBy.LJI(), C1752906my.LIZIZ(C1621630sBy.LJI()) * C176F.LIZ(r3)) - 48;
        }
        return 432.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void FV() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        anonymousClass1701.getClass();
        String str = (String) AnonymousClass1701.LJJIJ.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[30]);
        InterfaceC210136174x interfaceC210136174x = this.c;
        if (interfaceC210136174x != null) {
            interfaceC210136174x.updateTitleContainerHeight();
        }
        C21142717hm c21142717hmBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(context, null, new AObjectS27S1000000_43(str, 3));
        if (c21142717hmBD != null) {
            this.L = c21142717hmBD;
            ViewGroup viewGroup = this.f6088J;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            ViewGroup viewGroup2 = this.f6088J;
            if (viewGroup2 != null) {
                viewGroup2.addView((View) c21142717hmBD.b, new ViewGroup.LayoutParams(-1, -1));
            }
            ViewGroup viewGroup3 = this.f6088J;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            HashMap map = new HashMap();
            map.put("banner_info", this.H);
            C17NE<?> c17neM8 = c21142717hmBD.m8();
            if (c17neM8 != null) {
                ((C1546310qEU) c17neM8).load(str, map);
            }
        }
        this.K = true;
        if (Intrinsics.areEqual(this.D, "reserve")) {
            HV(1, true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.176c] */
    public AnchorInteractContainerFragment() {
        InterfaceC1616790s4A<Pair<String, C210175176k>> interfaceC1616790s4AAl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.F = compositeDisposable;
        InterfaceC15980067j.LJJLIL.getClass();
        this.M = C170A.LIZ((InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class));
        this.N = new C210168176d(this);
        this.f6089O = new InterfaceC210194177d() { // from class: X.176c
            @Override // X.InterfaceC210194177d
            public final void Wt(boolean z) {
                ViewGroup viewGroup = (ViewGroup) this.a._$_findCachedViewById(R.id.zyd);
                if (viewGroup != null) {
                    viewGroup.requestDisallowInterceptTouchEvent(z);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
            @Override // X.InterfaceC210194177d
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onUpdate(int r6) throws java.lang.NumberFormatException {
                /*
                    r5 = this;
                    r1 = 1
                    if (r6 != r1) goto L4b
                    com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment r0 = r5.a
                    r0.w = r1
                    com.bytedance.tools.kcp.spongepreference.runtime.Preference r2 = X.AnonymousClass1768.LJJIJL     // Catch: java.lang.Exception -> L30
                    kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.AnonymousClass1768.LIZ     // Catch: java.lang.Exception -> L30
                    r0 = 35
                    r1 = r1[r0]     // Catch: java.lang.Exception -> L30
                    r0 = 0
                    java.lang.Object r2 = r2.getValue(r0, r1)     // Catch: java.lang.Exception -> L30
                    java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Exception -> L30
                    java.util.Calendar r1 = java.util.Calendar.getInstance()     // Catch: java.lang.Exception -> L30
                    r0 = 6
                    int r0 = r1.get(r0)     // Catch: java.lang.Exception -> L30
                    java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L30
                    java.lang.Object r0 = r2.get(r0)     // Catch: java.lang.Exception -> L30
                    java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L30
                    if (r0 == 0) goto L4b
                    int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L30
                    goto L4c
                L30:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.a.l.rev.im.mul1.di.fra.AnchorInteractContainerFragment$updateTab$1"
                    java.lang.String r2 = "ou"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.String r1 = "updateTab "
                    java.lang.String r0 = r4.getMessage()
                    java.lang.String r1 = O.O.C(r1, r0)
                    java.lang.String r0 = "AnchorInteractContainerFragment"
                    com.bytedance.android.live.core.log.ALogger.e(r0, r1)
                L4b:
                    r1 = 0
                L4c:
                    com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment r0 = r5.a
                    boolean r0 = r0.EV(r1)
                    if (r0 == 0) goto Ld4
                    kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C17AO.LIZ
                    if (r1 != 0) goto Ld4
                    com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment r4 = r5.a
                    java.util.HashMap r2 = new java.util.HashMap
                    r2.<init>()
                    java.lang.String r1 = "show_type"
                    java.lang.String r0 = "auto"
                    r2.put(r1, r0)
                    java.lang.String r0 = "live_pk_icon"
                    java.lang.String r3 = "source"
                    r2.put(r3, r0)
                    java.lang.String r0 = r4.B
                    int r0 = r0.length()
                    if (r0 <= 0) goto L81
                    java.lang.String r1 = "guide_type"
                    java.lang.String r0 = r4.B
                    r2.put(r1, r0)
                    java.lang.String r0 = "guide"
                    r2.put(r3, r0)
                L81:
                    java.lang.String r1 = "to_user_group"
                    java.lang.String r0 = r4.C
                    r2.put(r1, r0)
                    java.lang.String r1 = "room_status"
                    java.lang.String r0 = "live"
                    r2.put(r1, r0)
                    java.lang.String r0 = "anchor_connect_status"
                    java.lang.String r1 = "0"
                    r2.put(r0, r1)
                    java.lang.String r0 = "channel_id"
                    r2.put(r0, r1)
                    X.0fsz r4 = new X.0fsz
                    r4.<init>()
                    X.0ft9 r1 = new X.0ft9
                    java.util.Map<java.lang.String, java.lang.String> r0 = r4.LIZ
                    r1.<init>(r0)
                    r1.LIZIZ(r2)
                    X.16pX r2 = new X.16pX
                    r2.<init>()
                    com.bytedance.android.livesdk.revenue.log.LogCommon r0 = com.bytedance.android.livesdk.revenue.log.LogCommon.ROOM
                    r2.LIZIZ(r0)
                    java.util.List<java.lang.Object> r1 = r4.LIZIZ
                    java.util.List<java.lang.Object> r0 = r2.LIZ
                    java.util.ArrayList r1 = (java.util.ArrayList) r1
                    r1.addAll(r0)
                    com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r2 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
                    java.lang.Class<X.16eR> r1 = X.InterfaceC20867216eR.class
                    com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
                    java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
                    if (r3 == 0) goto Ld5
                    X.16eR r3 = (X.InterfaceC20867216eR) r3
                    java.util.Map<java.lang.String, java.lang.String> r2 = r4.LIZ
                    java.util.List<java.lang.Object> r1 = r4.LIZIZ
                    java.lang.String r0 = "livesdk_connection_tab_show"
                    r3.LLIZLLLIL(r0, r1, r2)
                Ld4:
                    return
                Ld5:
                    java.lang.NullPointerException r1 = new java.lang.NullPointerException
                    java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C210167176c.onUpdate(int):void");
            }
        };
        C210166176b.s.getClass();
        C210166176b c210166176bLIZIZ = C20877716g8.LIZIZ();
        if (c210166176bLIZIZ != null && (interfaceC1616790s4AAl1 = c210166176bLIZIZ.al1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AAl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 70), 233))) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    public static boolean GV() {
        InterfaceC20941316qO linkUserCenter;
        InterfaceC20938316pu interfaceC20938316puLIZIZ;
        InterfaceC20938316pu interfaceC20938316puLIZIZ2;
        C20939316q4 c20939316q4LJJIIJZLJL;
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null && interfaceC20887716hkLJIILIIL.LJLJJLL(64)) {
            return true;
        }
        InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
        if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null) {
            if (!Lists.isEmpty(linkUserCenter.LLILII()) && (interfaceC20938316puLIZIZ2 = C20901916k2.LIZIZ()) != null && interfaceC20938316puLIZIZ2.T1()) {
                if (Lists.isEmpty(linkUserCenter.LIZ()) && (c20939316q4LJJIIJZLJL = C20901916k2.LJJIIJZLJL()) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    c20939316q4LJJIIJZLJL.LIZ(linkedHashMap);
                    c20939316q4LJJIIJZLJL.LJFF(linkedHashMap);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invitee_diff_from_waiting_list: ");
                    sb.append(linkedHashMap);
                    C20878916gK.LIZIZ("ttlive_anchor_link", StringBuilderCache.release(sb), null);
                }
                return true;
            }
            if (!Lists.isEmpty(CollectionsKt___CollectionsKt.toList(linkUserCenter.LJFF())) && (interfaceC20938316puLIZIZ = C20901916k2.LIZIZ()) != null && interfaceC20938316puLIZIZ.T1()) {
                return true;
            }
        }
        return false;
    }

    public final void KV() {
        String str;
        HashMap map = new HashMap();
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            if (!interfaceC20887716hkLJIILIIL.LJLJJLL(16) && !interfaceC20887716hkLJIILIIL.LJLJJLL(4)) {
                if (interfaceC20887716hkLJIILIIL.LIZJ() == 0) {
                    str = "live";
                } else {
                    str = "connection";
                }
            } else {
                str = "PK";
            }
        } else {
            str = null;
        }
        map.put("source", "live_pk_icon");
        if (this.B.length() > 0) {
            map.put("guide_type", this.B);
            map.put("source", "guide");
        }
        map.put("to_user_group", this.C);
        if (str == null) {
            str = "";
        }
        map.put("room_status", str);
        map.put("anchor_cnt", ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkAnchorCount());
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_icon_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final boolean EV(int i) {
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.zyd);
        if (viewPager != null && viewPager.getCurrentItem() == i) {
            return false;
        }
        ViewPager viewPager2 = (ViewPager) _$_findCachedViewById(R.id.zyd);
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(i);
        }
        return true;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static void IV(boolean z) {
        String str;
        String str2;
        HashMap map = new HashMap();
        map.put("pk_description", "routine");
        if (z) {
            str = "pk_banner";
        } else {
            str = "link_banner";
        }
        map.put("source", str);
        if (z) {
            str2 = "livesdk_pksearch_click";
        } else {
            str2 = "livesdk_connection_tab_search_click";
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str2, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void HV(int i, boolean z) {
        int i2;
        if (this.p == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("pk_description", "routine");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_record_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            DataCenter dataCenter = this.o;
            if (dataCenter != null) {
                InterfaceC210136174x interfaceC210136174x = this.c;
                C176P c176p = this.p;
                if (c176p != null) {
                    i2 = (int) c176p.vV().l;
                } else {
                    i2 = 0;
                }
                interfaceC210136174x.goToFragment(C210226178j.LIZ(interfaceC210136174x, dataCenter, i2, i, z, false));
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void MV(TabLayout.Tab tab, boolean z) {
        CharSequence text;
        int i;
        boolean z2;
        if (tab != null) {
            text = tab.getText();
        } else {
            text = null;
        }
        String strValueOf = String.valueOf(text);
        int length = strValueOf.length() - 1;
        int i2 = 0;
        boolean z3 = false;
        while (i2 <= length) {
            if (!z3) {
                i = i2;
            } else {
                i = length;
            }
            if (Intrinsics.compare((int) strValueOf.charAt(i), 32) <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z3) {
                if (!z2) {
                    z3 = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String string = strValueOf.subSequence(i2, length + 1).toString();
        SpannableString spannableString = new SpannableString(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(z ? 1 : 0), 0, string.length(), 17);
        if (tab != null) {
            tab.setText(spannableString);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0228  */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r15, android.os.Bundle r16) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 963
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3998, viewGroup, false);
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:6:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0061  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment LIZ(X.InterfaceC210136174x r5, com.bytedance.ies.sdk.widgets.DataCenter r6, int r7, java.lang.String r8, boolean r9, java.lang.String r10) {
            /*
                java.lang.String r0 = "dataCenter"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.String r0 = "posStr"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                java.lang.String r0 = "defaultPage"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment r4 = new com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment
                r4.<init>()
                r4.c = r5
                r4.o = r6
                r4.j = r7
                r4.g = r8
                java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
                X.17yo r1 = X.C21248617yr.LIZLLL(r0)
                java.lang.String r0 = "data_room"
                java.lang.Object r0 = r6.get(r0, r1)
                com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
                r4.h = r0
                java.lang.String r2 = "live_link_last_invite_source"
                com.bytedance.android.livesdk.sharedpref.PluginProperty r1 = new com.bytedance.android.livesdk.sharedpref.PluginProperty
                java.lang.String r0 = ""
                r1.<init>(r2, r0)
                java.lang.Object r1 = r1.LIZ()
                java.lang.String r0 = "getValue(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                java.lang.String r0 = "link_banner"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L5f
                X.16zy r3 = X.C21000716zy.LIZ
                r3.getClass()
                kotlin.properties.ReadOnlyProperty r2 = X.C21000716zy.LJJLIIIJJI
                kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C21000716zy.LIZIZ
                r0 = 60
                r0 = r1[r0]
                java.lang.Object r0 = r2.getValue(r3, r0)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 != 0) goto L61
            L5f:
                if (r9 == 0) goto L66
            L61:
                kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C17AO.LIZ
                r0 = 0
                r4.j = r0
            L66:
                r4.D = r10
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment.Companion.LIZ(X.174x, com.bytedance.ies.sdk.widgets.DataCenter, int, java.lang.String, boolean, java.lang.String):com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment");
        }
    }
}
