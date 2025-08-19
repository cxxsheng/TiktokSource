package X;

import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import java.util.List;

/* renamed from: X.0GIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417410GIe implements C0GK4 {
    public final /* synthetic */ AiProfileTaskResponse LIZ;

    @Override // X.C0GK4
    public final AigcProcessResponse LIZIZ() {
        return null;
    }

    @Override // X.C0GK4
    public final List<AIGenerationLivePhotoInfo> LIZLLL() {
        return null;
    }

    @Override // X.C0GK4
    public final List<String> LJ() {
        return null;
    }

    @Override // X.C0GK4
    public final List<String> LJFF() {
        return null;
    }

    @Override // X.C0GK4
    public final String LJI() {
        return null;
    }

    @Override // X.C0GK4
    public final AiProfileTaskResponse LJII() {
        return this.LIZ;
    }

    @Override // X.C0GK4
    public final AiGenerationTaskMediaEnum mediaType() {
        return AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage;
    }

    @Override // X.C0GK4
    public final String LIZ() {
        return this.LIZ.getStatusMsgImpl();
    }

    @Override // X.C0GK4
    public final int LIZJ() {
        return this.LIZ.getStatusCodeImpl();
    }

    public C417410GIe(AiProfileTaskResponse aiProfileTaskResponse) {
        this.LIZ = aiProfileTaskResponse;
    }
}
