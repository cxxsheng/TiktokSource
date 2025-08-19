package Y;

import X.C1365050lW8;
import X.C1DC4;
import X.C1DCH;
import X.C1DCO;
import X.C2241861Ci5;
import X.C2241931CiC;
import X.InterfaceC2241951CiE;
import X.InterfaceC550140Lb7;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectDialog;
import com.ss.android.ugc.aweme.privacy.model.UserSelectCallBack;
import com.ss.android.ugc.aweme.socialnotice.quick.manager.NoticeFilterPopUIManager;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.GroupFilterListPopupWindow;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class AObjectS97S0200000_48 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS97S0200000_48 aObjectS97S0200000_48, Object obj) {
        UserSelectCallBack userSelectCallBack = ((C1DC4) aObjectS97S0200000_48.l0).e.getUserSelectCallBack();
        if (userSelectCallBack != null) {
            userSelectCallBack.onUserSelect(((C1DC4) aObjectS97S0200000_48.l0).dl1());
        }
        ((UserSelectDialog) aObjectS97S0200000_48.l1).dismissAllowingStateLoss();
    }

    public static final void onChanged$1(AObjectS97S0200000_48 aObjectS97S0200000_48, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                ((C1DCO) aObjectS97S0200000_48.l0).onLoading();
            } else if (num.intValue() == 3) {
                ((C1DCO) aObjectS97S0200000_48.l0).LIZ((List) ((C1DCH) aObjectS97S0200000_48.l1).LIZ.getValue(), ((C1DCH) aObjectS97S0200000_48.l1).LIZJ);
            } else {
                if (num.intValue() != 2) {
                    return;
                }
                ((C1DCO) aObjectS97S0200000_48.l0).onError(((C1DCH) aObjectS97S0200000_48.l1).LIZLLL);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$2(AObjectS97S0200000_48 aObjectS97S0200000_48, Object obj) {
        int i;
        int i2;
        MutableLiveData mutableLiveData;
        Boolean bool;
        final C1365050lW8 c1365050lW8 = (C1365050lW8) obj;
        final NoticeFilterPopUIManager noticeFilterPopUIManager = (NoticeFilterPopUIManager) aObjectS97S0200000_48.l0;
        Intrinsics.checkNotNull(c1365050lW8);
        QContext qContext = (QContext) aObjectS97S0200000_48.l1;
        noticeFilterPopUIManager.getClass();
        if (NoticeFilterPopUIManager.LIZ(qContext, c1365050lW8.LIZLLL)) {
            if (noticeFilterPopUIManager.LIZ == null) {
                final GroupFilterListPopupWindow groupFilterListPopupWindow = new GroupFilterListPopupWindow(qContext.context());
                groupFilterListPopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.1Ci9
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        GroupFilterListPopupWindow groupFilterListPopupWindow2 = groupFilterListPopupWindow;
                        Collection collection = groupFilterListPopupWindow2.LIZ().mItems;
                        if (collection != null) {
                            Iterator it = collection.iterator();
                            while (it.hasNext()) {
                                ((C2241861Ci5) it.next()).LIZLLL = false;
                            }
                        }
                        groupFilterListPopupWindow2.LIZ().notifyDataSetChanged();
                        InterfaceC2241951CiE interfaceC2241951CiE = noticeFilterPopUIManager.LIZJ;
                        if (interfaceC2241951CiE != null) {
                            interfaceC2241951CiE.onDismiss();
                        }
                    }
                });
                noticeFilterPopUIManager.LIZ = groupFilterListPopupWindow;
                C2241931CiC c2241931CiC = noticeFilterPopUIManager.LIZLLL;
                boolean zBooleanValue = false;
                if (c2241931CiC != null && c2241931CiC.a) {
                    int i3 = -1;
                    if (c2241931CiC != null) {
                        i = c2241931CiC.f;
                    } else {
                        i = -1;
                    }
                    groupFilterListPopupWindow.LIZLLL = i;
                    if (c2241931CiC != null && (mutableLiveData = c2241931CiC.c) != null && (bool = (Boolean) mutableLiveData.getValue()) != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                    GroupFilterListPopupWindow groupFilterListPopupWindow2 = noticeFilterPopUIManager.LIZ;
                    if (groupFilterListPopupWindow2 != null) {
                        if (zBooleanValue && (i2 = groupFilterListPopupWindow2.LIZLLL) >= 0) {
                            i3 = i2;
                        }
                        RecyclerView recyclerView = groupFilterListPopupWindow2.LIZ;
                        if (recyclerView != null) {
                            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                            layoutParams.width = i3;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams);
                        }
                    }
                }
            }
            GroupFilterListPopupWindow groupFilterListPopupWindow3 = noticeFilterPopUIManager.LIZ;
            if (groupFilterListPopupWindow3 != null) {
                groupFilterListPopupWindow3.LIZ().x = new InterfaceC550140Lb7() { // from class: X.1CiD
                    @Override // X.InterfaceC550140Lb7
                    public final void LIZ(int i4, int i5) {
                        C2241611Chg c2241611Chg = noticeFilterPopUIManager.LIZIZ;
                        if (c2241611Chg != null) {
                            c2241611Chg.fl1(c1365050lW8.LIZ, i4, i5, true);
                        }
                        GroupFilterListPopupWindow groupFilterListPopupWindow4 = noticeFilterPopUIManager.LIZ;
                        if (groupFilterListPopupWindow4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(groupFilterListPopupWindow4);
                        }
                    }
                };
                groupFilterListPopupWindow3.LIZ().y = c1365050lW8.LIZJ;
                List<C2241861Ci5> list = c1365050lW8.LIZIZ;
                Intrinsics.checkNotNullParameter(list, "list");
                groupFilterListPopupWindow3.LIZ().setData(list);
            }
            InterfaceC2241951CiE interfaceC2241951CiE = noticeFilterPopUIManager.LIZJ;
            if (interfaceC2241951CiE != null) {
                interfaceC2241951CiE.LIZ(c1365050lW8);
            }
            GroupFilterListPopupWindow groupFilterListPopupWindow4 = noticeFilterPopUIManager.LIZ;
            if (groupFilterListPopupWindow4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(groupFilterListPopupWindow4, c1365050lW8.LIZLLL);
            }
        }
    }

    public AObjectS97S0200000_48(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
