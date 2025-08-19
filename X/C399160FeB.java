package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0FeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C399160FeB extends AbstractC399120Fe7 {
    public final List<C399190FeE> LIZLLL;
    public final List<C08QJ> LJ;

    @Override // X.AbstractC399120Fe7
    public final List<C08QJ> LIZIZ() {
        return this.LJ;
    }

    public List<C399190FeE> LJ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC399120Fe7
    public String LIZLLL() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114aa7);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    @Override // X.AbstractC399120Fe7
    public final int LIZ() {
        Set set;
        List listLJ = C559050LpU.LJ(this.LIZ);
        if (listLJ != null) {
            set = CollectionsKt___CollectionsKt.toSet(listLJ);
        } else {
            set = null;
        }
        Iterator<C399190FeE> it = LJ().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(set, it.next().LIZIZ)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return RangesKt___RangesKt.coerceAtLeast(i, 0);
    }

    @Override // X.AbstractC399120Fe7
    public final boolean LIZJ(int i) throws NumberFormatException {
        long jLongValue;
        String jSONString;
        Long longOrNull;
        C08QH c08qh = this.LIZIZ;
        if (c08qh != null) {
            c08qh.enableClick(false);
        }
        C399500Fej c399500FejLIZ = C399510Fek.LIZ();
        String str = this.LIZ;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        int i2 = Integer.parseInt("71");
        C399190FeE c399190FeE = (C399190FeE) CollectionsKt___CollectionsKt.getOrNull(LJ(), i);
        if (c399190FeE != null) {
            jSONString = FormatExtensionKtKt.toJSONString(c399190FeE.LIZIZ);
        } else {
            jSONString = null;
        }
        c399500FejLIZ.LIZJ(jLongValue, i2, String.valueOf(jSONString), new IRequestListener<Object>() { // from class: X.0FeA
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                C08QH c08qh2 = this.a.LIZIZ;
                if (c08qh2 != null) {
                    c08qh2.enableClick(true);
                }
                C08QH c08qh3 = this.a.LIZIZ;
                if (c08qh3 != null) {
                    c08qh3.dismissAllowingStateLoss();
                }
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String string;
                C08QH c08qh2 = this.a.LIZIZ;
                if (c08qh2 != null) {
                    c08qh2.enableClick(true);
                }
                C399160FeB c399160FeB = this.a;
                C08QH c08qh3 = c399160FeB.LIZIZ;
                if (c08qh3 != null) {
                    c08qh3.setChecked(c399160FeB.LIZ());
                }
                C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f113c2e, 0, 12);
                IMModuleTag iMModuleTag = IMModuleTag.SHARED_ALBUM;
                if (iMError == null || (string = iMError.toString()) == null) {
                    string = "update share permission failed";
                }
                IMLog2.LIZJ(iMModuleTag, string);
            }
        });
        return true;
    }

    public C399160FeB(String str) {
        super(str);
        ArrayList arrayList = new ArrayList();
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1141fc);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        GroupRole groupRole = GroupRole.OWNER;
        GroupRole groupRole2 = GroupRole.MANAGER;
        arrayList.add(new C399190FeE(strLJFF, SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(GroupRole.ORDINARY.getValue()), Integer.valueOf(groupRole.getValue()), Integer.valueOf(groupRole2.getValue())})));
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f1141c0);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        arrayList.add(new C399190FeE(strLJFF2, SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(groupRole.getValue()), Integer.valueOf(groupRole2.getValue())})));
        this.LIZLLL = arrayList;
        List<C399190FeE> listLJ = LJ();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
        Iterator<T> it = listLJ.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C08QJ(((C399190FeE) it.next()).LIZ));
        }
        this.LJ = arrayList2;
    }
}
