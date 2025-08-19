package X;

import androidx.collection.RenamedArrayMap;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19395210nb extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "user";
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) throws NumberFormatException {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        String result = data.getResult();
        if (result == null) {
            return false;
        }
        IProfileService iProfileServiceLIZ = ProfileServiceImpl.LIZ();
        RenamedArrayMap<String, Object> renamedArrayMap = new RenamedArrayMap<>();
        renamedArrayMap.put("scan_from", data.LIZJ.getSourceType());
        renamedArrayMap.put("previous_page", data.LJ);
        if (data.LIZJ == ScanFrom.SCAN_ALBUM) {
            str = "scan_album";
        } else {
            str = "scan_cam";
        }
        renamedArrayMap.put("previous_page_position", str);
        renamedArrayMap.put("second_previous_page", data.LJII);
        renamedArrayMap.put("schema_type", data.LJFF);
        renamedArrayMap.put("object_id", data.LJI);
        renamedArrayMap.put("scan_qr_type", Integer.valueOf(data.LIZIZ));
        renamedArrayMap.put("close_friend_item_id", data.LJIIJ.get("cf_aweme_id"));
        Boolean boolValueOf = Boolean.valueOf(iProfileServiceLIZ.handleScannedUserProfileUrl(result, renamedArrayMap));
        if (boolValueOf == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }
}
