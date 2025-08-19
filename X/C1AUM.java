package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.service.model.TopRecommendUserModel;
import com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge;
import com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXAvatarComposeActivity;
import com.ss.android.ugc.aweme.interaction.clonex.service.CloneXServiceBridgeImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AUM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AUM implements ICloneXServiceBridge {
    public static final C1AUM LIZIZ = new C1AUM();
    public final /* synthetic */ ICloneXServiceBridge LIZ;

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LIZ(Context context, String enterFrom, String enterMethod, String str, User currentUser, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ.LIZ(context, enterFrom, enterMethod, str, currentUser, z);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LIZIZ(Context context, ArrayList<TopRecommendUserModel> topRecommend, TopRecommendUserModel topRecommendUserModel, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(topRecommend, "topRecommend");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LIZIZ(context, topRecommend, topRecommendUserModel, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LIZJ(Context context, User currentUser, String enterFrom, String enterMethod, String str, String str2, String str3, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ.LIZJ(context, currentUser, enterFrom, enterMethod, str, str2, str3, z);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LIZLLL(CloneXAvatarComposeActivity context, User currentUser, User destUser, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        Intrinsics.checkNotNullParameter(destUser, "destUser");
        this.LIZ.LIZLLL(context, currentUser, destUser, bundle);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJ(FragmentActivity context, String enterFrom, String enterMethod, String str, User currentUser, User user, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ.LJ(context, enterFrom, enterMethod, str, currentUser, user, str2);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJFF(Context context, User user, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ.LJFF(context, user, "friends_avatar_aggregate");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJI(Context context, User currentUser, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        this.LIZ.LJI(context, currentUser, bundle);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJII(Context context, User currentUser, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        this.LIZ.LJII(context, currentUser, bundle);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJIIIIZZ(FragmentActivity context, String uid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ.LJIIIIZZ(context, uid);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJIIIZ(CloneXAvatarComposeActivity context, User currentUser, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        this.LIZ.LJIIIZ(context, currentUser, str, bundle);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final Observable<List<User>> LJIIJ(Context context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIIJ(context, num);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXServiceBridge
    public final void LJIIJJI(Context context, User currentUser, User destUser, String enterFrom, String enterMethod, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        Intrinsics.checkNotNullParameter(destUser, "destUser");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ.LJIIJJI(context, currentUser, destUser, enterFrom, enterMethod, str);
    }

    public C1AUM() {
        ICloneXServiceBridge iCloneXServiceBridgeLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICloneXServiceBridge.class, false);
        if (serviceFromMap != null) {
            iCloneXServiceBridgeLJIIL = (ICloneXServiceBridge) serviceFromMap;
        } else {
            iCloneXServiceBridgeLJIIL = CloneXServiceBridgeImpl.LJIIL();
        }
        this.LIZ = iCloneXServiceBridgeLJIIL;
    }
}
