package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hPY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207210hPY extends C1207320hPj implements QModel, InterfaceC1204960hLv, InterfaceC1205150hME {

    @SerializedName("card_type_name")
    public String a;

    @SerializedName("raw_data")
    public String b;

    @SerializedName("conversation_id")
    public String c;

    @SerializedName("conversation_info")
    public AiConversationSearchInfo d;

    @SerializedName("ai_search_real_time_req")
    public JsonObject e;

    @SerializedName("use_client_style")
    public Boolean f;

    @SerializedName("bytesync_data")
    public List<String> g;

    @SerializedName("card_data")
    public C1208130hR2 h;

    @SerializedName("stream_data")
    public List<C1205890hNQ> i = new ArrayList();

    @SerializedName("local_business_info")
    public C1207330hPk j = new C1207330hPk();

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 737614;
    }

    public final List<String> LIZJ() {
        return this.g;
    }

    public final C1207330hPk LJ() {
        return this.j;
    }

    public final List<C1205890hNQ> LJFF() {
        return this.i;
    }

    @Override // X.InterfaceC1204960hLv
    public final String getConversationId() {
        return this.c;
    }

    @Override // X.InterfaceC1204960hLv
    public final AiConversationSearchInfo getConversationInfo() {
        return this.d;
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
    public final boolean isUseClientStyle() {
        return !Intrinsics.areEqual(this.f, Boolean.FALSE);
    }

    @Override // X.InterfaceC1204960hLv
    public final boolean needSaveHistory() {
        Integer needSaveHistory = getNeedSaveHistory();
        if (needSaveHistory != null && needSaveHistory.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final C1208130hR2 LIZLLL() {
        if (this.h == null) {
            String str = this.b;
            if (str == null) {
                str = "";
            }
            this.h = (C1208130hR2) C1207600hQB.LIZIZ(str, C1208130hR2.class);
        }
        return this.h;
    }

    @Override // X.InterfaceC1204960hLv
    public final void setConversationId(String str) {
        this.c = str;
    }

    @Override // X.InterfaceC1204960hLv
    public final void setConversationInfo(AiConversationSearchInfo aiConversationSearchInfo) {
        this.d = aiConversationSearchInfo;
    }

    @Override // X.C1207320hPj, X.InterfaceC1204960hLv
    public final void updateIsFold(boolean z) {
        super.updateIsFold(z);
    }

    @Override // X.InterfaceC1204960hLv
    public final void setUseClientStyle(boolean z) {
        this.f = Boolean.valueOf(z);
    }

    @Override // X.InterfaceC1205150hME
    public final void LIZ(C1205890hNQ c1205890hNQ) {
        if (c1205890hNQ == null) {
            return;
        }
        this.i.add(c1205890hNQ);
    }

    public final void LIZIZ(List<C1205890hNQ> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.i.addAll(list);
    }
}
