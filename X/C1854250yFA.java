package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yFA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854250yFA implements InterfaceC530330KkG {
    @Override // X.InterfaceC530330KkG
    public final void eH0(UserActiveFetchScene scene, Set<String> updateKeyList) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(updateKeyList, "updateKeyList");
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        ((C1854260yFB) UserActiveStatusManager.LJII.getValue()).eH0(scene, updateKeyList);
    }
}
