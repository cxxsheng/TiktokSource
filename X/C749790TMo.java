package X;

import com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749790TMo {
    public static final void LIZ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        if (creationId == null || creationId.length() == 0) {
            videoPublishEditModel.getEditContextModel().setCreationId(UUID.randomUUID().toString());
        }
        videoPublishEditModel.getEditContextModel().getCreationId();
        if (videoPublishEditModel.nleDataSessionReference == null) {
            videoPublishEditModel.nleDataSessionReference = new NLEDataSessionReference() { // from class: X.0TMu
                public String LIZ;

                @Override // com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference
                public final void runTransaction(InterfaceC732140Sgz interfaceC732140Sgz) {
                }

                @Override // com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference
                public final String getNleData() {
                    String str = this.LIZ;
                    if (str == null) {
                        return "";
                    }
                    return str;
                }

                @Override // com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference
                public final C0CVE dataSnapshot() {
                    return new C0CVE(this.LIZ);
                }

                @Override // com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference
                public final void setNleData(String str) {
                    this.LIZ = str;
                }

                @Override // com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference
                public final C0CVE dataSnapshot(String str) {
                    return new C0CVE(this.LIZ);
                }
            };
        }
    }
}
