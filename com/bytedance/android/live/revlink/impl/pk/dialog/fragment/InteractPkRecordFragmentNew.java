package com.bytedance.android.live.revlink.impl.pk.dialog.fragment;

import X.AbstractC210102173p;
import X.AbstractC210237178u;
import X.AnonymousClass1701;
import X.AnonymousClass1792;
import X.AnonymousClass1793;
import X.AnonymousClass1794;
import X.C0Q6H;
import X.C0XF0;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1442730nXQ;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1639270seQ;
import X.C1641000shD;
import X.C173U;
import X.C1752906my;
import X.C176F;
import X.C179T;
import X.C17PT;
import X.C20867916eY;
import X.C20900016jj;
import X.C20901916k2;
import X.C20903316kG;
import X.C20903916kM;
import X.C20926216nx;
import X.C20935816pV;
import X.C20936016pX;
import X.C20982316x0;
import X.C210137174y;
import X.C210150175l;
import X.C210225178i;
import X.C210228178l;
import X.C210229178m;
import X.C210234178r;
import X.C210257179o;
import X.C21198317qk;
import X.C270180Abd;
import X.C289910BHu;
import X.C658270Pl8;
import X.C849740XEz;
import X.InterfaceC1639050se4;
import X.InterfaceC1645700son;
import X.InterfaceC1647280srL;
import X.InterfaceC20867216eR;
import X.InterfaceC20867616eV;
import X.InterfaceC20876616fx;
import X.InterfaceC20938116ps;
import X.InterfaceC20946916rI;
import X.InterfaceC20984416xL;
import X.InterfaceC210136174x;
import Y.ACListenerS55S0200000_43;
import Y.ACListenerS80S0100000_43;
import Y.ARunnableS379S0100000_43;
import Y.ASListenerS31S0100000_43;
import android.os.Bundle;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchManager;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdk.link.model.IBattleRecordsResponse;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes39.dex */
public final class InteractPkRecordFragmentNew extends AbstractC210102173p implements InterfaceC20867616eV, InterfaceC20876616fx {
    public static final /* synthetic */ int x = 0;
    public Map<Integer, View> f = new LinkedHashMap();
    public DataCenter g;
    public IRoom h;
    public final TransmitHandler j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f6104m;
    public ViewGroup n;
    public AnonymousClass1792 o;
    public String p;
    public IBattleActivityPKConfig q;
    public InterfaceC20984416xL r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6105t;
    public boolean u;
    public InteractPkRecordView v;
    public InteractPkReserveView w;

    @Override // X.InterfaceC20867616eV
    public final void OB(IBattleRecord iBattleRecord) {
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/fragment/InteractPkRecordFragmentNew";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractPkRecordFragmentNew";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        return "";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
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

    public InteractPkRecordFragmentNew() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "InteractPkRecordFragmentNew_<init>_mHandler");
        this.j = transmitHandler;
        this.k = true;
        this.p = "";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC210237178u abstractC210237178u = (AbstractC210237178u) this.e;
        if (abstractC210237178u != null) {
            abstractC210237178u.LJIIL();
        }
        ((LinkedHashMap) this.f).clear();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.j, null);
        T t2 = this.e;
        if (t2 != 0) {
            t2.LIZIZ();
        }
        C289910BHu.LJ(new PluginProperty("live_pk_record_init_type", 0), Integer.valueOf(this.s));
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        AnonymousClass1793 anonymousClass1793LJIIIIZZ = AnonymousClass1701.LIZ.LJIIIIZZ();
        if (anonymousClass1793LJIIIIZZ != null && anonymousClass1793LJIIIIZZ.getEnable()) {
            return C1752906my.LIZLLL(C1621630sBy.LJI(), C1752906my.LIZIZ(C1621630sBy.LJI()) * C176F.LIZ(anonymousClass1793LJIIIIZZ)) - 48;
        }
        return 432.0f;
    }

    @Override // X.InterfaceC20876616fx
    public final void mT() {
        int iLIZ;
        boolean z;
        String strLIZ;
        String inviteMode;
        C20867916eY c20867916eYLJIJ = C20901916k2.LJIJ();
        if (c20867916eYLJIJ != null) {
            iLIZ = c20867916eYLJIJ.LIZ();
        } else {
            iLIZ = 0;
        }
        if (!C270180Abd.LIZ(iLIZ, 32) && !C270180Abd.LIZ(iLIZ, 8)) {
            C20982316x0 c20982316x0LJI = C20901916k2.LJI();
            if (c20982316x0LJI != null && c20982316x0LJI.LJI) {
                z = true;
            } else {
                z = false;
            }
            String str = "routine";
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
                    interfaceC20946916rILJJIL.LJFF(this.c.getCurrentRoom().getId(), this.r, PkAutoMatchManager.AutoMatchRequestSource.FromRecordList, null);
                }
                HashMap map2 = new HashMap();
                map2.put("is_oncemore", "0");
                map2.put("connection_type", "random_pk");
                if (this.p.length() > 0) {
                    str = "activity";
                }
                map2.put("pk_description", str);
                map2.put("pk_activity_type", this.p);
                C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
                if (c20926216nxLJIIJJI != null) {
                    strLIZ = c20926216nxLJIIJJI.LIZ();
                } else {
                    strLIZ = "";
                }
                map2.put("from_room_status", strLIZ);
                String theme = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService().getTheme();
                if (theme != null && theme.length() != 0) {
                    Intrinsics.checkNotNull(theme);
                    map2.put("theme", theme);
                }
                InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
                if (pkService == null || (inviteMode = pkService.getInviteMode()) == null || inviteMode.length() == 0) {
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

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkRecordFragmentNew$onViewCreated$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, InteractPkRecordFragmentNew.class, "updateDefaultBackGround", "updateDefaultBackGround(Z)V", 0);
        }

        public final void invoke(boolean z) {
            ((InteractPkRecordFragmentNew) this.receiver).IV(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkRecordFragmentNew$onViewCreated$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, InteractPkRecordFragmentNew.class, "updateDefaultBackGround", "updateDefaultBackGround(Z)V", 0);
        }

        public final void invoke(boolean z) {
            ((InteractPkRecordFragmentNew) this.receiver).IV(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    public final void IV(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewParent parent;
        ViewParent parent2;
        ViewGroup viewGroup;
        int childCount;
        int i;
        int i2;
        ViewGroup viewGroup2 = this.n;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.fts);
        int i3 = 8;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i2);
        }
        View view = getView();
        if (view != null && (parent = view.getParent()) != null && (parent2 = parent.getParent()) != null && (childCount = (viewGroup = (ViewGroup) parent2).getChildCount()) >= 0) {
            int i4 = 0;
            while (true) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt != null && childAt.getHeight() < 10 && childAt != null) {
                    if (z) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    childAt.setVisibility(i);
                }
                if (i4 == childCount) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fts)) != null) {
            if (z) {
                i3 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i3);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.f).get(Integer.valueOf(R.id.recycler_view));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view)) != null) {
                this.f.put(Integer.valueOf(R.id.recycler_view), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
            recyclerView.requestLayout();
        }
        if (this.k && z) {
            this.j.post(new ARunnableS379S0100000_43(this, 16));
            this.k = false;
        }
    }

    @Override // X.AbstractC210102173p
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

    @Override // X.AbstractC210102173p
    public final void GV(int i, Throwable th) throws JSONException {
        InteractPkRecordView interactPkRecordView = this.v;
        if (interactPkRecordView != null && this.mStatusViewValid) {
            interactPkRecordView.e.LIZ(1);
            View view = null;
            interactPkRecordView.D1(null, i);
            View view2 = interactPkRecordView.c;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
            } else {
                view = view2;
            }
            view.setVisibility(8);
            C1442730nXQ.LJ(interactPkRecordView.getContext(), th);
        }
    }

    @Override // X.AbstractC210102173p
    public final void HV(IBattleRecordsResponse iBattleRecordsResponse, int i) throws JSONException {
        String str;
        String str2;
        InteractPkRecordView interactPkRecordView = this.v;
        if (interactPkRecordView != null && this.mStatusViewValid) {
            boolean z = false;
            interactPkRecordView.e.LIZ(0);
            interactPkRecordView.D1(iBattleRecordsResponse, i);
            View view = interactPkRecordView.c;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
                view = null;
            }
            view.setVisibility(8);
            if (!interactPkRecordView.g) {
                HashMap map = new HashMap();
                if (interactPkRecordView.i.length() > 0) {
                    str = "activity";
                } else {
                    str = "routine";
                }
                map.put("pk_description", str);
                if (interactPkRecordView.i.length() > 0) {
                    z = true;
                }
                if (!z) {
                    str2 = "";
                } else {
                    str2 = interactPkRecordView.i;
                }
                map.put("pk_activity_type", str2);
                map.put("anchor_connect_status", "0");
                map.put("room_status", "live");
                map.put("source", "");
                map.put("record_type", "pk_record");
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
                    interactPkRecordView.g = true;
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.v = (InteractPkRecordView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tfs);
        if (AnonymousClass1701.LIZ.LIZJ()) {
            this.w = (InteractPkReserveView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tft);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tft).setVisibility(8);
        }
        InteractPkRecordView interactPkRecordView = this.v;
        if (interactPkRecordView != null) {
            String activityName = this.p;
            IBattleActivityPKConfig iBattleActivityPKConfig = this.q;
            int i2 = this.f6104m;
            AbstractC210237178u abstractC210237178u = (AbstractC210237178u) this.e;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            interactPkRecordView.getClass();
            interactPkRecordView.i = activityName;
            interactPkRecordView.j = iBattleActivityPKConfig;
            interactPkRecordView.h = i2;
            interactPkRecordView.l = anonymousClass1;
            interactPkRecordView.n = this;
            interactPkRecordView.f6106m = abstractC210237178u;
        }
        InteractPkReserveView interactPkReserveView = this.w;
        if (interactPkReserveView != null) {
            InterfaceC210136174x interfaceC210136174x = this.c;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
            interactPkReserveView.g = interfaceC210136174x;
            interactPkReserveView.f = anonymousClass2;
        }
        InteractPkRecordView interactPkRecordView2 = this.v;
        if (interactPkRecordView2 != null) {
            if (this.s == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            interactPkRecordView2.E1(z4);
        }
        InteractPkReserveView interactPkReserveView2 = this.w;
        if (interactPkReserveView2 != null) {
            if (this.s == 1) {
                z = true;
            } else {
                z = false;
            }
            boolean z5 = this.u;
            boolean z6 = this.f6105t;
            interactPkReserveView2.c = new C210229178m(interactPkReserveView2);
            C849740XEz c849740XEz = new C849740XEz();
            interactPkReserveView2.b = c849740XEz;
            c849740XEz.LLLLJI(AnonymousClass1794.class, new C0XF0<AnonymousClass1794, C179T>() { // from class: X.179Q
                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d1f, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C179T(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, AnonymousClass1794 anonymousClass1794) {
                    C179T p0 = (C179T) viewHolder;
                    AnonymousClass1794 p1 = anonymousClass1794;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Intrinsics.checkNotNullParameter(p1, "p1");
                    p0.getClass();
                    p0.a = p1;
                    TextView textView = p0.b;
                    if (textView != null) {
                        textView.setText(p1.LIZ);
                    }
                    AnonymousClass1794 anonymousClass17942 = p0.a;
                    if (anonymousClass17942 != null && anonymousClass17942.LIZLLL) {
                        TextView textView2 = p0.b;
                        if (textView2 != null) {
                            textView2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086ffd));
                        }
                        TextView textView3 = p0.b;
                        if (textView3 != null) {
                            textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0603d9));
                        }
                    }
                    TextView textView4 = p0.b;
                    if (textView4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS55S0200000_43(p0, p1, 12));
                    }
                }
            });
            ArrayList arrayList = new ArrayList();
            AnonymousClass1794 anonymousClass1794 = new AnonymousClass1794();
            anonymousClass1794.LIZ = "我发起的";
            anonymousClass1794.LIZIZ = 0;
            anonymousClass1794.LIZJ = interactPkReserveView2;
            if (z && z5) {
                z2 = false;
            } else {
                z2 = true;
            }
            anonymousClass1794.LIZLLL = z2;
            arrayList.add(anonymousClass1794);
            AnonymousClass1794 anonymousClass17942 = new AnonymousClass1794();
            anonymousClass17942.LIZ = "对方发起的";
            anonymousClass17942.LIZIZ = 1;
            anonymousClass17942.LIZJ = interactPkReserveView2;
            if (z && z5) {
                z3 = true;
            } else {
                z3 = false;
            }
            anonymousClass17942.LIZLLL = z3;
            arrayList.add(anonymousClass17942);
            RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(interactPkReserveView2, R.id.vq0);
            C849740XEz c849740XEz2 = interactPkReserveView2.b;
            C210229178m c210229178m = null;
            if (c849740XEz2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabAdapter");
                c849740XEz2 = null;
            }
            recyclerView.setAdapter(c849740XEz2);
            recyclerView.setLayoutManager(new SSLinearLayoutManager(interactPkReserveView2.getContext(), 0));
            recyclerView.setVisibility(0);
            C849740XEz c849740XEz3 = interactPkReserveView2.b;
            if (c849740XEz3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabAdapter");
                c849740XEz3 = null;
            }
            c849740XEz3.setItems(arrayList);
            C849740XEz c849740XEz4 = interactPkReserveView2.b;
            if (c849740XEz4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabAdapter");
                c849740XEz4 = null;
            }
            c849740XEz4.notifyDataSetChanged();
            interactPkReserveView2.e = new LinkedList<>();
            C849740XEz c849740XEz5 = new C849740XEz();
            interactPkReserveView2.a = c849740XEz5;
            c849740XEz5.LLLLJI(C210150175l.class, new C210234178r());
            C849740XEz c849740XEz6 = interactPkReserveView2.a;
            if (c849740XEz6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c849740XEz6 = null;
            }
            c849740XEz6.LLLLJI(C210228178l.class, new C0XF0<C210228178l, C210225178i>() { // from class: X.178c
                @Override // X.C0XF0
                public final void LJI(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d0b, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C210225178i(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                /* JADX WARN: Removed duplicated region for block: B:120:0x0264  */
                @Override // X.C0XF0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r17, X.C210228178l r18) {
                    /*
                        Method dump skipped, instructions count: 634
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C210219178c.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
                }
            });
            RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(interactPkReserveView2, R.id.recycler_view);
            if (recyclerView2 != null) {
                C849740XEz c849740XEz7 = interactPkReserveView2.a;
                if (c849740XEz7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c849740XEz7 = null;
                }
                recyclerView2.setAdapter(c849740XEz7);
                recyclerView2.setVisibility(0);
                recyclerView2.setLayoutManager(new SSLinearLayoutManager(interactPkReserveView2.getContext(), 1));
                recyclerView2.addOnScrollListener(new ASListenerS31S0100000_43(interactPkReserveView2, 6));
            }
            if (C1641000shD.LIZ()) {
                i = R.id.uf3;
            } else {
                i = R.id.uf4;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(interactPkReserveView2, i);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            interactPkReserveView2.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            C849740XEz c849740XEz8 = interactPkReserveView2.a;
            if (c849740XEz8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c849740XEz8 = null;
            }
            LinkedList<Object> linkedList = interactPkReserveView2.e;
            if (linkedList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordList");
                linkedList = null;
            }
            c849740XEz8.setItems(linkedList);
            C849740XEz c849740XEz9 = interactPkReserveView2.a;
            if (c849740XEz9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c849740XEz9 = null;
            }
            c849740XEz9.notifyDataSetChanged();
            if (z) {
                if (z5) {
                    InteractPkReserveView.E1(1, z6);
                    C210229178m c210229178m2 = interactPkReserveView2.c;
                    if (c210229178m2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        c210229178m2 = null;
                    }
                    Disposable disposable = c210229178m2.LIZIZ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    c210229178m2.LIZJ = 1;
                    c210229178m2.LIZLLL = "";
                } else {
                    InteractPkReserveView.E1(0, z6);
                }
                C210229178m c210229178m3 = interactPkReserveView2.c;
                if (c210229178m3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                } else {
                    c210229178m = c210229178m3;
                }
                c210229178m.LIZ();
                interactPkReserveView2.setVisibility(0);
            }
        }
    }

    @Override // X.InterfaceC20867616eV
    public final void wt(int i, IBattleRecord battleRecord, int i2) {
        C173U c173uLJJJ;
        C173U c173uLJJJ2;
        AbstractC210237178u abstractC210237178u;
        Intrinsics.checkNotNullParameter(battleRecord, "battleRecord");
        if (this.c.getCurrentRoom() != null && (c173uLJJJ = C20901916k2.LJJJ()) != null && c173uLJJJ.LIZJ(i, 0, C1639270seQ.LIZ(this.c.getCurrentRoom().getOwner())) && (c173uLJJJ2 = C20901916k2.LJJJ()) != null && c173uLJJJ2.LIZ(i, C1639270seQ.LIZ(this.c.getCurrentRoom().getOwner())) && (abstractC210237178u = (AbstractC210237178u) this.e) != null) {
            this.c.getCurrentRoom().getId();
            abstractC210237178u.LJIIIZ(i, battleRecord, i2, battleRecord.getPlayMode());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Integer num;
        IBattleActivityPKConfig iBattleActivityPKConfig;
        IBattleActivityPKConfig iBattleActivityPKConfig2;
        IText displayTabText;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewGroup viewGroup2 = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d39c1, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup3 = (ViewGroup) viewInflate;
        this.n = viewGroup3;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup3 = null;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.tv_title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119c64));
        if (this.p.length() > 0 && (iBattleActivityPKConfig = this.q) != null && iBattleActivityPKConfig.getDisplayTabText() != null && (iBattleActivityPKConfig2 = this.q) != null && (displayTabText = iBattleActivityPKConfig2.getDisplayTabText()) != null) {
            Spannable spannableJW = ((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).JW(displayTabText, "");
            ViewGroup viewGroup4 = this.n;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTopView");
                viewGroup4 = null;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.tv_title)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119c65, spannableJW));
        }
        ViewGroup viewGroup5 = this.n;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.iv_back), new ACListenerS80S0100000_43(this, 96));
        PluginProperty pluginProperty = new PluginProperty("live_pk_record_init_type", 0);
        if (this.s == 0 && (num = (Integer) pluginProperty.LIZ()) != null && num.intValue() == 0) {
            ViewGroup viewGroup6 = this.n;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTopView");
                viewGroup6 = null;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.tv_title)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062117));
        } else {
            ViewGroup viewGroup7 = this.n;
            if (viewGroup7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTopView");
                viewGroup7 = null;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id._3f5_res_0x7f0abf4d)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062117));
        }
        if (!AnonymousClass1701.LIZ.LIZJ()) {
            ViewGroup viewGroup8 = this.n;
            if (viewGroup8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTopView");
                viewGroup8 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id._3f5_res_0x7f0abf4d).setVisibility(8);
        } else {
            ViewGroup viewGroup9 = this.n;
            if (viewGroup9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTopView");
                viewGroup9 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id._3f5_res_0x7f0abf4d).setVisibility(0);
        }
        ViewGroup viewGroup10 = this.n;
        if (viewGroup10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup10 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.tv_title), new ACListenerS80S0100000_43(this, 76));
        ViewGroup viewGroup11 = this.n;
        if (viewGroup11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
        } else {
            viewGroup2 = viewGroup11;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._3f5_res_0x7f0abf4d), new ACListenerS80S0100000_43(this, 77));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bda, viewGroup, false);
    }

    @Override // X.AbstractC210102173p
    public final void FV(IRoom iRoom, ILinkInviteResult inviteResult, int i) {
        String str;
        String strLIZ;
        String inviteMode;
        Integer numValueOf;
        String str2;
        String strLIZ2;
        Map<String, String> mapLIZ;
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
        map.put("invitee_list", "history");
        map.put("is_recommend_list", "0");
        int iLJIILLIIL = 0;
        if (this.p.length() > 0) {
            str = "activity";
        } else {
            str = "routine";
        }
        map.put("pk_description", str);
        map.put("pk_activity_type", this.p);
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
        if (pkService == null || (inviteMode = pkService.getInviteMode()) == null || inviteMode.length() == 0) {
            inviteMode = "routine_pk";
        }
        map.put("invite_mode", inviteMode);
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI != null) {
            numValueOf = Integer.valueOf(iPKLinkBizDataServiceLJJJI.Z2());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            map.put("connection_type", "manual_link");
        } else {
            map.put("connection_type", "manual_pk");
        }
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI2 = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI2 != null) {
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
            String strA30 = iPKLinkBizDataServiceLJJJI2.A30(strLIZ3, idString);
            if (strA30 != null && strA30.length() != 0) {
                map.put("transform_reason", strA30);
            }
        }
        InterfaceC1647280srL pkService2 = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
        if (pkService2 != null && (theme = pkService2.getTheme()) != null && theme.length() != 0) {
            Intrinsics.checkNotNull(theme);
            map.put("theme", theme);
        }
        if (C270180Abd.LIZ(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getMultiInteractMode(), 32)) {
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
        if (c20926216nxLJIIJJI2 == null || (str2 = c20926216nxLJIIJJI2.LIZIZ) == null) {
            str2 = "";
        }
        map.put("source", str2);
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
        map.put("list_num", String.valueOf(i + 1));
        String eventTrackingInfo = inviteResult.getEventTrackingInfo();
        if (eventTrackingInfo != null && (mapLIZ = C0Q6H.LIZ(eventTrackingInfo)) != null) {
            map.putAll(mapLIZ);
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
}
