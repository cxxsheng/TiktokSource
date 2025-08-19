package X;

import android.util.Range;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09H7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09H7 extends C09L0 implements OIDisplayListener, C1B93 {
    public final Fragment e;
    public final Function1<String, Unit> f;
    public C2383509Fm g;

    @Override // X.C1B93
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return false;
    }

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
        return 0.5f;
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        return C945360abD.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final View getDisplaySensitiveView() {
        return C829960WaN.LIZ(this);
    }

    public final SmartImageView getCoverView() {
        return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cover);
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str;
        C2383509Fm c2383509Fm = this.g;
        if (c2383509Fm == null || (aweme = c2383509Fm.b) == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) == null || (str = episodeInfoStructNew.episodeId) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str;
        C2383509Fm c2383509Fm = this.g;
        if (c2383509Fm == null || (aweme = c2383509Fm.b) == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) == null || (str = episodeInfoStructNew.episodeId) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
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

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        Aweme aweme;
        String aid;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        C2383509Fm c2383509Fm = this.g;
        if (c2383509Fm != null && (aweme = c2383509Fm.b) != null && (aid = aweme.getAid()) != null) {
            this.f.invoke(aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        String strValueOf;
        Object obj;
        String strLIZJ;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        Aweme aweme2;
        Integer num;
        Aweme aweme3;
        Aweme aweme4;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        C829960WaN.LIZIZ(contextState, cardCallback);
        C09HI c09hi = (C09HI) new ViewModelProvider(this.e).get(C09HI.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend_small_card");
        C2383509Fm c2383509Fm = this.g;
        if (c2383509Fm == null || (aweme4 = c2383509Fm.b) == null || (strValueOf = aweme4.getAid()) == null) {
            strValueOf = String.valueOf(hashCode());
        }
        sb.append(strValueOf);
        String strRelease = StringBuilderCache.release(sb);
        if (c09hi.al1(strRelease)) {
            c09hi.bl1(strRelease);
            C2383509Fm c2383509Fm2 = this.g;
            String str2 = c09hi.g;
            String str3 = c09hi.h;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C09G0.LIZLLL(eventMapBuilderNewBuilder, c2383509Fm2, str2, str3);
            String str4 = "";
            if (c2383509Fm2 == null || (aweme3 = c2383509Fm2.b) == null || (obj = aweme3.authorUserId) == null) {
                obj = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", obj);
            eventMapBuilderNewBuilder.appendParam("video_source", "sort");
            LogPbBean logPbBean = null;
            int iIntValue = 0;
            if (c2383509Fm2 != null && (aweme2 = c2383509Fm2.b) != null && (num = aweme2.duration) != null && num.intValue() > 0) {
                iIntValue = num.intValue() / 1000;
            }
            eventMapBuilderNewBuilder.appendParam("item_duration", iIntValue);
            if (c2383509Fm2 != null) {
                logPbBean = c2383509Fm2.d;
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", logPbBean);
            if (c2383509Fm2 == null || (strLIZJ = c2383509Fm2.LIZJ()) == null) {
                strLIZJ = "";
            }
            eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, strLIZJ);
            if (c2383509Fm2 != null && (aweme = c2383509Fm2.b) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str = albumInfoStruct.albumType) != null) {
                str4 = str;
            }
            eventMapBuilderNewBuilder.appendParam("album_type", str4);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("screenroom_video_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.mob.RecommendV2Mob", "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.mob.RecommendV2Mob", "mobMultiColumnShow", "(Lcom/ss/android/ugc/aweme/lvideo/theater/newui/model/RecommendFeedAwemeModel;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C09H7(Fragment fragment, ViewGroup parent, Function1<? super String, Unit> onFocused) throws Throwable {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(onFocused, "onFocused");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2389, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.e = fragment;
        this.f = onFocused;
    }
}
