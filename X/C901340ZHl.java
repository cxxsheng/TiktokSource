package X;

import android.text.TextUtils;
import com.bytedance.android.btm.api.BtmSDK;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0ZHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901340ZHl {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(ModuleFragment fragment, C901350ZHm config) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        INetworkModule<T> iNetworkModule = config.LIZ;
        C901410ZHs c901410ZHs = fragment.u;
        KProperty<Object>[] kPropertyArr = ModuleFragment.E;
        KProperty<Object> property = kPropertyArr[0];
        c901410ZHs.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        c901410ZHs.LIZ = iNetworkModule;
        C0ZHK c0zhk = c901410ZHs.LIZIZ;
        if (iNetworkModule == 0) {
            c0zhk.getClass();
        } else {
            c0zhk.q.add(iNetworkModule);
            if (iNetworkModule instanceof C0ZHT) {
                c0zhk.q.addAll(((C0ZHT) iNetworkModule).d);
            }
        }
        InterfaceC901450ZHw interfaceC901450ZHw = config.LIZIZ;
        C901410ZHs c901410ZHs2 = fragment.v;
        KProperty<Object> property2 = kPropertyArr[1];
        c901410ZHs2.getClass();
        Intrinsics.checkNotNullParameter(property2, "property");
        c901410ZHs2.LIZ = interfaceC901450ZHw;
        C0ZHK c0zhk2 = c901410ZHs2.LIZIZ;
        if (interfaceC901450ZHw == 0) {
            c0zhk2.getClass();
        } else {
            c0zhk2.q.add(interfaceC901450ZHw);
            if (interfaceC901450ZHw instanceof C0ZHT) {
                c0zhk2.q.addAll(((C0ZHT) interfaceC901450ZHw).d);
            }
        }
        InterfaceC901380ZHp<? super T> interfaceC901380ZHp = config.LIZJ;
        C901410ZHs c901410ZHs3 = fragment.w;
        KProperty<Object> property3 = kPropertyArr[2];
        c901410ZHs3.getClass();
        Intrinsics.checkNotNullParameter(property3, "property");
        c901410ZHs3.LIZ = interfaceC901380ZHp;
        C0ZHK c0zhk3 = c901410ZHs3.LIZIZ;
        if (interfaceC901380ZHp == 0) {
            c0zhk3.getClass();
        } else {
            c0zhk3.q.add(interfaceC901380ZHp);
            if (interfaceC901380ZHp instanceof C0ZHT) {
                c0zhk3.q.addAll(((C0ZHT) interfaceC901380ZHp).d);
            }
        }
        fragment.x = config.LJ;
        fragment.z = config.LIZLLL;
        List<C0ZHN> list = config.LJFF;
        if (list != null) {
            for (C0ZHN c0zhn : list) {
                if (c0zhn != null) {
                    fragment.q.add(c0zhn);
                    if (c0zhn instanceof C0ZHT) {
                        fragment.q.addAll(((C0ZHT) c0zhn).d);
                    }
                }
            }
        }
        String str = config.LIZLLL;
        if (str != null && !TextUtils.isEmpty(str)) {
            BtmSDK.INSTANCE.registerPageInstance(fragment, str, true);
        }
    }
}
