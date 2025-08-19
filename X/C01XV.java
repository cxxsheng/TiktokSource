package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01XV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XV {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("type")
    public int LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public List<C01XW> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01XV)) {
            return false;
        }
        C01XV c01xv = (C01XV) obj;
        return Intrinsics.areEqual(this.LIZ, c01xv.LIZ) && this.LIZIZ == c01xv.LIZIZ && Intrinsics.areEqual(this.LIZJ, c01xv.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        List<C01XW> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkVideoItem(title=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01XV() {
        this(null, -1, null);
    }

    public final List<C01XX> LIZ() {
        ArrayList arrayList;
        String strLIZ;
        C01XW c01xw;
        String str;
        String str2;
        String str3;
        String str4;
        int i = this.LIZIZ;
        if (i != 0) {
            arrayList = null;
            if (i == 1) {
                ArrayList arrayList2 = new ArrayList();
                List<C01XW> list = this.LIZJ;
                if (list != null) {
                    int i2 = 0;
                    for (C01XW c01xw2 : list) {
                        List<String> listLIZIZ = c01xw2.LIZIZ();
                        if (listLIZIZ != null && listLIZIZ.size() >= 2) {
                            if (i2 == 0) {
                                int i3 = this.LIZIZ;
                                String str5 = this.LIZ;
                                String strLIZ2 = c01xw2.LIZ();
                                List<String> listLIZIZ2 = c01xw2.LIZIZ();
                                if (listLIZIZ2 != null) {
                                    str3 = listLIZIZ2.get(0);
                                } else {
                                    str3 = null;
                                }
                                List<String> listLIZIZ3 = c01xw2.LIZIZ();
                                if (listLIZIZ3 != null) {
                                    str4 = listLIZIZ3.get(1);
                                } else {
                                    str4 = null;
                                }
                                arrayList2.add(new C01XX(i3, str5, strLIZ2, str3, str4));
                            } else {
                                int i4 = this.LIZIZ;
                                String strLIZ3 = c01xw2.LIZ();
                                List<String> listLIZIZ4 = c01xw2.LIZIZ();
                                if (listLIZIZ4 != null) {
                                    str = listLIZIZ4.get(0);
                                } else {
                                    str = null;
                                }
                                List<String> listLIZIZ5 = c01xw2.LIZIZ();
                                if (listLIZIZ5 != null) {
                                    str2 = listLIZIZ5.get(1);
                                } else {
                                    str2 = null;
                                }
                                arrayList2.add(new C01XX(i4, null, strLIZ3, str, str2, 2));
                            }
                        }
                        i2++;
                    }
                }
                return arrayList2;
            }
        } else {
            arrayList = new ArrayList();
            int i5 = this.LIZIZ;
            String str6 = this.LIZ;
            List<C01XW> list2 = this.LIZJ;
            if (list2 == null || (c01xw = list2.get(0)) == null || (strLIZ = c01xw.LIZ()) == null) {
                strLIZ = "";
            }
            arrayList.add(new C01XX(i5, str6, strLIZ, null, null, 24));
        }
        return arrayList;
    }

    public C01XV(String str, int i, List<C01XW> list) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = list;
    }
}
