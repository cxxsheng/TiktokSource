package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberContactPickerHelper;
import com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQV, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MQV extends DefaultHeadRender {
    public final C0MQW LJ;

    public C0MQV(C0MQW p) {
        Intrinsics.checkNotNullParameter(p, "p");
        this.LJ = p;
    }

    @Override // com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender, X.C0MQR
    public Map<String, C0MQN> LJ(List<C1842120xvb> modelList) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        GroupMemberContactPickerHelper.HeadRoleEnum headRoleEnum = GroupMemberContactPickerHelper.HeadRoleEnum.OWNER;
        linkedHashMap.put(headRoleEnum.getHeadId(), new C0MQN(headRoleEnum.getHeadId(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f1141b5), (C0MQP) null, 12));
        GroupMemberContactPickerHelper.HeadRoleEnum headRoleEnum2 = GroupMemberContactPickerHelper.HeadRoleEnum.MANAGER;
        linkedHashMap.put(headRoleEnum2.getHeadId(), new C0MQN(headRoleEnum2.getHeadId(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114420), (C0MQP) null, 12));
        linkedHashMap.put(GroupMemberContactPickerHelper.HeadRoleEnum.ORDINARY.getHeadId(), new C0MQN(headRoleEnum2.getHeadId(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f114153), (C0MQP) null, 12));
        if (this.LJ.LIZ) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator<T> it = modelList.iterator();
            while (it.hasNext()) {
                String str = ((C1842120xvb) it.next()).LIZIZ;
                Integer num = (Integer) linkedHashMap2.get(str);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                linkedHashMap2.put(str, Integer.valueOf(iIntValue + 1));
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (linkedHashMap2.containsKey(entry.getKey())) {
                    C0MQN c0mqn = (C0MQN) entry.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c0mqn.LIZIZ);
                    sb.append('(');
                    sb.append(linkedHashMap2.get(entry.getKey()));
                    sb.append("人)");
                    c0mqn.LIZIZ = StringBuilderCache.release(sb);
                }
            }
        }
        return linkedHashMap;
    }
}
