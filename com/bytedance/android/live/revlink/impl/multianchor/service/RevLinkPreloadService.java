package com.bytedance.android.live.revlink.impl.multianchor.service;

import X.AnonymousClass1700;
import X.C04S6;
import X.C07Y1;
import X.C0POM;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C170G;
import X.C171L;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C183P;
import X.C183Q;
import X.C20885116hK;
import X.C20885316hM;
import X.C20888216hp;
import X.C20891016iH;
import X.C20901916k2;
import X.C20905416kb;
import X.C20924616nh;
import X.C20954216sT;
import X.C21223317um;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC20885016hJ;
import X.InterfaceC20891116iI;
import X.InterfaceC20891216iJ;
import X.InterfaceC20891316iK;
import X.InterfaceC20905916kg;
import X.InterfaceC20954416sV;
import Y.AObjectS1S0100100_43;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class RevLinkPreloadService implements C04S6, InterfaceC20891116iI {
    public static final List<Long> LJIJJLI = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{6L, 2L});
    public Map<String, String> LIZ;
    public long LIZIZ;
    public ExtraResponse<IAnchorLinkUserList, Extra> LIZJ;
    public ExtraResponse<IAnchorLinkUserList, Extra> LIZLLL;
    public long LJ;
    public long LJFF;
    public Disposable LJI;
    public Disposable LJII;
    public final CompositeDisposable LJIIIIZZ = new CompositeDisposable();
    public InterfaceC20891316iK LJIIIZ;
    public InterfaceC20891216iJ LJIIJ;
    public InterfaceC20954416sV LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public C17MI LJIJJ;

    @Override // X.InterfaceC20891116iI
    public final void LIZJ() {
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
    }

    @Override // X.InterfaceC20891116iI
    public final boolean LJFF() {
        if (this.LJIJJ != null) {
            return true;
        }
        return false;
    }

    @Override // X.C04S6
    public final void detach() {
        InterfaceC1702406ep<InterfaceC20885016hJ> interfaceC1702406epZk1;
        InterfaceC20885016hJ value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadWidget detach for channelID: ");
        sb.append(this.LJIILJJIL);
        sb.append(" roomID: ");
        sb.append(this.LJIILL);
        C21223317um.LIZJ(4, "MultiLinkPreloadWidget", StringBuilderCache.release(sb), null);
        this.LIZJ = null;
        this.LIZLLL = null;
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = false;
        this.LJIILIIL = false;
        this.LJIILJJIL = 0L;
        this.LJIILLIIL = 0L;
        this.LJIIZILJ = 0L;
        this.LJIJ = 0L;
        this.LJIJI = 0L;
        this.LJIIIIZZ.clear();
        C20885316hM c20885316hM = C20885116hK.d;
        Long lValueOf = Long.valueOf(this.LJIILL);
        c20885316hM.getClass();
        C20885116hK c20885116hKLIZ = C20885316hM.LIZ(lValueOf);
        if (c20885116hKLIZ != null && (interfaceC1702406epZk1 = c20885116hKLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            value.LIZ("detach");
        }
        Disposable disposable2 = this.LJII;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        C17MI c17mi = this.LJIJJ;
        if (c17mi != null) {
            c17mi.dispose();
        }
        this.LJIJJ = null;
    }

    @Override // X.InterfaceC20891116iI
    public final void LIZIZ() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        C17NE<?> c17neM8;
        String strLIZ;
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI == null) {
            return;
        }
        AnonymousClass1700 anonymousClass1700 = AnonymousClass1700.LIZ;
        anonymousClass1700.getClass();
        ReadOnlyProperty readOnlyProperty = AnonymousClass1700.LJ;
        KProperty<?>[] kPropertyArr = AnonymousClass1700.LIZIZ;
        if (((Boolean) readOnlyProperty.getValue(anonymousClass1700, kPropertyArr[2])).booleanValue() && ((Boolean) AnonymousClass1700.LJI.getValue(anonymousClass1700, kPropertyArr[4])).booleanValue() && this.LIZIZ == 2) {
            Map<String, String> map = this.LIZ;
            C07Y1 c07y1 = new C07Y1(C20954216sT.LIZ(anonymousClass1700.LIZJ()).LJ());
            C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
            String str6 = "0";
            c07y1LIZLLL.LIZIZ("load_source", "0");
            c07y1LIZLLL.LIZIZ("from_type", "RoomSyncLoad");
            if (!anonymousClass1700.LJ()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            c07y1LIZLLL.LIZIZ("control_native_enable", str);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    c07y1LIZLLL.LIZIZ(entry.getKey(), entry.getValue());
                }
            }
            AnonymousClass1700 anonymousClass17002 = AnonymousClass1700.LIZ;
            anonymousClass17002.getClass();
            ReadOnlyProperty readOnlyProperty2 = AnonymousClass1700.LJJIIZI;
            KProperty<?>[] kPropertyArr2 = AnonymousClass1700.LIZIZ;
            if (!((Boolean) readOnlyProperty2.getValue(anonymousClass17002, kPropertyArr2[29])).booleanValue()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c07y1LIZLLL.LIZIZ("live_pk_enable_double_lynx_mic", str2);
            if (!((Boolean) AnonymousClass1700.LJJIJIIJIL.getValue(anonymousClass17002, kPropertyArr2[32])).booleanValue()) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            c07y1LIZLLL.LIZIZ("live_pk_enable_lynx_double_link_score", str3);
            if (!((Boolean) AnonymousClass1700.LJJIJLIJ.getValue(anonymousClass17002, kPropertyArr2[35])).booleanValue()) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            c07y1LIZLLL.LIZIZ("live_pk_enable_lynx_interact_comment", str4);
            if (!anonymousClass17002.LJI()) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            c07y1LIZLLL.LIZIZ("live_revenue_interact_dynamic_data_format", str5);
            if (C170G.LIZ) {
                str6 = ProfileManager.VERSION;
            }
            c07y1LIZLLL.LIZIZ("support_nine_linker", str6);
            if (((Boolean) AnonymousClass1700.LJIIZILJ.getValue(anonymousClass17002, kPropertyArr2[15])).booleanValue() && ((strLIZ = c07y1LIZLLL.LIZ("business_type")) == null || StringsKt__StringsKt.isBlank(strLIZ))) {
                c07y1LIZLLL.LIZIZ("business_type", "rev_link");
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (((Boolean) AnonymousClass1700.LJJ.getValue(anonymousClass17002, kPropertyArr2[21])).booleanValue()) {
                this.LJIJJ = ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(contextLJI, c07y1.LIZJ(), new AObjectS1S0100100_43(jElapsedRealtime, this, 7));
            } else {
                this.LJIJJ = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(contextLJI, c07y1.LIZJ(), new AObjectS1S0100100_43(jElapsedRealtime, this, 8));
            }
            C17MI c17mi = this.LJIJJ;
            if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                c17neM8.load();
            }
        }
    }

    @Override // X.InterfaceC20891116iI
    public final void LJI(C171L listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIJJI = listener;
        C17MI c17mi = this.LJIJJ;
        if (c17mi == null) {
            listener.LIZ();
            return;
        }
        c17mi.Md();
        listener.LIZIZ(c17mi);
        this.LJIJJ = null;
    }

    @Override // X.InterfaceC20891116iI
    public final void LJII(C20891016iH listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIJ = listener;
        ExtraResponse<IAnchorLinkUserList, Extra> extraResponse = this.LIZLLL;
        if (extraResponse != null) {
            listener.LIZIZ(this.LJIJI, this.LJIIZILJ, extraResponse, true);
            this.LIZLLL = null;
            this.LJIIZILJ = 0L;
            this.LJIJI = 0L;
        }
    }

    @Override // X.InterfaceC20891116iI
    public final void LJIIIIZZ(InterfaceC20891316iK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIIZ = listener;
        ExtraResponse<IAnchorLinkUserList, Extra> extraResponse = this.LIZJ;
        if (extraResponse != null) {
            listener.LIZJ(this.LJIJ, this.LJIILLIIL, extraResponse, true);
            this.LIZJ = null;
            this.LJIILLIIL = 0L;
            this.LJIJ = 0L;
        }
    }

    @Override // X.C04S6
    public final void LIZ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadWidget attach for channelID: ");
        sb.append(this.LJIILJJIL);
        sb.append(" roomID: ");
        sb.append(j);
        C21223317um.LIZJ(4, "MultiLinkPreloadWidget", StringBuilderCache.release(sb), null);
        this.LJIILL = j;
        Pair pairLIZ = C183P.LIZ(RevLinkPreloadService$attach$1.INSTANCE);
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiLinkPreloadWidget");
        sb2.append(j);
        C183Q.LIZ(StringBuilderCache.release(sb2), c1627510sLS);
        C0POM c0pom = (C0POM) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c0pom.b.LIZ(c0pom, C0POM.c[0])).LIZLLL(this);
        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.LJIIIIZZ);
    }

    public final void LJIIJ(long j) {
        C17MI c17mi;
        C20924616nh c20924616nhLJIILLIIL;
        int iP70;
        InterfaceC20905916kg interfaceC20905916kgLJII;
        AnonymousClass1700 anonymousClass1700 = AnonymousClass1700.LIZ;
        anonymousClass1700.getClass();
        if (((Boolean) AnonymousClass1700.LJIIJJI.getValue(anonymousClass1700, AnonymousClass1700.LIZIZ[9])).booleanValue() && (c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL()) != null) {
            C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
            if (c20905416kbLJJJJL != null && (interfaceC20905916kgLJII = c20905416kbLJJJJL.LJII()) != null) {
                iP70 = interfaceC20905916kgLJII.P70();
            } else {
                iP70 = 0;
            }
            C20924616nh.LJIIL(c20924616nhLJIILLIIL, iP70, SystemClock.elapsedRealtime() - j, 1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load success time = ");
        sb.append(SystemClock.elapsedRealtime() - j);
        C21223317um.LIZLLL("RevLinkPreloadWidget", StringBuilderCache.release(sb));
        C21223317um.LIZLLL("RevLinkPreloadWidget", "lynx load success ");
        InterfaceC20954416sV interfaceC20954416sV = this.LJIIJJI;
        if (interfaceC20954416sV != null && (c17mi = this.LJIJJ) != null) {
            c17mi.Md();
            interfaceC20954416sV.LIZIZ(c17mi);
            this.LJIJJ = null;
        }
    }

    public final void LJIIIZ(String str, String str2) {
        String str3 = str;
        C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
        if (c20924616nhLJIILLIIL != null) {
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            if (str2 != null) {
                str4 = str2;
            }
            C20924616nh.LJIILJJIL(c20924616nhLJIILLIIL, "link_dynamic_central_load_failed", str3, str4, 0, 0, 24);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx load error errMsg = ");
        sb.append(str2);
        C21223317um.LIZJ(4, "RevLinkPreloadWidget", StringBuilderCache.release(sb), null);
        InterfaceC20954416sV interfaceC20954416sV = this.LJIIJJI;
        if (interfaceC20954416sV != null) {
            interfaceC20954416sV.LIZ();
        }
    }

    @Override // X.InterfaceC20891116iI
    public final boolean LIZLLL(long j, long j2, long j3, boolean z) {
        if (j != this.LJIILL || j2 != this.LJIILJJIL) {
            return false;
        }
        long j4 = j3 - this.LJ;
        C20888216hp c20888216hp = C20888216hp.LIZ;
        c20888216hp.getClass();
        if (j4 > ((Number) C20888216hp.LJII.getValue(c20888216hp, C20888216hp.LIZIZ[5])).longValue()) {
            return false;
        }
        if (z) {
            if (this.LIZJ == null && !this.LJIIL) {
                return false;
            }
        } else if (this.LIZLLL == null && !this.LJIILIIL) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x028e  */
    @Override // X.C04S6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.content.Context r27, final long r28, final long r30, java.lang.String r32, long r33, java.lang.String r35, java.util.Map<java.lang.String, java.lang.String> r36) {
        /*
            Method dump skipped, instructions count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.service.RevLinkPreloadService.LJ(android.content.Context, long, long, java.lang.String, long, java.lang.String, java.util.Map):void");
    }
}
