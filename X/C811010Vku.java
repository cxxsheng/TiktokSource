package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Vku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811010Vku implements InterfaceC811070Vl0 {
    public final Context LIZ;
    public final List<InterfaceC811050Vky> LIZIZ;
    public final C697902hC LIZJ;

    public C811010Vku(Context context, C697902hC c697902hC) {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZ = context;
        this.LIZJ = c697902hC;
        arrayList.add(new InterfaceC811050Vky() { // from class: X.0Vkv
            @Override // X.InterfaceC811050Vky
            public final boolean LIZ(int i, Bundle bundle, InterfaceC811030Vkw interfaceC811030Vkw) {
                if (interfaceC811030Vkw != null) {
                    if (i == 1) {
                        C0VKN c0vkn = new C0VKN(bundle);
                        String str = c0vkn.LJIIIZ;
                        if (str != null) {
                            c0vkn.LJIIIZ = str.replace(" ", "");
                        }
                        String str2 = c0vkn.LJIIJJI;
                        if (str2 != null) {
                            c0vkn.LJIIJJI = str2.replace(" ", "");
                        }
                        String str3 = c0vkn.LJIIJ;
                        if (str3 != null) {
                            c0vkn.LJIIJ = str3.replace(" ", "");
                        }
                        interfaceC811030Vkw.LIZIZ(c0vkn);
                        return true;
                    }
                    if (i == 2) {
                        interfaceC811030Vkw.LIZ(new C810990Vks(bundle));
                        return true;
                    }
                    return false;
                }
                return false;
            }
        });
    }

    public static String LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
