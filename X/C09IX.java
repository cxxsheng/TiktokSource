package X;

import android.util.Range;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import com.ss.android.ugc.aweme.lvideo.theater.model.HistoryInfo;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.PayInfo;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09IX, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09IX extends RecyclerView.ViewHolder implements OIDisplayListener {
    public final Fragment a;
    public final String b;
    public final Lazy c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final DuxTextView f;
    public final ProgressBar g;
    public final DuxTextView h;
    public final DuxImageView i;
    public BlockItem j;

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentB() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentL() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentR() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentT() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return 0.01f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final View getDisplaySensitiveView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final C09HI h2() {
        return (C09HI) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        String strValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("history");
        BlockItem blockItem = this.j;
        if (blockItem == null || (strValueOf = blockItem.getAlbumId()) == null) {
            strValueOf = String.valueOf(hashCode());
        }
        sb.append(strValueOf);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplayRange(CardContextState cardContextState, Range<Float> range) {
        C829960WaN.LIZJ(cardContextState, range);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        String title;
        String episodeId;
        String albumId;
        String episodeId2;
        Long episodeType;
        Integer numValueOf;
        PayInfo payInfo;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        BlockItem blockItem = this.j;
        if (blockItem == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("history");
        String albumId2 = blockItem.getAlbumId();
        if (albumId2 == null) {
            albumId2 = String.valueOf(hashCode());
        }
        sb.append(albumId2);
        String strRelease = StringBuilderCache.release(sb);
        if (h2().al1(strRelease)) {
            h2().bl1(strRelease);
            TrackUtils.Module module = TrackUtils.Module.History;
            String str = this.b;
            String str2 = h2().g;
            String str3 = h2().h;
            HistoryInfo episodeHistory = blockItem.getEpisodeHistory();
            if (episodeHistory != null) {
                title = episodeHistory.getTitle();
            } else {
                title = null;
            }
            HistoryInfo episodeHistory2 = blockItem.getEpisodeHistory();
            if (episodeHistory2 == null || (episodeId = episodeHistory2.getAlbumItemId()) == null) {
                HistoryInfo episodeHistory3 = blockItem.getEpisodeHistory();
                if (episodeHistory3 != null) {
                    episodeId = episodeHistory3.getEpisodeId();
                } else {
                    episodeId = null;
                }
            }
            HistoryInfo episodeHistory4 = blockItem.getEpisodeHistory();
            if (episodeHistory4 != null) {
                albumId = episodeHistory4.getAlbumId();
            } else {
                albumId = null;
            }
            HistoryInfo episodeHistory5 = blockItem.getEpisodeHistory();
            if (episodeHistory5 != null) {
                episodeId2 = episodeHistory5.getEpisodeId();
            } else {
                episodeId2 = null;
            }
            HistoryInfo episodeHistory6 = blockItem.getEpisodeHistory();
            if (episodeHistory6 != null) {
                episodeType = episodeHistory6.getEpisodeType();
            } else {
                episodeType = null;
            }
            HistoryInfo episodeHistory7 = blockItem.getEpisodeHistory();
            if (episodeHistory7 != null) {
                numValueOf = Integer.valueOf(episodeHistory7.getLabelV2());
            } else {
                numValueOf = null;
            }
            String str4 = h2().a;
            String blockId = blockItem.getBlockId();
            String str5 = h2().b;
            String str6 = h2().c;
            String str7 = h2().d;
            String str8 = h2().e;
            HistoryInfo episodeHistory8 = blockItem.getEpisodeHistory();
            if (episodeHistory8 != null) {
                payInfo = episodeHistory8.getPayInfo();
            } else {
                payInfo = null;
            }
            TrackUtils.LJIIJ(module, null, str2, str3, title, false, episodeId, 25, episodeType, albumId, episodeId2, numValueOf, str, str4, null, blockId, str5, str6, str7, str8, payInfo, null, null, 12615714);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C09IX(ViewGroup parent, Fragment fragment, String str) {
        super(C19405010pB.LIZJ(R.layout.__res_0x7f0d236d, parent));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = fragment;
        this.b = str;
        this.c = FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(C09HI.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), (Function0<Unit>) 937), null);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_title);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_subtitle);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_desc);
        this.g = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_progress);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_tag_v2);
        this.i = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.history_item_cover);
    }
}
