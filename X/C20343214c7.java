package X;

import com.bytedance.common.utility.Logger;
import java.util.HashMap;
import java.util.Observable;

/* renamed from: X.14c7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20343214c7 extends Observable {
    public static volatile C20343214c7 LIZ = null;
    public static volatile String LIZIZ = "";
    public static volatile String LIZJ = "";

    public final void LIZ(String str, String str2, String str3, String str4, String str5, String str6) {
        Logger.debug();
        LIZIZ = str2;
        LIZJ = str4;
        HashMap map = new HashMap();
        map.put("store_idc", str);
        map.put("store_region", str2);
        map.put("region_source", str3);
        map.put("region_legacy_user", str4);
        map.put("sec_uid", str5);
        map.put("logid", str6);
        setChanged();
        notifyObservers(map);
    }
}
