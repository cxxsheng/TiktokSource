package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390610FDc {
    public LifecycleOwner LIZ;
    public IUserActiveViewModel LIZIZ;
    public HashSet<String> LIZJ = new HashSet<>();
    public boolean LIZLLL;

    public final void LIZ() {
        if (this.LIZIZ == null) {
            Object obj = this.LIZ;
            if (obj instanceof Fragment) {
                this.LIZIZ = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService().getUserViewModel((Fragment) obj, UserActiveFetchScene.FOLLOWING_LIST_PULL);
            } else {
                if (!(obj instanceof Activity)) {
                    return;
                }
                IImUserActiveService userActiveStatusService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.app.Activity");
                this.LIZIZ = userActiveStatusService.LIZJ((Context) obj, UserActiveFetchScene.FOLLOWING_LIST_PULL);
            }
        }
    }
}
