package X;

import android.os.Bundle;

/* renamed from: X.0LFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544130LFo implements C0LFS {
    public String LIZ;

    @Override // X.C0LFS
    public final boolean checkArgs() {
        return true;
    }

    @Override // X.C0LFS
    public final int type() {
        return 7;
    }

    @Override // X.C0LFS
    public final void serialize(Bundle bundle) {
        bundle.putString("AWEME_EXTRA_LUNA_MUSIC_ID", this.LIZ);
    }

    @Override // X.C0LFS
    public final void unserialize(Bundle bundle) {
        this.LIZ = bundle.getString("AWEME_EXTRA_LUNA_MUSIC_ID");
    }
}
