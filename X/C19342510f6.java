package X;

import Y.AObjectS129S0000000_38;
import Y.AObjectS327S0100000_38;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.contact.adapter.ContactsFollowedHeader;
import com.ss.android.ugc.aweme.contact.bean.ContactFriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.10f6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19342510f6 extends BaseListPresenter<C19344110fM> {
    public final String a;
    public boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        String str;
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
            boolean z = true;
            if (listQueryType != 1) {
                if (listQueryType != 2) {
                    if (listQueryType == 4) {
                        List<User> list = ((C19344110fM) this.mModel).b;
                        LJJJJZI(list);
                        C0XH9 c0xh9 = (C0XH9) this.mView;
                        if (!((AbstractC1023460cdB) this.mModel).isHasMore() || ((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                            z = false;
                        }
                        c0xh9.onLoadMoreResult(list, z);
                    }
                } else {
                    C0XH9 c0xh92 = (C0XH9) this.mView;
                    C19344110fM c19344110fM = (C19344110fM) this.mModel;
                    c0xh92.onLoadLatestResult(c19344110fM.b, true ^ c19344110fM.isNewDataEmpty());
                }
            } else if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                ((C0XH9) this.mView).showLoadEmpty();
            } else {
                List<User> list2 = ((C19344110fM) this.mModel).b;
                LJJJJZI(list2);
                K k = this.mView;
                if (k instanceof InterfaceC1239460iFZ) {
                    boolean zIsHasMore = ((AbstractC1023460cdB) this.mModel).isHasMore();
                    int iLJJLIIIJLJLI = ((ContactFriendList) this.mModel.mData).LJJLIIIJLJLI();
                    T t3 = this.mModel.mData;
                    ((InterfaceC1239460iFZ) k).QJ0(list2, iLJJLIIIJLJLI, zIsHasMore);
                } else {
                    ((C0XH9) k).onRefreshResult(list2, ((AbstractC1023460cdB) this.mModel).isHasMore());
                }
            }
            if (!((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                C556160Lkp.LIZ.LJJJJJ();
                BasicUserService.LIZ.LJ(SyncConfig.build(new AObjectS129S0000000_38(3)), ((C19344110fM) this.mModel).b);
            }
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("action", "response return");
            if (this.b) {
                str = "first refresh";
            } else {
                str = "load more";
            }
            eventJsonBuilderNewBuilder.addValuePair("type", str);
            eventJsonBuilderNewBuilder.addValuePair("response", "success");
            ALog.i("contact_list_request", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
            InterfaceC821240W3j monitorService = C19343610fH.LIZIZ.getMonitorService();
            AObjectS327S0100000_38 aObjectS327S0100000_38 = new AObjectS327S0100000_38(this, 30);
            C19342710f8 c19342710f8 = new C19342710f8();
            aObjectS327S0100000_38.invoke(c19342710f8);
            monitorService.LIZ(new C19342610f7(c19342710f8));
        }
    }

    public C19342510f6(String str) {
        this.a = "";
        this.a = str;
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        String str;
        boolean z = false;
        if (((Integer) objArr[0]).intValue() == 1) {
            z = true;
        }
        this.b = z;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("action", "start to request");
        if (this.b) {
            str = "first refresh";
        } else {
            str = "load more";
        }
        eventJsonBuilderNewBuilder.addValuePair("type", str);
        ALog.i("contact_list_request", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
        return super.sendRequest(objArr);
    }

    public static void LJJJJZI(List list) {
        int i;
        if (C19317410b3.LIZ() != 1 && C19317410b3.LIZ() != 3 && list != null) {
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() > 0) {
                int size = arrayList.size();
                for (int i2 = size - 1; i2 >= 0; i2--) {
                    User user = (User) arrayList.get(i2);
                    if (user == null) {
                        break;
                    }
                    if (user.getFollowStatus() == 0) {
                        i = i2 + 1;
                        break;
                    }
                }
                i = size;
                if (i < size && !(arrayList.get(i) instanceof ContactsFollowedHeader)) {
                    arrayList.add(i, new ContactsFollowedHeader());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        String str;
        super.onFailed(exc);
        RelationService.INSTANCE.getRelationListPerformanceMonitor().LJIIJJI(new C784790Uji(this.a, 0, 1));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail to upload. message:");
        sb.append(exc.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("action", "response return");
        if (this.b) {
            str = "first refresh";
        } else {
            str = "load more";
        }
        eventJsonBuilderNewBuilder.addValuePair("type", str);
        eventJsonBuilderNewBuilder.addValuePair("response", strRelease);
        ALog.e("contact_list_request", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
        InterfaceC821240W3j monitorService = C19343610fH.LIZIZ.getMonitorService();
        AObjectS327S0100000_38 aObjectS327S0100000_38 = new AObjectS327S0100000_38(this, 31);
        C19342710f8 c19342710f8 = new C19342710f8();
        aObjectS327S0100000_38.invoke(c19342710f8);
        monitorService.LIZ(new C19342610f7(c19342710f8));
    }
}
