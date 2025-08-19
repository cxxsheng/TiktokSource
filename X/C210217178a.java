package X;

import Y.ACListenerS19S0201000_43;
import Y.ACListenerS80S0100000_43;
import Y.AObjectS14S0000000_4;
import Y.AObjectS31S0000000_23;
import Y.ARunnableS379S0100000_43;
import Y.ASListenerS31S0100000_43;
import android.os.Bundle;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkUserBanSettingDialog;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTagsContainerView;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchManager;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdk.link.model.IBattleRecordsResponse;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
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

/* renamed from: X.178a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210217178a extends AbstractC210102173p implements InterfaceC20867616eV, InterfaceC20876616fx {
    public static final /* synthetic */ int F = 0;
    public final Lazy A;
    public final Lazy B;
    public boolean C;
    public boolean D;
    public boolean E;
    public Map<Integer, View> f = new LinkedHashMap();
    public String g;
    public PkUserBanSettingDialog h;
    public DataCenter j;
    public IRoom k;
    public final TransmitHandler l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4399m;
    public boolean n;
    public int o;
    public ViewGroup p;
    public AnonymousClass1792 q;
    public C849740XEz r;
    public LinkedList<Object> s;

    /* renamed from: t, reason: collision with root package name */
    public View f4400t;
    public boolean u;
    public String v;
    public IBattleActivityPKConfig w;
    public InterfaceC20984416xL x;
    public CharSequence y;
    public Function1<? super CharSequence, Unit> z;

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/fragment/InteractPkRecordFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractPkRecordFragment";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        return "";
    }

    @Override // X.AnonymousClass1754
    public final ViewGroup BV() {
        ViewGroup viewGroup = this.p;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            return null;
        }
        return viewGroup;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.l, null);
        T t2 = this.e;
        if (t2 != 0) {
            t2.LIZIZ();
        }
    }

    public C210217178a() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "InteractPkRecordFragment_<init>_mHandler");
        this.l = transmitHandler;
        this.f4399m = true;
        this.v = "";
        this.A = LazyKt__LazyJVMKt.lazy(new AObjectS31S0000000_23(11));
        this.B = LazyKt__LazyJVMKt.lazy(new AObjectS14S0000000_4(6));
        this.D = true;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC210237178u abstractC210237178u = (AbstractC210237178u) this.e;
        if (abstractC210237178u != null) {
            abstractC210237178u.LJIIL();
        }
        LinkedList<Object> linkedList = this.s;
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
        AnonymousClass1792 anonymousClass1792 = this.q;
        if (anonymousClass1792 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
            anonymousClass1792 = null;
        }
        anonymousClass1792.LIZJ();
        if (this.f4399m) {
            AbstractC210237178u abstractC210237178u = (AbstractC210237178u) this.e;
            if (abstractC210237178u != null) {
                abstractC210237178u.LJIIJ(0, true);
            }
            this.f4399m = false;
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
        String str;
        String str2;
        HashMap map = new HashMap();
        if (this.v.length() > 0) {
            str = "activity";
        } else {
            str = "routine";
        }
        map.put("pk_description", str);
        if (this.v.length() > 0) {
            str2 = this.v;
        } else {
            str2 = "";
        }
        map.put("pk_activity_type", str2);
        map.put("anchor_connect_status", "0");
        map.put("room_status", "live");
        String str3 = this.g;
        if (str3 != null) {
            map.put("source", str3);
        }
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
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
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
                    interfaceC20946916rILJJIL.LJFF(this.c.getCurrentRoom().getId(), this.x, PkAutoMatchManager.AutoMatchRequestSource.FromRecordList, null);
                }
                HashMap map2 = new HashMap();
                map2.put("is_oncemore", "0");
                map2.put("connection_type", "random_pk");
                if (this.v.length() > 0) {
                    str = "activity";
                }
                map2.put("pk_description", str);
                map2.put("pk_activity_type", this.v);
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
        if (this.f4399m && z) {
            this.l.post(new ARunnableS379S0100000_43(this, 19));
            this.f4399m = false;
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4  */
    @Override // X.InterfaceC20867616eV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void OB(com.bytedance.android.livesdk.link.model.IBattleRecord r7) {
        /*
            r6 = this;
            if (r7 == 0) goto Laf
            com.bytedance.android.live.revlink.impl.pk.dialog.PkUserBanSettingDialog r1 = r6.h
            if (r1 == 0) goto Lf
            boolean r0 = r1.isVisible()
            if (r0 == 0) goto Lf
            r1.dismiss()
        Lf:
            com.bytedance.android.livesdk.link.model.IBattleUserInfo r0 = r7.getBattleUserInfo()
            r5 = 0
            if (r0 == 0) goto Lb0
            com.bytedance.android.livesdk.link.model.IBaseUserInfo r0 = r0.getUserInfo()
            if (r0 == 0) goto Lb0
            java.lang.String r4 = r0.getUserId()
            if (r4 == 0) goto Lb1
            T extends X.1762 r0 = r6.e
            X.178u r0 = (X.AbstractC210237178u) r0
            if (r0 == 0) goto Lb1
            X.179U r3 = r0.LJFF(r4)
        L2c:
            X.178x r2 = com.bytedance.android.live.revlink.impl.pk.dialog.PkUserBanSettingDialog.Companion
            X.067i r0 = X.InterfaceC15980067j.LJJLIL
            r0.getClass()
            X.07bQ r1 = X.C15979067i.LIZ()
            java.lang.Class<X.0sjM> r0 = X.InterfaceC1642330sjM.class
            X.0frc r0 = X.C1486800ogV.LJ(r1, r0)
            X.0sjM r0 = (X.InterfaceC1642330sjM) r0
            if (r0 == 0) goto L45
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r5 = r0.k6()
        L45:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r6.j
            r2.getClass()
            com.bytedance.android.live.revlink.impl.pk.dialog.PkUserBanSettingDialog r2 = X.C210240178x.LIZ(r5, r0, r7, r3)
            android.content.Context r0 = r6.getContext()
            androidx.fragment.app.FragmentActivity r0 = X.C1295704vQ.LIZIZ(r0)
            if (r0 == 0) goto L63
            androidx.fragment.app.FragmentManager r1 = r0.getSupportFragmentManager()
            if (r1 == 0) goto L63
            java.lang.String r0 = com.bytedance.android.live.revlink.impl.pk.dialog.PkUserBanSettingDialog.TAG
            r2.show(r1, r0)
        L63:
            r6.h = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r1 = java.lang.String.valueOf(r4)
            java.lang.String r0 = "feedback_anchor_id"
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
            r0.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
            if (r3 == 0) goto Lb4
            X.16eR r3 = (X.InterfaceC20867216eR) r3
            java.util.Map<java.lang.String, java.lang.String> r2 = r4.LIZ
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.lang.String r0 = "livesdk_pk_record_feedback_entry_click"
            r3.LLIZLLLIL(r0, r1, r2)
        Laf:
            return
        Lb0:
            r4 = r5
        Lb1:
            r3 = r5
            goto L2c
        Lb4:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210217178a.OB(com.bytedance.android.livesdk.link.model.IBattleRecord):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void IV(com.bytedance.android.livesdk.link.model.IBattleRecordsResponse r16) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210217178a.IV(com.bytedance.android.livesdk.link.model.IBattleRecordsResponse):void");
    }

    @Override // X.AbstractC210102173p
    public final void GV(int i, Throwable th) throws JSONException {
        if (!this.mStatusViewValid) {
            return;
        }
        AnonymousClass1792 anonymousClass1792 = this.q;
        View view = null;
        if (anonymousClass1792 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
            anonymousClass1792 = null;
        }
        anonymousClass1792.LIZ(1);
        IV(null);
        View view2 = this.f4400t;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
        } else {
            view = view2;
        }
        view.setVisibility(8);
        C1442730nXQ.LJ(getContext(), th);
    }

    @Override // X.AbstractC210102173p
    public final void HV(IBattleRecordsResponse iBattleRecordsResponse, int i) throws JSONException {
        if (!this.mStatusViewValid) {
            return;
        }
        AnonymousClass1792 anonymousClass1792 = this.q;
        View view = null;
        if (anonymousClass1792 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
            anonymousClass1792 = null;
        }
        anonymousClass1792.LIZ(0);
        IV(iBattleRecordsResponse);
        View view2 = this.f4400t;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
        } else {
            view = view2;
        }
        view.setVisibility(8);
        if (!this.u) {
            if (this.D) {
                JV();
            }
            this.u = true;
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.f4400t;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
            view2 = null;
        }
        view2.setVisibility(0);
        this.s = new LinkedList<>();
        C849740XEz c849740XEz = new C849740XEz();
        this.r = c849740XEz;
        c849740XEz.LLLLJI(C210150175l.class, new C210234178r());
        C849740XEz c849740XEz2 = this.r;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c849740XEz2 = null;
        }
        final AnonymousClass1792 anonymousClass1792 = this.q;
        if (anonymousClass1792 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteListMonitor");
            anonymousClass1792 = null;
        }
        final AbstractC210237178u abstractC210237178u = (AbstractC210237178u) this.e;
        c849740XEz2.LLLLJI(C210238178v.class, new C0XF0<C210238178v, C210223178g>(anonymousClass1792, this, abstractC210237178u) { // from class: X.178e
            public final AnonymousClass1792 b;
            public final InterfaceC20867616eV c;
            public final AbstractC210237178u d;

            /* JADX WARN: Removed duplicated region for block: B:108:0x0397  */
            /* JADX WARN: Removed duplicated region for block: B:128:0x0433  */
            /* JADX WARN: Removed duplicated region for block: B:143:0x047f  */
            /* JADX WARN: Removed duplicated region for block: B:172:0x053d  */
            /* JADX WARN: Removed duplicated region for block: B:173:0x054d  */
            /* JADX WARN: Removed duplicated region for block: B:190:0x05a2  */
            /* JADX WARN: Removed duplicated region for block: B:206:0x0600  */
            /* JADX WARN: Removed duplicated region for block: B:228:0x06eb  */
            /* JADX WARN: Removed duplicated region for block: B:254:0x07bd  */
            /* JADX WARN: Removed duplicated region for block: B:267:0x07e5  */
            /* JADX WARN: Removed duplicated region for block: B:269:0x07ea  */
            /* JADX WARN: Removed duplicated region for block: B:291:0x0873  */
            /* JADX WARN: Removed duplicated region for block: B:292:0x087a  */
            /* JADX WARN: Removed duplicated region for block: B:293:0x087d  */
            /* JADX WARN: Removed duplicated region for block: B:297:0x088f  */
            /* JADX WARN: Removed duplicated region for block: B:299:0x0897  */
            /* JADX WARN: Removed duplicated region for block: B:300:0x089a  */
            /* JADX WARN: Removed duplicated region for block: B:302:0x08a0  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x017a  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x01af  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x034a  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x0357  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x035a  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x035d  */
            @Override // X.C0XF0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r27, X.C210238178v r28) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 2223
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C210221178e.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
            }

            @Override // X.C0XF0
            public final void LJI(RecyclerView.ViewHolder viewHolder) {
                C210223178g holder = (C210223178g) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.f = null;
                CompositeDisposable compositeDisposable = holder.g;
                if (compositeDisposable != null) {
                    compositeDisposable.dispose();
                }
                holder.g = null;
                ((PkTagsContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.zz5)).c = 0;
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
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams2;
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d09, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                float fLJJI = C1621630sBy.LJJI() / C1621630sBy.LIZJ(375.0f);
                if (fLJJI <= 1.0f) {
                    if (fLJJI < 0.6666667f) {
                        fLJJI = 0.6666667f;
                    }
                    ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v6a).getLayoutParams();
                    layoutParams.width = (int) (C1621630sBy.LIZJ(44.0f) * fLJJI);
                    layoutParams.height = (int) (C1621630sBy.LIZJ(24.0f) * fLJJI);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._10u_res_0x7f0ab5f9)).setTextSize(0, C1621630sBy.LIZJ(10.0f) * fLJJI);
                    LJII((int) (C1621630sBy.LIZJ(61.0f) * fLJJI), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kkp));
                    LJII((int) (C1621630sBy.LIZJ(5.0f) * fLJJI), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ma2));
                    LJII((int) (C1621630sBy.LIZJ(4.0f) * fLJJI), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zz5));
                    int iLIZJ = (int) (C1621630sBy.LIZJ(8.0f) * fLJJI);
                    ViewGroup.LayoutParams layoutParams2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2h7_res_0x7f0ab952).getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams2.rightMargin = iLIZJ;
                    }
                    int iLIZJ2 = (int) (C1621630sBy.LIZJ(16.0f) * fLJJI);
                    ViewGroup.LayoutParams layoutParams3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xaq).getLayoutParams();
                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                        marginLayoutParams.rightMargin = iLIZJ2;
                    }
                }
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
                return new C210223178g(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.d);
            }

            {
                Intrinsics.checkNotNullParameter(this, "listener");
                this.b = anonymousClass1792;
                this.c = this;
                this.d = abstractC210237178u;
            }
        });
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        C849740XEz c849740XEz3 = this.r;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c849740XEz3 = null;
        }
        recyclerView.setAdapter(c849740XEz3);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setLayoutManager(new SSLinearLayoutManager(getContext(), 1));
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setItemViewCacheSize(8);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setItemAnimator(null);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).addOnScrollListener(new ASListenerS31S0100000_43(this, 9));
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS19S0201000_43(this, i, view4, 1));
            i = i2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.bmq), new ACListenerS80S0100000_43(this, 95));
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119c66);
        this.y = strLJJIII;
        Function1<? super CharSequence, Unit> function1 = this.z;
        if (function1 != null) {
            function1.invoke(strLJJIII);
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

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        IBattleActivityPKConfig iBattleActivityPKConfig;
        IBattleActivityPKConfig iBattleActivityPKConfig2;
        IText displayTabText;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewGroup viewGroup2 = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d39c0, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup3 = (ViewGroup) viewInflate;
        this.p = viewGroup3;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup3 = null;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.tv_title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119c64));
        if (this.v.length() > 0 && (iBattleActivityPKConfig = this.w) != null && iBattleActivityPKConfig.getDisplayTabText() != null && (iBattleActivityPKConfig2 = this.w) != null && (displayTabText = iBattleActivityPKConfig2.getDisplayTabText()) != null) {
            Spannable spannableJW = ((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).JW(displayTabText, "");
            ViewGroup viewGroup4 = this.p;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTopView");
                viewGroup4 = null;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.tv_title)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119c65, spannableJW));
        }
        ViewGroup viewGroup5 = this.p;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.iv_back), new ACListenerS80S0100000_43(this, 88));
        ViewGroup viewGroup6 = this.p;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
        } else {
            viewGroup2 = viewGroup6;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._1_1_res_0x7f0ab7e1), new ACListenerS80S0100000_43(this, 89));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bc5, viewGroup, false);
        if (C1641000shD.LIZ()) {
            i = R.id.uf3;
        } else {
            i = R.id.uf4;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.f4400t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.AbstractC210102173p
    public final void FV(IRoom iRoom, ILinkInviteResult inviteResult, int i) {
        String str;
        String strLIZ;
        String inviteMode;
        String str2;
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
        map.put("invitee_list", "history");
        map.put("is_recommend_list", "0");
        int iLJIILLIIL = 0;
        if (this.v.length() > 0) {
            str = "activity";
        } else {
            str = "routine";
        }
        map.put("pk_description", str);
        map.put("pk_activity_type", this.v);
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
