package X;

import android.os.Bundle;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0L5Q, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L5Q {
    public static ProfileEditSignatureFragmentNew LIZ(String str, List list) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        ProfileEditSignatureFragmentNew profileEditSignatureFragmentNew = new ProfileEditSignatureFragmentNew();
        Bundle bundle = new Bundle();
        bundle.putString("signature", str);
        bundle.putParcelableArrayList("signature_text_extra", arrayList);
        profileEditSignatureFragmentNew.setArguments(bundle);
        return profileEditSignatureFragmentNew;
    }
}
