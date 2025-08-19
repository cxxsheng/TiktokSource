package X;

import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0tD5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660760tD5 extends C1660770tD6 implements InterfaceC1660400tCV {
    public List<InterfaceC20181013r3> a;

    @Override // X.InterfaceC1660960tDP
    public final void LJII() {
    }

    @Override // X.InterfaceC1660960tDP
    public final void LIZLLL() {
        C1664120tIV.LIZIZ.LIZ("horizon_empty_player", "onGotoNextProgress");
    }

    @Override // X.InterfaceC1660960tDP
    public final InterfaceC1306230jzG getPlayStateInfo() {
        C1664120tIV.LIZIZ.LIZ("horizon_empty_player", "getInnerISimPlayer");
        return null;
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJ(List<? extends InterfaceC20076613aD> list) {
        C1664120tIV.LIZIZ.LIZ("horizon_empty_player", "addPlayList");
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJFF(List<? extends InterfaceC20076613aD> list) {
        C1664120tIV.LIZIZ.LIZ("horizon_empty_player", "setPlayList");
    }

    @Override // X.InterfaceC1660960tDP
    public final void removeIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        List<InterfaceC20181013r3> list = this.a;
        if (list == null || interfaceC20181013r3 == null) {
            return;
        }
        list.remove(interfaceC20181013r3);
    }

    @Override // X.InterfaceC1660960tDP
    public final void setVideoMute(boolean z) {
        C1664120tIV.LIZIZ.LIZ("horizon_empty_player", "setVideoMute");
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJJIFFI(float f) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekPlay, progress: ");
        sb.append(f);
        c1664120tIV.LIZ("horizon_empty_player", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1660960tDP
    public final void addIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        if (interfaceC20181013r3 == null) {
            return;
        }
        List<InterfaceC20181013r3> list = this.a;
        if (list == null) {
            this.a = CollectionsKt__CollectionsKt.mutableListOf(interfaceC20181013r3);
        } else {
            list.add(interfaceC20181013r3);
        }
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJIILL(HorizonPagerAdapter.Holder holder) {
        HorizonStruct horizonStruct;
        CommonHorizonStruct commonHorizonStruct;
        String aid;
        ImageUrlStruct urlStruct;
        Aweme aweme;
        String str = null;
        if (holder != null) {
            horizonStruct = holder.g;
        } else {
            horizonStruct = null;
        }
        if (horizonStruct instanceof CommonHorizonStruct) {
            commonHorizonStruct = (CommonHorizonStruct) horizonStruct;
        } else {
            commonHorizonStruct = null;
        }
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPlayVideoClip, aid: ");
        if (commonHorizonStruct != null && (aweme = commonHorizonStruct.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", url: ");
        if (commonHorizonStruct != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
            str = urlStruct.uri;
        }
        sb.append(str);
        c1664120tIV.LIZ("horizon_empty_player", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJJIIZ(HorizonPagerAdapter.Holder holder) {
        HorizonStruct horizonStruct;
        CommonHorizonStruct commonHorizonStruct;
        String aid;
        ImageUrlStruct urlStruct;
        Aweme aweme;
        String str = null;
        if (holder != null) {
            horizonStruct = holder.g;
        } else {
            horizonStruct = null;
        }
        if (horizonStruct instanceof CommonHorizonStruct) {
            commonHorizonStruct = (CommonHorizonStruct) horizonStruct;
        } else {
            commonHorizonStruct = null;
        }
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumePlayVideoClip, aid: ");
        if (commonHorizonStruct != null && (aweme = commonHorizonStruct.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", url: ");
        if (commonHorizonStruct != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
            str = urlStruct.uri;
        }
        sb.append(str);
        c1664120tIV.LIZ("horizon_empty_player", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJJIIZI(HorizonPagerAdapter.Holder holder) {
        HorizonStruct horizonStruct;
        CommonHorizonStruct commonHorizonStruct;
        String aid;
        ImageUrlStruct urlStruct;
        Aweme aweme;
        String str = null;
        if (holder != null) {
            horizonStruct = holder.g;
        } else {
            horizonStruct = null;
        }
        if (horizonStruct instanceof CommonHorizonStruct) {
            commonHorizonStruct = (CommonHorizonStruct) horizonStruct;
        } else {
            commonHorizonStruct = null;
        }
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopPlayVideoClip, aid: ");
        if (commonHorizonStruct != null && (aweme = commonHorizonStruct.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", url: ");
        if (commonHorizonStruct != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
            str = urlStruct.uri;
        }
        sb.append(str);
        c1664120tIV.LIZ("horizon_empty_player", StringBuilderCache.release(sb));
    }
}
