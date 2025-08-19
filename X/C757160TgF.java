package X;

import cn.everphoto.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TgF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757160TgF {
    public static final NewMvItem LIZ(TemplateResponseItem templateResponseItem, int i) {
        Intrinsics.checkNotNullParameter(templateResponseItem, "<this>");
        if (templateResponseItem.getVideo() != null) {
            long id = templateResponseItem.getId();
            Video video = templateResponseItem.getVideo();
            Intrinsics.checkNotNull(video);
            return new NewMvItem(i, id, video, templateResponseItem.isCollected(), null, new CutsameDataItem(templateResponseItem.getAuthor(), templateResponseItem.getMusic(), templateResponseItem.getTitle(), templateResponseItem.getDescription(), templateResponseItem.getTemplateUrl(), templateResponseItem.getFragmentCount(), templateResponseItem.getUsageAmount(), templateResponseItem.getExtra(), templateResponseItem.getSdkVersion(), templateResponseItem.getItemType(), templateResponseItem.getMd5(), templateResponseItem.getShareId(), templateResponseItem.getClientKey(), templateResponseItem.getNleTemplateUrl(), templateResponseItem.getNleTemplateMd5(), -1, null, null, null), new ArrayList(), "", false, null, null, null);
        }
        throw new IllegalArgumentException();
    }
}
