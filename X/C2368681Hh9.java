package X;

import com.lynx.component.svg.parser.PreserveAspectRatio;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1Hh9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2368681Hh9 {
    public static final Map<String, PreserveAspectRatio.Alignment> LIZ;

    static {
        HashMap map = new HashMap(10);
        LIZ = map;
        map.put("none", PreserveAspectRatio.Alignment.none);
        map.put("xMinYMin", PreserveAspectRatio.Alignment.xMinYMin);
        map.put("xMidYMin", PreserveAspectRatio.Alignment.xMidYMin);
        map.put("xMaxYMin", PreserveAspectRatio.Alignment.xMaxYMin);
        map.put("xMinYMid", PreserveAspectRatio.Alignment.xMinYMid);
        map.put("xMidYMid", PreserveAspectRatio.Alignment.xMidYMid);
        map.put("xMaxYMid", PreserveAspectRatio.Alignment.xMaxYMid);
        map.put("xMinYMax", PreserveAspectRatio.Alignment.xMinYMax);
        map.put("xMidYMax", PreserveAspectRatio.Alignment.xMidYMax);
        map.put("xMaxYMax", PreserveAspectRatio.Alignment.xMaxYMax);
    }
}
