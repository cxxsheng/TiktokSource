package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.LinkMicAudienceKtvMessage;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AY2, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AY2 {
    public static final List<MusicPanel> LIZ(List<? extends LinkMicAudienceKtvMessage.ListInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (LinkMicAudienceKtvMessage.ListInfo listInfo : list) {
            Intrinsics.checkNotNullExpressionValue(listInfo, "next(...)");
            LinkMicAudienceKtvMessage.ListInfo listInfo2 = listInfo;
            Intrinsics.checkNotNullParameter(listInfo2, "<this>");
            KtvMusic mMusic = listInfo2.mMusic;
            Intrinsics.checkNotNullExpressionValue(mMusic, "mMusic");
            arrayList.add(new MusicPanel(mMusic, 0, null, listInfo2.isSelfSeeing(), MusicPanel.MusicPanelSource.KSONG, null, null, 536870862));
        }
        return arrayList;
    }
}
