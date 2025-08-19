package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.share.improve.pkg.CollectionFolderSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* renamed from: X.15oK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20673715oK {
    public static CollectionFolderSharePackage LIZ(Bundle bundle) {
        String string;
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.LIZ = "collection_folder";
        if (bundle != null) {
            string = bundle.getString("folder_id");
        } else {
            string = null;
        }
        builder.LIZIZ = string;
        builder.LJIIJ.putAll(bundle);
        builder.LJIIJ.putString("panel_name", "share_2row_panel");
        builder.LJIIJ.putString("schema_type", "44");
        return new CollectionFolderSharePackage(builder);
    }
}
