package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.imagetemplate.ResourceItem;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0K3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515570K3s {

    @SerializedName("list")
    public List<ResourceItem> LIZ;

    public final List<ResourceItem> LIZ() {
        return this.LIZ;
    }

    public C515570K3s() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public C515570K3s(List<ResourceItem> list) {
        this.LIZ = list;
    }
}
