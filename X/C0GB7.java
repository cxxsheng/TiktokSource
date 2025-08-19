package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.social.experiment.PrivateRequestCallbackFixSettings;
import com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager;
import com.ss.android.ugc.aweme.social.utils.PrivateRequestManager;
import com.ss.android.ugc.aweme.social.utils.PrivateSyncTask$begin$1$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0GB7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GB7 implements Runnable {
    public CallbackRunnable _d_p;
    public Function3<? super CombineMixListResponse, ? super Integer, ? super Boolean, Unit> b;
    public String a = "";
    public final HashMap<String, Function3<CombineMixListResponse, Integer, Boolean, Unit>> c = new HashMap<>();

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = PrivateRequestManager.LIZ;
        String str = this.a;
        if (!PrivateRequestManager.LIZ) {
            C0GBC c0gbc = new C0GBC();
            C415530GAy c415530GAy = new C415530GAy();
            c415530GAy.LIZIZ.put("field_scene", "cover");
            C0GB5 c0gb5 = new C0GB5(c415530GAy);
            if (!c0gbc.LJ) {
                c0gbc.LIZIZ.add(c0gb5);
            }
            C0GBE c0gbe = new C0GBE(str);
            if (!c0gbc.LJ) {
                c0gbc.LIZIZ.add(c0gbe);
            }
            C0GBF c0gbf = new C0GBF();
            if (!c0gbc.LJ) {
                c0gbc.LIZIZ.add(c0gbf);
            }
            C0GBA c0gba = new C0GBA() { // from class: X.0GB8
                @Override // X.C0GBA
                public final void onResult(List<? extends C0GB9<?>> list) {
                    Integer awemeCombineCount;
                    Intrinsics.checkNotNullParameter(list, "list");
                    boolean z2 = PrivateRequestManager.LIZ;
                    int i = 0;
                    PrivateRequestManager.LIZ = false;
                    Iterator<T> it = list.iterator();
                    CombineMixListResponse combineMixListResponse = null;
                    int iIntValue = 0;
                    int iIntValue2 = 0;
                    boolean zBooleanValue = false;
                    while (it.hasNext()) {
                        C0GB9 c0gb9 = (C0GB9) it.next();
                        if (c0gb9 instanceof C0GB5) {
                            combineMixListResponse = ((C0GB5) c0gb9).LIZIZ;
                            if (combineMixListResponse != null && (awemeCombineCount = combineMixListResponse.getAwemeCombineCount()) != null) {
                                iIntValue2 = awemeCombineCount.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                        } else if (c0gb9 instanceof C0GBE) {
                            C0GBE c0gbe2 = (C0GBE) c0gb9;
                            c0gbe2.getClass();
                            Lazy lazy = PrivateAwemeCountManager.LIZ;
                            iIntValue = Integer.valueOf(PrivateAwemeCountManager.LIZIZ(c0gbe2.LIZ)).intValue();
                        } else if (c0gb9 instanceof C0GBF) {
                            zBooleanValue = Boolean.valueOf(((C0GBF) c0gb9).LIZ).booleanValue();
                        }
                    }
                    if (iIntValue > 0) {
                        i = iIntValue + iIntValue2;
                    } else if (combineMixListResponse != null && Intrinsics.areEqual(combineMixListResponse.getPrivateEntrance(), Boolean.TRUE)) {
                        i = iIntValue2;
                    }
                    if (((Boolean) PrivateRequestCallbackFixSettings.LIZ.getValue()).booleanValue()) {
                        Collection<Function3<CombineMixListResponse, Integer, Boolean, Unit>> collectionValues = PrivateRequestManager.LIZLLL.c.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        Iterator<T> it2 = collectionValues.iterator();
                        while (it2.hasNext()) {
                            ((Function3) it2.next()).invoke(combineMixListResponse, Integer.valueOf(i), Boolean.valueOf(zBooleanValue));
                        }
                        return;
                    }
                    Function3<? super CombineMixListResponse, ? super Integer, ? super Boolean, Unit> function3 = PrivateRequestManager.LIZLLL.b;
                    if (function3 != null) {
                        function3.invoke(combineMixListResponse, Integer.valueOf(i), Boolean.valueOf(zBooleanValue));
                    }
                }
            };
            boolean z2 = c0gbc.LJ;
            if (!z2) {
                c0gbc.LIZLLL = c0gba;
            }
            if (!z2) {
                c0gbc.LJ = true;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c0gbc.LIZIZ);
                if (arrayList.size() > 0) {
                    Iterator<C0GB9<?>> it = c0gbc.LIZIZ.iterator();
                    while (it.hasNext()) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PrivateSyncTask$begin$1$1(it.next(), c0gbc, null), 3, null);
                    }
                }
            }
            PrivateRequestManager.LIZ = true;
        }
    }
}
