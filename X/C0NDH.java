package X;

import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MallDrainageUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDH, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0NDH extends C0NDM {
    public final C0NDJ LIZLLL;
    public Map<String, ? extends Object> LJ;
    public List<String> LJFF;

    public boolean LIZIZ() {
        Object obj;
        Map<String, C0CXM> mapLIZIZ;
        C0CXM c0cxm;
        Map<String, Object> map = this.LIZLLL.LIZIZ;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("enter_from");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            obj2 = obj;
        }
        if (obj2 == null || (mapLIZIZ = ((C404170FmG) MallDrainageUtil.LJ.getValue()).LIZIZ()) == null || (c0cxm = mapLIZIZ.get(obj2)) == null) {
            return false;
        }
        this.LJ = c0cxm.LIZIZ();
        this.LJFF = c0cxm.LIZ();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0NDH.LIZJ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NDH(C0NDJ params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
    }

    public void LIZ(Map<String, Object> extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Map<String, ? extends Object> map = this.LJ;
        if (map != null) {
            extraParams.putAll(map);
        }
        List<String> list = this.LJFF;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                extraParams.remove(it.next());
            }
        }
    }
}
