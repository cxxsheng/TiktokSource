package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushGuideExperiment;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15H2, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15H2 extends PushGuide {
    public static final String LJFF;
    public static final String LJI;

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final String LJI() {
        return "message";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final String LJIIIIZZ() {
        return "modal_view";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final String LJFF() {
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final boolean LIZJ() {
        return ImPushGuideExperiment.LIZ(2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final List<String> LJII() {
        return CollectionsKt__CollectionsJVMKt.listOf("homepage_familiar");
    }

    static {
        PlatformAbility.LIZIZ.getSocialNotice().LJJLIIIJLJLI();
        LJFF = "message_tab";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message_tab");
        sb.append("_back_from_chat");
        LJI = StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final boolean LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C15HG.LIZJ("enter_message_tab");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        User curUser = platformAbility.getAccount().getCurUser();
        if (curUser != null) {
            curUser.getFriendCount();
        }
        if (LIZIZ(enterFrom) && platformAbility.getUg().LJIIIIZZ()) {
            return true;
        }
        return false;
    }
}
