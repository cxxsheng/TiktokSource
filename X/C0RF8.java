package X;

import com.ss.android.ugc.asve.wrap.ASSimpleFaceDetectInfo;
import com.ss.android.ugc.asve.wrap.ASSimpleFaceInfo;
import com.ss.android.ugc.aweme.core.BeautyCategoryGender;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyComponent;

/* renamed from: X.0RF8, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RF8 implements InterfaceC698210RKe {
    public final /* synthetic */ CKRecordBeautyComponent LIZ;

    public C0RF8(CKRecordBeautyComponent cKRecordBeautyComponent) {
        this.LIZ = cKRecordBeautyComponent;
    }

    @Override // X.InterfaceC698210RKe
    public final void LIZ(ASSimpleFaceInfo[] aSSimpleFaceInfoArr, ASSimpleFaceDetectInfo[] aSSimpleFaceDetectInfoArr) {
        if (aSSimpleFaceInfoArr == null) {
            return;
        }
        CKRecordBeautyComponent cKRecordBeautyComponent = this.LIZ;
        if (!cKRecordBeautyComponent.v) {
            if (aSSimpleFaceInfoArr.length == 0) {
                cKRecordBeautyComponent.w = 0;
                return;
            }
            int i = cKRecordBeautyComponent.w + 1;
            cKRecordBeautyComponent.w = i;
            if (i < 6) {
                return;
            }
            for (ASSimpleFaceInfo aSSimpleFaceInfo : aSSimpleFaceInfoArr) {
                if (aSSimpleFaceInfo.a <= cKRecordBeautyComponent.a.LJFF) {
                    cKRecordBeautyComponent.A0(BeautyCategoryGender.FEMALE);
                    cKRecordBeautyComponent.v = true;
                    return;
                }
            }
            cKRecordBeautyComponent.A0(BeautyCategoryGender.MALE);
            cKRecordBeautyComponent.v = true;
        }
    }
}
