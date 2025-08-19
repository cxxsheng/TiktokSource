package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager;
import com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager;
import com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager$updateCloudAlbumCount$1;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0GBE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GBE implements C0GB9<Integer> {
    public final String LIZ;

    public C0GBE(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
    }

    @Override // X.C0GB9
    public final Object LIZ(final C0GBC c0gbc, Continuation continuation) {
        Lazy lazy = PrivateAwemeCountManager.LIZ;
        String uid = this.LIZ;
        C0GBI c0gbi = new C0GBI() { // from class: X.0GBD
            @Override // X.C0GBI
            public final void onFinished() {
                c0gbc.LIZ(this);
            }
        };
        Intrinsics.checkNotNullParameter(uid, "uid");
        CloudAlbumManager.LIZ.getClass();
        if (!CloudAlbumManager.LIZJ()) {
            c0gbi.onFinished();
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PrivateAwemeCountManager$updateCloudAlbumCount$1(uid, c0gbi, null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
