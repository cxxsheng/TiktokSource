package X;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739260SsT {
    public C739290SsW LIZ;
    public final C735700Smj LIZIZ;
    public final C735700Smj LIZJ;
    public final TransmitHandler LIZLLL;
    public final RunnableC739280SsV LJ;
    public InterfaceC739300SsX LJFF;

    public final void LIZ() {
        QmiHandler.removeCallbacks2(this.LIZLLL, this.LJ);
        this.LJ.run();
    }

    public C739260SsT(ConstraintLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        InterfaceC735720Sml interfaceC735720Sml = new InterfaceC735720Sml() { // from class: X.0SsU
            @Override // X.InterfaceC735720Sml
            public final void LIZIZ(BubbleItemType itemType) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
            }

            @Override // X.InterfaceC735720Sml
            public final void LIZJ() {
            }

            @Override // X.InterfaceC735720Sml
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC735720Sml
            public final void LIZ(BubbleItemType itemType) {
                String str;
                InterfaceC739300SsX interfaceC739300SsX;
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                C739260SsT c739260SsT = this.LIZ;
                C739290SsW c739290SsW = c739260SsT.LIZ;
                if (c739290SsW == null || (str = c739290SsW.LIZ) == null || (interfaceC739300SsX = c739260SsT.LJFF) == null) {
                    return;
                }
                if (itemType == BubbleItemType.DELETE) {
                    interfaceC739300SsX.LIZIZ(str);
                } else if (itemType == BubbleItemType.EDIT) {
                    interfaceC739300SsX.LIZ(str);
                }
            }
        };
        this.LIZIZ = new C735700Smj(container, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC735680Smh[]{new InterfaceC735680Smh() { // from class: X.0SsH
            @Override // X.InterfaceC735680Smh
            public final int LIZ() {
                return R.drawable.__res_0x7f0828c8;
            }

            @Override // X.InterfaceC735680Smh
            public final int LIZIZ() {
                return R.string.__res_0x7f1129bd;
            }

            @Override // X.InterfaceC735680Smh
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC735680Smh
            public final BubbleItemType getItemType() {
                return BubbleItemType.EDIT;
            }
        }, new InterfaceC735680Smh() { // from class: X.0SsJ
            @Override // X.InterfaceC735680Smh
            public final int LIZ() {
                return R.drawable.__res_0x7f0828c7;
            }

            @Override // X.InterfaceC735680Smh
            public final int LIZIZ() {
                return R.string.__res_0x7f11230c;
            }

            @Override // X.InterfaceC735680Smh
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC735680Smh
            public final BubbleItemType getItemType() {
                return BubbleItemType.DELETE;
            }
        }}), interfaceC735720Sml);
        this.LIZJ = new C735700Smj(container, CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC735680Smh() { // from class: X.0SsI
            @Override // X.InterfaceC735680Smh
            public final int LIZ() {
                return R.drawable.__res_0x7f0828c7;
            }

            @Override // X.InterfaceC735680Smh
            public final int LIZIZ() {
                return R.string.__res_0x7f11230c;
            }

            @Override // X.InterfaceC735680Smh
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC735680Smh
            public final BubbleItemType getItemType() {
                return BubbleItemType.DELETE;
            }
        }), interfaceC735720Sml);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LayerBubbleManager_<init>_mHandler");
        this.LIZLLL = transmitHandler;
        this.LJ = new RunnableC739280SsV(this);
    }
}
