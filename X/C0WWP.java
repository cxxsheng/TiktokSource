package X;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.api.director.AccountInfo;
import com.bytedance.oscar.api.director.AccountInfoItem;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WWP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WWP implements SwipeRefreshLayout.OnRefreshListener {
    public final /* synthetic */ C832120Wdr LIZ;
    public final /* synthetic */ SwipeRefreshLayout LIZIZ;

    public C0WWP(C832120Wdr c832120Wdr, SwipeRefreshLayout swipeRefreshLayout) {
        this.LIZ = c832120Wdr;
        this.LIZIZ = swipeRefreshLayout;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        Object objInvoke;
        DirectorModuleApi directorModuleApi;
        Object objInvoke2;
        String userAccountName = null;
        if (C0WE2.LIZ) {
            Function0<Object> function0 = C823930WDs.LIZ.get(DirectorModuleApi.class);
            if (function0 != null) {
                objInvoke2 = function0.invoke();
            } else {
                objInvoke2 = null;
            }
            if (!(objInvoke2 instanceof DirectorModuleApi)) {
                objInvoke2 = null;
            }
            directorModuleApi = (DirectorModuleApi) objInvoke2;
            if (directorModuleApi == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get ");
                sb.append(DirectorModuleApi.class.getName());
                sb.append(" before init, ");
                sb.append("please check your init logic, and ensure deploy by reflect in SpearCollector");
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        } else {
            try {
                Function0<Object> function02 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                if (function02 != null) {
                    objInvoke = function02.invoke();
                } else {
                    objInvoke = null;
                }
                if (!(objInvoke instanceof DirectorModuleApi)) {
                    objInvoke = null;
                }
                directorModuleApi = (DirectorModuleApi) objInvoke;
                if (directorModuleApi != null) {
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.com.v.ui.set1.AccountViewPagerAdapter$instantiateItem$1", "oref", "java/lang/Throwable", ProfileManager.VERSION);
            }
            C0WWH.LIZ(userAccountName, 0, new C0WWK() { // from class: X.0WWQ
                @Override // X.C0WWK
                public final void onError() {
                    SwipeRefreshLayout swipeRefreshLayout = this.LIZ.LIZIZ;
                    Intrinsics.checkExpressionValueIsNotNull(swipeRefreshLayout, "swipeRefreshLayout");
                    swipeRefreshLayout.setRefreshing(false);
                }

                @Override // X.C0WWK
                public final void LIZ(AccountInfo accountInfo) {
                    List<AccountInfoItem> data;
                    C832120Wdr c832120Wdr = this.LIZ.LIZ;
                    if (accountInfo != null) {
                        data = accountInfo.getData();
                    } else {
                        data = null;
                    }
                    c832120Wdr.b = data;
                    SwipeRefreshLayout swipeRefreshLayout = this.LIZ.LIZIZ;
                    Intrinsics.checkExpressionValueIsNotNull(swipeRefreshLayout, "swipeRefreshLayout");
                    swipeRefreshLayout.setRefreshing(false);
                    this.LIZ.LIZ.notifyDataSetChanged();
                }
            });
        }
        userAccountName = directorModuleApi.getUserAccountName();
        C0WWH.LIZ(userAccountName, 0, new C0WWK() { // from class: X.0WWQ
            @Override // X.C0WWK
            public final void onError() {
                SwipeRefreshLayout swipeRefreshLayout = this.LIZ.LIZIZ;
                Intrinsics.checkExpressionValueIsNotNull(swipeRefreshLayout, "swipeRefreshLayout");
                swipeRefreshLayout.setRefreshing(false);
            }

            @Override // X.C0WWK
            public final void LIZ(AccountInfo accountInfo) {
                List<AccountInfoItem> data;
                C832120Wdr c832120Wdr = this.LIZ.LIZ;
                if (accountInfo != null) {
                    data = accountInfo.getData();
                } else {
                    data = null;
                }
                c832120Wdr.b = data;
                SwipeRefreshLayout swipeRefreshLayout = this.LIZ.LIZIZ;
                Intrinsics.checkExpressionValueIsNotNull(swipeRefreshLayout, "swipeRefreshLayout");
                swipeRefreshLayout.setRefreshing(false);
                this.LIZ.LIZ.notifyDataSetChanged();
            }
        });
    }
}
