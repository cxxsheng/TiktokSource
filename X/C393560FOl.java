package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393560FOl {

    @SerializedName("dialog_title")
    public final String LIZ;

    @SerializedName("dialog_message")
    public final String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C393560FOl() {
        this("请遵守群聊公约", "在公开群发言，需遵循法律法规以及《群聊公约》，如该群有风险可举报");
    }

    public C393560FOl(String dialogTitle, String dialogMessage) {
        Intrinsics.checkNotNullParameter(dialogTitle, "dialogTitle");
        Intrinsics.checkNotNullParameter(dialogMessage, "dialogMessage");
        this.LIZ = dialogTitle;
        this.LIZIZ = dialogMessage;
    }
}
