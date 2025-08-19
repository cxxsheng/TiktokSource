package X;

import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PoiBubbleInItemDetail;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.anchor.common.frequecycontrol.DefFrequencyControlManager;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.169v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207716169v extends PoiViewModel {
    public C207716169v() {
        this(QUIModuleBusinessScene.FEED);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel
    public final C16AE cl1() {
        String text;
        PoiBubbleInItemDetail poiBubbleInItemDetail;
        Aweme aweme = this.d;
        if (aweme == null) {
            return super.cl1();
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
    public C207716169v(QUIModuleBusinessScene scene) {
        super(scene);
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel
    public final C20774016At dl1(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        DefFrequencyControlManager defFrequencyControlManager = AnonymousClass1693.LIZ;
        return C20773916As.LIZ(aweme, false);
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
        ll1(null, this.d);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel
    public final C16A3 el1(String aid, PoiItemAnchorInfo anchorInfo, C1013310cMo c1013310cMo) {
        String content;
        UrlModel urlModelLIZIZ;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        boolean zMl1 = ml1();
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
        return new C16A3(aid, zMl1, content, urlModelLIZIZ, c1013310cMo);
    }
}
