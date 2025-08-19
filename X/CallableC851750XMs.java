package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0XMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class CallableC851750XMs<V> implements Callable {
    public final /* synthetic */ C0XPC a;
    public final /* synthetic */ HomeSideBarContainerViewModel b;
    public final /* synthetic */ int c;

    public CallableC851750XMs(C0XPC c0xpc, HomeSideBarContainerViewModel homeSideBarContainerViewModel, int i) {
        this.a = c0xpc;
        this.b = homeSideBarContainerViewModel;
        this.c = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String strLIZIZ;
        C0XPC c0xpc = this.a;
        if (c0xpc == null || (strLIZIZ = c0xpc.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.b;
        C0XPC c0xpc2 = this.a;
        homeSideBarContainerViewModel.getClass();
        ArrayList arrayList = new ArrayList();
        if (c0xpc2 != null) {
            List<C849850XFk> listLJI = c0xpc2.LJI();
            if (listLJI != null) {
                Iterator<T> it = listLJI.iterator();
                while (it.hasNext()) {
                    List<C0XHP> listLIZJ = ((C849850XFk) it.next()).LIZJ();
                    if (listLIZJ != null) {
                        Iterator<T> it2 = listLIZJ.iterator();
                        while (it2.hasNext()) {
                            String strLIZIZ2 = ((C0XHP) it2.next()).LIZIZ();
                            if (strLIZIZ2 == null) {
                                strLIZIZ2 = "";
                            }
                            arrayList.add(strLIZIZ2);
                        }
                    }
                }
            }
            List<C849850XFk> listLIZ = c0xpc2.LIZ();
            if (listLIZ != null) {
                Iterator<T> it3 = listLIZ.iterator();
                while (it3.hasNext()) {
                    List<C0XHP> listLIZJ2 = ((C849850XFk) it3.next()).LIZJ();
                    if (listLIZJ2 != null) {
                        Iterator<T> it4 = listLIZJ2.iterator();
                        while (it4.hasNext()) {
                            String strLIZIZ3 = ((C0XHP) it4.next()).LIZIZ();
                            if (strLIZIZ3 == null) {
                                strLIZIZ3 = "";
                            }
                            arrayList.add(strLIZIZ3);
                        }
                    }
                }
            }
        }
        int i = this.c;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("data_hash", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("business_ids", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        eventMapBuilderNewBuilder.appendParam("data_source", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("home_sidebar_loaded_data", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobSideBarLoadedData", "(Ljava/lang/String;Ljava/util/List;I)V", "0");
        return Unit.INSTANCE;
    }
}
