package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.08nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2268508nw extends AbstractC1856390yIc {
    public final View LJIIIIZZ;
    public final InterfaceC2215908fS LJIIIZ;
    public C1856410yIe LJIIJ;
    public final int LJIIJJI;

    @Override // X.AbstractC1856390yIc
    public final int LJ() {
        return this.LJIIJJI;
    }

    @Override // X.C1D9E
    public final Map<String, String> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("button_style", "share_to_top3");
        Map mapLIZIZ = C1856400yId.LIZIZ(this.LJIIJ);
        if (mapLIZIZ != null) {
            linkedHashMap.putAll(mapLIZIZ);
        }
        return linkedHashMap;
    }

    @Override // X.C1D9E
    public final void initView() {
        View viewInflate;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.x4k);
        if (viewStub != null) {
            viewInflate = viewStub.inflate();
        } else {
            viewInflate = null;
        }
        this.LJFF = viewInflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2268508nw(View mLayout, InterfaceC2215908fS btnAbility) {
        super(mLayout, btnAbility);
        Intrinsics.checkNotNullParameter(mLayout, "mLayout");
        Intrinsics.checkNotNullParameter(btnAbility, "btnAbility");
        this.LJIIIIZZ = mLayout;
        this.LJIIIZ = btnAbility;
        this.LJIIJJI = 44;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1856390yIc, X.C1D9E
    public final void LIZJ(VideoItemParams videoItemParams, List data) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LIZJ(videoItemParams, data);
        IMModuleTag iMModuleTag = IMModuleTag.QUICK_SHARE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedGuideMultiShareBtnUIComponentdata: ");
        sb.append(data.size());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        this.LJIIJ = C1856400yId.LIZ(data);
        View viewLIZ = C23474091p.LIZ(R.id._2zm_res_0x7f0abc15, this.LJIIIIZZ);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS18S0200000_4(this, videoItemParams, 351));
        }
        int size = data.size();
        if (size != 1) {
            if (size != 2) {
                iLIZIZ = UExKt.LIZIZ(12);
            } else {
                iLIZIZ = UExKt.LIZIZ(28);
            }
        } else {
            iLIZIZ = UExKt.LIZIZ(44);
        }
        if (viewLIZ != null) {
            viewLIZ.setPadding(UExKt.LIZIZ(16), 0, iLIZIZ, 0);
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.mll), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.mlm), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.mln));
        Iterator<Integer> it = new IntRange(1, 3).iterator();
        int i = 0;
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AvatarImageView avatarImageView = (AvatarImageView) listMutableListOf.get(i);
            if (iNextInt <= data.size()) {
                avatarImageView.setVisibility(0);
                FastShareTarget fastShareTarget = (FastShareTarget) data.get(i);
                LIZLLL(fastShareTarget.LIZ, avatarImageView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS6S0300000_4(videoItemParams, this, fastShareTarget, 82));
            } else {
                avatarImageView.setVisibility(8);
                IMLog2.LIZJ(IMModuleTag.QUICK_SHARE, "FeedGuideMultiShareBtnUIComponentGONE");
            }
            i = i2;
        }
    }
}
