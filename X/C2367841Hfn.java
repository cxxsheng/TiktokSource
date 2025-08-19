package X;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1Hfn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367841Hfn implements InterfaceC2368111HgE<C2219731BnU> {
    public static final C2367841Hfn LIZ = new C2367841Hfn();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // X.InterfaceC2368111HgE
    public final C2219731BnU LIZ(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> listLIZJ = null;
        boolean zNextBoolean = false;
        List<PointF> listLIZJ2 = null;
        List<PointF> listLIZJ3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName.hashCode()) {
                case 99:
                    if (strNextName.equals("c")) {
                        zNextBoolean = jsonReader.nextBoolean();
                        break;
                    } else {
                        break;
                    }
                case 105:
                    if (strNextName.equals("i")) {
                        listLIZJ2 = C2367921Hfv.LIZJ(jsonReader, f);
                        break;
                    } else {
                        break;
                    }
                case 111:
                    if (strNextName.equals("o")) {
                        listLIZJ3 = C2367921Hfv.LIZJ(jsonReader, f);
                        break;
                    } else {
                        break;
                    }
                case 118:
                    if (strNextName.equals("v")) {
                        listLIZJ = C2367921Hfv.LIZJ(jsonReader, f);
                        break;
                    } else {
                        break;
                    }
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (listLIZJ != null && listLIZJ2 != null && listLIZJ3 != null) {
            if (listLIZJ.isEmpty()) {
                return new C2219731BnU(new PointF(), false, Collections.emptyList());
            }
            int size = listLIZJ.size();
            PointF pointF = listLIZJ.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i = 1; i < size; i++) {
                PointF pointF2 = listLIZJ.get(i);
                int i2 = i - 1;
                arrayList.add(new C2366761He3(C2366531Hdg.LIZ(listLIZJ.get(i2), listLIZJ3.get(i2)), C2366531Hdg.LIZ(pointF2, listLIZJ2.get(i)), pointF2));
            }
            if (zNextBoolean) {
                PointF pointF3 = listLIZJ.get(0);
                int i3 = size - 1;
                arrayList.add(new C2366761He3(C2366531Hdg.LIZ(listLIZJ.get(i3), listLIZJ3.get(i3)), C2366531Hdg.LIZ(pointF3, listLIZJ2.get(0)), pointF3));
            }
            return new C2219731BnU(pointF, zNextBoolean, arrayList);
        }
        throw new IllegalArgumentException("Shape data was missing information.");
    }
}
