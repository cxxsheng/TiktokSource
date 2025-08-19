package X;

import android.os.Bundle;
import java.util.ArrayList;

/* renamed from: X.0LFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543990LFa implements C0LFS {
    public ArrayList<String> LIZ = new ArrayList<>();
    public boolean LIZIZ;

    @Override // X.C0LFS
    public final boolean checkArgs() {
        return true;
    }

    @Override // X.C0LFS
    public final int type() {
        return 6;
    }

    @Override // X.C0LFS
    public final void serialize(Bundle bundle) {
        bundle.putStringArrayList("AWEME_EXTRA_MIX_MESSAGE_PATH", this.LIZ);
        bundle.putString("_aweme_open_sdk_params_image_album", String.valueOf(this.LIZIZ));
    }

    @Override // X.C0LFS
    public final void unserialize(Bundle bundle) {
        this.LIZ.clear();
        ArrayList<String> stringArrayList = bundle.getStringArrayList("AWEME_EXTRA_MIX_MESSAGE_PATH");
        if (stringArrayList != null) {
            this.LIZ = stringArrayList;
        }
        this.LIZIZ = Boolean.parseBoolean(bundle.getString("_aweme_open_sdk_params_image_album"));
    }
}
