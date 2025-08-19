package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Cb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19758212Cb {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("fold_screen_device_list")
    public final List<String> LIZIZ;

    @SerializedName("dig_hole_device_list")
    public final List<String> LIZJ;

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C19758212Cb() {
        this(true, CollectionsKt__CollectionsJVMKt.listOf("PEUM00"), new ArrayList());
    }

    public C19758212Cb(boolean z, List<String> foldScreenList, List<String> digHoleList) {
        Intrinsics.checkNotNullParameter(foldScreenList, "foldScreenList");
        Intrinsics.checkNotNullParameter(digHoleList, "digHoleList");
        this.LIZ = z;
        this.LIZIZ = foldScreenList;
        this.LIZJ = digHoleList;
    }
}
