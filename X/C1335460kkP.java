package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.TrendsInfo;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0kkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335460kkP extends AbstractC1336480km3 {
    public static final /* synthetic */ int LIZIZ = 0;

    public final void LIZJ(Integer num) {
        if (num != null) {
            this.LIZ.putInt("trends_detail_enter_from", num.intValue());
        }
    }

    public final void LIZIZ(Map map) {
        if (map != null) {
            Bundle bundle = this.LIZ;
            HashMap map2 = new HashMap();
            map2.putAll(map);
            bundle.putSerializable("mob_param", map2);
        }
    }

    public final void LIZ(Aweme aweme) {
        long jLongValue;
        FlashMobInfoStruct flashMobInfoStruct;
        TrendsInfo trendsInfo;
        String mid;
        Long longOrNull;
        if (aweme == null) {
            return;
        }
        String aid = aweme.getAid();
        if (aid != null) {
            this.LIZ.putString("aweme_id", aid);
        }
        TrendsInfo trendsInfo2 = new TrendsInfo();
        Music music = aweme.getMusic();
        if (music != null && (mid = music.getMid()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(mid)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        trendsInfo2.musicId = jLongValue;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct = aweme.unifiedMusicGroup;
        if (unifiedMusicGroupStruct != null) {
            trendsInfo2.ugId = unifiedMusicGroupStruct.ugId;
            trendsInfo2.majorUgId = unifiedMusicGroupStruct.majorUgId;
            trendsInfo2.minorUgId = unifiedMusicGroupStruct.minorUgId;
        }
        List<TrendsInfo> list = aweme.trendsInfos;
        if (list != null && (trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            trendsInfo2.id = trendsInfo.id;
            trendsInfo2.title = trendsInfo.title;
            trendsInfo2.trendsDescribe = trendsInfo.trendsDescribe;
            trendsInfo2.trackPassThrough = trendsInfo.trackPassThrough;
        }
        InteractStickerStruct flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(aweme);
        if (flashMobSticker != null && (flashMobInfoStruct = flashMobSticker.flashMobInfo) != null) {
            trendsInfo2.flashMobId = flashMobInfoStruct.id;
            trendsInfo2.flashMobTitle = flashMobInfoStruct.text;
        }
        this.LIZ.putSerializable("trends_info", trendsInfo2);
    }
}
