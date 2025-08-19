package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469600oEl {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public final Map<String, String> LJI;
    public String LJII;
    public final Map<String, String> LJIIIIZZ;
    public final Map<String, String> LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final List<String> LJIIL;

    public C1469600oEl(String scene, String launchFrom, String location, String str, String str2, String str3, Map map, Map map2, Map map3, boolean z, boolean z2, List list, int i) {
        Object anchorAction;
        String entranceForm = str;
        String enterFromMerge = str2;
        String enterPosition = str3;
        Map bdpLogExtra = map;
        Map queryExtra = map2;
        Map customFieldExtra = map3;
        boolean z3 = z;
        List serverScenes = list;
        entranceForm = (i & 8) != 0 ? "" : entranceForm;
        enterFromMerge = (i & 16) != 0 ? "" : enterFromMerge;
        enterPosition = (i & 32) != 0 ? "" : enterPosition;
        if ((i & 64) != 0) {
            anchorAction = "";
        } else {
            anchorAction = null;
        }
        bdpLogExtra = (i & 128) != 0 ? new LinkedHashMap() : bdpLogExtra;
        String path = (i & 256) == 0 ? null : "";
        queryExtra = (i & 512) != 0 ? new LinkedHashMap() : queryExtra;
        customFieldExtra = (i & 1024) != 0 ? new LinkedHashMap() : customFieldExtra;
        z3 = (i & 2048) != 0 ? false : z3;
        boolean z4 = (i & 4096) == 0 ? z2 : false;
        serverScenes = (i & 8192) != 0 ? new ArrayList() : serverScenes;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(entranceForm, "entranceForm");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        Intrinsics.checkNotNullParameter(anchorAction, "anchorAction");
        Intrinsics.checkNotNullParameter(bdpLogExtra, "bdpLogExtra");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(queryExtra, "queryExtra");
        Intrinsics.checkNotNullParameter(customFieldExtra, "customFieldExtra");
        Intrinsics.checkNotNullParameter(serverScenes, "serverScenes");
        this.LIZ = scene;
        this.LIZIZ = launchFrom;
        this.LIZJ = location;
        this.LIZLLL = entranceForm;
        this.LJ = enterFromMerge;
        this.LJFF = enterPosition;
        this.LJI = bdpLogExtra;
        this.LJII = path;
        this.LJIIIIZZ = queryExtra;
        this.LJIIIZ = customFieldExtra;
        this.LJIIJ = z3;
        this.LJIIJJI = z4;
        this.LJIIL = serverScenes;
    }
}
