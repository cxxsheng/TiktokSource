package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import java.util.ArrayList;

/* renamed from: X.0hPX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207200hPX extends C1207320hPj implements InterfaceC1204960hLv {

    @SerializedName("raw_data")
    public final String a;

    @SerializedName("conversation_info")
    public AiConversationSearchInfo b;
    public final ArrayList<String> c = new ArrayList<>();

    @Override // X.InterfaceC1204960hLv
    public final String getConversationId() {
        return null;
    }

    @Override // X.InterfaceC1204960hLv
    public final boolean isUseClientStyle() {
        throw null;
    }

    @Override // X.InterfaceC1204960hLv
    public final void setConversationId(String str) {
    }

    @Override // X.InterfaceC1204960hLv
    public final void setUseClientStyle(boolean z) {
    }

    public final String LIZIZ() {
        return this.a;
    }

    @Override // X.InterfaceC1204960hLv
    public final AiConversationSearchInfo getConversationInfo() {
        return this.b;
    }

    @Override // X.InterfaceC1204960hLv
    public final Boolean checkIsFold() {
        return isFold();
    }

    @Override // X.InterfaceC1204960hLv
    public final String obtainFoldId() {
        return getFoldId();
    }

    @Override // X.InterfaceC1204960hLv
    public final boolean needSaveHistory() {
        Integer needSaveHistory = getNeedSaveHistory();
        if (needSaveHistory != null && needSaveHistory.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1204960hLv
    public final void setConversationInfo(AiConversationSearchInfo aiConversationSearchInfo) {
        this.b = aiConversationSearchInfo;
    }

    @Override // X.C1207320hPj, X.InterfaceC1204960hLv
    public final void updateIsFold(boolean z) {
        super.updateIsFold(z);
    }
}
