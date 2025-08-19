package X;

import android.app.Activity;
import android.os.Bundle;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiModel;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.experiment.AIEmojiSetting;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vFJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739020vFJ {
    public static final C1739020vFJ LIZ = new C1739020vFJ();

    public final String LIZ(Emoji emoji) {
        AIEmojiModel aIEmojiModel = AIEmojiModel.LIZ;
        return AIEmojiModel.LIZJ(emoji);
    }

    public final boolean LIZIZ(String artId) {
        Resources next;
        List<Emoji> listEmptyList;
        Intrinsics.checkNotNullParameter(artId, "artId");
        AIEmojiModel aIEmojiModel = AIEmojiModel.LIZ;
        Iterator<Resources> it = C1741020vIX.LIZ.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(String.valueOf(next.getId()), artId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Resources resources = next;
        if (resources == null || (listEmptyList = resources.getStickerList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.size() >= AIEmojiSetting.LIZ().LJI()) {
            return true;
        }
        return false;
    }

    public final void LIZJ(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        PlatformAbility.LIZIZ.getEmoji().LIZIZ(activity, bundle);
    }
}
