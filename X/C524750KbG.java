package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0KbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524750KbG extends XBaseParamModel {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public List<String> LIZ;
    public String LIZIZ;
    public boolean LIZLLL;
    public boolean LJFF;
    public int LJI;
    public int LJII;
    public int LIZJ = 1;
    public String LJ = "";

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("mediaTypes");
        arrayList.add("sourceType");
        arrayList.add("maxCount");
        arrayList.add("compressImage");
        arrayList.add("saveToPhotoAlbums");
        arrayList.add("cameraType");
        arrayList.add("needBinaryData");
        arrayList.add("compressWidth");
        arrayList.add("compressHeight");
        return arrayList;
    }
}
