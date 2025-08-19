package X;

import android.os.Bundle;
import java.util.ArrayList;

/* renamed from: X.0LFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544090LFk implements C0LFS {
    public ArrayList<String> LIZ;

    @Override // X.C0LFS
    public final boolean checkArgs() {
        return true;
    }

    @Override // X.C0LFS
    public final int type() {
        return 3;
    }

    @Override // X.C0LFS
    public final void serialize(Bundle bundle) {
        bundle.putStringArrayList("AWEME_EXTRA_VIDEO_MESSAGE_PATH", this.LIZ);
    }

    @Override // X.C0LFS
    public final void unserialize(Bundle bundle) {
        this.LIZ = bundle.getStringArrayList("AWEME_EXTRA_VIDEO_MESSAGE_PATH");
    }
}
