package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DialogMobEventModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0LvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562710LvO {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("subtitle")
    public final String LIZIZ;

    @SerializedName("button_desc")
    public String LIZJ;

    @SerializedName("mob_event_when_show")
    public DialogMobEventModel LIZLLL;

    @SerializedName("mob_event_when_click")
    public DialogMobEventModel LJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final DialogMobEventModel LIZIZ() {
        return this.LJ;
    }

    public final DialogMobEventModel LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }
}
