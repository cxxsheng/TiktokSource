package X;

import android.os.SystemClock;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderSliceModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability.EventDispatcher;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability.HeadAbilityManager;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability.PlayerBlockWrapper;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cqf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330460Cqf implements InterfaceC330720Cr5 {
    public final InterfaceC330720Cr5 a;
    public final /* synthetic */ HeadAbilityManager b;

    @Override // X.InterfaceC330490Cqi
    public final void LJIIIIZZ() {
        this.a.LJIIIIZZ();
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIJ(boolean z) {
        this.a.LJIIJ(z);
    }

    @Override // X.InterfaceC330720Cr5
    public final boolean LJIIL(InterfaceC330490Cqi listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.a.LJIIL(listener);
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIILJJIL() {
        this.a.LJIILJJIL();
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIILL() {
        this.a.LJIILL();
    }

    @Override // X.InterfaceC330720Cr5
    public final void LJIILLIIL(InterfaceC330490Cqi listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.LJIILLIIL(listener);
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIZILJ(int i, ImageInfo imageInfo, boolean z, int i2) {
        this.a.LJIIZILJ(i, imageInfo, z, i2);
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJ() {
        this.a.LJIJ();
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJJ(String str) {
        this.a.LJIJJ(str);
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJJLI() {
        this.a.LJIJJLI();
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJ() {
        this.a.LJJ();
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJI(int i) {
        this.a.LJJI(i);
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIJL(int i) {
        this.a.LJJIJL(i);
    }

    @Override // X.InterfaceC330490Cqi
    public final void onPause() {
        this.a.onPause();
    }

    @Override // X.InterfaceC330490Cqi
    public final void onResume() {
        this.a.onResume();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    @Override // X.InterfaceC330490Cqi
    public final void onDestroy() {
        this.a.onDestroy();
        C330320CqR c330320CqR = this.b.i;
        int size = c330320CqR.LIZIZ.size();
        for (int i = 0; i < size; i++) {
            PlayerBlockWrapper playerBlockWrapperValueAt = c330320CqR.LIZIZ.valueAt(i);
            playerBlockWrapperValueAt.LIZ(playerBlockWrapperValueAt.LIZIZ.LJI(), "quit", false);
            playerBlockWrapperValueAt.LIZLLL = true;
            PlayerBlock playerBlock = playerBlockWrapperValueAt.LIZ;
            playerBlock.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            InterfaceC329470Cp4 interfaceC329470Cp4 = playerBlock.a;
            if (interfaceC329470Cp4 != null) {
                interfaceC329470Cp4.LJ(jElapsedRealtime - playerBlock.y, playerBlock.getFromEntrance());
            }
            playerBlock.y = jElapsedRealtime;
            ?? r0 = playerBlock.f7025m;
            if (r0 != 0) {
                r0.release();
            }
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void LIZLLL(boolean z) {
        this.b.getClass();
        this.a.LIZLLL(z);
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJI(boolean z) {
        this.b.q = z;
        this.a.LJI(z);
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIFFI(boolean z) {
        float f;
        HeadAbilityManager headAbilityManager = this.b;
        headAbilityManager.z = false;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        headAbilityManager.A = f;
        this.a.LJJIFFI(z);
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJFF(float f) {
        HeadAbilityManager headAbilityManager = this.b;
        headAbilityManager.A = f;
        if (!headAbilityManager.z && f < 1.0f) {
            headAbilityManager.z = true;
            this.a.LJIJJLI();
        }
        if (this.b.z) {
            this.a.LJFF(f);
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void onPageSelected(final int i) {
        HeadAbilityManager headAbilityManager = this.b;
        if (headAbilityManager.d != i) {
            C331230Cru c331230Cru = headAbilityManager.k;
            c331230Cru.getClass();
            c331230Cru.LIZ("slide_product_main_picture", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("item_order", Integer.valueOf(i + 1))), true, true, "", c331230Cru.LIZ.getRecyclerView(), "a1.b8094.c0645.d057069", null);
        }
        final HeadAbilityManager headAbilityManager2 = this.b;
        headAbilityManager2.p = null;
        headAbilityManager2.y = true;
        headAbilityManager2.e = headAbilityManager2.d;
        headAbilityManager2.d = i;
        PdpTaskManager pdpTaskManager = headAbilityManager2.getAnchorV4VM().P2;
        C0D3Q c0d3q = new C0D3Q() { // from class: X.0Cqk
            @Override // X.C0D3Q
            public final void LIZLLL() {
                AnchorV4HeadV2VO anchorV4HeadV2VO = headAbilityManager2.g;
                if (anchorV4HeadV2VO != null && anchorV4HeadV2VO.getVideoData(i, null) != null) {
                    C331230Cru c331230Cru2 = headAbilityManager2.k;
                    c331230Cru2.getClass();
                    if (C333150Cv0.LIZIZ() && c331230Cru2.LIZ.LIZJ()) {
                        return;
                    }
                    c331230Cru2.LJIIIZ(null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        };
        TransmitHandler transmitHandler = PdpTaskManager.LJIIJ;
        pdpTaskManager.LJII(c0d3q, false);
        this.a.onPageSelected(i);
        this.b.LJIILIIL(i);
        final HeadAbilityManager headAbilityManager3 = this.b;
        headAbilityManager3.getAnchorV4VM().P2.LJII(new C0D3Q() { // from class: X.0Cqm
            @Override // X.C0D3Q
            public final void LIZLLL() {
                List<HeaderContentModel> cells;
                HeaderContentModel headerContentModel;
                HeaderSliceModel slice;
                AnchorV4HeadV2VO anchorV4HeadV2VO = headAbilityManager3.g;
                if (anchorV4HeadV2VO != null && (cells = anchorV4HeadV2VO.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, i)) != null && (slice = headerContentModel.getSlice()) != null) {
                    HeadAbilityManager headAbilityManager4 = headAbilityManager3;
                    if (!slice.getHasReportedShowEvent()) {
                        slice.setHasReportedShowEvent(true);
                        IAction showActions = slice.getShowActions();
                        if (showActions != null) {
                            headAbilityManager4.j.LIZLLL(showActions, headAbilityManager4.b, null);
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        }, false);
        this.b.y = false;
    }

    public C330460Cqf(HeadAbilityManager headAbilityManager, EventDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.b = headAbilityManager;
        this.a = dispatcher;
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJI(int i, Boolean bool) {
        if (!this.b.y) {
            this.a.LJIJI(i, null);
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJ(int i, boolean z) {
        this.b.r.put(Integer.valueOf(i), Boolean.valueOf(z));
        this.a.LJ(i, z);
    }
}
