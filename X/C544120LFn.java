package X;

import android.os.Bundle;

/* renamed from: X.0LFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544120LFn implements C0LFS {
    public String LIZ;

    @Override // X.C0LFS
    public final boolean checkArgs() {
        return true;
    }

    @Override // X.C0LFS
    public final int type() {
        return 8;
    }

    @Override // X.C0LFS
    public final void serialize(Bundle bundle) {
        bundle.putString("_aweme_open_sdk_params_share_aweme_video_id", this.LIZ);
    }

    @Override // X.C0LFS
    public final void unserialize(Bundle bundle) {
        this.LIZ = bundle.getString("_aweme_open_sdk_params_share_aweme_video_id");
    }
}
