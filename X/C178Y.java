package X;

import Y.ACListenerS19S0201000_43;
import Y.ACListenerS80S0100000_43;
import Y.AObjectS14S0000000_4;
import Y.AObjectS31S0000000_23;
import Y.ARunnableS379S0100000_43;
import Y.ASListenerS31S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTagsContainerView;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchManager;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkRecord;
import com.bytedance.android.livesdk.link.model.ILinkRecordsResponse;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.178Y, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C178Y extends C175R implements InterfaceC20867816eX, InterfaceC20876616fx {
    public static final /* synthetic */ int A = 0;
    public Map<Integer, View> f = new LinkedHashMap();
    public String g;
    public DataCenter h;
    public IRoom j;
    public final TransmitHandler k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f4397m;
    public ViewGroup n;
    public AnonymousClass1792 o;
    public C849740XEz p;
    public LinkedList<Object> q;
    public View r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f4398t;
    public Function1<? super CharSequence, Unit> u;
    public final Lazy v;
    public final Lazy w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/fragment/InteractLinkRecordFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractLinkRecordFragment";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        return "";
    }

    @Override // X.AnonymousClass1754
    public final ViewGroup BV() {
        ViewGroup viewGroup = this.n;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            return null;
        }
        return viewGroup;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.k, null);
        T t2 = this.e;
        if (t2 != 0) {
            t2.LIZIZ();
        }
    }

    public C178Y() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "InteractLinkRecordFragment_<init>_mHandler");
        this.k = transmitHandler;
        this.l = true;
        this.v = LazyKt__LazyJVMKt.lazy(new AObjectS31S0000000_23(10));
        this.w = LazyKt__LazyJVMKt.lazy(new AObjectS14S0000000_4(5));
        this.y = true;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC210214177x abstractC210214177x = (AbstractC210214177x) this.e;
        if (abstractC210214177x != null) {
            abstractC210214177x.LJIIIZ();
        }
        LinkedList<Object> linkedList = this.q;
        if (linkedList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordList");
            linkedList = null;
        }
        linkedList.clear();
        ((LinkedHashMap) this.f).clear();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        AnonymousClass1792 anonymousClass1792 = this.o;
        if (anonymousClass1792 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
            anonymousClass1792 = null;
        }
        anonymousClass1792.LIZJ();
        if (this.l) {
            AbstractC210214177x abstractC210214177x = (AbstractC210214177x) this.e;
            if (abstractC210214177x != null) {
                abstractC210214177x.LJIIIIZZ(0, null, true);
            }
            this.l = false;
        }
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        AnonymousClass1793 anonymousClass1793LJIIIIZZ = AnonymousClass1701.LIZ.LJIIIIZZ();
        if (anonymousClass1793LJIIIIZZ != null && anonymousClass1793LJIIIIZZ.getEnable()) {
            return C1752906my.LIZLLL(C1621630sBy.LJI(), C1752906my.LIZIZ(C1621630sBy.LJI()) * C176F.LIZ(anonymousClass1793LJIIIIZZ)) - 48;
        }
        return 432.0f;
    }

    public final void JV() {
        HashMap map = new HashMap();
        map.put("pk_description", "routine");
        map.put("anchor_connect_status", "0");
        map.put("room_status", "live");
        String str = this.g;
        if (str != null) {
            map.put("source", str);
        }
        map.put("record_type", "link_record");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_record_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.InterfaceC20876616fx
    public final void mT() {
        int iLJIJJLI;
        boolean z;
        String strLIZ;
        String inviteMode;
        String theme;
        if (this.h != null) {
            iLJIJJLI = C210139175a.LIZ().LJIJJLI();
        } else {
            iLJIJJLI = 0;
        }
        if (!C270180Abd.LIZ(iLJIJJLI, 32) && !C270180Abd.LIZ(iLJIJJLI, 8)) {
            C20982316x0 c20982316x0LJI = C20901916k2.LJI();
            if (c20982316x0LJI != null && c20982316x0LJI.LJI) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                HashMap map = new HashMap();
                map.put("pk_description", "routine");
                C20982316x0 c20982316x0LJI2 = C20901916k2.LJI();
                if (c20982316x0LJI2 != null) {
                    c20982316x0LJI2.LIZIZ(AutoMatchSource.Manual);
                }
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                C20936016pX c20936016pX = new C20936016pX();
                C20903916kM.LIZIZ(c20936016pX);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("match_cancel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
            C173U c173uLJJJ = C20901916k2.LJJJ();
            if (c173uLJJJ != null && c173uLJJJ.LIZJ(-1, 1, null)) {
                InterfaceC20946916rI interfaceC20946916rILJJIL = C20901916k2.LJJIL();
                if (interfaceC20946916rILJJIL != null) {
                    interfaceC20946916rILJJIL.LJFF(this.c.getCurrentRoom().getId(), null, PkAutoMatchManager.AutoMatchRequestSource.FromRecordList, null);
                }
                HashMap map2 = new HashMap();
                map2.put("is_oncemore", "0");
                map2.put("connection_type", "random_pk");
                map2.put("pk_description", "routine");
                C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
                if (c20926216nxLJIIJJI != null) {
                    strLIZ = c20926216nxLJIIJJI.LIZ();
                } else {
                    strLIZ = "";
                }
                map2.put("from_room_status", strLIZ);
                InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
                if (pkService != null && (theme = pkService.getTheme()) != null && theme.length() != 0) {
                    Intrinsics.checkNotNull(theme);
                    map2.put("theme", theme);
                }
                InterfaceC1647280srL pkService2 = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
                if (pkService2 == null || (inviteMode = pkService2.getInviteMode()) == null || inviteMode.length() == 0) {
                    inviteMode = "routine_pk";
                }
                map2.put("invite_mode", inviteMode);
                C1148580fsz c1148580fsz2 = new C1148580fsz();
                new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(map2);
                C20936016pX c20936016pX2 = new C20936016pX();
                C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
                new C20935816pV(c210257179oQR).LIZIZ(300);
                ((ArrayList) c20936016pX2.LIZ).add(c210257179oQR.LIZ);
                C20903916kM.LIZIZ(c20936016pX2);
                c20936016pX2.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
                RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
                if (objLJFF2 != null) {
                    ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("connection_invite", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
            InterfaceC210136174x interfaceC210136174x = this.c;
            if (interfaceC210136174x == null) {
                return;
            }
            interfaceC210136174x.dismiss();
            return;
        }
        C21198317qk.LIZ(R.string.__res_0x7f119c84, 0);
    }

    @Override // X.C175R
    public final void GV(Throwable th) throws JSONException {
        if (!this.mStatusViewValid) {
            return;
        }
        AnonymousClass1792 anonymousClass1792 = this.o;
        View view = null;
        if (anonymousClass1792 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
            anonymousClass1792 = null;
        }
        anonymousClass1792.LIZ(1);
        IV(null, null);
        View view2 = this.r;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
        } else {
            view = view2;
        }
        view.setVisibility(8);
        C1442730nXQ.LJ(getContext(), th);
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

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
            recyclerView.requestLayout();
        }
        if (this.l && z) {
            this.k.post(new ARunnableS379S0100000_43(this, 20));
            this.l = false;
        }
    }

    @Override // X.C175R
    public final void EV(Throwable th) {
        if (this.mStatusViewValid && (th instanceof ApiServerException)) {
            int errorCode = ((ApiException) th).getErrorCode();
            if (errorCode != 31012) {
                switch (errorCode) {
                    case 4004129:
                        HashMap map = new HashMap();
                        map.put("connection_type", "pk");
                        map.put("control_user", "inviter");
                        C1148580fsz c1148580fsz = new C1148580fsz();
                        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                        C20936016pX c20936016pX = new C20936016pX();
                        c20936016pX.LIZIZ(LogCommon.ROOM);
                        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                        ScopeManager.LIZ.getClass();
                        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                        if (objLJFF != null) {
                            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_anchor_control_toast_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                    case 4004130:
                        HashMap map2 = new HashMap();
                        map2.put("connection_type", "pk");
                        map2.put("control_user", "invitee");
                        C1148580fsz c1148580fsz2 = new C1148580fsz();
                        new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(map2);
                        C20936016pX c20936016pX2 = new C20936016pX();
                        c20936016pX2.LIZIZ(LogCommon.ROOM);
                        c20936016pX2.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                        ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
                        RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
                        ScopeManager.LIZ.getClass();
                        Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
                        if (objLJFF2 != null) {
                            ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_connection_anchor_control_toast_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                    default:
                        return;
                }
            }
            this.c.dismiss();
        }
    }

    @Override // X.C175R
    public final void HV(ILinkRecordsResponse iLinkRecordsResponse, String str) throws JSONException {
        if (!this.mStatusViewValid) {
            return;
        }
        AnonymousClass1792 anonymousClass1792 = this.o;
        View view = null;
        if (anonymousClass1792 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
            anonymousClass1792 = null;
        }
        anonymousClass1792.LIZ(0);
        IV(iLinkRecordsResponse, str);
        View view2 = this.r;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
        } else {
            view = view2;
        }
        view.setVisibility(8);
        if (!this.s) {
            if (this.y) {
                JV();
            }
            this.s = true;
        }
    }

    @Override // X.InterfaceC20867816eX
    public final void Ih(int i, ILinkRecord linkRecord) {
        AbstractC210214177x abstractC210214177x;
        Intrinsics.checkNotNullParameter(linkRecord, "linkRecord");
        if (this.c.getCurrentRoom() != null && (abstractC210214177x = (AbstractC210214177x) this.e) != null) {
            this.c.getCurrentRoom().getId();
            abstractC210214177x.LJII(i, linkRecord);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.r;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
            view2 = null;
        }
        view2.setVisibility(0);
        this.q = new LinkedList<>();
        C849740XEz c849740XEz = new C849740XEz();
        this.p = c849740XEz;
        c849740XEz.LLLLJI(C210150175l.class, new C210234178r());
        C849740XEz c849740XEz2 = this.p;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c849740XEz2 = null;
        }
        if (this.o == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
        }
        final AbstractC210214177x abstractC210214177x = (AbstractC210214177x) this.e;
        c849740XEz2.LLLLJI(AnonymousClass1791.class, new C0XF0<AnonymousClass1791, C210224178h>(this, abstractC210214177x) { // from class: X.178f
            public final InterfaceC20867816eX b;
            public final AbstractC210214177x c;

            @Override // X.C0XF0
            public final void LJI(RecyclerView.ViewHolder viewHolder) {
                C210224178h holder = (C210224178h) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.f = null;
                CompositeDisposable compositeDisposable = holder.g;
                if (compositeDisposable != null) {
                    compositeDisposable.dispose();
                }
                holder.g = null;
                ((PkTagsContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.zz5)).c = 0;
            }

            {
                Intrinsics.checkNotNullParameter(this, "listener");
                this.b = this;
                this.c = abstractC210214177x;
            }

            public final void LJII(int i, View view3) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.leftMargin = i;
                }
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cdc, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                float fLJJI = C1621630sBy.LJJI() / C1621630sBy.LIZJ(375.0f);
                if (fLJJI <= 1.0f) {
                    if (fLJJI < 0.6666667f) {
                        fLJJI = 0.6666667f;
                    }
                    LJII((int) (C1621630sBy.LIZJ(16.0f) * fLJJI), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kkp));
                    LJII((int) (C1621630sBy.LIZJ(5.0f) * fLJJI), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ma2));
                    LJII((int) (C1621630sBy.LIZJ(4.0f) * fLJJI), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zz5));
                }
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
                return new C210224178h(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c);
            }

            /* JADX WARN: Removed duplicated region for block: B:102:0x02c0  */
            @Override // X.C0XF0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r22, X.AnonymousClass1791 r23) {
                /*
                    Method dump skipped, instructions count: 1282
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C210222178f.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
            }
        });
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        C849740XEz c849740XEz3 = this.p;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c849740XEz3 = null;
        }
        recyclerView.setAdapter(c849740XEz3);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setLayoutManager(new SSLinearLayoutManager(getContext(), 1));
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setItemViewCacheSize(8);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setItemAnimator(null);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).addOnScrollListener(new ASListenerS31S0100000_43(this, 10));
        int i = 0;
        for (View view3 : UtilityKotlinExtentionsKt.LJII((ViewGroup) _$_findCachedViewById(R.id.pie))) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view4 = view3;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            view4.setSelected(z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS19S0201000_43(this, i, view4, 0));
            i = i2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.bmq), new ACListenerS80S0100000_43(this, 94));
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119c66);
        this.f4398t = strLJJIII;
        Function1<? super CharSequence, Unit> function1 = this.u;
        if (function1 != null) {
            function1.invoke(strLJJIII);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void IV(com.bytedance.android.livesdk.link.model.ILinkRecordsResponse r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C178Y.IV(com.bytedance.android.livesdk.link.model.ILinkRecordsResponse, java.lang.String):void");
    }

    @Override // X.C175R
    public final void FV(IRoom iRoom, ILinkInviteResult inviteResult) {
        String strLIZ;
        String inviteMode;
        int iLIZ;
        String str;
        String strLIZ2;
        IBaseUser owner;
        String theme;
        String strLIZ3;
        String idString;
        IBaseUser owner2;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ;
        Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
        if (!this.mStatusViewValid) {
            return;
        }
        this.c.dismiss();
        HashMap map = new HashMap();
        map.put("is_oncemore", "0");
        map.put("invitee_list", "link_history");
        map.put("is_recommend_list", "0");
        map.put("pk_description", "routine");
        map.put("room_status", "live");
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null && (iPKLinkBizDataServiceLJIIIZ = c20903316kGLJJJJIZL.LJIIIZ()) != null && iPKLinkBizDataServiceLJIIIZ.m6()) {
            map.put("room_status", "audience_connection");
        }
        C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI == null) {
            strLIZ = "";
        } else {
            strLIZ = c20926216nxLJIIJJI.LIZ();
        }
        map.put("from_room_status", strLIZ);
        InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
        String strLIZ4 = null;
        if (pkService != null) {
            inviteMode = pkService.getInviteMode();
        } else {
            inviteMode = null;
        }
        int iLJIILLIIL = 0;
        if (inviteMode == null || inviteMode.length() == 0) {
            inviteMode = "routine_pk";
        }
        map.put("invite_mode", inviteMode);
        if (inviteResult.getSwitchPlayMode() == 1) {
            map.put("connection_type", "manual_link");
        } else {
            map.put("connection_type", "manual_pk");
        }
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI != null) {
            if (iRoom != null && (owner2 = iRoom.getOwner()) != null) {
                strLIZ3 = C1639270seQ.LIZ(owner2);
            } else {
                strLIZ3 = null;
            }
            IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
            if (currentUser != null) {
                idString = currentUser.getIdString();
            } else {
                idString = null;
            }
            String strA30 = iPKLinkBizDataServiceLJJJI.A30(strLIZ3, idString);
            if (strA30 != null && strA30.length() != 0) {
                map.put("transform_reason", strA30);
            }
        }
        InterfaceC1647280srL pkService2 = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
        if (pkService2 != null && (theme = pkService2.getTheme()) != null && theme.length() != 0) {
            Intrinsics.checkNotNull(theme);
            map.put("theme", theme);
        }
        C20867916eY c20867916eYLJIJ = C20901916k2.LJIJ();
        if (c20867916eYLJIJ != null) {
            iLIZ = c20867916eYLJIJ.LIZ();
        } else {
            iLIZ = 0;
        }
        if (C270180Abd.LIZ(iLIZ, 32)) {
            C210137174y c210137174yNj = ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).nj();
            if (c210137174yNj != null) {
                iLJIILLIIL = c210137174yNj.LJIILLIIL();
            }
            map.put("audience_connect_cnt", String.valueOf(iLJIILLIIL));
        } else {
            map.put("audience_connect_cnt", "0");
        }
        map.put("invite_type", "anchor");
        C20926216nx c20926216nxLJIIJJI2 = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI2 == null || (str = c20926216nxLJIIJJI2.LIZIZ) == null) {
            str = "";
        }
        map.put("source", str);
        map.put("anchor_connection_type", "invite");
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null || (strLIZ2 = c20900016jjLJJJJZI.LIZ()) == null) {
            strLIZ2 = "";
        }
        map.put("anchor_connect_status", strLIZ2);
        map.put("invitee_room_status", "live");
        map.put("invitee_connect_cnt", "0");
        map.put("is_random_match", "0");
        map.put("connection_sub_type", "");
        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
            strLIZ4 = C1639270seQ.LIZ(owner);
        }
        map.put("invitee_id", String.valueOf(strLIZ4));
        if (iRoom != null && Long.valueOf(iRoom.getRoomId()) != null && iRoom.getRoomId() != 0) {
            map.put("invitee_room_id", String.valueOf(iRoom.getRoomId()));
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
        new C20935816pV(c210257179oQR).LIZIZ(300);
        ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("connection_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewGroup viewGroup2 = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d39c0, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup3 = (ViewGroup) viewInflate;
        this.n = viewGroup3;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup3 = null;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.tv_title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b8b));
        ViewGroup viewGroup4 = this.n;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.iv_back), new ACListenerS80S0100000_43(this, 91));
        ViewGroup viewGroup5 = this.n;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
        } else {
            viewGroup2 = viewGroup5;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._1_1_res_0x7f0ab7e1), new ACListenerS80S0100000_43(this, 92));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bc1, viewGroup, false);
        if (C1641000shD.LIZ()) {
            i = R.id.uf3;
        } else {
            i = R.id.uf4;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
