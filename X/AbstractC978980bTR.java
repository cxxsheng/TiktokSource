package X;

import android.text.TextUtils;
import bytekn.foundation.logger.Log;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.TaskState;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.ThreadMode;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.expression.CheckFailStrategy;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskTrigger;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0bTR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC978980bTR<T> implements InterfaceC979120bTf<T> {
    public final AbstractC978990bTS<?> LIZ;
    public TaskState LIZIZ;
    public final Map<String, Set<String>> LIZJ;

    @Override // X.InterfaceC979120bTf
    public void LJIIJ(C979040bTX context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC979120bTf
    public final TaskState LJIIIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC979120bTf
    public final boolean LIZIZ() {
        return this.LIZ.LJI;
    }

    @Override // X.InterfaceC979120bTf
    public final AtomicTaskTrigger LIZJ() {
        return this.LIZ.LJFF;
    }

    @Override // X.InterfaceC979120bTf
    public final List<String> LJII() {
        return this.LIZ.LJ;
    }

    @Override // X.InterfaceC979120bTf
    public final float LJIIJJI() {
        return this.LIZ.LJIIIIZZ;
    }

    @Override // X.InterfaceC979120bTf
    public final float priority() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC979120bTf
    public final ThreadMode threadMode() {
        return this.LIZ.LJIIIZ;
    }

    @Override // X.InterfaceC979120bTf
    public final TriggerType triggerType() {
        return this.LIZ.LIZJ;
    }

    @Override // X.InterfaceC979120bTf
    public final String getUniqueKey() {
        if (!TextUtils.isEmpty(this.LIZ.LIZ)) {
            return this.LIZ.LIZ;
        }
        return getId();
    }

    @Override // X.InterfaceC979120bTf
    public final String taskType() {
        if (Intrinsics.areEqual(this.LIZ.LIZIZ, "unknown_task")) {
            String name = getClass().getName();
            Intrinsics.checkNotNull(name);
            return name;
        }
        return this.LIZ.LIZIZ;
    }

    @Override // X.InterfaceC979120bTf
    public final boolean LIZLLL() {
        String trigger = TriggerType.Immediately.getTrigger();
        if (Intrinsics.areEqual(this.LIZ.LIZJ.getTrigger(), TriggerType.triggerCombination.getTrigger())) {
            return LJIIIIZZ(trigger, null, false);
        }
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return TextUtils.equals(this.LIZ.LIZJ.getTrigger(), trigger);
    }

    @Override // X.InterfaceC979120bTf
    public final void LIZ(TaskState taskState) {
        Intrinsics.checkNotNullParameter(taskState, "<set-?>");
        this.LIZIZ = taskState;
    }

    public AbstractC978980bTR(AbstractC978990bTS<?> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
        this.LIZIZ = TaskState.Pending;
        this.LIZJ = new LinkedHashMap();
    }

    @Override // X.InterfaceC979120bTf
    public final C979010bTU LJI(final C979040bTX context) {
        C979010bTU c979010bTU;
        InterfaceC781700Uej interfaceC781700Uej;
        CheckFailStrategy checkFailStrategy;
        Intrinsics.checkNotNullParameter(context, "context");
        List<C781440UeJ> list = this.LIZ.LJII;
        String str = "";
        if (list != null) {
            for (C781440UeJ c781440UeJ : list) {
                if (c781440UeJ.LIZ() != null && !TextUtils.isEmpty(c781440UeJ.LIZIZ())) {
                    C0UY5 impression = c781440UeJ.LIZ();
                    Intrinsics.checkNotNullParameter(impression, "impression");
                    if (!C0UY7.LIZ(impression, new AnonymousClass0330<Map<String, ? extends String>>() { // from class: X.0bTV
                        @Override // X.AnonymousClass0330
                        public final boolean LIZ(Map<String, ? extends Object> map) {
                            String strLIZIZ;
                            InterfaceC979030bTW interfaceC979030bTW;
                            String str2;
                            String str3;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (map != null) {
                                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                                    String key = entry.getKey();
                                    if ((key instanceof String) && (str2 = key) != null) {
                                        Object value = entry.getValue();
                                        if ((value instanceof String) && (str3 = (String) value) != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                                            linkedHashMap.put(str2, str3);
                                        }
                                    }
                                }
                            }
                            C979040bTX c979040bTX = context;
                            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                Object key2 = entry2.getKey();
                                c979040bTX.getClass();
                                Intrinsics.checkNotNullParameter(key2, "key");
                                Map<String, InterfaceC979030bTW> map2 = c979040bTX.LJ;
                                if (map2 != null && (interfaceC979030bTW = (InterfaceC979030bTW) ((LinkedHashMap) map2).get(key2)) != null) {
                                    strLIZIZ = interfaceC979030bTW.LIZIZ();
                                } else {
                                    strLIZIZ = null;
                                }
                                if (!StringsKt__StringsJVMKt.equals$default(strLIZIZ, (String) entry2.getValue(), false, 2, null)) {
                                    Log log = Log.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("key: ");
                                    sb.append((String) entry2.getKey());
                                    sb.append(", value: ");
                                    sb.append((String) entry2.getValue());
                                    sb.append(" not match");
                                    log.d("RunCheckExpression", StringBuilderCache.release(sb));
                                    return false;
                                }
                                Log log2 = Log.INSTANCE;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("key: ");
                                sb2.append((String) entry2.getKey());
                                sb2.append(", value: ");
                                sb2.append((String) entry2.getValue());
                                sb2.append(" match");
                                log2.d("RunCheckExpression", StringBuilderCache.release(sb2));
                            }
                            return true;
                        }
                    })) {
                        String strLIZIZ = c781440UeJ.LIZIZ();
                        if (Intrinsics.areEqual(strLIZIZ, "SKIP")) {
                            c979010bTU = new C979010bTU(false, CheckFailStrategy.SKIP, "");
                        } else if (Intrinsics.areEqual(strLIZIZ, "DISCARD")) {
                            c979010bTU = new C979010bTU(false, CheckFailStrategy.DISCARD, 4);
                        } else {
                            c979010bTU = new C979010bTU(false, CheckFailStrategy.DISCARD, "data is invalid: empty");
                        }
                    }
                } else {
                    c979010bTU = new C979010bTU(false, CheckFailStrategy.DISCARD, "data is invalid: empty");
                    break;
                }
            }
            c979010bTU = new C979010bTU(true, (CheckFailStrategy) null, 6);
        } else {
            c979010bTU = new C979010bTU(true, (CheckFailStrategy) null, 6);
        }
        if (!c979010bTU.LIZ) {
            return c979010bTU;
        }
        C978260bSH c978260bSHLIZJ = this.LIZ.LIZJ();
        if (c978260bSHLIZJ != null && c978260bSHLIZJ.LIZLLL() > 0 && (interfaceC781700Uej = context.LIZLLL) != null) {
            String strLIZJ = c978260bSHLIZJ.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            String strLIZIZ2 = c978260bSHLIZJ.LIZIZ();
            if (strLIZIZ2 != null) {
                str = strLIZIZ2;
            }
            if (!interfaceC781700Uej.LIZIZ(strLIZJ, str, null, Boolean.valueOf(c978260bSHLIZJ.LIZ()))) {
                int iLIZLLL = c978260bSHLIZJ.LIZLLL();
                if (iLIZLLL == 1 || iLIZLLL != 2) {
                    checkFailStrategy = CheckFailStrategy.DISCARD;
                } else {
                    checkFailStrategy = CheckFailStrategy.SKIP;
                }
                return new C979010bTU(false, checkFailStrategy, "requestComponentShow fail");
            }
        }
        return new C979010bTU(true, (CheckFailStrategy) null, 6);
    }

    @Override // X.InterfaceC979120bTf
    public void LJFF(C979040bTX context, C979010bTU checkResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkResult, "checkResult");
    }

    @Override // X.InterfaceC979120bTf
    public final boolean LJ(String trigger, String str) {
        String triggerType;
        C0UY5 c0uy5;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        AtomicTaskTrigger atomicTaskTrigger = this.LIZ.LJFF;
        if (atomicTaskTrigger != null) {
            triggerType = atomicTaskTrigger.getTriggerType();
        } else {
            triggerType = null;
        }
        if (!TextUtils.equals(triggerType, TriggerType.triggerCombination.getTrigger()) || (c0uy5 = this.LIZ.LIZLLL) == null || !C0UZV.LIZJ(c0uy5, trigger)) {
            return false;
        }
        C0UZV.LIZ(trigger, str, this.LIZJ);
        Map<String, Set<String>> recordTrigger = this.LIZJ;
        Intrinsics.checkNotNullParameter(recordTrigger, "recordTrigger");
        return C0UY7.LIZ(c0uy5, new C0UZX(recordTrigger));
    }

    @Override // X.InterfaceC979120bTf
    public final boolean LJIIIIZZ(String trigger, String str, boolean z) {
        boolean zEquals;
        Map<String, Set<String>> recordTrigger;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        String trigger2 = this.LIZ.LIZJ.getTrigger();
        TriggerType triggerType = TriggerType.triggerCombination;
        if (TextUtils.equals(trigger2, triggerType.getTrigger()) && !TextUtils.isEmpty(trigger)) {
            if (Intrinsics.areEqual(this.LIZ.LIZJ.getTrigger(), triggerType.getTrigger())) {
                C0UY5 c0uy5 = this.LIZ.LIZLLL;
                if (c0uy5 != null) {
                    zEquals = C0UZV.LIZJ(c0uy5, trigger);
                }
            } else {
                zEquals = TextUtils.equals(this.LIZ.LIZJ.getTrigger(), trigger);
            }
            if (zEquals) {
                if (Intrinsics.areEqual(trigger, TriggerType.Immediately.getTrigger()) && this.LIZJ.containsKey(trigger)) {
                    return false;
                }
                Map<String, Set<String>> map = this.LIZJ;
                if (!z) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(this.LIZJ);
                    C0UZV.LIZ(trigger, str, linkedHashMap);
                    recordTrigger = linkedHashMap;
                } else {
                    C0UZV.LIZ(trigger, str, map);
                    recordTrigger = map;
                }
                C0UY5 c0uy52 = this.LIZ.LIZLLL;
                if (c0uy52 == null) {
                    return false;
                }
                Intrinsics.checkNotNullParameter(recordTrigger, "recordTrigger");
                return C0UY7.LIZ(c0uy52, new C0UZX(recordTrigger));
            }
        }
        return false;
    }
}
