package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kVP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326160kVP extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final MutableLiveData<List<Aweme>> a = new MutableLiveData<>();
    public final Map<Aweme, String> b = new LinkedHashMap();
    public String c = "";

    public static boolean Yk1(Aweme aweme) {
        User author;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isMeteor()) {
            return false;
        }
        AwemeStatus status = aweme.getStatus();
        if ((status == null || !status.isAllowShare() || !aweme.getAwemeControl().canShare() || C1737140vCH.LIZIZ(aweme) || ((author = aweme.getAuthor()) != null && author.isSecret())) && !PlatformAbility.LIZIZ.getCommonFeed().LIZLLL(aweme)) {
            return false;
        }
        return true;
    }
}
