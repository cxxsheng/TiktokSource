package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1746120vQl extends IMMobEvent {
    public final StoryPictureContent.MicroGameData LJI;
    public final String LJII;

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727580uwr
    public final void report() {
        LIZJ("params_for_special", this.LJI.getParamForSpecial());
        LIZJ("world_id", this.LJI.getId());
        LIZJ("world_name", this.LJI.getTitle());
        LIZJ("track_from", "im_pic");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJI.getAnchorSceneName());
        sb.append(this.LJII);
        LIZJ("track_detail", StringBuilderCache.release(sb));
        super.report();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1746120vQl(String event, StoryPictureContent.MicroGameData gameData, String from) {
        super(event, null, null, 6);
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(gameData, "gameData");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LJI = gameData;
        this.LJII = from;
    }
}
