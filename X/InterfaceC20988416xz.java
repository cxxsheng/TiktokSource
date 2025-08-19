package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import io.reactivex.Observable;

/* renamed from: X.16xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20988416xz {
    public static final C20962516to LIZ = C20962516to.LIZ;

    Observable<ExtraResponse<IAnchorLinkUserList, Extra>> getLinkAnchorList(long j, long j2, long j3, long j4, int i, boolean z, String str, long j5);

    Observable<ExtraResponse<Object, Extra>> sendSignalV3(long j, String str, int i);
}
