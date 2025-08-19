package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676010QWu extends Fragment implements SceneInterface {
    public ViewPager c;
    public long h;
    public int l;
    public String d = "type_like_and_read";
    public String e = "from_like";
    public String f = "";
    public String g = "";
    public String j = "";
    public final Map<Integer, String> k = new LinkedHashMap();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/readedpage/hades/dialog/LikeReadDetailFragmentV3";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LikeReadDetailFragmentV3";
    }

    public final String uV(int i) {
        if (i < this.k.size()) {
            String str = (String) ((LinkedHashMap) this.k).get(Integer.valueOf(i));
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -153596962) {
                    if (iHashCode != 80448268) {
                        if (iHashCode == 361244944) {
                            str.equals("from_has_read");
                        }
                    } else if (str.equals("from_like")) {
                        return "message_like";
                    }
                } else if (str.equals("from_changed_picture")) {
                    return "message_exchange";
                }
            }
        }
        return "message_read";
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x011a  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r20, android.os.Bundle r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C676010QWu.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1af5, viewGroup, false);
    }
}
