package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.contact.model.ContactFollowCondition;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1841990xvO implements C0LU6<IMUser> {
    public final List<String> LIZ;
    public final boolean LIZIZ;

    public abstract List<ContactFollowCondition> LJI();

    public abstract String LJII();

    @Override // X.C0LU6
    public final void onInit() {
    }

    @Override // X.C0LU6
    public final void onRelease() {
    }

    @Override // X.C0LU6
    public final Unit LIZIZ() {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final Unit LIZJ() {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final Object LIZLLL(List list, Continuation continuation) {
        return Unit.INSTANCE;
    }

    public AbstractC1841990xvO(List<String> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }

    @Override // X.C0LU6
    public final Object LJ(String str, List<? extends IMUser> list, Continuation<? super C0LUF<IMUser>> continuation) {
        List listLIZLLL = C1754270vdu.LIZJ().LIZLLL(str, list);
        Intrinsics.checkNotNullExpressionValue(listLIZLLL, "searchIMContact(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZLLL) {
            if (obj instanceof IMUser) {
                arrayList.add(obj);
            }
        }
        return new C0LUF(str, arrayList, false, 0L);
    }

    @Override // X.C0LU6
    public final Object LJFF(int i, long j, Continuation continuation) {
        List listLIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMContactAdaptDataLayer.LIZ.getClass();
        if (!IMContactAdaptDataLayer.LJIIJ()) {
            C194974119t c194974119tLJIILLIIL = C194974119t.LJIILLIIL();
            List<String> list = this.LIZ;
            String strLJII = LJII();
            boolean z = this.LIZIZ;
            c194974119tLJIILLIIL.getClass();
            listLIZ = C194974119t.LJI(i + 5, "UserDaoDataSource-onLoad", strLJII, z, (int) j, list);
        } else {
            C0FS5 c0fs5 = C0FS5.LIZ;
            List<ContactFollowCondition> listLJI = LJI();
            List<String> listEmptyList = this.LIZ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            boolean z2 = this.LIZIZ;
            c0fs5.getClass();
            listLIZ = C0FS5.LIZ(i + 5, (int) j, "UserDaoDataSource-onLoad", listLJI, z2, listEmptyList);
        }
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserDaoDataSource 数据库加载耗时：");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(" 个数：");
        sb.append(i);
        sb.append(" 偏移：");
        sb.append(j);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Intrinsics.checkNotNull(listLIZ);
        return new C0LUA(listLIZ, !listLIZ.isEmpty(), j + listLIZ.size(), null);
    }

    @Override // X.C0LU6
    public final Object LIZ(int i, String str, long j, Continuation continuation) throws Exception {
        C0MQB.LIZ();
        throw null;
    }
}
