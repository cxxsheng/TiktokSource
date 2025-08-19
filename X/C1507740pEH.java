package X;

import com.bytedance.android.live.browser.jsbridge.newmethods.AlertMethod;
import com.google.gson.annotations.SerializedName;
import java.util.Locale;

/* renamed from: X.0pEH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507740pEH {

    @SerializedName("data")
    public C1507730pEG LIZ;

    @SerializedName("msg")
    public String LIZIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0pEG] */
    public C1507740pEH(final boolean z, final AlertMethod.ActionType actionType) {
        this.LIZ = new Object(z, actionType) { // from class: X.0pEG

            @SerializedName("confirm")
            public boolean LIZ;

            @SerializedName("cancel")
            public boolean LIZIZ;

            @SerializedName("action")
            public String LIZJ;

            {
                this.LIZ = z;
                this.LIZIZ = !z;
                this.LIZJ = actionType.name().toLowerCase(Locale.getDefault());
            }
        };
        this.LIZIZ = "SUCCESS";
    }
}
