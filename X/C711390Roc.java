package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Roc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711390Roc {
    public static final long LIZ(EditPreviewInfo editPreviewInfo) {
        long duration = 0;
        if (editPreviewInfo == null) {
            return 0L;
        }
        Iterator<EditVideoSegment> it = editPreviewInfo.getVideoList().iterator();
        while (it.hasNext()) {
            duration += it.next().getVideoFileInfo().getDuration();
        }
        return duration;
    }

    public static final String LIZIZ(EditPreviewInfo editPreviewInfo) {
        if (editPreviewInfo == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : editPreviewInfo.getVideoList()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the ");
            sb2.append(i);
            sb2.append(" audio path => {");
            sb2.append(((EditVideoSegment) obj).getAudioPath());
            sb2.append("} \n");
            sb.append(StringBuilderCache.release(sb2));
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LIZJ(EditPreviewInfo editPreviewInfo) {
        if (editPreviewInfo == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : editPreviewInfo.getVideoList()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the ");
            sb2.append(i);
            sb2.append(" video path =>{");
            sb2.append(((EditVideoSegment) obj).getVideoPath());
            sb2.append("} \n");
            sb.append(StringBuilderCache.release(sb2));
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
