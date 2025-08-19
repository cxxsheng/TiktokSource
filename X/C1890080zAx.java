package X;

import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0zAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890080zAx implements InterfaceC1887790z7G {
    public final InterfaceC1890130zB2 LIZ;

    public C1890080zAx() {
        this(new InterfaceC1890130zB2() { // from class: X.0zB0
            @Override // X.InterfaceC1890130zB2
            public int getGoodEnoughScanNumber() {
                return 0;
            }

            @Override // X.InterfaceC1890130zB2
            public List<Integer> getScansToDecode() {
                return Collections.EMPTY_LIST;
            }
        });
    }

    public C1890080zAx(InterfaceC1890130zB2 interfaceC1890130zB2) {
        Preconditions.checkNotNull(interfaceC1890130zB2);
        this.LIZ = interfaceC1890130zB2;
    }

    @Override // X.InterfaceC1887790z7G
    public QualityInfo getQualityInfo(int i) {
        boolean z;
        if (i >= this.LIZ.getGoodEnoughScanNumber()) {
            z = true;
        } else {
            z = false;
        }
        return ImmutableQualityInfo.of(i, z, false);
    }

    @Override // X.InterfaceC1887790z7G
    public int getNextScanNumberToDecode(int i) {
        List<Integer> scansToDecode = this.LIZ.getScansToDecode();
        if (scansToDecode != null && !scansToDecode.isEmpty()) {
            for (int i2 = 0; i2 < scansToDecode.size(); i2++) {
                if (scansToDecode.get(i2).intValue() > i) {
                    return scansToDecode.get(i2).intValue();
                }
            }
            return UserPublishActiveness.INVALID_VALUE;
        }
        return i + 1;
    }
}
