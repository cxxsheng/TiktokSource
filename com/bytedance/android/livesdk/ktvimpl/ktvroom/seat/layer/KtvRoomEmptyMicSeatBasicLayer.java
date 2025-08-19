package com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.layer;

import X.C05F3;
import X.C1621630sBy;
import X.C1HWI;
import X.C1HWJ;
import X.C294310BYs;
import X.C662760PsN;
import X.C663070Pss;
import X.C666550PyU;
import X.C666560PyV;
import X.InterfaceC664380Puz;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.adapter.KtvRoomSeatListAdapter;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvRoomEmptyMicSeatBasicLayer extends C666550PyU {
    public final KtvRoomSeatListAdapter.SeatListType p;
    public final InterfaceC664380Puz q;

    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3cd5;
    }

    @Override // X.C666550PyU
    public final C1HWJ LJJIFFI() {
        return new C1HWI(LJIILLIIL());
    }

    @Override // X.C666550PyU
    public final void LJJIII() {
        C666560PyV c666560PyV = this.i;
        if (c666560PyV != null) {
            c666560PyV.LJ(R.drawable.__res_0x7f0869d9);
        }
    }

    @Override // X.C666550PyU, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void onDetach() {
        super.onDetach();
        UIUtils.setViewVisibility(this.k, 4);
    }

    @Override // X.C666550PyU, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        ViewGroup viewGroupLJIILLIIL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        if (this.p == KtvRoomSeatListAdapter.SeatListType.OPUS_GUEST && (viewGroupLJIILLIIL = LJIILLIIL()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLJIILLIIL, R.id._0_4_res_0x7f0ab19c)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0862ab);
        }
    }

    @Override // X.C666550PyU, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LIZIZ((C663070Pss) obj, i);
    }

    @Override // X.C666550PyU
    /* renamed from: LJJIIJ */
    public final void LIZIZ(C663070Pss itemData, int i) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        super.LIZIZ(itemData, i);
        if (LJIIL() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILLIIL(), C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 585)));
        }
        LJJIII();
        ViewGroup viewGroupLJIILLIIL = LJIILLIIL();
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e4f);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String str = String.format(strLJJIII, Arrays.copyOf(new Object[]{Integer.valueOf(i + 1)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        LiveAccessibilityHelper.LIZ(viewGroupLJIILLIIL, str);
    }

    @Override // X.C666550PyU, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LJIIIZ(Object obj, int i, Bundle bundle) {
        LJIIIZ((C663070Pss) obj, i, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRoomEmptyMicSeatBasicLayer(MicSeatScene scene, KtvRoomSeatListAdapter.SeatListType type, InterfaceC664380Puz emptyItemListener) {
        super(scene, null);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(emptyItemListener, "emptyItemListener");
        this.p = type;
        this.q = emptyItemListener;
    }

    @Override // X.C666550PyU
    /* renamed from: LJJIIJZLJL */
    public final void LJIIIZ(C663070Pss itemData, int i, Bundle payload) {
        C662760PsN c662760PsNLIZ;
        IImageModel avatarThumb;
        String idString;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.e = itemData;
        Iterator<String> it = payload.keySet().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), "payload_key_friend_online_update") && (c662760PsNLIZ = itemData.LIZ()) != null) {
                ImageView imageView = this.l;
                IBaseUser iBaseUser = c662760PsNLIZ.LIZ;
                if (iBaseUser != null) {
                    avatarThumb = iBaseUser.getAvatarThumb();
                } else {
                    avatarThumb = null;
                }
                ImageUtil.LJIIL(imageView, avatarThumb);
                this.f = c662760PsNLIZ;
                C1HWJ c1hwj = this.f1987m;
                if (c1hwj != null) {
                    c1hwj.LIZJ();
                }
                IBaseUser iBaseUser2 = c662760PsNLIZ.LIZ;
                if (iBaseUser2 == null || (idString = iBaseUser2.getIdString()) == null) {
                    idString = "";
                }
                C294310BYs.LIZJ(idString);
            }
        }
        ViewGroup viewGroupLJIILLIIL = LJIILLIIL();
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e4f);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String str = String.format(strLJJIII, Arrays.copyOf(new Object[]{Integer.valueOf(i + 1)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        LiveAccessibilityHelper.LIZ(viewGroupLJIILLIIL, str);
    }
}
