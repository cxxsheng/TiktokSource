package X;

import com.bytedance.badger.module.BadgerModuleBase;
import com.bytedance.badger.module.BadgerModuleRegistry;
import com.bytedance.badger.module.BasicInfoModule;
import com.bytedance.badger.module.DrmIdProvider;
import com.bytedance.badger.module.SoterProvider;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.reflect.KProperty;

/* renamed from: X.0I6W, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I6W {
    public static final void LIZ() {
        for (BadgerModuleBase badgerModuleBase : CollectionsKt__CollectionsKt.listOf((Object[]) new BadgerModuleBase[]{new BasicInfoModule(), new DrmIdProvider(), new SoterProvider()})) {
            C2353411Gxc.LJIIL.getClass();
            C0IIQ c0iiq = C2353411Gxc.LJIIJJI;
            KProperty[] kPropertyArr = C2353411Gxc.LIZ;
            if (((Collection) c0iiq.LIZ()).contains(badgerModuleBase.getName())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerModules: ");
                sb.append(badgerModuleBase.getName());
                sb.append(" is disabled");
                C465240I6d.LIZJ("BadgerModules", StringBuilderCache.release(sb));
            } else {
                BadgerModuleRegistry.registerProvider(badgerModuleBase);
            }
        }
    }
}
