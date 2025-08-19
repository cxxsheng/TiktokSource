package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.DiscoverEmoticonFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vCJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737160vCJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity activity, InterfaceC1734870v8c sendListener, EmojiChooseParams params, String keyWord, SessionInfo sessionInfo, String comeFrom, boolean z, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sendListener, "sendListener");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(comeFrom, "comeFrom");
        C1737170vCK c1737170vCK = new C1737170vCK();
        c1737170vCK.LIZJ = params;
        c1737170vCK.LIZ = sendListener;
        c1737170vCK.LJII = z;
        c1737170vCK.LJI = comeFrom;
        c1737170vCK.LJFF = sessionInfo;
        c1737170vCK.LIZLLL = keyWord;
        DiscoverEmoticonFragment.Companion.getClass();
        C1737180vCL.LIZ(activity, c1737170vCK, fragmentManager);
    }
}
