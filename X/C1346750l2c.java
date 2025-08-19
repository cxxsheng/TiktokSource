package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0l2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346750l2c implements Function<AVNationalTask, C701360RWh> {
    public static final /* synthetic */ int a = 0;

    @Override // com.google.common.base.Function
    public final /* bridge */ /* synthetic */ C701360RWh apply(AVNationalTask aVNationalTask) {
        return LIZ(aVNationalTask);
    }

    public static C701360RWh LIZ(AVNationalTask aVNationalTask) {
        String str;
        AVMusic aVMusic;
        String str2 = null;
        if (aVNationalTask == null) {
            return null;
        }
        String id = aVNationalTask.getId();
        List<String> stickerIds = aVNationalTask.getStickerIds();
        if (stickerIds != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) stickerIds);
        } else {
            str = null;
        }
        List<AVMusic> connectMusic = aVNationalTask.getConnectMusic();
        if (connectMusic != null) {
            aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull((List) connectMusic);
        } else {
            aVMusic = null;
        }
        List<String> mvIds = aVNationalTask.getMvIds();
        if (mvIds != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) mvIds);
        }
        return new C701360RWh(id, str, null, aVMusic, str2, aVNationalTask.getStickerText(), aVNationalTask.getChallengeNames(), aVNationalTask.getMentionedUsers(), aVNationalTask.getOptionalMaterials());
    }
}
