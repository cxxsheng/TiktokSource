package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;

@Deprecated(message = "先保留，实验后期关闭")
@ABKey("do_frame_opt")
/* renamed from: X.0jXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289140jXh {

    @Group(isDefault = true, value = "default")
    public static final C1289170jXk LIZ = new Object() { // from class: X.0jXk

        @SerializedName("open")
        public boolean LIZ;

        @SerializedName("close_delay_time")
        public int LIZIZ = 1000;
    };
}
