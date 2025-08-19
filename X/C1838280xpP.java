package X;

import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xpP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838280xpP {
    public String LIZ;
    public int LIZIZ;
    public Integer LIZJ;
    public List<String> LIZLLL;
    public String LJ;
    public Map<String, String> LJFF;
    public Map<String, String> LJI;
    public Map<String, String> LJII;
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";
    public long LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;

    public final CreateGroupParams LIZ() {
        CreateGroupParams createGroupParams = new CreateGroupParams();
        createGroupParams.setUuid(this.LJ);
        createGroupParams.setCreateSource(this.LIZ);
        createGroupParams.setGroupCreateType(this.LIZIZ);
        List<String> memberList = createGroupParams.getMemberList();
        List<String> listEmptyList = this.LIZLLL;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        memberList.addAll(listEmptyList);
        if (this.LJFF != null) {
            Map<String, String> extParams = createGroupParams.getExtParams();
            Map<String, String> map = this.LJFF;
            Intrinsics.checkNotNull(map);
            extParams.putAll(map);
        }
        createGroupParams.setMobExt(this.LJI);
        createGroupParams.setMobTechnicalExt(this.LJII);
        createGroupParams.setSourceType(6);
        createGroupParams.setNewGroupType(this.LIZJ);
        createGroupParams.setCoPlayroomId(this.LJIIIIZZ);
        createGroupParams.setCoPlayConvShortId(this.LJIIIZ);
        createGroupParams.setFromMsgId(this.LJIIJ);
        createGroupParams.setNotDismiss(this.LJIIJJI);
        createGroupParams.setFullScreen(this.LJIIL);
        createGroupParams.setForceHeadLargeStyle(this.LJIILIIL);
        createGroupParams.setNeedTitle(this.LJIILJJIL);
        return createGroupParams;
    }

    public final void LIZIZ(Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.LIZIZ = iIntValue;
    }

    public final void LIZJ(List list) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
        } else {
            arrayList = null;
        }
        this.LIZLLL = arrayList;
    }
}
