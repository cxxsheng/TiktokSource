package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

@ProtoMessage("webcast.im.AdminPrivilegeStruct")
/* renamed from: X.07J1, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07J1 {

    @SerializedName("privilege")
    public int LIZ;

    @SerializedName("op")
    public int LIZIZ;

    @SerializedName("current_privileges")
    public List<Integer> LIZJ = new ArrayList();
}
