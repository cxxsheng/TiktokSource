package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorTab;
import com.ss.android.ugc.aweme.anchor.tab.view.AnchorSelectionListFragment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19262510Hk extends C19262910Ho implements InterfaceC19263610Hv {
    public View f;
    public DmtTabLayout g;
    public C283450Ax2 h;
    public AnchorSelectionListFragment l;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitHandler f3893m;
    public boolean n;
    public Map<Integer, View> e = new LinkedHashMap();
    public final C19263210Hr j = new C19263210Hr();
    public final List<AnchorTab> k = new ArrayList();

    @Override // X.C19262910Ho, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/anchor/tab/view/AnchorSelectionTabFragment";
    }

    @Override // X.C19262910Ho, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorSelectionTabFragment";
    }

    @Override // X.InterfaceC19263610Hv
    public final void showLoading() {
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.j.unBindView();
        this.j.unBindModel();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.clear();
    }

    @Override // X.InterfaceC19263610Hv
    public final void showLoadEmpty() {
        ((DmtLoadingLayout) _$_findCachedViewById(R.id.pxk)).setVisibility(8);
        _$_findCachedViewById(R.id.obw).setVisibility(0);
    }

    public C19262510Hk() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AnchorSelectionTabFragment_<init>_mainHandler");
        this.f3893m = transmitHandler;
    }

    public final int uV() {
        int i = this.j.b.getInt("last_selected_tab_type", AnchorTab.TabType.MiniApp.getType());
        Iterator it = ((ArrayList) this.k).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((AnchorTab) it.next()).LIZIZ() != i) {
                i2++;
            } else {
                return i2;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC19263610Hv
    public final void showLoadError(Exception exc) {
        ((DmtLoadingLayout) _$_findCachedViewById(R.id.pxk)).setVisibility(8);
        _$_findCachedViewById(R.id.obw).setVisibility(0);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011c A[PHI: r9 r11
      0x011c: PHI (r9v1 int) = (r9v3 int), (r9v4 int) binds: [B:18:0x0035, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r11v0 java.lang.String) = (r11v2 java.lang.String), (r11v3 java.lang.String) binds: [B:18:0x0035, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0125 A[PHI: r8
      0x0125: PHI (r8v3 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String) binds: [B:10:0x0023, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C19262910Ho, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.os.Bundle r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19262510Hk.onActivityCreated(android.os.Bundle):void");
    }

    @Override // X.InterfaceC19263610Hv
    public final void R30(List tabs, List list) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList(tabs);
        if (arrayList.isEmpty()) {
            int type = AnchorTab.TabType.MiniApp.getType();
            String str = ((C108X) this.j.mModel).n;
            if (str == null) {
                str = "";
            }
            arrayList.add(new AnchorTab(null, str, null, type));
        }
        if (arrayList.size() == 1 && ((AnchorTab) arrayList.get(0)).LIZIZ() == AnchorTab.TabType.MiniApp.getType() && ((ArrayList) list).isEmpty()) {
            showLoadEmpty();
            return;
        }
        if (((ArrayList) this.k).size() != arrayList.size()) {
            z2 = true;
        } else {
            List<Pair> listZip = CollectionsKt___CollectionsKt.zip(this.k, arrayList);
            if ((listZip instanceof Collection) && listZip.isEmpty()) {
                z = true;
                z2 = !z;
            } else {
                for (Pair pair : listZip) {
                    if (!Intrinsics.areEqual(pair.getFirst(), pair.getSecond())) {
                        z = false;
                        break;
                    }
                }
                z = true;
                z2 = !z;
            }
        }
        C283450Ax2 c283450Ax2 = null;
        DmtTabLayout dmtTabLayout = null;
        if (z2) {
            ((ArrayList) this.k).clear();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AnchorTab anchorTab = (AnchorTab) it.next();
                int iLIZIZ = anchorTab.LIZIZ();
                if (iLIZIZ == AnchorTab.TabType.MiniApp.getType()) {
                    if (!list.isEmpty()) {
                        int i = AnchorSelectionListFragment.k;
                        String strLIZ = anchorTab.LIZ();
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        AnchorSelectionListFragment anchorSelectionListFragment = new AnchorSelectionListFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString(MiPushMessage.KEY_TITLE, strLIZ);
                        anchorSelectionListFragment.setArguments(bundle);
                        this.l = anchorSelectionListFragment;
                        arrayList2.add(anchorSelectionListFragment);
                        List<AnchorTab> list2 = this.k;
                        Intrinsics.checkNotNull(anchorTab);
                        ((ArrayList) list2).add(anchorTab);
                    }
                } else if (iLIZIZ == AnchorTab.TabType.TalentPromote.getType()) {
                    int i2 = C1019360cWZ.f;
                    String strLIZJ = anchorTab.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    String strLIZ2 = anchorTab.LIZ();
                    if (strLIZ2 == null) {
                        strLIZ2 = "";
                    }
                    C1019360cWZ c1019360cWZ = new C1019360cWZ();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(MiPushMessage.KEY_TITLE, strLIZ2);
                    bundle2.putString("url", strLIZJ);
                    c1019360cWZ.setArguments(bundle2);
                    arrayList2.add(c1019360cWZ);
                    List<AnchorTab> list3 = this.k;
                    Intrinsics.checkNotNull(anchorTab);
                    ((ArrayList) list3).add(anchorTab);
                }
            }
            if (uV() > 0) {
                this.n = true;
            }
            C283450Ax2 c283450Ax22 = this.h;
            if (c283450Ax22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
                c283450Ax22 = null;
            }
            c283450Ax22.getClass();
            ((ArrayList) c283450Ax22.a).clear();
            ((ArrayList) c283450Ax22.a).addAll(arrayList2);
            c283450Ax22.notifyDataSetChanged();
            int iUV = uV();
            if (iUV > 0) {
                DmtTabLayout dmtTabLayout2 = this.g;
                if (dmtTabLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    dmtTabLayout2 = null;
                }
                DmtTabLayout.Tab tabAt = dmtTabLayout2.getTabAt(iUV);
                if (tabAt != null) {
                    tabAt.LIZIZ();
                }
            }
            Iterator it2 = ((ArrayList) this.k).iterator();
            final int i3 = 0;
            while (true) {
                if (it2.hasNext()) {
                    if (((AnchorTab) it2.next()).LIZIZ() == AnchorTab.TabType.TalentPromote.getType()) {
                        break;
                    } else {
                        i3++;
                    }
                } else {
                    i3 = -1;
                    break;
                }
            }
            DmtTabLayout dmtTabLayout3 = this.g;
            if (dmtTabLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                dmtTabLayout3 = null;
            }
            int selectedTabPosition = dmtTabLayout3.getSelectedTabPosition();
            if (i3 >= 0 && i3 != selectedTabPosition) {
                DmtTabLayout dmtTabLayout4 = this.g;
                if (dmtTabLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                } else {
                    dmtTabLayout = dmtTabLayout4;
                }
                if (i3 < dmtTabLayout.getTabCount() && this.j.c < 1) {
                    this.f3893m.post(new Runnable() { // from class: X.10OD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FragmentActivity activity = this.a.getActivity();
                            if (activity == null) {
                                return;
                            }
                            C1668590tPi c1668590tPi = new C1668590tPi(activity);
                            c1668590tPi.LJIIJ = "快来开通达人推广能力，赚大钱！";
                            C10XR c10xr = new C10XR(c1668590tPi);
                            DmtTabLayout dmtTabLayout5 = this.a.g;
                            if (dmtTabLayout5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                dmtTabLayout5 = null;
                            }
                            c10xr.LJIILIIL(dmtTabLayout5.LJIIL(i3), 80, true);
                        }
                    });
                    C19263210Hr c19263210Hr = this.j;
                    int i4 = c19263210Hr.c + 1;
                    c19263210Hr.c = i4;
                    c19263210Hr.b.storeInt("talent_promote_bubble_view_show_times", i4);
                }
            }
        } else {
            C283450Ax2 c283450Ax23 = this.h;
            if (c283450Ax23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            } else {
                c283450Ax2 = c283450Ax23;
            }
            Iterator it3 = ((ArrayList) c283450Ax2.a).iterator();
            while (it3.hasNext()) {
                ((AbstractC1019390cWc) it3.next()).refresh();
            }
        }
        ((DmtLoadingLayout) _$_findCachedViewById(R.id.pxk)).setVisibility(8);
        _$_findCachedViewById(R.id.obw).setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1272, viewGroup, false);
    }
}
