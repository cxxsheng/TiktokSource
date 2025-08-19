package X;

import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PoiBubbleInItemDetail;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.anchor.common.frequecycontrol.DefFrequencyControlManager;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.169w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207717169w extends PoiViewModelV2 {
    public C207717169w() {
        this(QUIModuleBusinessScene.FEED);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2
    public final C16AE bl1() {
        String text;
        PoiBubbleInItemDetail poiBubbleInItemDetail;
        Aweme aweme = this.d;
        if (aweme == null) {
            return super.bl1();
        }
        PoiBizStruct poiBizStruct = aweme.getPoiBizStruct();
        String str = "";
        if (poiBizStruct == null || (poiBubbleInItemDetail = poiBizStruct.getPoiBubbleInItemDetail()) == null || (text = poiBubbleInItemDetail.getText()) == null) {
            text = "";
        }
        String aid = aweme.getAid();
        if (aid != null) {
            str = aid;
        }
        return new C16AE(text, false, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C207717169w(QUIModuleBusinessScene scene) {
        super(scene);
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2
    public final C20774016At cl1(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        DefFrequencyControlManager defFrequencyControlManager = AnonymousClass1693.LIZ;
        return C20773916As.LIZ(aweme, true);
    }

    public final void onLiveStatusEvent(RoomStatusEvent roomStatusEvent) {
        String uid;
        User author;
        if (roomStatusEvent == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new event:");
        sb.append(roomStatusEvent.b);
        sb.append(", event:");
        sb.append(roomStatusEvent.d);
        ALog.d("PoiAnchor#FeedVm", StringBuilderCache.release(sb));
        String strValueOf = String.valueOf(roomStatusEvent.b);
        Aweme aweme = this.d;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        if (!Intrinsics.areEqual(strValueOf, uid)) {
            return;
        }
        jl1(null, this.d);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2
    public final C16A3 dl1(String aid, PoiItemAnchorInfo anchorInfo, C1013310cMo c1013310cMo) {
        String content;
        UrlModel urlModelLIZIZ;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        boolean zKl1 = kl1();
        PoiItemAnchorTag suffix = anchorInfo.getSuffix();
        if (suffix == null || (content = suffix.getContent()) == null) {
            content = "";
        }
        UrlStruct poiIconUrl = anchorInfo.getPoiIconUrl();
        if (poiIconUrl != null) {
            urlModelLIZIZ = C16A8.LIZIZ(poiIconUrl);
        } else {
            urlModelLIZIZ = null;
        }
        return new C16A3(aid, zKl1, content, urlModelLIZIZ, c1013310cMo);
    }
}
