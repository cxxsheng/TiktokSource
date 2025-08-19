package X;

import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.bullet.FailBackBulletParse;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.bullet.ForceBigBulletCommonParserSlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.bullet.ForceBulletContentParseSlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.emoji.AppendBigEmojiMsgFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.live.LiveParseSlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic.GameScreenshotShareSlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic.StoryPictureSenWithMessageSlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic.StoryPictureSend;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic.StoryPictureSendOpt;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.refmsg.AppendMsgNewRefSlice;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.02wL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C791802wL {
    public static final Map<Class<? extends SendSliceFactory<?>>, Integer> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(StoryPictureSenWithMessageSlice.class, 4), TuplesKt.to(GameScreenshotShareSlice.class, 3), TuplesKt.to(StoryPictureSendOpt.class, 2), TuplesKt.to(StoryPictureSend.class, 0));
    public static final Map<Class<? extends ParserSliceFactory<?>>, Integer> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(ForceBulletContentParseSlice.class, 9), TuplesKt.to(ForceBigBulletCommonParserSlice.class, 9), TuplesKt.to(LiveParseSlice.class, 1), TuplesKt.to(FailBackBulletParse.class, -10));
    public static final Map<Class<? extends BeforeSendSliceFactory<?>>, Integer> LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to(AppendMsgNewRefSlice.class, -9), TuplesKt.to(AppendBigEmojiMsgFactory.class, -10));
    public static final Map<Class<? extends AfterSendSliceFactory<?>>, Integer> LIZLLL = MapsKt__MapsKt.emptyMap();
    public static final Map<Class<? extends SendRespSliceFactory>, Integer> LJ = MapsKt__MapsKt.emptyMap();
}
