package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.LiveType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.13xT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20220813xT {

    @SerializedName("room_black_list")
    public List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{LiveType.AUDIO_LIVE.getTag(), LiveType.PAID_LIVE.getTag(), LiveType.VS_LIVE.getTag(), LiveType.MEDIA_LIVE.getTag(), LiveType.AD_LIVE.getTag()});

    public final List<String> LIZ() {
        return this.LIZ;
    }
}
