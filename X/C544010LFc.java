package X;

import android.os.Bundle;
import java.util.ArrayList;

/* renamed from: X.0LFc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544010LFc implements C0LFS {
    public ArrayList<String> LIZ;
    public boolean LIZIZ;

    @Override // X.C0LFS
    public final boolean checkArgs() {
        return true;
    }

    @Override // X.C0LFS
    public final int type() {
        return 2;
    }

    @Override // X.C0LFS
    public final void serialize(Bundle bundle) {
        bundle.putStringArrayList("AWEME_EXTRA_IMAGE_MESSAGE_PATH", this.LIZ);
        bundle.putString("_aweme_open_sdk_params_image_album_to_single_video", String.valueOf(this.LIZIZ));
    }

    @Override // X.C0LFS
    public final void unserialize(Bundle bundle) {
        this.LIZ = bundle.getStringArrayList("AWEME_EXTRA_IMAGE_MESSAGE_PATH");
        this.LIZIZ = Boolean.parseBoolean(bundle.getString("_aweme_open_sdk_params_image_album_to_single_video"));
    }
}
