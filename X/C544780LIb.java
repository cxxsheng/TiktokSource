package X;

import android.os.Bundle;

/* renamed from: X.0LIb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544780LIb implements C0LFS {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;

    @Override // X.C0LFS
    public final boolean checkArgs() {
        return true;
    }

    @Override // X.C0LFS
    public final int type() {
        return 9;
    }

    @Override // X.C0LFS
    public final void serialize(Bundle bundle) {
        bundle.putString("micro_app_object_app_id", this.LIZ);
        bundle.putString("micro_app_object_title", this.LIZIZ);
        bundle.putString("micro_app_object_only_path", this.LIZJ);
        bundle.putString("micro_app_object_query", this.LIZLLL);
        bundle.putString("micro_app_object_image_id", this.LJ);
        bundle.putString("micro_app_object_third_app_schema", this.LJFF);
    }

    @Override // X.C0LFS
    public final void unserialize(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.LIZ = bundle.getString("micro_app_object_app_id");
        this.LIZIZ = bundle.getString("micro_app_object_title");
        this.LIZJ = bundle.getString("micro_app_object_only_path");
        this.LIZLLL = bundle.getString("micro_app_object_query");
        this.LJ = bundle.getString("micro_app_object_image_id");
        this.LJFF = bundle.getString("micro_app_object_third_app_schema");
    }
}
