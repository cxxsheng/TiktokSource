package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688520tvr {
    public static final boolean LIZIZ(UrlModel urlModel) {
        int iIntValue;
        int iIntValue2;
        Integer width = urlModel.getWidth();
        if (width != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = 0;
        }
        Integer height = urlModel.getHeight();
        if (height != null) {
            iIntValue2 = height.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (iIntValue <= iIntValue2) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(Aweme aweme) {
        UrlModel urlModelLIZ;
        if (aweme == null || (urlModelLIZ = LIZ(aweme)) == null || urlModelLIZ.getWidth().intValue() <= urlModelLIZ.getHeight().intValue()) {
            return false;
        }
        return true;
    }

    public static final UrlModel LIZ(Aweme aweme) {
        String str;
        if (aweme == null) {
            return null;
        }
        ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            str = chanFeedVideoStruct.type;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && !PageLayoutSetting.LIZ()) {
            ChanFeedVideoStruct chanFeedVideoStruct2 = aweme.chanFeedVideo;
            if (chanFeedVideoStruct2 == null) {
                return null;
            }
            return chanFeedVideoStruct2.smallCardUrl;
        }
        ChanFeedVideoStruct chanFeedVideoStruct3 = aweme.chanFeedVideo;
        if (chanFeedVideoStruct3 == null) {
            return null;
        }
        return chanFeedVideoStruct3.bigCardUrl;
    }

    public static final List LIZLLL(int i, int i2, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        try {
            if (i2 > list.size()) {
                return list.subList(i, list.size());
            }
            return list.subList(i, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ext5.mlc5", "safsubli", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
