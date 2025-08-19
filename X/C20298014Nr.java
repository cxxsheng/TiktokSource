package X;

import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.14Nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20298014Nr implements C14NT {
    public final /* synthetic */ C14NT LIZ;

    public C20298014Nr(C14NT c14nt) {
        this.LIZ = c14nt;
    }

    @Override // X.C14NT
    public final boolean LIZJ(ShareParams shareParams) {
        return this.LIZ.LIZJ(shareParams);
    }

    @Override // X.C14NT
    public final void LIZ(Throwable th) {
        if (!LiveSharePackage.Companion.LJFF(LiveSharePackage.j)) {
            this.LIZ.LIZ(th);
        } else {
            LiveSharePackage.k.put("code", CollectionsKt__CollectionsJVMKt.listOf("0"));
        }
    }

    @Override // X.C14NT
    public final void onSuccess(String str, String str2) {
        if (!LiveSharePackage.Companion.LJFF(LiveSharePackage.j)) {
            this.LIZ.onSuccess(str, str2);
        } else {
            LiveSharePackage.k.put("code", CollectionsKt__CollectionsJVMKt.listOf(ProfileManager.VERSION));
        }
    }
}
