package X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550800LcB extends AbstractC1866010yY8 implements InterfaceC549900Laj {
    public static final /* synthetic */ int o = 0;
    public DuxTextView e;
    public DuxTextView f;
    public View g;
    public String h = "";
    public String j = "";
    public final List<DuxTextView> k = new ArrayList();
    public final List<Fragment> l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final List<String> f1654m = CollectionsKt__CollectionsKt.mutableListOf("chat_pics_and_videos", "chat_files");
    public int n;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "GroupCollectFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/collect/view/GroupCollectFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupCollectFragment";
    }

    @Override // X.InterfaceC549900Laj
    public final String q7() {
        InterfaceC549900Laj interfaceC549900Laj;
        String strQ7;
        if (((ArrayList) this.l).isEmpty()) {
            Bundle arguments = getArguments();
            int i = 0;
            if (arguments != null) {
                i = arguments.getInt("collect_select_index", 0);
            }
            String str = (String) CollectionsKt___CollectionsKt.getOrNull(this.f1654m, i);
            if (str == null) {
                return "";
            }
            return str;
        }
        ActivityResultCaller activityResultCaller = (Fragment) CollectionsKt___CollectionsKt.getOrNull(this.l, this.n);
        if (activityResultCaller == null || !(activityResultCaller instanceof InterfaceC549900Laj) || (interfaceC549900Laj = (InterfaceC549900Laj) activityResultCaller) == null || (strQ7 = interfaceC549900Laj.q7()) == null) {
            return "";
        }
        return strQ7;
    }

    @Override // X.InterfaceC549900Laj
    public final void setEnterFrom(String enterFrom) {
        InterfaceC549900Laj interfaceC549900Laj;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.j = enterFrom;
        for (ActivityResultCaller activityResultCaller : this.l) {
            if ((activityResultCaller instanceof InterfaceC549900Laj) && (interfaceC549900Laj = (InterfaceC549900Laj) activityResultCaller) != null) {
                interfaceC549900Laj.setEnterFrom(enterFrom);
            }
        }
    }

    @Override // X.InterfaceC549900Laj
    public final void setEnterMethod(String enterMethod) {
        InterfaceC549900Laj interfaceC549900Laj;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        for (ActivityResultCaller activityResultCaller : this.l) {
            if ((activityResultCaller instanceof InterfaceC549900Laj) && (interfaceC549900Laj = (InterfaceC549900Laj) activityResultCaller) != null) {
                interfaceC549900Laj.setEnterMethod(enterMethod);
            }
        }
    }

    public final void IV(int i) {
        int i2;
        int i3;
        this.n = i;
        int i4 = 0;
        int i5 = 0;
        for (DuxTextView duxTextView : this.k) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            DuxTextView duxTextView2 = duxTextView;
            Resources resources = duxTextView2.getContext().getResources();
            if (i == i5) {
                i2 = R.color.TextPrimary;
            } else {
                i2 = R.color.__res_0x7f060198;
            }
            duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
            if (i == i5) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            duxTextView2.setTypeface(null, i3);
            i5 = i6;
        }
        for (Fragment fragment : this.l) {
            int i7 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Fragment fragment2 = fragment;
            if (i4 == i) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.show(fragment2);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            } else {
                FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction2.hide(fragment2);
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            }
            i4 = i7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f0  */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r14, android.view.ViewGroup r15, android.os.Bundle r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C550800LcB.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
