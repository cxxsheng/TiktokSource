package X;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.SeatAnimationView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper;
import com.bytedance.android.livesdk.chatroom.ui.DynamicEmojiView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pt8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663230Pt8 extends C663160Pt1 {
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f1977m;
    public boolean n;

    @Override // X.C663160Pt1, X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3def;
    }

    @Override // X.C663160Pt1, X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkHamletMainUserAnimLayer";
    }

    @Override // X.C663160Pt1, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._5av_res_0x7f0acb1c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._5e0_res_0x7f0acbc2);
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(32);
        LJJIII(iLJIIJ, iLJIIJ);
        LJJIFFI().setEmojiCallback(new InterfaceC663270PtC() { // from class: X.0Pt9
            @Override // X.InterfaceC663270PtC
            public void onEmojiAnimEvent(AbstractC659210Pme event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C659190Pmc) {
                    C663230Pt8 c663230Pt8 = this.a;
                    if (c663230Pt8.n) {
                        c663230Pt8.LJJIII(c663230Pt8.l, c663230Pt8.f1977m);
                    }
                }
            }
        });
    }

    public final void LJJIII(int i, int i2) {
        boolean z;
        List<Integer> list;
        boolean zBooleanValue;
        boolean z2;
        C0CCE value;
        C0CCE value2;
        C0C5M c0c5mLJJIII;
        if (this.l == i) {
            return;
        }
        DynamicEmojiView dynamicEmojiView = LJJIFFI().e;
        if (dynamicEmojiView != null) {
            z = !(dynamicEmojiView.b.LIZ instanceof C0Q18);
        } else {
            z = false;
        }
        SeatAnimationView seatAnimationViewLJJIFFI = LJJIFFI();
        seatAnimationViewLJJIFFI.o = i;
        seatAnimationViewLJJIFFI.p = i2;
        SeatAnimationView.LJFF(i, i2, seatAnimationViewLJJIFFI.e);
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        ViewGroup.LayoutParams layoutParams = null;
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value2.LJJIII()) != null) {
            list = c0c5mLJJIII.LIZIZ;
        } else {
            list = null;
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null) {
            value.LJJIII();
        }
        Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
        if (boolIsAnchor != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (LJIIZILJ() == MicSeatScene.AUDIO_LINK_LARGE) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJJIFFI().LIZIZ(C309430Bxq.LJ(), LJIIZILJ(), z2, zBooleanValue, list, i, i2);
        if (z) {
            this.n = true;
            this.l = i;
            this.f1977m = i;
            return;
        }
        this.n = false;
        SeatAnimationView seatAnimationViewLJJIFFI2 = LJJIFFI();
        ViewGroup.LayoutParams layoutParams2 = LJJIFFI().getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = i;
            layoutParams2.height = i2;
            layoutParams = layoutParams2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(seatAnimationViewLJJIFFI2, layoutParams);
        this.l = i;
        this.f1977m = i;
    }

    @Override // X.C663160Pt1, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LJIIIZ(Object obj, int i, Bundle bundle) {
        LJIIIZ((C664550PvG) obj, i, bundle);
    }

    @Override // X.C663160Pt1
    /* renamed from: LJJII */
    public final void LJIIIZ(C664550PvG itemData, int i, Bundle payload) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.LJIIIZ(itemData, i, payload);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C663230Pt8(InterfaceC664370Puy interfaceC664370Puy, SeatAnimEngineWrapper seatAnimEngineWrapper, MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(interfaceC664370Puy, 5, seatAnimEngineWrapper, scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }
}
